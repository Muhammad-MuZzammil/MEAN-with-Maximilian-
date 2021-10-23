package com.corrtec.mis.security.UserDetail;

//import static org.assertj.core.api.Assertions.in;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.mis.common.CommonQueryMaker;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.common.ReportEntry.ReportEntryRepository;

@Service
public class UserDetailReportService extends CommonQueryMaker<UserDBClass> {

	JdbcTemplate jdbcTemplate;
	ReportExporter reportExporter;
	ReportEntryRepository reportEntryRepository;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public UserDetailReportService(JdbcTemplate jdbcTemplate, ReportExporter reportExporter,
			ReportEntryRepository reportEntryRepository) {
		this.jdbcTemplate = jdbcTemplate;
		this.reportExporter = reportExporter;
		this.reportEntryRepository = reportEntryRepository;
	}

	@Override
	public String selectClause() {
		String selectClause = "";
		selectClause = "SELECT GP.GRP_CODE groupCode, GP.GRP_NAME groupName, SITE.SITE_CODE siteCode, "
				+ "SITE.ADDRESS siteAddress, STS.STS_DESC statusDesc, USR.NAME userName, "
				+ "USR.USERNAME userId, USR.ACTIVE_FRM activeFrom, USR.ACTIVE_TO activeTo, "
				+ "USR.ACTIVE_NO_DAYS activeDays, USR.LSTLOG_DATE lastLogin " + "FROM crsetupadmin.USERS USR ";
		return selectClause;
	}

	@Override
	public String JoinClause(UserDBClass modelObject) {
		String joinClause = "";
		joinClause = "JOIN CRSETUPADMIN.SYSSTS STS ON USR.STATUS = STS.STS_SYS_SEQ "
				+ "JOIN CRSETUPADMIN.SITE SITE ON USR.SITE_SYS_SEQ = SITE.SITE_SYS_SEQ "
				+ "JOIN CRSETUPADMIN.GRP_USR GRP ON USR.ID = GRP.USR_ID "
				+ "JOIN CRSETUPADMIN.GROUPS GP ON GRP.GRP_SYS_SEQ = GP.GRP_SYS_SEQ ";

//		if (modelObject.getSiteSysSeqName().equals("")) {
//			joinClause.replaceAll("JOIN CRSETUPADMIN.SITE SITE ON USR.SITE_SYS_SEQ = SITE.SITE_SYS_SEQ", " ");
//		}
//
//		if (modelObject.getStatusName().equals("") || modelObject.getStatusName().equals("1")) {
//			joinClause.replaceAll("JOIN CRSETUPADMIN.SYSSTS STS ON USR.STATUS = STS.STS_SYS_SEQ", " ");
//		}
//
//		if (modelObject.getGroupCode().equals("")) {
//			joinClause.replaceAll("JOIN CRSETUPADMIN.GRP_USR GRP ON USR.ID = GRP.USR_ID", " ");
//			joinClause.replaceAll("JOIN CRSETUPADMIN.GROUPS GP ON GRP.GRP_SYS_SEQ = GP.GRP_SYS_SEQ", " ");
//		}

		return joinClause;
	}

	@Override
	public String whereClause(UserDBClass modelObject) {
		StringBuilder queryString = new StringBuilder("WHERE USR.STATUS != -1 AND");
		if (!modelObject.getUserSysSeqName().equals("")) {
			if (modelObject.getUserSysSeqOptions().equals("SW")) {
				queryString.append(" USR." + modelObject.getUserSysSeqName() + " LIKE ('"
						+ modelObject.getUserSysSeqValue() + "%')" + " AND");
			}
			if (modelObject.getUserSysSeqOptions().equals("CT")) {
				queryString.append(" USR." + modelObject.getUserSysSeqName() + " LIKE ('%"
						+ modelObject.getUserSysSeqValue() + "%')" + " AND");
			}
			if (modelObject.getUserSysSeqOptions().equals("ET")) {
				queryString.append(
						" USR." + modelObject.getUserSysSeqName() + "=" + modelObject.getUserSysSeqValue() + " AND");
			}
		}

		if (!modelObject.getSiteSysSeqName().equals("")) {
			if (modelObject.getSiteSysSeqOptions().equals("SW")) {
				queryString.append(" USR." + modelObject.getSiteSysSeqName() + " LIKE ('"
						+ modelObject.getSiteSysSeqValue() + "%')" + " AND");
			}
			if (modelObject.getSiteSysSeqOptions().equals("CT")) {
				queryString.append(" USR." + modelObject.getSiteSysSeqName() + " LIKE ('%"
						+ modelObject.getSiteSysSeqValue() + "%')" + " AND");
			}
			if (modelObject.getSiteSysSeqOptions().equals("ET")) {
				queryString.append(
						" USR." + modelObject.getSiteSysSeqName() + "=" + modelObject.getSiteSysSeqValue() + " AND");
			}
		}

		if (!modelObject.getDateName().equals("")) {
			if (modelObject.getDateOptions().equals("LT")) {
				queryString.append(" TRUNC(USR." + modelObject.getDateName() + ") < TO_DATE('"
						+ modelObject.getDateValue() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getDateOptions().equals("GT")) {
				queryString.append(" TRUNC(USR." + modelObject.getDateName() + ") > TO_DATE('"
						+ modelObject.getDateValue() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getDateOptions().equals("ET")) {
				queryString.append(" TRUNC(USR." + modelObject.getDateName() + ") = TO_DATE('"
						+ modelObject.getDateValue() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getDateOptions().equals("BW")) {
				queryString.append(" TRUNC(USR." + modelObject.getDateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getDateValue() + "','yyyy-mm-dd') AND TO_DATE('" + modelObject.getDateValue2()
						+ "','yyyy-mm-dd')" + " AND");
			}
		}

		if (!modelObject.getStatusName().equals("") && !modelObject.getStatusName().equals("1")) {
			queryString.append(
					" USR." + modelObject.getStatusName() + " IN (" + modelObject.getStatusValue() + ")" + " AND");
		}

		String whereClause = queryString.toString();
		return whereClause;
	}

	@Override
	public boolean exportReport(UserDBClass modelObject, String sql) {

		boolean bResult = true;
		List<UserDBClass> model = jdbcTemplate.query(sql, new BeanPropertyRowMapper(UserDBClass.class));
		if (model.isEmpty()) {
			emptyReportHandler(modelObject);
			bResult = false;
			return bResult;
		}
		Map<String, Object> parameters = new HashMap();
		parameters.put("ReportTitle", "User Detail Report");
		parameters.put("User", modelObject.getCurentUserName());
		parameters.put("Site", modelObject.getCurrentSiteCode());
		if (modelObject.getReportOutput().equals("pdf")) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/security/UserDetail/UserDetailReportPdf.jrxml");
			} catch (Throwable e) {
				e.printStackTrace();
			}
		} else if ((modelObject.getReportOutput().equals("xls"))) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/security/UserDetail/UserDetailReportXlsx.jrxml");
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return bResult;
	}

	@Override
	public boolean databaseEntry(UserDBClass modelObject) {
		boolean bResult = true;
		if (modelObject.getReportOutput().equals("xlsx"))
			modelObject.setReportOutput("xls");
		File file = new File(
				"src/main/resources/files/" + modelObject.getFileName() + "." + modelObject.getReportOutput());
		MultipartFile multipartFile;
		byte[] byteArr = null;
		ReportEntryModel reportEntryModel = new ReportEntryModel();
		String contentType = "";
		if (modelObject.getReportOutput().equals("pdf")) {
			contentType = "application/pdf";
		} else if (modelObject.getReportOutput().equals("xlsx") || modelObject.getReportOutput().equals("xls")) {
			contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
		}
		try {
			FileInputStream input = new FileInputStream(file);
			multipartFile = new MockMultipartFile(modelObject.getFileName(), file.getName(), contentType, input);
			byteArr = multipartFile.getBytes();
			reportEntryModel.setFileName(modelObject.getFileName());
			reportEntryModel.setFileRaw(byteArr);
			reportEntryModel.setCreatedDate(new Date());
			reportEntryModel.setFileDirectory("src/main/resources/files");
			reportEntryModel.setFileType(modelObject.getReportOutput());
			reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
			reportEntryModel.setTblId(modelObject.getTblId());
			reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
			reportEntryRepository.save(reportEntryModel);
		} catch (Exception e) {
			reportEntryModel.setErrDescr(e.toString());
			reportEntryModel.setCreatedDate(new Date());
			reportEntryModel.setFileDirectory("src/main/resources/files");
			reportEntryModel.setFileType(modelObject.getReportOutput());
			reportEntryModel.setFileName(modelObject.getFileName());
			reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
			reportEntryModel.setTblId(modelObject.getTblId());
			reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
			reportEntryRepository.save(reportEntryModel);
			e.printStackTrace();
		}

		return bResult;
	}

	public boolean emptyReportHandler(UserDBClass modelObject) {
		ReportEntryModel reportEntryModel = new ReportEntryModel();
		reportEntryModel.setErrDescr(messageSource.getMessage("report.emptyreportMessage", null, Locale.ENGLISH));
		reportEntryModel.setCreatedDate(new Date());
		reportEntryModel.setFileDirectory("src/main/resources/files");
		reportEntryModel.setFileType(modelObject.getReportOutput());
		reportEntryModel.setFileName(modelObject.getFileName());
		reportEntryModel.setRptSysSeq(modelObject.getRptSysSeq());
		reportEntryModel.setTblId(modelObject.getTblId());
		reportEntryModel.setUserSysSeq(modelObject.getCurrentUserSysSeq());
		reportEntryRepository.save(reportEntryModel);
		return true;
	}

}
