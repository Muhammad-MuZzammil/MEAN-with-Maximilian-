/**
 * 
 */
package com.corrtec.core.setup.legalentity;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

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
import com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;

import oracle.net.aso.n;

/**
 * @author asad
 *
 */

@RestController
@RequestMapping("/legalentity")
public class LegalEntityController extends BaseController<LegalEntityModel> {

	@Autowired
	private MessageSource messageSource;


	private LegalEntityService legalentityService;
	private LegalEntityMapper legalentitymapper;

	@Autowired
	public LegalEntityController(LegalEntityService legalentityService, LegalEntityMapper legalentitymapper) {
		super(legalentityService);
		this.legalentityService = legalentityService;
		this.legalentitymapper = legalentitymapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<LegalEntityModel> legalentity = legalentityService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(legalentity, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		System.out.println("---------lookupFromlegalentity-----------"+gridRequestObject);
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Long ctrySysSeq = null;

		if(gridRequestObject.getLookupArgs()!=null)
		if (((gridRequestObject.getLookupArgs().get("ctrySysSeq")) != null))
			ctrySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("ctrySysSeq").toString());

		if (ctrySysSeq==null) {
			Page<LegalEntityModel> legalentity = (Page<LegalEntityModel>) legalentityService
					.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

			List<LegalEntityLookupDto> dtoList = legalentitymapper.leModelToLegalEntityLookupDtos(legalentity);
			Page<LegalEntityLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable,
					legalentity.getTotalElements());
			
			CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
			return ResponseEntity.ok(response);
			
		} else {
			
			Page<LegalEntityForLimitDto> legalentity = legalentityService.getLookupForLimit(Arrays.asList(30L), ctrySysSeq, pageable);
			CorrRiskResponse response = new CorrRiskResponse(legalentity, HttpStatus.OK);
			return ResponseEntity.ok(response);
		}

	}

	@PostMapping(value = "/lookupFromCtryLimit")
	public ResponseEntity<CorrRiskResponse> getLookupFromCtryLimit(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable = Pageable.unpaged();
		
		Long ctrySysSeq = getLookupParameter(gridRequestObject, "ctrySysSeq");
		ctrySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("ctrySysSeq").toString());
			
		Page<LegalEntityForLimitDto> legalentity = legalentityService.getLookupForLimit(Arrays.asList(30L), ctrySysSeq, pageable);
		CorrRiskResponse response = new CorrRiskResponse(legalentity, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<LegalEntityModel> legalentity = legalentityService.getGrid(pageable);
		List<LegalEntityModel> toList = legalentity.getContent();
		Page<LegalEntityModel> pagedResponse = new PageImpl<>(toList, pageable, legalentity.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		LegalEntityModel legalentity = legalentityService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(legalentity, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid LegalEntityModel model, UriComponentsBuilder ucb) {

		LegalEntityModel retModel = null;

		retModel = (LegalEntityModel) legalentityService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid LegalEntityModel model,
			UriComponentsBuilder ucb) {

		LegalEntityModel retModel = null;

		retModel = (LegalEntityModel) legalentityService.update(model.getSysSeq(), model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		legalentityService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		LegalEntityModel retModel = null;
		retModel = (LegalEntityModel) legalentityService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		LegalEntityModel retModel = null;
		retModel = (LegalEntityModel) legalentityService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		LegalEntityModel retModel = null;
		retModel = (LegalEntityModel) legalentityService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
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
