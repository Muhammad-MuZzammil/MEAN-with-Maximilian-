package com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule;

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

@RestController
@RequestMapping("/deallimitblock")
public class WorkflowLimitBlockRuleController extends BaseController<WorkflowLimitBlockRuleModel>{

	WorkflowLimitBlockRuleService workFlowDealLimitBlockRuleService;
	
	@Autowired
	MessageSource messageSource;
	
	@Autowired
	public WorkflowLimitBlockRuleController(WorkflowLimitBlockRuleService workFlowDealLimitBlockRuleService) {
		super(workFlowDealLimitBlockRuleService);
		this.workFlowDealLimitBlockRuleService = workFlowDealLimitBlockRuleService;
	}
	
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<WorkflowLimitBlockRuleModel> retModel = workFlowDealLimitBlockRuleService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		WorkflowLimitBlockRuleModel retModel = workFlowDealLimitBlockRuleService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid WorkflowLimitBlockRuleModel model, UriComponentsBuilder ucb) {

		WorkflowLimitBlockRuleModel retModel = workFlowDealLimitBlockRuleService.add(model);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid WorkflowLimitBlockRuleModel model, UriComponentsBuilder ucb) {

		WorkflowLimitBlockRuleModel retModel = workFlowDealLimitBlockRuleService.update(model.getSysSeq(), model);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		workFlowDealLimitBlockRuleService.delete(id);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
