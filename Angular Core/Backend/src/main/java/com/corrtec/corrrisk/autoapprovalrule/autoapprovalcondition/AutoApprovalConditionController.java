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
@RequestMapping("/autoapprovalcondition")
public class AutoApprovalConditionController extends BaseController<AutoApprovalConditionModel> {

	AutoApprovalConditionService autoApprovalConditionService;
	AutoApprovalConditionMapper autoApprovalConditionMapper;
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public AutoApprovalConditionController(AutoApprovalConditionService autoApprovalConditionService,
			AutoApprovalConditionMapper autoApprovalConditionMapper) {
		super(autoApprovalConditionService);
		this.autoApprovalConditionService = autoApprovalConditionService;
		this.autoApprovalConditionMapper = autoApprovalConditionMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<AutoApprovalConditionModel> autoApprovalConditionModel = autoApprovalConditionService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionMapper
				.AutoApprovalRuleConditionModelToAutoApprovalRuleConditionDetailDtos(autoApprovalConditionModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		AutoApprovalConditionModel autoApprovalConditionModel = autoApprovalConditionService.getDetail(id);
		AutoApprovalConditionDetailDto autoApprovalConditionDetailDto = autoApprovalConditionMapper
				.AutoApprovalRuleConditionModelToAutoApprovalRuleConditionDetailDto(autoApprovalConditionModel);

		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{condSetId}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long condSetId) {

		
		List<AutoApprovalConditionModel> autoApprovalConditionModels = autoApprovalConditionService.getGrid(condSetId);

		List<AutoApprovalConditionDetailDto> autoApprovalConditionDetailDtos = autoApprovalConditionMapper
				.AutoApprovalRuleConditionModelToAutoApprovalRuleConditionDetailDtos(autoApprovalConditionModels);

		CorrRiskResponse response = new CorrRiskResponse(autoApprovalConditionDetailDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AutoApprovalConditionDetailDto pvoModel, UriComponentsBuilder ucb) {

		AutoApprovalConditionModel model = autoApprovalConditionMapper
				.AutoApprovalRuleConditionDetailDtoToAutoApprovalRuleConditionModel(pvoModel);

		AutoApprovalConditionModel retModel = autoApprovalConditionService.add(model);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		autoApprovalConditionService.delete(id, 0);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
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
