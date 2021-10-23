package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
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
import com.corrtec.core.common.UpdateRequest;

/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/contingentcondition")
public class ContingentConditionController extends BaseController<ContingentConditionUVModel> {

	ContingentConditionUVService contingentConditionService;
	ContingentConditionMapper contingentConditionMapper;
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public ContingentConditionController(ContingentConditionUVService contingentConditionService,
			ContingentConditionMapper contingentConditionMapper) {
		super(contingentConditionService);
		this.contingentConditionService = contingentConditionService;
		this.contingentConditionMapper = contingentConditionMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		Iterable<ContingentConditionUVModel> contingentConditionModel = contingentConditionService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(contingentConditionMapper
				.contingentConditionSetUVModelToContingentConditionSetDetailDtos(contingentConditionModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		ContingentConditionUVModel contingentConditionUVModel = contingentConditionService.getDetail(id);
		ContingentConditionDetailDto contingentConditionDetailDto = contingentConditionMapper
				.contingentConditionModelToContingentConditionDetailDto(contingentConditionUVModel);

		CorrRiskResponse response = new CorrRiskResponse(contingentConditionDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{condSetId}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long condSetId) {
		
		List<ContingentConditionUVModel> contingentConditionUVModels = contingentConditionService.getGrid(condSetId);

		List<ContingentConditionDetailDto> contingentConditionDetailDtos = contingentConditionMapper
				.contingentConditionSetUVModelToContingentConditionSetDetailDtos(contingentConditionUVModels);

		CorrRiskResponse response = new CorrRiskResponse(contingentConditionDetailDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ContingentConditionDetailDto pvoModel, UriComponentsBuilder ucb) {

		ContingentConditionUVModel model = contingentConditionMapper
				.contingentConditionDetailDtoToContingentConditionUVModel(pvoModel);

		ContingentConditionUVModel retModel = contingentConditionService.add(model);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ContingentConditionDetailDto pvoModel, UriComponentsBuilder ucb) {

		ContingentConditionUVModel model = contingentConditionMapper
				.contingentConditionDetailDtoToContingentConditionUVModel(pvoModel);

		ContingentConditionUVModel retModel = contingentConditionService.update(model.getSysSeq(), model);

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		contingentConditionService.delete(id, 0);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		contingentConditionService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(), 0);

		// CBLimitReservationUVModel retModel = null;
		// retModel = (CBLimitReservationUVModel)
		// cbLimitReservationService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retval, HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		contingentConditionService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		// CBLimitReservationUVModel retModel = null;
		// retModel = (CBLimitReservationUVModel)
		// cbLimitReservationService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retval, HttpStatus.OK);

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
