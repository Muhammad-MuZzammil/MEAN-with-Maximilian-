/**
 * 
 */
package com.corrtec.core.configuration.limitparams;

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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;

/**
 * @author sgd Controller for the Limits Parameters class THERE IS NO NEED FOR A
 *         GRID OR FILTER API IN SYSTEM PARAMETERS
 */

@RestController
@RequestMapping("/limitparams")
public class LimitParamsController extends BaseController<LimitParamsModel> {

	private LimitParamsService limitParamsService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public LimitParamsController(LimitParamsService limitParameterService) {
		super(limitParameterService);
		this.limitParamsService = limitParameterService;
	}

	/*
	 * // getAll() - It will always a list of all records in a repository // without
	 * any condition / filter. This would be rarely used
	 * 
	 * @GetMapping(value = "") public ResponseEntity<CorrRiskResponse> getAll() {
	 * 
	 * Iterable<LimitParamsModel> params = limitParamsService.getAll();
	 * CorrRiskResponse response = new CorrRiskResponse(params, HttpStatus.OK );
	 * 
	 * return ResponseEntity.ok(response); }
	 */

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		LimitParamsModel paramsDetail = limitParamsService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(paramsDetail, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	/*
	 * @PostMapping("") public ResponseEntity<CorrRiskResponse>
	 * add(@RequestHeader("locale") Locale locale, @RequestBody @Valid
	 * LimitParamsModel model, UriComponentsBuilder ucb) {
	 * 
	 * LimitParamsModel retModel = null; CorrRiskResponse response;
	 * 
	 * retModel = (LimitParamsModel) limitParamsService.add(model);
	 * 
	 * if (retModel == null) { response = new CorrRiskResponse("API ERROR OBJECT",
	 * HttpStatus.NO_CONTENT,"",true ); } else { // return new
	 * ResponseEntity<BaseModel>(retModel); response = new
	 * CorrRiskResponse(retModel,HttpStatus.OK); }
	 * 
	 * return ResponseEntity.ok(response); }
	 */
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody  LimitParamsModel model, UriComponentsBuilder ucb) {

		LimitParamsModel retModel = null;
		CorrRiskResponse response;
		model.setIs_allow_br_lmt((byte)1);
		
		retModel = (LimitParamsModel) limitParamsService.update(model.getSysSeq(), model);

		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	/*
	 * @DeleteMapping("/{id}") public ResponseEntity<CorrRiskResponse>
	 * delete(@RequestHeader("locale") Locale locale, @PathVariable long id) {
	 * limitParamsService.delete(id);
	 * 
	 * return ResponseEntity.ok(new CorrRiskResponse("",
	 * HttpStatus.OK,"Deleted Successfully")); }
	 */
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
