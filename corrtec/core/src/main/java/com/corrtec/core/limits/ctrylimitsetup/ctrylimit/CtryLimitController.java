/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVService;

/**
 * @author SGD
 *
 */

@RestController
@RequestMapping("/ctrylimit")
public class CtryLimitController extends BaseController<CtryLimitUVModel> {

	private CtryLimitService ctryLimitService;
	private CtryLimitMapper ctryLimitMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public CtryLimitController(CtryLimitService ctryLimitService, CtryLimitMapper ctryLimitMapper,
			CtryLimitDetailUVService ctryLimitDetailUVService) {
		super(ctryLimitService);
		this.ctryLimitService = ctryLimitService;
		this.ctryLimitMapper = ctryLimitMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
	}

	@GetMapping(value = "/getctrylimitgrid")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CtryLimitUVModel> ctryLimitModel = ctryLimitService.getAll();
		List<CtryLimitGridDto> dtoList = ctryLimitMapper.ctryLimitModelToCtryLimitGridDtos(ctryLimitModel);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getCBLimitGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable = Pageable.unpaged();
		Page<CtryLimitGridDto> cbLimitGridDtos = ctryLimitService.getCtryLimitGrid(pageable);

		CorrRiskResponse response = new CorrRiskResponse(cbLimitGridDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CtryLimitUVModel ctryLimitModel = ctryLimitService.getDetail(id);
		CtryLimitDto ctryLimitDto = ctryLimitMapper.ctryLimitModelToCtryLimitDto(ctryLimitModel);

		CorrRiskResponse response = new CorrRiskResponse(ctryLimitDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitDto model, UriComponentsBuilder ucb) {

		CtryLimitUVModel modelobj = ctryLimitMapper.ctryLimitDtoToCtryLimitModel(model);

		CtryLimitUVModel retModel = ctryLimitService.add(modelobj);
//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.CREATED);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(),
				HttpStatus.CREATED, message, false);

		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitDto model, UriComponentsBuilder ucb) {

		CtryLimitUVModel retModel = null;
		CtryLimitUVModel modelobj = ctryLimitMapper.ctryLimitDtoToCtryLimitModel(model);
		retModel = ctryLimitService.update(modelobj.getSysSeq(), modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		ctryLimitService.delete(pvlsysSeq, pviversionNo);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CtryLimitUVModel retModel = ctryLimitService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CtryLimitUVModel retModel = null;
		retModel = ctryLimitService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = ctryLimitService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = ctryLimitService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());
		ctryLimitDetailUVService.revertChanges(pUpdateRequest.getSysSeq());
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
