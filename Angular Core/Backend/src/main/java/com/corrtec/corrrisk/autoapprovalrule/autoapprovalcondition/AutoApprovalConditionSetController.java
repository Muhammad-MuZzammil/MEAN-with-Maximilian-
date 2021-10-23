/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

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
 * @author asadsheikh
 *
 */

@RestController
@RequestMapping("/autoapprovalconditionset")
public class AutoApprovalConditionSetController extends BaseController<AutoApprovalConditionSetModel> {

	AutoApprovalConditionSetService autoApprovalConditionSetService;
	AutoApprovalRuleConditionSetMapper autoApprovalConditionSetMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public AutoApprovalConditionSetController(AutoApprovalConditionSetService autoApprovalConditionSetService,
			AutoApprovalRuleConditionSetMapper autoApprovalConditionSetMapper) {
		super(autoApprovalConditionSetService);
		this.autoApprovalConditionSetService = autoApprovalConditionSetService;
		this.autoApprovalConditionSetMapper = autoApprovalConditionSetMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<AutoApprovalConditionSetModel> autoApprovalConditionSetModel = autoApprovalConditionSetService
				.getAll();

		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionSetMapper
				.AutoApprovalRuleConditionSetModelToAutoApprovalRuleConditionSetDetailDtos(
						autoApprovalConditionSetModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		AutoApprovalConditionSetModel autoApprovalConditionSetUVModel = autoApprovalConditionSetService.getDetail(id);
		AutoApprovalConditionSetDetailDto autoApprovalConditionSetDetailDto = autoApprovalConditionSetMapper
				.AutoApprovalRuleConditionSetModelToAutoApprovalRuleConditionSetDetailDto(
						autoApprovalConditionSetUVModel);

		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionSetDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		List<AutoApprovalConditionSetModel> autoApprovalConditionSetUVModels = autoApprovalConditionSetService.getGrid(id);
		List<AutoApprovalConditionSetDetailDto> autoApprovalConditionSetDetailDtos = autoApprovalConditionSetMapper
				.AutoApprovalRuleConditionSetModelToAutoApprovalRuleConditionSetDetailDtos(
						autoApprovalConditionSetUVModels);

		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionSetDetailDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AutoApprovalConditionSetDetailDto pvoModel, UriComponentsBuilder ucb) {

		AutoApprovalConditionSetModel model = autoApprovalConditionSetMapper
				.AutoApprovalRuleConditionSetDetailDtoToAutoApprovalRuleConditionSetModel(pvoModel);

		AutoApprovalConditionSetModel retModel = autoApprovalConditionSetService.add(model);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AutoApprovalConditionSetDetailDto pvoModel, UriComponentsBuilder ucb) {

		AutoApprovalConditionSetModel model = autoApprovalConditionSetMapper
				.AutoApprovalRuleConditionSetDetailDtoToAutoApprovalRuleConditionSetModel(pvoModel);

		AutoApprovalConditionSetModel retModel = autoApprovalConditionSetService.update(model.getSysSeq(), model);

		String message = messageSource.getMessage("Object.tskAutoApprovalModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		autoApprovalConditionSetService.delete(id, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	/*
	 * @PutMapping("/{id}/verify") public ResponseEntity<CorrRiskResponse>
	 * verify(@RequestHeader("locale") Locale locale,
	 * 
	 * @RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
	 * 
	 * long retval = 1;
	 * 
	 * //TODO: There isn't verify functionality in Condition Set. THIS METHOD MIGHT
	 * BE REMOVED
	 * 
	 * CorrRiskResponse response; if (retval == 0) { response = new
	 * CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); } else
	 * { String message = messageSource.getMessage("Object.tskVerify", null,
	 * locale); response = new CorrRiskResponse(retval, HttpStatus.OK, message,
	 * false); } return ResponseEntity.ok(response); }
	 * 
	 * @PutMapping("/{id}/revert") public ResponseEntity<CorrRiskResponse>
	 * revert(@RequestHeader("locale") Locale locale,
	 * 
	 * @RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
	 * 
	 * long retval = 1;
	 * 
	 * //TODO: There isn't revert functionality in Condition Set. THIS METHOD MIGHT
	 * BE REMOVED
	 * 
	 * 
	 * CorrRiskResponse response; if (retval == 0) { response = new
	 * CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); } else
	 * { String message = messageSource.getMessage("Object.tskRevert", null,
	 * locale); response = new CorrRiskResponse(retval, HttpStatus.OK, message,
	 * false); } return ResponseEntity.ok(response); }
	 * 
	 */

	@Override
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
