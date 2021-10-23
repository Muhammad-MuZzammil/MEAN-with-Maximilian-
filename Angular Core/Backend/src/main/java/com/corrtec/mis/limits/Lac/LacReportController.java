package com.corrtec.mis.limits.Lac;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.configuration.params.sysParams.SysParamsDetailDto;
import com.corrtec.core.configuration.params.sysParams.SysParamsMapper;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;


@RestController
@RequestMapping("/lac")
public class LacReportController {

	@Autowired
	LacReportService lacReportService;
	
	@Autowired
	SysParamsService sysParamsService;
	
	@Autowired
	SysParamsMapper sysParamsMapper;

	
	@PostMapping("/report")
	public ResponseEntity<CorrRiskResponse> generateReport(
//			@RequestHeader("locale") Locale locale, 
			@RequestParam("currentUserName") String userName, @RequestParam("currentName") String name,
			@RequestParam("currentSiteId") String siteId, @RequestParam("currentLeName") String leName, 
			@RequestBody List<LacReportDBClass> model) throws IOException {

		SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);
		SysParamsDetailDto sysParamsDetailDto = sysParamsMapper.sysParamsModelToParamsDetailDto(sysParamsModel);
		
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("User", userName);
		parameters.put("Site", siteId);		
		parameters.put("ReportTitle", "LAC Report");
		parameters.put("BaseCcy", sysParamsDetailDto.getSbcCode());
		
		final String fileName = lacReportService.getFilename(userName);
		String reportOutput = "xls";
		String filePath = "temp";
		String formatPath = "src/main/java/com/corrtec/mis/formats/LACreport.jrxml";
		try {
			lacReportService.exportReport(parameters, model, fileName, reportOutput, filePath, formatPath);
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Resource resource = lacReportService.loadFileAsResource(fileName);

		String contentType = null;
		//			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
		contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

		CorrRiskResponse response = new CorrRiskResponse(fileName,HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	@GetMapping("/report")
	public ResponseEntity<Resource> downloadReport(
//			@RequestHeader("locale") Locale locale, 
			@RequestParam("fileName") String fileName,
			HttpServletRequest request) throws IOException {

		Resource resource = lacReportService.loadFileAsResource(fileName);

		String contentType = null;
		//			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
		contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				.body(resource);
	}
	
}
