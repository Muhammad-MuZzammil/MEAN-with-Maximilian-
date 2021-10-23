package com.corrtec.core.limits.agreementlimitsetup.internallimit;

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
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.*;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationDetailDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationGridDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationMapper;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVService;


/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/internallimit")
public class InternalLimitController extends BaseController<InternalLimitUVModel> {

	@Autowired
	InternalLimitUVService internalLimitService;
	InternalLimitMapper internalLimitMapper;

	@Autowired
	private MessageSource messageSource;

	public InternalLimitController(InternalLimitUVService internalLimitService,
			InternalLimitMapper internalLimitMapper) {
		super(internalLimitService);
		this.internalLimitService = internalLimitService;
		this.internalLimitMapper = internalLimitMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<InternalLimitUVModel> internalLimitModel = internalLimitService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(internalLimitMapper
				.InternalLimitUVModelToInternalLimitGridDtos(internalLimitModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {
		InternalLimitDto internalLimitDetail = internalLimitService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(internalLimitDetail, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		List<InternalLimitDto> internalLimitGrid = internalLimitService.getAllDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(internalLimitGrid, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "{id}/cbUnderwriterlookupexternal")
	public ResponseEntity<CorrRiskResponse> getCBUnderwriterLookupExternal(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject, @PathVariable Long id) {
		
		Pageable pageable = Pageable.unpaged();
		List<CounterPartyLookupForCBLimitDto> counterPartyLookupForCBLimitDtos = internalLimitService.getCBUnderwriterLookupForExternalLimit(id, pageable) ;
		
		Page<CounterPartyLookupForCBLimitDto> pagedResponse = new PageImpl<>(counterPartyLookupForCBLimitDtos, pageable, counterPartyLookupForCBLimitDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping(value = "{id}/cbUnderwriterlookupinternal")
	public ResponseEntity<CorrRiskResponse> getCBUnderwriterLookupInternal(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject, @PathVariable Long id) {
		
		Pageable pageable = Pageable.unpaged();
		List<CounterPartyLookupForCBLimitDto> counterPartyLookupForCBLimitDtos = internalLimitService.getCBUnderwriterLookupForInternalLimit(id, pageable) ;
		
		Page<CounterPartyLookupForCBLimitDto> pagedResponse = new PageImpl<>(counterPartyLookupForCBLimitDtos, pageable, counterPartyLookupForCBLimitDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid InternalLimitDto pvoModel, UriComponentsBuilder ucb) {

		InternalLimitUVModel model = internalLimitMapper
				.InternalLimitDetailDtoToInternalLimitUVModel(pvoModel);

		InternalLimitUVModel retModel = internalLimitService.add(model);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}


	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid InternalLimitDto pvoModel, UriComponentsBuilder ucb) {

		InternalLimitUVModel model = internalLimitMapper
				.InternalLimitDetailDtoToInternalLimitUVModel(pvoModel);

		InternalLimitUVModel retModel = internalLimitService.update(model.getSysSeq(), model);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {
		
		internalLimitService.delete(id);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		internalLimitService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		internalLimitService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
