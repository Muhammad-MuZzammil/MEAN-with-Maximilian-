package com.corrtec.mis.limits.CustomerLimits;

import java.io.File;
import java.io.FileInputStream;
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

import com.corrtec.mis.common.CommonQueryMaker;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.common.ReportEntry.ReportEntryRepository;
import com.corrtec.mis.operations.Distribution.DistributionAllDetail.DistributionAllDetailDBClass;

@Service
public class CustomerLimitsReportService extends CommonQueryMaker<CustomerLimitsDetailDtoClass>  {
	
	JdbcTemplate jdbcTemplate;
	ReportExporter reportExporter;
	ReportEntryRepository reportEntryRepository;

	@Autowired
	private MessageSource messageSource;
	
	@Autowired
	public CustomerLimitsReportService(JdbcTemplate jdbcTemplate, ReportExporter reportExporter,
			ReportEntryRepository reportEntryRepository) {
		this.jdbcTemplate = jdbcTemplate;
		this.reportExporter = reportExporter;
		this.reportEntryRepository = reportEntryRepository;
	}

	@Override
	public String selectClause() {
		String selectClause = "";
		selectClause = "SELECT " + 
						"  LE.LE_NAME AS lgEntityName, " + 
						"  CU.CU_NAME AS cuName, " + 
						"  CTRY.CTRY_NAME AS ctryName, " + 
						"  CB.CBCODE AS custCode, " + 
						"  CB.CBNAME AS custName, " + 
						"  PrntCB.CBCODE AS prntOffcCode, " + 
						"  PrntCB.CBNAME AS prntOffcName, " + 
						"  0  AS rskRtng , " + 
						"  CASE WHEN (CB.IS_RISK_CB = 1) THEN 'Risk' ELSE 'NonRisk' END AS rskType, " + 
						"  CBLCCY.CCY_Code AS ccyCode, " + 
						"  'LIMIT Facility' AS lmtTypeFclty, " + 
						"  CASE WHEN 0 = 1 /*SAF CHECK*/ THEN 'N/A' ELSE LD.LMT_NAME End AS tenor, " + 
						"  (SELECT (CUMM_ALLOC_AMT_CV+TMP_ALLOC_CV) FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) AS globlAlctd, " + 
						"  (SELECT AVLBL_RESERV_AMT_CV FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) As globlAvlblRsrvd, " + 
						"  (SELECT BLK_AMT_CV FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) As globlBlck, " + 
						"  (SELECT UTLZ_AMT_CV FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) As globlUtlzd, " + 
						"  (SELECT MTGT_AMT_CV FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) As globlMtgt, " + 
						"  ( SELECT (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ ) As globlAvlbl, " + 
						"  (LD.CUMM_ALLOC_AMT_CV + LD.TMP_ALLOC_CV) AS  tenorAlctd, " + 
						"   LD.AVLBL_RESERV_AMT_CV AS  tenorAvlblRsrvd, " + 
						"   LD.BLK_AMT_CV AS  tenorBlck, " + 
						"   LD.UTLZ_AMT_CV AS tenorutlzd, " + 
						"   LD.MTGT_AMT_CV AS  tenorMtgt, " + 
						"   'N/A' AS  tenorOsCtry, " + 
						"   (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END  AS  tenorAvlbl, " + 
						"    CASE WHEN ((LD.CUMM_ALLOC_AMT_CV + NVL(LD.TMP_ALLOC_CV,0.00))= 0 OR CBL.IS_UNLMTD = 1) THEN 0 Else (((UTLZ_AMT_CV + BLK_AMT_CV) - NVL(LD.MTGT_AMT_CV,0.00))/((NVL(LD.TMP_ALLOC_CV,0) + LD.CUMM_ALLOC_AMT_CV))) * 100 end As tenorutlzdPrnct, " + 
						"    CASE WHEN (CBL.IS_UNLMTD = 1) Then 0 Else CASE WHEN (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END < 0 THEN (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END  ELSE 0 END END As tenorAmtExcs, " + 
						"	'Y' AS cutOfFlg, " + 
						"	'N/A' AS  globlOsCtry, " + 
						"	SYSSTS.STS_DESC AS status, " + 
						"	CBL.EXPIRE_ON AS exprDate, " + 
						"	CBL.REVIEW_ON AS rvwDate , " + 
						"	CBL.LMT_GEN_RESTRC AS gnrlRstr, " + 
						"	CBL.LMT_STD_RESTRC AS excptnlRstr , " + 
						"	CBL.IS_UNLMTD AS unlmtd " + 
						"FROM CRLMTADMIN.CB_LIMIT_DETAIL LD";
		return selectClause;
	}

	@Override
	public String JoinClause(CustomerLimitsDetailDtoClass modelObject) {
		String joinClause = "";
		joinClause = "INNER JOIN CRLMTADMIN.CB_LIMIT CBL ON CBL.CB_LIMIT_SYS_SEQ = LD.CB_LIMIT_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.CB CB ON  CB.CB_SYS_SEQ =CBL.CB_SYS_SEQ " + 
				"LEFT JOIN CRSETUPADMIN.CB PrntCB ON PrntCB.CB_SYS_SEQ = CB.PRNT_CB_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.CTRY CTRY ON CTRY.CTRY_SYS_SEQ = CB.CTRY_SYS_SEQ " + 
				"LEFT JOIN CRSETUPADMIN.CTRY PrntCTRY ON PrntCTRY.CTRY_SYS_SEQ = PrntCB.CTRY_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.LE LE ON LE.LE_SYS_SEQ = CBL.LE_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.CU CU ON CU.LE_SYS_SEQ = LE.LE_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.CTRYCU CTRYCU ON CTRYCU.CU_SYS_SEQ = CU.CU_SYS_SEQ AND CTRYCU.CTRY_SYS_SEQ = CTRY.CTRY_SYS_SEQ " + 
				"INNER JOIN CRLMTADMIN.CB_LIMIT_UV  CBLUV ON CBLUV.CB_SYS_SEQ = CBL.CB_SYS_SEQ AND CBLUV.LE_SYS_SEQ = CBL.LE_SYS_SEQ " + 
				"INNER JOIN CRSETUPADMIN.SYSSTS  SYSSTS ON SYSSTS.STS_SYS_SEQ = CBL.STATUS " + 
				"INNER JOIN CRSETUPADMIN.SYSSTS  SYSSTS1 ON SYSSTS1.STS_SYS_SEQ = CBLUV.STATUS " + 
				"INNER JOIN CRSETUPADMIN.CCY CBLCCY ON CBLCCY.CCY_SYS_SEQ = CBL.CCY_SYS_SEQ";
		return joinClause;
	}

	@Override
	public String whereClause(CustomerLimitsDetailDtoClass modelObject) {
		StringBuilder queryString = new StringBuilder("WHERE LD.HIERARCHY <> 1 AND LD.LMT_STATE <> 3 AND");
		if (!modelObject.getCtrySysSeq().equals("")) {
			queryString
					.append(" ctry." + modelObject.getCtryName() + " IN (" + modelObject.getCtrySysSeq() + ")" + " AND");
		}
		if (modelObject.getCbCustSysSeq() != -1) {
			queryString
					.append(" cb." + modelObject.getCbCustName() + " = " + modelObject.getCbCustSysSeq() + " AND");
		}

		if (!modelObject.getStatusValue().equals("") && !modelObject.getStatusValue().equals("1")) {
			queryString.append(
					" SYSSTS." + modelObject.getStatusName() + " IN (" + modelObject.getStatusValue() + ")" + " AND");
		}
		
		 
		
		if (modelObject.getGloblAloctnAmtValue1() != null) {
			if (modelObject.getGloblAloctnAmtOptions().equals("LTET")) {
				queryString.append(" (SELECT (CUMM_ALLOC_AMT_CV+TMP_ALLOC_CV) FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) <= "
						+ modelObject.getGloblAloctnAmtValue1() + " AND");
			}
			if (modelObject.getGloblAloctnAmtOptions().equals("GTET")) {
				queryString.append(" (SELECT (CUMM_ALLOC_AMT_CV+TMP_ALLOC_CV) FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) >= "
						+ modelObject.getGloblAloctnAmtValue1() + " AND");
			}
			if (modelObject.getGloblAloctnAmtOptions().equals("BW")) {
				queryString.append(" (SELECT (CUMM_ALLOC_AMT_CV+TMP_ALLOC_CV) FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ) "
				+ " BETWEEN "
						+ modelObject.getGloblAloctnAmtValue1() + " AND " + modelObject.getGloblAloctnAmtValue2() + " AND");
			}
		}
		
		if (modelObject.getGloblAvbleAmtValue1() != null) {
			if (modelObject.getGloblAvbleAmtOptions().equals("LTET")) {
				queryString.append(" ( SELECT (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ ) "
						+ " <= " + modelObject.getGloblAvbleAmtValue1() + " AND");
			}
			if (modelObject.getGloblAvbleAmtOptions().equals("GTET")) {
				queryString.append(" ( SELECT (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ ) "
						+ " >= " + modelObject.getGloblAvbleAmtValue1() + " AND");
			}
			if (modelObject.getGloblAvbleAmtOptions().equals("BW")) {
				queryString.append(" ( SELECT (NVL(LD.TMP_ALLOC_CV,0.00) + NVL(LD.CUMM_ALLOC_AMT_CV,0.00) ) + 0.00 /*NVL(LD.MTGT_AMT_CV,0.00)*/ - NVL(LD.UTLZ_AMT_CV,0.00) - NVL(LD.BLK_AMT_CV,0.00) - CASE WHEN NVL(LD.AVLBL_RESERV_AMT_CV,0.00) <0 THEN 0 ELSE NVL(LD.AVLBL_RESERV_AMT_CV,0.00) END FROM CRLMTADMIN.CB_LIMIT_DETAIL LD1 WHERE LD1.CB_LIMIT_DET_SYS_SEQ = LD.PRNT_CB_LIMIT_DET_SYS_SEQ ) "
				+ " BETWEEN "
						+ modelObject.getGloblAvbleAmtValue1() + " AND " + modelObject.getGloblAvbleAmtValue2() + " AND");
			}
		}
		
		String whereClause = queryString.toString();
		return whereClause;
	}

	@Override
	public boolean exportReport(CustomerLimitsDetailDtoClass modelObject, String sql) {
		boolean bResult = true;
		List<CustomerLimitsDetailDBClass> model = jdbcTemplate.query(sql,
				new BeanPropertyRowMapper(CustomerLimitsDetailDBClass.class));
		if (model.isEmpty()) {
			emptyReportHandler(modelObject);
			bResult = false;
			return bResult;
		}
		System.out.println("queryString: " + sql);
		System.out.println("pppppppppp " );
		Map<String, Object> parameters = new HashMap();
		parameters.put("ReportTitle", "Distribution All Detail Report");
		parameters.put("User", modelObject.getCurentUserName());
		parameters.put("Site", modelObject.getCurrentSiteCode());
		parameters.put("cutOffParam", modelObject.getCutOffPcnt());
		parameters.put("cutOffParam2", modelObject.getCutOffPcnt2());
		if (modelObject.getReportOutput().equals("pdf")) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/limits/CustomerLimits/CustomerLimitReport.jrxml");

			} catch (Throwable e) {
				e.printStackTrace();
			}
		} else if ((modelObject.getReportOutput().equals("xls"))) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/limits/CustomerLimits/CustomerLimitReport.jrxml");
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return bResult;
	}

	@Override
	public boolean databaseEntry(CustomerLimitsDetailDtoClass modelObject) {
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

	@Override
	public boolean emptyReportHandler(CustomerLimitsDetailDtoClass modelObject) {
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


