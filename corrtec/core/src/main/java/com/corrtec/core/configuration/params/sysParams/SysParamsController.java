/**
 * 
 */
package com.corrtec.core.configuration.params.sysParams;

import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;

/**
 * @author asad Controller for the System Parameters class THERE IS NO NEED FOR
 *         A GRID OR FILTER API IN SYSTEM PARAMETERS
 */

@RestController
@RequestMapping("/sysparams")
public class SysParamsController extends BaseController<SysParamsModel> {

	@Autowired
	private MessageSource messageSource;

	private SysParamsService sysparamsService;
	private SysParamsMapper sysParamsMapper;

	@Autowired
	public SysParamsController(SysParamsService systemParameterService, SysParamsMapper sysParamsMapper) {
		super(systemParameterService);
		this.sysparamsService = systemParameterService;
		this.sysParamsMapper = sysParamsMapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysParamsModel> params = sysparamsService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(params, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SysParamsModel model = sysparamsService.getDetail(id);
		SysParamsDetailDto sysParamsDetailDto = sysParamsMapper.sysParamsModelToParamsDetailDto(model);
		CorrRiskResponse response = new CorrRiskResponse(sysParamsDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysParamsDetailDto model, UriComponentsBuilder ucb) {

		SysParamsModel retModel = null;
		SysParamsModel modelobj = sysParamsMapper.sysParamsDetailDtoToParamsModel(model);
		sysparamsService.setEmailModelValues(modelobj);
		if(modelobj.getIsAllowAutoBookDist() ==  null)
		{
			modelobj.setIsAllowAutoBookDist(0);
		}
		retModel = (SysParamsModel) sysparamsService.update(modelobj.getSysSeq(), modelobj);
		CorrRiskResponse response;

		if (modelobj == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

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
