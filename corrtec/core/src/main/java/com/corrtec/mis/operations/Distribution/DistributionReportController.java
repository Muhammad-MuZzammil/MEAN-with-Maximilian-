package com.corrtec.mis.operations.Distribution;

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
import com.corrtec.mis.operations.Distribution.DistributionAllDetail.DistributionAllDetailDtoClass;
import com.corrtec.mis.operations.Distribution.DistributionAllDetail.DistributionAllDetailService;
import com.corrtec.mis.security.UserDetail.UserDBClass;
import com.corrtec.mis.security.UserDetail.UserDetailReportService;


@RestController
@RequestMapping("/distribution")
public class DistributionReportController extends BaseObject {
	 DistributionAllDetailService distributionAllDetailService;
		MessageSource messageSource;
		
		
		@Autowired
		public DistributionReportController(DistributionAllDetailService distributionAllDetailService, MessageSource messageSource) {
			super();
			this.distributionAllDetailService = distributionAllDetailService;
			this.messageSource = messageSource;
		}
		
		@PostMapping(value = "/distributionalldetailreport")
		public ResponseEntity<CorrRiskResponse> generateReport(@RequestHeader("locale") Locale locale,
				@RequestBody DistributionAllDetailDtoClass distributionAllDetailDtoClass, UriComponentsBuilder ucb) {

			boolean retModel;
			CorrRiskResponse response;
			retModel = distributionAllDetailService.generateReport(distributionAllDetailDtoClass);
			if (retModel == false) {
				response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
			} else {
				String message = messageSource.getMessage("Object.tskRptAdd", null, locale);
				response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
			}

			return ResponseEntity.ok(response);
		}

}
