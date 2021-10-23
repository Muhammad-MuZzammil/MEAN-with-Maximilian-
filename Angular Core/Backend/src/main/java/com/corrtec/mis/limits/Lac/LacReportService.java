package com.corrtec.mis.limits.Lac;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.corrtec.core.configuration.params.sysParams.SysParamsDetailDto;
import com.corrtec.core.configuration.params.sysParams.SysParamsMapper;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.mis.common.CommonQueryMaker;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;

@Service
public class LacReportService extends ReportExporter<LacReportDBClass>{

	String fileStoreFolderPath = "temp";
	@Override
	public void exportReport(Map<String, Object> parameters, List<LacReportDBClass> model, String fileName,
			String reportOutput, String filePath, String formatPath) throws Throwable {
		this.fileStorageLocation = Paths.get(filePath).toAbsolutePath().normalize();
		try {
			Files.createDirectories(this.fileStorageLocation);
		} catch (Exception ex) {
			throw new Exception("Failed to create the directory.", ex);
		}
		if (reportOutput.equals("pdf")) {
			exportToPdf(parameters, model, filePath + "/" + fileName + ".pdf", formatPath);
		} else if (reportOutput.equals("xls")) {
			exportToXlsx(parameters, model, filePath + "/" + fileName + ".xlsx", formatPath);
		}
	}
	public Resource loadFileAsResource(String fileName) {
		try {
			final Path fileStorageLocation = Paths.get(fileStoreFolderPath).toAbsolutePath().normalize();

			fileName = fileName + ".xlsx";
			Path filePath = fileStorageLocation.resolve(fileName).normalize();

			File file = new File(fileStoreFolderPath + "/" + fileName);
			MultipartFile multipartFile;
			byte[] bytes = null;
			ReportEntryModel reportEntryModel = new ReportEntryModel();
			String contentType = "application/pdf";
			try {
				FileInputStream input = new FileInputStream(file);
				multipartFile = new MockMultipartFile(fileName, file.getName(), contentType, input);
				bytes = multipartFile.getBytes();
			} catch (Exception e) {
			}
			InputStream inputStream = new ByteArrayInputStream(bytes);
			try {
				Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
				throw new CorrCustomException("fileupload.cannotConvertIntoFile", null);
			}
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists()) {
				return resource;
			} else {
				throw new CorrCustomException("fileupload.fileNotFound" + fileName, null);
			}
		} catch (MalformedURLException ex) {
			throw new CorrCustomException("fileupload.fileNotFound", null);
		}
	}
	
//	
//	@Autowired
//	public LacReportService(JdbcTemplate jdbcTemplate, ReportExporter reportExporter,
//			ReportEntryRepository reportEntryRepository) {
//		this.jdbcTemplate = jdbcTemplate;
//		this.reportExporter = reportExporter;
//		this.reportEntryRepository = reportEntryRepository;
//	}
//	
//	@Override
//	public String selectClause() {
//
//		String selectClause = "";
//		
//		return selectClause;
//		
//	}
//	
//	@Override
//	public String JoinClause(LacReportDBClass modelObject) {
//		String joinClause = "";
//		
//		return joinClause;
//		
//	}
//	
//	@Override
//	public String whereClause(LacReportDBClass modelObject) {
//
//		StringBuilder queryString = new StringBuilder("WHERE");
//		
//		String whereClause = queryString.toString();
//		return whereClause;
//		
//	}
//	
//	
//	@Override
//	public boolean exportReport(LacReportDBClass modelObject, String sql) {
//		boolean bResult = true;
//		System.out.println("queryString: " + sql);
//		List<LacReportDBClass> model = jdbcTemplate.query(sql,
//				new BeanPropertyRowMapper(LacReportDBClass.class));
//		System.out.println("Afreen Report " + model.size());
//		if (model.isEmpty()) {
//			emptyReportHandler(modelObject);
//			bResult = false;
//			return bResult;
//		}
//		SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);
//		SysParamsDetailDto sysParamsDetailDto = sysParamsMapper.sysParamsModelToParamsDetailDto(sysParamsModel);
//		Map<String, Object> parameters = new HashMap();
//		parameters.put("ReportTitle", "LIMIT AND PORTFOLIO CAP AVAILABILITY CHECK REPORT ");
//		parameters.put("User", modelObject.getCurentUserName());
//		parameters.put("Site", modelObject.getCurrentSiteCode());
//		parameters.put("BaseCcy", sysParamsDetailDto.getSbcCode());
//		if (modelObject.getReportOutput().equals("pdf")) {
//			try {
//				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
//						"src/main/resources/files",
//						"src/main/java/com/corrtec/mis/formats/transactionAllDetailReport.jrxml");
//
//			} catch (Throwable e) {
//				bResult = false;
//				e.printStackTrace();
//			}
//		} else if ((modelObject.getReportOutput().equals("xls"))) {
//			try {
//				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
//						"src/main/resources/files",
//						"src/main/java/com/corrtec/mis/formats/transactionAllDetailReport.jrxml");
//			} catch (Throwable e) {
//				bResult = false;
//				e.printStackTrace();
//			}
//		}
//		return bResult;
//	}
//
//	@Override
//	public boolean databaseEntry(LacReportDBClass modelObject) {
//		boolean bResult = true;
//		if (modelObject.getReportOutput().equals("xlsx"))
//			modelObject.setReportOutput("xls");
//		File file = new File(
//				"src/main/resources/files/" + modelObject.getFileName() + "." + modelObject.getReportOutput());
//		MultipartFile multipartFile;
//		byte[] byteArr = null;
//		ReportEntryModel reportEntryModel = new ReportEntryModel();
//		String contentType = "";
//		if (modelObject.getReportOutput().equals("pdf")) {
//			contentType = "application/pdf";
//		} else if (modelObject.getReportOutput().equals("xlsx") || modelObject.getReportOutput().equals("xls")) {
//			contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
//		}
//		try {
//			FileInputStream input = new FileInputStream(file);
//			multipartFile = new MockMultipartFile(modelObject.getFileName(), file.getName(), contentType, input);
//			byteArr = multipartFile.getBytes();
//			reportEntryModel.setFileName(modelObject.getFileName());
//			reportEntryModel.setFileRaw(byteArr);
//			reportEntryModel.setCreatedDate(new Date());
//			reportEntryModel.setFileDirectory("src/main/resources/files");
//			reportEntryModel.setFileType(modelObject.getReportOutput());
//			reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
//			reportEntryModel.setTblId(modelObject.getTblId());
//			reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
//			reportEntryRepository.save(reportEntryModel);
//		} catch (Exception e) {
//			reportEntryModel.setErrDescr(e.toString());
//			reportEntryModel.setCreatedDate(new Date());
//			reportEntryModel.setFileDirectory("src/main/resources/files");
//			reportEntryModel.setFileType(modelObject.getReportOutput());
//			reportEntryModel.setFileName(modelObject.getFileName());
//			reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
//			reportEntryModel.setTblId(modelObject.getTblId());
//			reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
//			reportEntryRepository.save(reportEntryModel);
//			e.printStackTrace();
//		}
//
//		return bResult;
//	}
//
//	public boolean emptyReportHandler(LacReportDBClass modelObject) {
//		ReportEntryModel reportEntryModel = new ReportEntryModel();
//		reportEntryModel.setErrDescr(messageSource.getMessage("report.emptyreportMessage", null, Locale.ENGLISH));
//		reportEntryModel.setCreatedDate(new Date());
//		reportEntryModel.setFileDirectory("src/main/resources/files");
//		reportEntryModel.setFileType(modelObject.getReportOutput());
//		reportEntryModel.setFileName(modelObject.getFileName());
//		reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
//		reportEntryModel.setTblId(modelObject.getTblId());
//		reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
//		reportEntryRepository.save(reportEntryModel);
//		return true;
//	}


}
