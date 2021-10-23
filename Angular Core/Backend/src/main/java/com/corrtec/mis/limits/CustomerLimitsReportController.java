package com.corrtec.mis.limits;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseObject;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.mis.limits.CustomerLimits.CustomerLimitsDetailDtoClass;
import com.corrtec.mis.limits.CustomerLimits.CustomerLimitsReportService;

@RestController
@RequestMapping("/limits")
public class CustomerLimitsReportController extends BaseObject{
	
	CustomerLimitsReportService customerLimitsReportService;
	MessageSource messageSource;
	
	@Autowired
	public CustomerLimitsReportController(CustomerLimitsReportService customerLimitsReportService,MessageSource messageSource) {
		super();
		this.customerLimitsReportService = customerLimitsReportService;
		this.messageSource = messageSource;
		
	}
	
	@PostMapping(value = "/customerlimit")
	public ResponseEntity<CorrRiskResponse> generateReport(@RequestHeader("locale") Locale locale,
			@RequestBody CustomerLimitsDetailDtoClass customerLimitsDetailDtoClass,UriComponentsBuilder ucb){

		boolean retModel;
		CorrRiskResponse response;
		retModel = customerLimitsReportService.generateReport(customerLimitsDetailDtoClass);
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRptAdd", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

}


