package com.corrtec.mis.common.ReportEntry;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.common.fileupload.FileUploadController;

@RestController
@RequestMapping("/report")
public class ReportEntryController {

	@Autowired
	ReportEntryService reportEntryService;

	@Autowired
	private MessageSource messageSource;

	@PostMapping(value = "/type/grid")
	public ResponseEntity<CorrRiskResponse> getUserDetailReportGrid(@RequestHeader("locale") Locale locale,
			@RequestParam("userSysSeq") Long userSysSeq, @RequestParam("rptSysSeq") Long rptSysSeq) {

		List<ReportEntryGridDto> retModel = reportEntryService.getAllReportsByReportType(userSysSeq, rptSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getReportGrid(@RequestHeader("locale") Locale locale,
			@RequestParam("userSysSeq") Long userSysSeq) {

		List<ReportEntryGridDto> retModel = reportEntryService.getAllReports(userSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping("/downloadfile/{sysSeq}")
	public ResponseEntity<Resource> downloadFile(
//			@RequestHeader("locale") Locale locale, 
			@PathVariable long sysSeq, HttpServletRequest request) {
		Resource resource = reportEntryService.loadFileAsResource(sysSeq);

		String contentType = null;
		try {
			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
			if (resource.getFilename().endsWith(".xlsx")) {
				contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
			}
		} catch (IOException ex) {
			System.out.println("Could not determine file type.");
		}

//		if (contentType == null) {
//			contentType = "application/octet-stream";
//		}

		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				.body(resource);
	}

	@DeleteMapping("/deleteFile/{sysSeq}")
	public ResponseEntity<CorrRiskResponse> deleteFile(@RequestHeader("locale") Locale locale,
			@PathVariable long sysSeq) {
		// if exists
		ReportEntryModel model = reportEntryService.findFile(sysSeq);
		reportEntryService.deleteFile(sysSeq);
		cleanDir(model.getFileDirectory() + "/" + model.getFileName() + "." + model.getFileType());

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	public String cleanDir(String path) {
		File dataDir = new File(path);
		try {
			FileUtils.forceDelete(dataDir);
		} catch (Exception e) {
			return "";
		}
		return "";
	}
}
