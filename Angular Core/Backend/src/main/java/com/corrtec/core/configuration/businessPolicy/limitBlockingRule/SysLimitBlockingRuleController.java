package com.corrtec.core.configuration.businessPolicy.limitBlockingRule;

import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;

@RestController
@RequestMapping("/limitblockingrule")

public class SysLimitBlockingRuleController extends BaseController<SysLimitBlockingRuleModel> {
	SysLimitBlockingRuleService sysLimitBlockingRuleService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public SysLimitBlockingRuleController(SysLimitBlockingRuleService sysLimitBlockingRuleService) {
		super(sysLimitBlockingRuleService);
		this.sysLimitBlockingRuleService = sysLimitBlockingRuleService;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysLimitBlockingRuleModel> retModel = sysLimitBlockingRuleService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SysLimitBlockingRuleModel retModel = sysLimitBlockingRuleService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimitBlockingRuleModel pvoModel, UriComponentsBuilder ucb) {

		SysLimitBlockingRuleModel retModel = (SysLimitBlockingRuleModel) sysLimitBlockingRuleService.add(pvoModel);
		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimitBlockingRuleModel pvoModel, UriComponentsBuilder ucb) {

		SysLimitBlockingRuleModel retModel;
		CorrRiskResponse response;

		retModel = sysLimitBlockingRuleService.update(pvoModel.getSysSeq(), pvoModel);

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@DeleteMapping(value = "")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		sysLimitBlockingRuleService.delete(id);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Page<SysLimitBlockingRuleModel> sysLimitBlockingRuleModels = sysLimitBlockingRuleService
				.getGrid(PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize()));
		CorrRiskResponse response = new CorrRiskResponse(sysLimitBlockingRuleModels, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Page<SysLimitBlockingRuleModel> sysLimitBlockingRuleModels = sysLimitBlockingRuleService
				.getGrid(PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize()));
		CorrRiskResponse response = new CorrRiskResponse(sysLimitBlockingRuleModels, HttpStatus.OK);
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
