/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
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
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoGridDto;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;

/**
 * @author SGD
 *
 */
@RestController
@RequestMapping("/ctrylimitshare")
public class CtryLimitShareController extends BaseController<CtryLimitReservationUVModel> {

	private CtryLimitShareService ctryLimitShareService;
	private CtryLimitShareMapper ctryLimitShareMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public CtryLimitShareController(CtryLimitShareService ctryLimitShareService,
			CtryLimitShareMapper ctryLimitShareMapper) {
		super(ctryLimitShareService);
		this.ctryLimitShareService = ctryLimitShareService;
		this.ctryLimitShareMapper = ctryLimitShareMapper;
	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CtryLimitReservationUVModel> ctryLimitReservationUVModel = ctryLimitShareService.getAll();
		List<CtryLimitShareDto> dtoList = ctryLimitShareMapper
				.ctryLimitShareUVModelsToCtryLimitShareDtos(ctryLimitReservationUVModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		List<CtryLimitReservationUVModel> ctryLimitReservationUVModels = ctryLimitShareService.getGrid(id);
		List<CtryLimitShareDto> dtoList = ctryLimitShareMapper
				.ctryLimitShareUVModelsToCtryLimitShareDtos(ctryLimitReservationUVModels);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CtryLimitReservationUVModel ctryLimitReservationUVModel = ctryLimitShareService.getDetail(id);
		CtryLimitShareDto ctryLimitShareDto = ctryLimitShareMapper
				.ctryLimitShareUVModelToCtryLimitShareDto(ctryLimitReservationUVModel);

		CorrRiskResponse response = new CorrRiskResponse(ctryLimitShareDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitShareDto model, UriComponentsBuilder ucb) {

		CtryLimitReservationUVModel modelobj = ctryLimitShareMapper
				.ctryLimitShareDtoToCtryLimitReservationUVModel(model);
		CtryLimitReservationUVModel retModel = ctryLimitShareService.add(modelobj);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(),
				HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitShareDto model, UriComponentsBuilder ucb) {

		CtryLimitReservationUVModel retModel = null;
		CtryLimitReservationUVModel modelobj = ctryLimitShareMapper
				.ctryLimitShareDtoToCtryLimitReservationUVModel(model);

		retModel = ctryLimitShareService.update(modelobj.getSysSeq(), modelobj);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		ctryLimitShareService.delete(id, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = ctryLimitShareService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = ctryLimitShareService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		String message = messageSource.getMessage("Object.tskRevert", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/LimitTypeFacilityLookupFromCtryLimitShare")
	public ResponseEntity<CorrRiskResponse> getLimitTypeFacilityLookupFromCtryLimitShare(
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();

		Long ctryLimitSysSeq = getLookupParameter(gridRequestObject, "ctryLimitSysSeq");

		Page<LimitTypeFacilityLookupFromCtryLimitShareDto> limitTypeFacilityRecords = ctryLimitShareService
				.getLimitTypeFacilityLookupFromCtryLimitShare(ctryLimitSysSeq, pageable);
		
		//List<LimitTypeFacilityLookupFromCtryLimitShareDto> lst = limitTypeFacilityRecords.getContent();
		//Collections.sort(lst, Comparator.comparingInt(LimitTypeFacilityLookupFromCtryLimitShareDto::getSortOrder));
		
		
		CorrRiskResponse response = new CorrRiskResponse(limitTypeFacilityRecords, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		return null;
	}

}
