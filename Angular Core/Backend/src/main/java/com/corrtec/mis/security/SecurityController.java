package com.corrtec.mis.security;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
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
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.mis.common.ReportEntry.ReportEntryGridDto;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.security.UserDetail.UserDBClass;
import com.corrtec.mis.security.UserDetail.UserDetailReportService;

@RestController
@RequestMapping("/security")
public class SecurityController extends BaseObject {
	UserDetailReportService userDetailReportService;
	MessageSource messageSource;

	@Autowired
	public SecurityController(UserDetailReportService userDetailReportService, MessageSource messageSource) {
		super();
		this.userDetailReportService = userDetailReportService;
		this.messageSource = messageSource;
	}

	@PostMapping(value = "/userdetailreport")
	public ResponseEntity<CorrRiskResponse> generateReport(@RequestHeader("locale") Locale locale,
			@RequestBody UserDBClass userDBClass, UriComponentsBuilder ucb) {

		boolean retModel;
		CorrRiskResponse response;
		retModel = userDetailReportService.generateReport(userDBClass);
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRptAdd", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

}
