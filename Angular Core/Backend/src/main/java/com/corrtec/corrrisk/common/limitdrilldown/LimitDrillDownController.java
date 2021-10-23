/**
 * 
 */
package com.corrtec.corrrisk.common.limitdrilldown;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;


@RestController
@RequestMapping("/limitdrilldown")
public class LimitDrillDownController {

	@Autowired
	private MessageSource messageSource;
	private LimitDrillDownService limitDrillDownService;
	
	@Autowired
	public LimitDrillDownController(LimitDrillDownService limitDrillDownService) {
		this.limitDrillDownService = limitDrillDownService;
	}
	
	@PostMapping(value = "/drilldown")
	public ResponseEntity<CorrRiskResponse> getLimitDrillDownData(@RequestHeader("locale") Locale locale,
			@RequestBody LimitDrillDownRequestObject requestModel) {
		
		 List<LimitDrillDownDto> retModel = limitDrillDownService.getLimitDrillDownData(requestModel); 
		 CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);	
		 
		 /*if (retModel == null) { 
			  response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); 
		 } else
		 { 
			 String message = messageSource.getMessage("DrillDown.noDataFound", null, locale);
			 response = new CorrRiskResponse(retModel, HttpStatus.CREATED); 
		 }*/
				  
		 return ResponseEntity.ok(response); 
	}
		
}
