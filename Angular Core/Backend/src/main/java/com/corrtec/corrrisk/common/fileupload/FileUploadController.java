/**
 * 
 */
package com.corrtec.corrrisk.common.fileupload;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.corrtec.core.common.CorrRiskResponse;

/**
 * This is the REST Controller for the File Upload component.
 * 
 * @author Ammar Hussain
 *
 */

@RestController
@RequestMapping("")
public class FileUploadController {

	private static final Logger logger = LoggerFactory.getLogger(FileUploadController.class);

	@Autowired
	private MessageSource messageSource;

	@Autowired
	FileUploadService fileUploadService;
	List<String> files = new ArrayList<String>();

	@Autowired
	private Environment env;

	@PostMapping("/uploadfile")
	@ResponseBody
	public ResponseEntity<CorrRiskResponse> uploadFile(@RequestHeader("locale") Locale locale,
			@RequestParam("linkedDealSysSeq") int linkedDealSysSeq,
			@RequestParam("linkedDealType") String linkedDealType, @RequestParam("fileDescription") String desc,
			@RequestParam("fileRaw") MultipartFile file, @RequestParam("versionNo") int versionNo) {
		CorrRiskResponse response;
//		String fileType = file.getContentType();
		if (file.getContentType().equals("image/png") || file.getContentType().endsWith("image/jpeg")
				|| file.getContentType().endsWith("image/gif") || file.getContentType().endsWith("image/bmp")
				|| file.getContentType().endsWith("application/pdf")
//        		|| file.getContentType().endsWith("text/plain")
        		|| file.getContentType().endsWith("application/vnd.ms-excel")
				|| file.getContentType().endsWith("application/msword")
				|| file.getContentType()
						.endsWith("application/vnd.openxmlformats-officedocument.wordprocessingml.document")
				|| file.getContentType()
						.endsWith("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
			// TODO: Convert into Spring Property
			String maxSize = env.getProperty("fileupload.maxFileSize");
			long maxFileSize = Long.parseLong(maxSize);

			if (file.getSize() <= maxFileSize) {

				FileUploadModel retModel = null;

				retModel = (FileUploadModel) fileUploadService.storeFile(linkedDealSysSeq, linkedDealType, desc, file,
						versionNo);

				if (retModel == null) {
					response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
				} else {
					String message = messageSource.getMessage("Object.tskAdd", null, locale);
					response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
							false);
//					response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
				}
				// return new ResponseEntity<BaseModel>(retModel);
			} else {
				// TODO: Exception Handling Generalized
				response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.EXPECTATION_FAILED,
						"File size must not exceed 4 MB", true);
			}
		} else {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.EXPECTATION_FAILED, "Invalid file format",
					true);
		}
		return ResponseEntity.ok(response);

	}

	@GetMapping("/downloadfile/{sysSeq}")
	public ResponseEntity<Resource> downloadFile(
//			@RequestHeader("locale") Locale locale, 
			@PathVariable long sysSeq, HttpServletRequest request) {
		Resource resource = fileUploadService.loadFileAsResource(sysSeq);

		String contentType = null;
		try {
			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
		} catch (IOException ex) {
			logger.info("Could not determine file type.");
		}

//		if (contentType == null) {
//			contentType = "application/octet-stream";
//		}

		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				.body(resource);
	}

	// TODO: This functionality will be converted into background process
	@GetMapping(value = "/cleanDir")
	public String cleanDir() {
		String path = "temp";
		File dataDir = new File(path);
		try {
			FileUtils.cleanDirectory(dataDir);
		} catch (Exception e) {
			return "";
		}
		return "";
	}

	@GetMapping("/getallfiles/{linkedDealSysSeq}")
	public List<FileUploadModel> downloadMultiple(@RequestHeader("locale") Locale locale,
			@PathVariable long linkedDealSysSeq, HttpServletRequest request) {

		List<FileUploadModel> fileUploadModel = fileUploadService.loadMultipleFilesAsResource(linkedDealSysSeq);

		return fileUploadModel;
	}

	@DeleteMapping("/deleteFile/{sysSeq}")
	public ResponseEntity<CorrRiskResponse> deleteFile(@RequestHeader("locale") Locale locale,
			@PathVariable long sysSeq, @RequestParam("linkedDealSysSeq") int linkedDealSysSeq,
			@RequestParam("linkedDealType") String linkedDealType, @RequestParam("versionNo") int versionNo) {

		fileUploadService.deleteFile(sysSeq, linkedDealSysSeq, linkedDealType, versionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/updateFile")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody FileUploadUpdateDto fileUploadModel, @RequestParam("linkedDealSysSeq") int linkedDealSysSeq,
			@RequestParam("linkedDealType") String linkedDealType, @RequestParam("versionNo") int versionNo) {

		long sysSeq;
		String desc;
		sysSeq = fileUploadModel.getSysSeq();
		desc = fileUploadModel.getFileDescription();
		FileUploadModel retModel = fileUploadService.update(sysSeq, desc, linkedDealSysSeq, linkedDealType, versionNo);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);

	}

}
