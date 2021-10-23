/**
 * 
 */
package com.corrtec.core.limits.cblimit;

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
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.slac.OpSLACParamObject;
import com.corrtec.corrrisk.transaction.TransLACDto;

/**
 * @author SGD
 *
 */


@RestController
@RequestMapping("/cblimit")
public class CBLimitController extends BaseController<CBLimitUVModel> {

	@Autowired
	private MessageSource messageSource;


	private CBLimitService cbLimitService;
	private CBLimitMapper cbLimitMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;

	
	@Autowired
	public CBLimitController(CBLimitService cbLimitService, CBLimitMapper cbLimitMapper,
			CBLimitDetailUVService cbLimitDetailUVService) {
		super(cbLimitService);
		this.cbLimitService = cbLimitService;
		this.cbLimitMapper = cbLimitMapper;
		this.cbLimitDetailUVService =  cbLimitDetailUVService;
	}


	@GetMapping(value = "/getcblimitgrid")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CBLimitUVModel> cbLimitModel = cbLimitService.getAll();
		List<CBLimitGridDto> dtoList = cbLimitMapper.cbLimitModelToCBLimitGridDtos(cbLimitModel);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getCBLimitGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable = Pageable.unpaged();
		Page<CBLimitGridDto> cbLimitGridDtos = cbLimitService.getCBLimitGrid(pageable);

		CorrRiskResponse response = new CorrRiskResponse(cbLimitGridDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	
	@PostMapping(value = "/grid1")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();

		Page<CBLimitUVModel> cbLimit = cbLimitService.getGrid(pageable);
		List<CBLimitGridDto> dtoList = cbLimitMapper.cbLimitModelToCBLimitGridDtos(cbLimit);

		Page<CBLimitGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, cbLimit.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CBLimitUVModel cbLimitModel = cbLimitService.getDetail(id);
		CBLimitDto cbLimitDto = cbLimitMapper.cbLimitModelToCBLimitDto(cbLimitModel);

		CorrRiskResponse response = new CorrRiskResponse(cbLimitDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid CBLimitDto model, UriComponentsBuilder ucb) {

		CBLimitUVModel modelobj = cbLimitMapper.cbLimitDtoToCBLimitModel(model);

		CBLimitUVModel retModel = cbLimitService.add(modelobj);
//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.CREATED, message, false);

		return ResponseEntity.ok(response);
	}

	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid CBLimitDto model, UriComponentsBuilder ucb) {

		CBLimitUVModel retModel = null;
		CBLimitUVModel modelobj = cbLimitMapper.cbLimitDtoToCBLimitModel(model);
		retModel = cbLimitService.update(modelobj.getSysSeq(), modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}
	

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		cbLimitService.delete(pvlsysSeq, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	
	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CBLimitUVModel retModel = cbLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CBLimitUVModel retModel = null;
		retModel = cbLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		
//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		Long sysSeq = cbLimitService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		Long sysSeq = cbLimitService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());
		cbLimitDetailUVService.revertChanges(pUpdateRequest.getSysSeq());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskRevert", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	
	@Override
	public String getFieldByModelName(String fieldobj) {
		return null;
	}

}
