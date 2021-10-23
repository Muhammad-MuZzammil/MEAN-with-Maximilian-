/**
 * 
 */
package com.corrtec.core.setup.collateral;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.setup.country.CountryLookupDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.currency.CurrencyModel;

/**
 * @author SGD
 *
 */

@RestController
@RequestMapping("/collateral")
public class CollateralController extends BaseController<CollateralModel> {

	private CollateralService collateralService;
	private CollateralMapper collateralMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public CollateralController(CollateralService collateralService, CollateralMapper collateralMapper) {
		super(collateralService);
		this.collateralService = collateralService;
		this.collateralMapper = collateralMapper;
	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CollateralModel> collateral = collateralService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(collateral, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CollateralModel> collaterals = collateralService.getGrid(pageable);
		List<CollateralModel> toList = collaterals.getContent();
		Page<CollateralModel> pagedResponse = new PageImpl<>(toList, pageable, collaterals.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CollateralModel collateral = collateralService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(collateral, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CollateralModel model, UriComponentsBuilder ucb) {

		CollateralModel retModel = collateralService.add(model);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CollateralModel> col = (Page<CollateralModel>) collateralService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<CollateralLookupDto> dtoList = collateralMapper.collateralModelToCollateralLookupDtos(col);
		// System.out.println(dtoList.get(1).getColPercentColAmtToReduceFromTrans() +
		// "=>>>>>>>>=");
		Page<CollateralLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, col.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CollateralModel model, UriComponentsBuilder ucb) {
		CollateralModel retModel = collateralService.update(model.getSysSeq(), model);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		collateralService.delete(pvlsysSeq, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CollateralModel retModel = collateralService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CollateralModel retModel = collateralService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CollateralModel retModel = collateralService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}
}
