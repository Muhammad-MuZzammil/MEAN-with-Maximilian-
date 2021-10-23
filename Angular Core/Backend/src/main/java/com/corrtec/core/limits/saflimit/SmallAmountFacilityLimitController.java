package com.corrtec.core.limits.saflimit;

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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantModel;


@RestController
@RequestMapping("/smallamountfacility")
public class SmallAmountFacilityLimitController extends BaseController<SmallAmountFacilityLimitModel> {

	@Autowired
	private MessageSource messageSource;


	private SmallAmountFacilityLimitService smallAmountFacilityLimitService;
	private SmallAmountFacilityLimitMapper smallAmountFacilityLimitMapper;

	
	@Autowired
	public SmallAmountFacilityLimitController(SmallAmountFacilityLimitService smallAmountFacilityLimitService, SmallAmountFacilityLimitMapper smallAmountFacilityLimitMapper) {
		this.smallAmountFacilityLimitService = smallAmountFacilityLimitService;
		this.smallAmountFacilityLimitMapper = smallAmountFacilityLimitMapper;
	}

	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getSmallAmountFacilityLimitGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable = Pageable.unpaged();
		Page<SmallAmountFacilityLimitUVModel> smallAmountFacilityLimitGridDtos = smallAmountFacilityLimitService.getGrid(pageable);

		CorrRiskResponse response = new CorrRiskResponse(smallAmountFacilityLimitGridDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

//	
//	@GetMapping(value = "")
//	public ResponseEntity<CorrRiskResponse> getAll() {
//
//		Iterable<ApplicantModel> appl = smallAmountFacilityLimitService.getAll();
//
//		List<SmallAmountFacilityLimitGridDto> dtoList;
//
//		dtoList = smallAmountFacilityLimitMapper.
//
//		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//	}
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SmallAmountFacilityLimitUVModel smallAmountFacilityLimitModel = smallAmountFacilityLimitService.getDetail(id);
		SmallAmountFacilityLimitDetailDto smallAmountFacilityLimitDetailDto = smallAmountFacilityLimitMapper.smallAmountFacilityLimitModelToSmallAmountFacilityLimitDetailDto(smallAmountFacilityLimitModel);

		CorrRiskResponse response = new CorrRiskResponse(smallAmountFacilityLimitDetailDto, HttpStatus.OK);
//		CorrRiskResponse response = null;
		return ResponseEntity.ok(response);

	}
//
//	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid SmallAmountFacilityLimitDetailDto model, UriComponentsBuilder ucb) {

		SmallAmountFacilityLimitUVModel modelobj = smallAmountFacilityLimitMapper.smallAmountFacilityLimitDetailDtoToSmallAmountFacilityLimitModel(model);
		smallAmountFacilityLimitService.calculateAmountsCv(modelobj, modelobj.getCcySysSeq());
		SmallAmountFacilityLimitUVModel retModel = smallAmountFacilityLimitService.add(modelobj);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.CREATED, message, false);

		return ResponseEntity.ok(response);
	}
//
//	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid SmallAmountFacilityLimitDetailDto model, UriComponentsBuilder ucb) {

		SmallAmountFacilityLimitUVModel retModel = null;
		SmallAmountFacilityLimitUVModel modelobj = smallAmountFacilityLimitMapper.smallAmountFacilityLimitDetailDtoToSmallAmountFacilityLimitModel(model);
		smallAmountFacilityLimitService.calculateAmountsCv(modelobj, modelobj.getCcySysSeq());
		retModel = smallAmountFacilityLimitService.update(modelobj.getSysSeq(), modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}
	

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("versionNo") int versionNo) {

		smallAmountFacilityLimitService.delete(sysSeq, versionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	
	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		SmallAmountFacilityLimitUVModel retModel = smallAmountFacilityLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}
//
//	
	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		SmallAmountFacilityLimitUVModel retModel = null;
		retModel = smallAmountFacilityLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		
//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}
//
//	
	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {
	
		CorrRiskResponse response;
		SmallAmountFacilityLimitModel smallAmountFacilityLimitModel = smallAmountFacilityLimitService.verify(pUpdateRequest.getSysSeq());

		if (smallAmountFacilityLimitModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK, message, false);
			smallAmountFacilityLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
					EnmSysTask.VERIFY, EnmSysStatus.Verified);
		}

		return ResponseEntity.ok(response);
	}
//
//	
	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		Long sysSeq = smallAmountFacilityLimitService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		
		CorrRiskResponse response;
		
		if ((smallAmountFacilityLimitService.revertChanges(pUpdateRequest.getSysSeq())) == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			smallAmountFacilityLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
					EnmSysTask.MODIFY, EnmSysStatus.Modified);

			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		}
		
		return ResponseEntity.ok(response);
	}

	
	@Override
	public String getFieldByModelName(String fieldobj) {
		return null;
	}

}
