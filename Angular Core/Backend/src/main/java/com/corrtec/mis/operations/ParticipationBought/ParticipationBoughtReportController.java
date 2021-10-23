package com.corrtec.mis.operations.ParticipationBought;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseObject;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.mis.operations.ParticipationBought.ParticipationBoughtAllDetail.ParticipationBoughtAllDetailDto;
import com.corrtec.mis.operations.ParticipationBought.ParticipationBoughtAllDetail.ParticipationBoughtAllDetailService;
import com.corrtec.mis.operations.ParticipationBought.ParticipationBoughtOnePage.ParticipationBoughtOnePageReportService;


@RestController
@RequestMapping("/partbought")
public class ParticipationBoughtReportController extends BaseObject {
	ParticipationBoughtOnePageReportService participationBoughtOnePageReportService;
	MessageSource messageSource;

	
	@Autowired
	ParticipationBoughtAllDetailService participationBoughtService;
	
	@Autowired
	public ParticipationBoughtReportController(
			ParticipationBoughtOnePageReportService participationBoughtOnePageReportService,
			MessageSource messageSource) {
		super();
		this.participationBoughtOnePageReportService = participationBoughtOnePageReportService;
		this.messageSource = messageSource;
	}

	@GetMapping("/onepagereport/{id}")
	public ResponseEntity<Resource> generateReport(
//			@RequestHeader("locale") Locale locale, 
			@RequestParam("currentUserName") String userName, @RequestParam("currentName") String name,
			@RequestParam("currentSiteId") String siteId, @RequestParam("currentLeName") String leName,
			@PathVariable long id, HttpServletRequest request) {

		Map<String, Object> parameters = new HashMap<>();
		parameters.put("userId", userName);
		parameters.put("userName", name);
		parameters.put("siteId", siteId);
		parameters.put("leName", leName);
		final String fileName = participationBoughtOnePageReportService.getFilename(userName);
		boolean bResult = participationBoughtOnePageReportService.generateReport(id, fileName, parameters);
		Resource resource = participationBoughtOnePageReportService.loadFileAsResource(fileName);

		String contentType = null;
		try {
			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
		} catch (IOException ex) {
			System.out.println("Could not determine file type.");
		}

		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				.body(resource);
	}
	
//	***************************ALL DETAIL *******************************************************
	@PostMapping(value = "/allDetail")
	public ResponseEntity<CorrRiskResponse> generateReport(@RequestHeader("locale") Locale locale,
			@RequestBody ParticipationBoughtAllDetailDto participationBoughtDto, UriComponentsBuilder ucb) {

		boolean retModel;
		CorrRiskResponse response;
		retModel = participationBoughtService.generateReport(participationBoughtDto);
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRptAdd", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}
	
	
}