/**
 * 
 */
package com.corrtec.core.limits.cblimitshare;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;

/**
 * @author SGD
 *
 */
@RestController
@RequestMapping("/cblimitshare")
public class CBLimitShareController extends BaseController<CBLimitReservationUVModel> {

	@Autowired
	private MessageSource messageSource;

	private CBLimitShareService cbLimitShareService;
	private CBLimitShareMapper cbLimitShareMapper;

	@Autowired
	public CBLimitShareController(CBLimitShareService cbLimitShareService, CBLimitShareMapper cbLimitShareMapper) {
		super(cbLimitShareService);
		this.cbLimitShareService = cbLimitShareService;
		this.cbLimitShareMapper = cbLimitShareMapper;
	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CBLimitReservationUVModel> CBLimitReservationUVModel = cbLimitShareService.getAll();
		List<CBLimitShareDto> dtoList = cbLimitShareMapper
				.cbLimitShareUVModelsToCBLimitShareDtos(CBLimitReservationUVModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable long id) {


		List<CBLimitReservationUVModel> cbLimitReservationUVModels = cbLimitShareService.getGrid(id);
		List<CBLimitShareDto> dtoList = cbLimitShareMapper
				.cbLimitShareUVModelsToCBLimitShareDtos(cbLimitReservationUVModels);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CBLimitReservationUVModel cbLimitReservationUVModel = cbLimitShareService.getDetail(id);
		CBLimitShareDto cbLimitShareDto = cbLimitShareMapper
				.cbLimitShareUVModelToCBLimitShareDto(cbLimitReservationUVModel);

		CorrRiskResponse response = new CorrRiskResponse(cbLimitShareDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid CBLimitShareDto model, UriComponentsBuilder ucb) {

		CBLimitReservationUVModel modelobj = cbLimitShareMapper.cbLimitShareDtoToCBLimitReservationUVModel(model);
		CBLimitReservationUVModel retModel = cbLimitShareService.add(modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid CBLimitShareDto model,
			UriComponentsBuilder ucb) {

		CBLimitReservationUVModel retModel = null;
		CBLimitReservationUVModel modelobj = cbLimitShareMapper.cbLimitShareDtoToCBLimitReservationUVModel(model);

		retModel = cbLimitShareService.update(modelobj.getSysSeq(), modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id, @RequestParam("versionNo") int pviversionNo) {

		cbLimitShareService.delete(id, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	
	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		Long sysSeq = cbLimitShareService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		Long sysSeq = cbLimitShareService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskRevert", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PostMapping(value = "/LimitTypeFacilityLookupFromCBLimitShare")
	public ResponseEntity<CorrRiskResponse> getLimitTypeFacilityLookupFromCBLimitShare(
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();

		Long cblimitSysSeq = getLookupParameter(gridRequestObject, "cblimitSysSeq");

		Page<LimitTypeFacilityLookupFromCBLimitShareDto> limitTypeFacilityRecords = cbLimitShareService
				.getLimitTypeFacilityLookupFromCBLimitShare(cblimitSysSeq, pageable);
		CorrRiskResponse response = new CorrRiskResponse(limitTypeFacilityRecords, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		return null;
	}

}
