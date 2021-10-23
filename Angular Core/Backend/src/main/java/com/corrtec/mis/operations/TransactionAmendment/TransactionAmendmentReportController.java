package com.corrtec.mis.operations.TransactionAmendment;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseObject;
import com.corrtec.mis.operations.Transaction.TransactionAllDetail.TransactionAllDetailService;
import com.corrtec.mis.operations.Transaction.TransactionOnePage.TransactionOnePageReportService;
import com.corrtec.mis.operations.TransactionAmendment.TransactionAmendmentOnePage.TransactionAmendmentOnePageReportService;

@RestController
@RequestMapping("/transactionamendment")
public class TransactionAmendmentReportController extends BaseObject {
	TransactionAmendmentOnePageReportService transactionAmendmentOnePageReportService;
	MessageSource messageSource;

	@Autowired
	public TransactionAmendmentReportController(
			TransactionAmendmentOnePageReportService transactionAmendmentOnePageReportService,
			MessageSource messageSource) {
		super();
		this.transactionAmendmentOnePageReportService = transactionAmendmentOnePageReportService;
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
		final String fileName = transactionAmendmentOnePageReportService.getFilename(userName);
		boolean bResult = transactionAmendmentOnePageReportService.generateReport(id, fileName, parameters);
		Resource resource = transactionAmendmentOnePageReportService.loadFileAsResource(fileName);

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
}