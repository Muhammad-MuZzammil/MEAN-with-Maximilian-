package com.corrtec.core.configuration.businessPolicy.dealExpFormula;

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
@RequestMapping("/dealexposureformula")

public class SysDealExpFormulaController extends BaseController<SysDealExpFormulaModel> {
	SysDealExpFormulaService sysDealExpFormulaService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public SysDealExpFormulaController(SysDealExpFormulaService sysDealExpFormulaService) {
		super(sysDealExpFormulaService);
		this.sysDealExpFormulaService = sysDealExpFormulaService;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysDealExpFormulaModel> retModel = sysDealExpFormulaService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SysDealExpFormulaModel retModel = sysDealExpFormulaService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysDealExpFormulaModel pvoModel, UriComponentsBuilder ucb) {

		SysDealExpFormulaModel retModel = (SysDealExpFormulaModel) sysDealExpFormulaService.add(pvoModel);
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
			@RequestBody @Valid SysDealExpFormulaModel pvoModel, UriComponentsBuilder ucb) {

		SysDealExpFormulaModel retModel;
		CorrRiskResponse response;

		retModel = sysDealExpFormulaService.update(pvoModel.getSysSeq(), pvoModel);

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
		sysDealExpFormulaService.delete(id);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Page<SysDealExpFormulaModel> dealLimitTypeModels = sysDealExpFormulaService
				.getGrid(PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize()));
		CorrRiskResponse response = new CorrRiskResponse(dealLimitTypeModels, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Page<SysDealExpFormulaModel> dealLimitTypeModels = sysDealExpFormulaService
				.getGrid(PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize()));
		CorrRiskResponse response = new CorrRiskResponse(dealLimitTypeModels, HttpStatus.OK);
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
