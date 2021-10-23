package com.corrtec.mis.operations.Distribution.DistributionAllDetail;

import java.io.File;
import java.io.FileInputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.corrtec.mis.common.CommonQueryMaker;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.common.ReportEntry.ReportEntryRepository;
import com.corrtec.mis.operations.Transaction.TransactionAllDetail.TransactionAllDetailDto;
import com.corrtec.mis.operations.Transaction.TransactionAllDetail.transactionAllDetailDBClass;

@Service
public class DistributionAllDetailService extends CommonQueryMaker<DistributionAllDetailDtoClass> {
	JdbcTemplate jdbcTemplate;
	ReportExporter reportExporter;
	ReportEntryRepository reportEntryRepository;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private Environment env;

	@Autowired
	public DistributionAllDetailService(JdbcTemplate jdbcTemplate, ReportExporter reportExporter,
			ReportEntryRepository reportEntryRepository) {
		this.jdbcTemplate = jdbcTemplate;
		this.reportExporter = reportExporter;
		this.reportEntryRepository = reportEntryRepository;
	}

	@Override
	public boolean generateReport(DistributionAllDetailDtoClass modelObject) {
		boolean bResult = true;
		StringBuilder queryString = new StringBuilder("");
		queryString.append(selectClause() + " " + JoinClause(modelObject) + " " + whereClause(modelObject));
		String sql = queryString.toString();
		if (sql.substring(sql.length() - 4, sql.length()).equals(" AND")) {
			sql = sql.substring(0, sql.length() - 4);
		}
		if (sql.substring(sql.length() - 5, sql.length()).equals("WHERE")) {
			sql = sql.substring(0, sql.length() - 5);
		}
		sql = sql + " UNION ALL SELECT 	d.SECND_APPR_DATE dstrScndAprvdDate, 	(CASE "
				+ "		WHEN d.DIST_TYPE = 0 THEN 'INSURANCE' 		WHEN d.DIST_TYPE = 1 THEN 'PARTICIPATION' "
				+ "		WHEN d.DIST_TYPE = 2 THEN 'INSTITUTIONAL GUARANTEE' "
				+ "		WHEN d.DIST_TYPE = 3 THEN 'OTHER' "
				+ "		WHEN d.DIST_TYPE = 4 THEN 'CONTINGENT RISK DISTRIBUTION' 	END ) distType, "
				+ "	d.TRX_DIST_SYS_SEQ dstrSysRefNo , 	sts.STS_DESC dstrStatus, 	( 	SELECT "
				+ "		COUNT(*) 	FROM 		CORRRISKADMIN.TRX_DIST_AMD da 	WHERE "
				+ "		da.TRX_DIST_SYS_SEQ = d.TRX_DIST_SYS_SEQ) dstrAmndCount, 	( 	SELECT "
				+ "		COUNT(*) 	FROM 		CORRRISKADMIN.TRX_DIST_AMD da 	WHERE "
				+ "		da.TRX_DIST_SYS_SEQ = d.TRX_DIST_SYS_SEQ) dstrHstry, 	(CASE "
				+ "		WHEN d.DIST_REF_NO IS NOT NULL THEN d.DIST_REF_NO 		ELSE 'N/A' "
				+ "	END) dstrRefNo, 	(CASE 		WHEN cb.CBCODE IS NOT NULL THEN cb.CBCODE "
				+ "		ELSE 'N/A' 	END) dstrCbCode, 	(CASE "
				+ "		WHEN cb.CBNAME IS NOT NULL THEN cb.CBNAME 		ELSE 'N/A' 	END) dstrCbName, "
				+ "	d.DIST_PCNT distPcnt, 	(CASE "
				+ "		WHEN cbtype.CPTYPE_NAME IS NOT NULL THEN cbtype.CPTYPE_NAME 		ELSE 'N/A' "
				+ "	END) dstrCbType, 	(CASE 		WHEN CUST.CBCODE IS NOT NULL THEN CUST.CBCODE "
				+ "		ELSE 'N/A' 	END) dstrCustCode, 	(CASE "
				+ "		WHEN CUST.CBNAME IS NOT NULL THEN CUST.CBNAME 		ELSE 'N/A' 	END) dstrCustName, "
				+ "	(CASE 		WHEN pcp.CBCODE IS NOT NULL THEN pcp.CBCODE 		ELSE 'N/A' "
				+ "	END) dstrPrntOffcCode, 	(CASE 		WHEN pcp.CBNAME IS NOT NULL THEN pcp.CBNAME "
				+ "		ELSE 'N/A' 	END) dstrPrntOffcName, 	(CASE "
				+ "		WHEN dcr.CTRY_NAME IS NOT NULL THEN dcr.CTRY_NAME 		ELSE 'N/A' "
				+ "	END) dstrDrctCtryRisk, 	(CASE 		WHEN icr.CTRY_NAME IS NOT NULL THEN icr.CTRY_NAME "
				+ "		ELSE 'N/A' 	END) dstrInDrctCtryRisk, 	d.PRNT_DL_TYPE prntDlType, "
				+ "	PBsts.STS_DESC txStatus, 	(CASE "
				+ "		WHEN PBcbtype.CPTYPE_NAME IS NOT NULL THEN PBcbtype.CPTYPE_NAME 		ELSE 'N/A' "
				+ "	END) txCbType, 	(CASE 		WHEN PBCUST.CBCODE IS NOT NULL THEN PBCUST.CBCODE "
				+ "		ELSE 'N/A' 	END) txCustCode, 	(CASE "
				+ "		WHEN PBCUST.CBNAME IS NOT NULL THEN PBCUST.CBNAME 		ELSE 'N/A' "
				+ "	END) txCustName, 	(CASE 		WHEN PBSITE.SITE_CODE IS NOT NULL THEN PBSITE.SITE_CODE "
				+ "		ELSE 'N/A' 	END) txBkngBrnchName, 	(CASE "
				+ "		WHEN PBCB.CBCODE IS NOT NULL THEN PBCB.CBCODE 		ELSE 'N/A' 	END) txCbCode, "
				+ "	(CASE 		WHEN PBCB.CBNAME IS NOT NULL THEN PBCB.CBNAME 		ELSE 'N/A' "
				+ "	END) txCbName, 	(CASE 		WHEN PBPCP.CBCODE IS NOT NULL THEN PBPCP.CBCODE "
				+ "		ELSE 'N/A' 	END) txPrntOffcCode, 	(CASE "
				+ "		WHEN PBPCP.CBNAME IS NOT NULL THEN PBPCP.CBNAME 		ELSE 'N/A' "
				+ "	END) txPrntOffcName, 	(CASE 		WHEN PB.CONTR_REF_NO IS NOT NULL THEN PB.CONTR_REF_NO "
				+ "		ELSE 'N/A' 	END) txCntrRefNo, 	(CASE "
				+ "		WHEN PB.TFS_REF_NO IS NOT NULL THEN PB.TFS_REF_NO 		ELSE 'N/A' "
				+ "	END) txTfsLcRefNo, 	(CASE 		WHEN PB.OTH_REF_NO IS NOT NULL THEN PB.OTH_REF_NO "
				+ "		ELSE 'N/A' 	END) txOthrExtRefNo, 	PB.MAX_TRX_AMOUNT txMaxTransAmtDeal, "
				+ "	PB.MAX_TRX_AMOUNT_CV txMaxTransAmtCcVal, 	PB.BAL_AMOUNT txBalAmtDeal, "
				+ "	PB.BAL_AMOUNT_CV txBalAmtDealCcVal, 	PB.ORIG_ST_DATE txOrgExpDate, "
				+ "	PB.ST_DATE txExpDate, 	PB.MAT_DATE txMatDate, 	(CASE "
				+ "		WHEN PBDCR.CTRY_NAME IS NOT NULL THEN PBDCR.CTRY_NAME 		ELSE 'N/A' "
				+ "	END) txDrctCtryRisk, 	(CASE 		WHEN PBICR.CTRY_NAME IS NOT NULL THEN PBICR.CTRY_NAME "
				+ "		ELSE 'N/A' 	END) txInDrctCtryRisk, 	(CASE "
				+ "		WHEN PBPRDCT.PRD_NAME IS NOT NULL THEN PBPRDCT.PRD_NAME 		ELSE 'N/A' "
				+ "	END) txPrdctName, 	(CASE 		WHEN PBSCTR.SCTR_NAME IS NOT NULL THEN PBSCTR.SCTR_NAME "
				+ "		ELSE 'N/A' 	END) txSctrName, 	d.ORIG_ST_DATE dstrOrgExpDate, "
				+ "	d.ST_DATE dstrExpDate, 	d.MAT_DATE dstrMatDate, 	(CASE "
				+ "		WHEN d.COVER_TYPE = 0 THEN 'Comprehensive' "
				+ "		WHEN d.COVER_TYPE = 1 THEN 'Country / Cross Border' "
				+ "		WHEN d.COVER_TYPE = 2 THEN 'Customer / Commercial' 	END ) dstrRskCover, "
				+ "	d.IS_FUNDED dstrDistAs, 	d.DIST_PCNT dstrTotlDistPcnt, 	(CASE "
				+ "		WHEN ccy.CCY_CODE IS NOT NULL THEN ccy.CCY_CODE 		ELSE 'N/A' 	END) dstrCcy, "
				+ "	d.AMOUNT dstrAmtDistCcy, 	d.AMOUNT_CV dstrAmtDistCcValue, "
				+ "	d.BAL_AMOUNT dstrBalAmtDeal, 	d.BAL_AMOUNT_CV dstrBalAmtDealCcVal, "
				+ "	d.INS_PREM_AMT dstrFeeAmtDistCcy, 	d.INS_PREM_AMT_CNTRVAL dstrFeeAmtDistCcVal, "
				+ "	d.INS_SKIM_AMT dstrSkmAmtDistCcy, 	d.INS_SKIM_AMT_CNTRVAL dstrSkmAmtDistCcVal, 	( "
				+ "	SELECT 		EXPCB.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrCustExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCB.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrCustExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCB.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.PCP_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.pcp")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrPrntOffcExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCB.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.PCP_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.pcp")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrPrntOffcExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.DCR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.dcr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrDrctCtryExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.DCR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.dcr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrDrctCtryExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.ICR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.icr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrInDrctCtryExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.ICR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.icr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrInDrctCtryExpAmtDistCcVal, 	(CASE "
				+ "		WHEN FRSTUSER.USERNAME IS NOT NULL THEN FRSTUSER.USERNAME 		ELSE 'N/A' "
				+ "	END) dstrFrstAprvd, 	d.FIRST_APPR_DATE dstrFrstAprvdDate, 	(CASE "
				+ "		WHEN SCNDUSER.USERNAME IS NOT NULL THEN SCNDUSER.USERNAME 		ELSE 'N/A' "
				+ "	END) dstrScndAprvd FROM 	CORRRISKADMIN.TRX_DIST d JOIN CRSETUPADMIN.CB cb ON "
				+ "	d.CP_SYS_SEQ = cb.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.SYSSTS sts ON "
				+ "	d.SEC_STATUS = sts.STS_SYS_SEQ LEFT JOIN CRSETUPADMIN.CB cust ON "
				+ "	d.CUST_SYS_SEQ = CUST.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.CB pcp ON "
				+ "	d.PCP_SYS_SEQ = pcp.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.CTRY dcr ON "
				+ "	d.DCR_SYS_SEQ = dcr.CTRY_SYS_SEQ LEFT JOIN CRSETUPADMIN.CTRY icr ON "
				+ "	d.ICR_SYS_SEQ = icr.CTRY_SYS_SEQ LEFT JOIN CRSETUPADMIN.SYSTSK tsk ON "
				+ "	d.LSTACTNSTATUS = tsk.TSK_ID LEFT JOIN CRSETUPADMIN.CPTYPE cbtype ON "
				+ "	cb.CPT_SYS_SEQ = CBTYPE.CPTYPE_SYS_SEQ LEFT JOIN CRSETUPADMIN.CCY ccy ON "
				+ "	d.CCY_SYS_SEQ = ccy.CCY_SYS_SEQ LEFT JOIN CRSETUPADMIN.USERS frstuser ON "
				+ "	d.FIRST_APPR_USER_SYS_SEQ = FRSTUSER.USR_SYS_SEQ LEFT JOIN CRSETUPADMIN.USERS scnduser ON "
				+ "	d.SECND_APPR_USER_SYS_SEQ = SCNDUSER.USR_SYS_SEQ LEFT JOIN CORRRISKADMIN.TRX_PB PB ON "
				+ "	d.TRX_PB_SYS_SEQ = PB.TRX_PB_SYS_SEQ LEFT JOIN CRSETUPADMIN.CB PBcust ON "
				+ "	PB.CUST_SYS_SEQ = PBCUST.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.SYSSTS PBsts ON "
				+ "	PB.SEC_STATUS = PBsts.STS_SYS_SEQ LEFT JOIN CRSETUPADMIN.CB PBcb ON "
				+ "	PB.CP_SYS_SEQ = PBCB.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.SITE PBsite ON "
				+ "	PB.BR_SYS_SEQ = PBSITE.SITE_SYS_SEQ LEFT JOIN CRSETUPADMIN.CPTYPE PBcbtype ON "
				+ "	PBcb.CPT_SYS_SEQ = PBcbtype.CPTYPE_SYS_SEQ LEFT JOIN CRSETUPADMIN.CB PBpcp ON "
				+ "	PB.PCP_SYS_SEQ = PBpcp.CB_SYS_SEQ LEFT JOIN CRSETUPADMIN.CTRY PBdcr ON "
				+ "	PB.DCR_SYS_SEQ = PBdcr.CTRY_SYS_SEQ LEFT JOIN CRSETUPADMIN.CTRY PBicr ON "
				+ "	PB.ICR_SYS_SEQ = PBicr.CTRY_SYS_SEQ LEFT JOIN CRSETUPADMIN.PRDCT PBprdct ON "
				+ "	PB.PROD_SYS_SEQ = PBPRDCT.PRD_SYS_SEQ LEFT JOIN CRSETUPADMIN.SCTR PBsctr ON "
				+ "	PB.SCTR_SYS_SEQ = PBSCTR.SCTR_SYS_SEQ ";
		sql = sql + whereClausePB(modelObject);
		if (sql.substring(sql.length() - 4, sql.length()).equals(" AND")) {
			sql = sql.substring(0, sql.length() - 4);
		}
		if (sql.substring(sql.length() - 5, sql.length()).equals("WHERE")) {
			sql = sql.substring(0, sql.length() - 5);
		}
//			
		System.out.println("SQL" + sql);
		bResult = exportReport(modelObject, sql);
		if (bResult == true) {
			bResult = databaseEntry(modelObject);
		}
		return bResult;
	}

	@Override
	public String selectClause() {
		String selectClause = "";
		selectClause = "SELECT 	d.SECND_APPR_DATE dstrScndAprvdDate, 	(CASE "
				+ "		WHEN d.DIST_TYPE = 0 THEN 'INSURANCE' 		WHEN d.DIST_TYPE = 1 THEN 'PARTICIPATION' "
				+ "		WHEN d.DIST_TYPE = 2 THEN 'INSTITUTIONAL GUARANTEE' "
				+ "		WHEN d.DIST_TYPE = 3 THEN 'OTHER' "
				+ "		WHEN d.DIST_TYPE = 4 THEN 'CONTINGENT RISK DISTRIBUTION' 	END ) distType, "
				+ "	d.TRX_DIST_SYS_SEQ dstrSysRefNo , 	sts.STS_DESC dstrStatus, 	( 	SELECT "
				+ "		COUNT(*) 	FROM 		CORRRISKADMIN.TRX_DIST_AMD da 	WHERE "
				+ "		da.TRX_DIST_SYS_SEQ = d.TRX_DIST_SYS_SEQ) dstrAmndCount, 	( 	SELECT "
				+ "		COUNT(*) 	FROM 		CORRRISKADMIN.TRX_DIST_AMD da 	WHERE "
				+ "		da.TRX_DIST_SYS_SEQ = d.TRX_DIST_SYS_SEQ) dstrHstry, 	(CASE "
				+ "		WHEN d.DIST_REF_NO IS NOT NULL THEN d.DIST_REF_NO 		ELSE 'N/A' "
				+ "	END) dstrRefNo, 	(CASE 		WHEN cb.CBCODE IS NOT NULL THEN cb.CBCODE "
				+ "		ELSE 'N/A' 	END) dstrCbCode, 	(CASE "
				+ "		WHEN cb.CBNAME IS NOT NULL THEN cb.CBNAME 		ELSE 'N/A' 	END) dstrCbName, "
				+ "	d.DIST_PCNT distPcnt, 	(CASE "
				+ "		WHEN cbtype.CPTYPE_NAME IS NOT NULL THEN cbtype.CPTYPE_NAME 		ELSE 'N/A' "
				+ "	END) dstrCbType, 	(CASE 		WHEN CUST.CBCODE IS NOT NULL THEN CUST.CBCODE "
				+ "		ELSE 'N/A' 	END) dstrCustCode, 	(CASE "
				+ "		WHEN CUST.CBNAME IS NOT NULL THEN CUST.CBNAME 		ELSE 'N/A' 	END) dstrCustName, "
				+ "	(CASE 		WHEN pcp.CBCODE IS NOT NULL THEN pcp.CBCODE 		ELSE 'N/A' "
				+ "	END) dstrPrntOffcCode, 	(CASE 		WHEN pcp.CBNAME IS NOT NULL THEN pcp.CBNAME "
				+ "		ELSE 'N/A' 	END) dstrPrntOffcName, 	(CASE "
				+ "		WHEN dcr.CTRY_NAME IS NOT NULL THEN dcr.CTRY_NAME 		ELSE 'N/A' "
				+ "	END) dstrDrctCtryRisk, 	(CASE 		WHEN icr.CTRY_NAME IS NOT NULL THEN icr.CTRY_NAME "
				+ "		ELSE 'N/A' 	END) dstrInDrctCtryRisk, 	d.PRNT_DL_TYPE prntDlType, "
				+ "	trxsts.STS_DESC txStatus, 	(CASE "
				+ "		WHEN trxcbtype.CPTYPE_NAME IS NOT NULL THEN trxcbtype.CPTYPE_NAME 		ELSE 'N/A' "
				+ "	END) txCbType, 	(CASE 		WHEN TRXCUST.CBCODE IS NOT NULL THEN TRXCUST.CBCODE "
				+ "		ELSE 'N/A' 	END) txCustCode, 	(CASE "
				+ "		WHEN TRXCUST.CBNAME IS NOT NULL THEN TRXCUST.CBNAME 		ELSE 'N/A' "
				+ "	END) txCustName, 	(CASE 		WHEN TRXSITE.SITE_CODE IS NOT NULL THEN TRXSITE.SITE_CODE "
				+ "		ELSE 'N/A' 	END) txBkngBrnchName, 	(CASE "
				+ "		WHEN TRXCB.CBCODE IS NOT NULL THEN TRXCB.CBCODE 		ELSE 'N/A' 	END) txCbCode, "
				+ "	(CASE 		WHEN TRXCB.CBNAME IS NOT NULL THEN TRXCB.CBNAME 		ELSE 'N/A' "
				+ "	END) txCbName, 	(CASE 		WHEN TRXPCP.CBCODE IS NOT NULL THEN TRXPCP.CBCODE "
				+ "		ELSE 'N/A' 	END) txPrntOffcCode, 	(CASE "
				+ "		WHEN TRXPCP.CBNAME IS NOT NULL THEN TRXPCP.CBNAME 		ELSE 'N/A' "
				+ "	END) txPrntOffcName, 	(CASE "
				+ "		WHEN trx.CONTR_REF_NO IS NOT NULL THEN trx.CONTR_REF_NO 		ELSE 'N/A' "
				+ "	END) txCntrRefNo, 	(CASE 		WHEN trx.TFS_REF_NO IS NOT NULL THEN trx.TFS_REF_NO "
				+ "		ELSE 'N/A' 	END) txTfsLcRefNo, 	(CASE "
				+ "		WHEN trx.OTH_REF_NO IS NOT NULL THEN trx.OTH_REF_NO 		ELSE 'N/A' "
				+ "	END) txOthrExtRefNo, 	trx.MAX_TRX_AMOUNT txMaxTransAmtDeal, "
				+ "	trx.MAX_TRX_AMOUNT_CV txMaxTransAmtCcVal, 	trx.BAL_AMOUNT txBalAmtDeal, "
				+ "	trx.BAL_AMOUNT_CV txBalAmtDealCcVal, 	trx.ORIG_ST_DATE txOrgExpDate, "
				+ "	trx.ST_DATE txExpDate, 	trx.MAT_DATE txMatDate, 	(CASE "
				+ "		WHEN TRXDCR.CTRY_NAME IS NOT NULL THEN TRXDCR.CTRY_NAME 		ELSE 'N/A' "
				+ "	END) txDrctCtryRisk, 	(CASE "
				+ "		WHEN TRXICR.CTRY_NAME IS NOT NULL THEN TRXICR.CTRY_NAME 		ELSE 'N/A' "
				+ "	END) txInDrctCtryRisk, 	(CASE "
				+ "		WHEN TRXPRDCT.PRD_NAME IS NOT NULL THEN TRXPRDCT.PRD_NAME 		ELSE 'N/A' "
				+ "	END) txPrdctName, 	(CASE 		WHEN TRXSCTR.SCTR_NAME IS NOT NULL THEN TRXSCTR.SCTR_NAME "
				+ "		ELSE 'N/A' 	END) txSctrName, 	d.ORIG_ST_DATE dstrOrgExpDate, "
				+ "	d.ST_DATE dstrExpDate, 	d.MAT_DATE dstrMatDate, 	(CASE "
				+ "		WHEN d.COVER_TYPE = 0 THEN 'Comprehensive' "
				+ "		WHEN d.COVER_TYPE = 1 THEN 'Country / Cross Border' "
				+ "		WHEN d.COVER_TYPE = 2 THEN 'Customer / Commercial' 	END ) dstrRskCover, "
				+ "	d.IS_FUNDED dstrDistAs, 	d.DIST_PCNT dstrTotlDistPcnt, 	(CASE "
				+ "		WHEN ccy.CCY_CODE IS NOT NULL THEN ccy.CCY_CODE 		ELSE 'N/A' 	END) dstrCcy, "
				+ "	d.AMOUNT dstrAmtDistCcy, 	d.AMOUNT_CV dstrAmtDistCcValue, "
				+ "	d.BAL_AMOUNT dstrBalAmtDeal, 	d.BAL_AMOUNT_CV dstrBalAmtDealCcVal, "
				+ "	d.INS_PREM_AMT dstrFeeAmtDistCcy, 	d.INS_PREM_AMT_CNTRVAL dstrFeeAmtDistCcVal, "
				+ "	d.INS_SKIM_AMT dstrSkmAmtDistCcy, 	d.INS_SKIM_AMT_CNTRVAL dstrSkmAmtDistCcVal, 	( "
				+ "	SELECT 		EXPCB.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrCustExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCB.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrCustExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCB.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.PCP_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.pcp")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrPrntOffcExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCB.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
				+ "		EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ 	WHERE "
				+ "		DACB.CB_SYS_SEQ = d.PCP_SYS_SEQ 		AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.pcp")
				+ " 		AND DACB.IS_BLK_LMT = 1 " + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " ) dstrPrntOffcExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.DCR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.dcr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrDrctCtryExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.DCR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.dcr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrDrctCtryExpAmtDistCcVal, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.ICR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.icr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrInDrctCtryExpAmtDistCcy, 	( 	SELECT "
				+ "		EXPCTRY.NET_EXP_CV 	FROM 		CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CTRY expCTRY "
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CTRY daCTRY ON "
				+ "		EXPCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_DIST_CTRY_SYS_SEQ 	WHERE "
				+ "		DACTRY.CTRY_SYS_SEQ = d.ICR_SYS_SEQ 		AND DACTRY.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
				+ "		AND daCTRY.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.icr")
				+ " 		AND DACTRY.IS_BLK_LMT = 1 " + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " ) dstrInDrctCtryExpAmtDistCcVal, 	(CASE "
				+ "		WHEN FRSTUSER.USERNAME IS NOT NULL THEN FRSTUSER.USERNAME 		ELSE 'N/A' "
				+ "	END) dstrFrstAprvd, 	d.FIRST_APPR_DATE dstrFrstAprvdDate, 	(CASE "
				+ "		WHEN SCNDUSER.USERNAME IS NOT NULL THEN SCNDUSER.USERNAME 		ELSE 'N/A' "
				+ "	END) dstrScndAprvd FROM 	CORRRISKADMIN.TRX_DIST d ";
		return selectClause;
	}

	@Override
	public String JoinClause(DistributionAllDetailDtoClass modelObject) {
		String joinClause = "";
		joinClause = " JOIN CRSETUPADMIN.CB cb ON 	d.CP_SYS_SEQ = cb.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.SYSSTS sts ON 	d.SEC_STATUS = sts.STS_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CB cust ON 	d.CUST_SYS_SEQ = CUST.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CB pcp ON 	d.PCP_SYS_SEQ = pcp.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CTRY dcr ON 	d.DCR_SYS_SEQ = dcr.CTRY_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CTRY icr ON 	d.ICR_SYS_SEQ = icr.CTRY_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.SYSTSK tsk ON 	d.LSTACTNSTATUS = tsk.TSK_ID "
				+ "LEFT JOIN CRSETUPADMIN.CPTYPE cbtype ON 	cb.CPT_SYS_SEQ = CBTYPE.CPTYPE_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CCY ccy ON 	d.CCY_SYS_SEQ = ccy.CCY_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.USERS frstuser ON 	d.FIRST_APPR_USER_SYS_SEQ = FRSTUSER.USR_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.USERS scnduser ON 	d.SECND_APPR_USER_SYS_SEQ = SCNDUSER.USR_SYS_SEQ "
				+ "LEFT JOIN CORRRISKADMIN.TRX trx ON 	d.TRX_SYS_SEQ = trx.TRX_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CB trxcust ON 	trx.CUST_SYS_SEQ = TRXCUST.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.SYSSTS trxsts ON 	trx.SEC_STATUS = trxsts.STS_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CB trxcb ON 	trx.CP_SYS_SEQ = TRXCB.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.SITE trxsite ON 	trx.BR_SYS_SEQ = TRXSITE.SITE_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CPTYPE trxcbtype ON 	trxcb.CPT_SYS_SEQ = trxcbtype.CPTYPE_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CB trxpcp ON 	trx.PCP_SYS_SEQ = trxpcp.CB_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CTRY trxdcr ON 	trx.DCR_SYS_SEQ = trxdcr.CTRY_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.CTRY trxicr ON 	trx.ICR_SYS_SEQ = trxicr.CTRY_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.PRDCT trxprdct ON 	trx.PROD_SYS_SEQ = TRXPRDCT.PRD_SYS_SEQ "
				+ "LEFT JOIN CRSETUPADMIN.SCTR trxsctr ON 	trx.SCTR_SYS_SEQ = TRXSCTR.SCTR_SYS_SEQ ";
		return joinClause;
	}

	@Override
	public String whereClause(DistributionAllDetailDtoClass modelObject) {
		StringBuilder queryString = new StringBuilder("WHERE");
		if (!(modelObject.getDistType() == -1L)) {
			queryString.append(" d." + modelObject.getDistName() + " = " + modelObject.getDistType() + " AND");
		}

		if (!modelObject.getDistRefNoValue().equals("")) {
			if (modelObject.getDistRefNoOptions().equals("SW")) {
				queryString.append(" d." + modelObject.getDistRefNoName() + " LIKE ('" + modelObject.getDistRefNoValue()
						+ "%') AND");
			}
			if (modelObject.getDistRefNoOptions().equals("CT")) {
				queryString.append(" d." + modelObject.getDistRefNoName() + " LIKE ('%"
						+ modelObject.getDistRefNoValue() + "%') AND");
			}
			if (modelObject.getDistRefNoOptions().equals("ET")) {
				queryString.append(
						" d." + modelObject.getDistRefNoName() + "='" + modelObject.getDistRefNoValue() + "' AND");
			}
		}

		if (modelObject.getDistCbValue() != -1) {
			if (modelObject.getDistCbOptions().equals("SW")) {
				queryString.append(
						" d." + modelObject.getDistCbName() + " LIKE ('" + modelObject.getDistCbValue() + "%') AND");
			}
			if (modelObject.getDistCbOptions().equals("CT")) {
				queryString.append(
						" d." + modelObject.getDistCbName() + " LIKE ('%" + modelObject.getDistCbValue() + "%') AND");
			}
			if (modelObject.getDistCbOptions().equals("ET")) {
				queryString.append(" d." + modelObject.getDistCbName() + "=" + modelObject.getDistCbValue() + " AND");
			}
		}

		if (modelObject.getDistPcnt() != null) {
			if (modelObject.getDistPcntOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " <= " + modelObject.getDistPcnt() + " AND");
			}
			if (modelObject.getDistPcntOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " >= " + modelObject.getDistPcnt() + " AND");
			}
			if (modelObject.getDistPcntOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " BETWEEN " + modelObject.getDistPcnt()
						+ " AND " + modelObject.getDistPcnt2() + " AND");
			}
		}

		if (modelObject.getDistCustValue() != -1) {
			if (modelObject.getDistCustOptions().equals("SW")) {
				queryString.append(" TRXCUST." + modelObject.getDistCustName() + " LIKE ('"
						+ modelObject.getDistCustValue() + "%') AND");
			}
			if (modelObject.getDistCustOptions().equals("CT")) {
				queryString.append(" TRXCUST." + modelObject.getDistCustName() + " LIKE ('%"
						+ modelObject.getDistCustValue() + "%') AND");
			}
			if (modelObject.getDistCustOptions().equals("ET")) {
				queryString.append(
						" TRXCUST." + modelObject.getDistCustName() + "=" + modelObject.getDistCustValue() + " AND");
			}
		}

		if (modelObject.getMaxAmountCcyValue1() != null) {
			if (modelObject.getMaxAmountCcyOptions().equals("LTET")) {
				queryString.append(" trx." + modelObject.getMaxAmountCcyName() + " <= "
						+ modelObject.getMaxAmountCcyValue1() + " AND");
			}
			if (modelObject.getMaxAmountCcyOptions().equals("GTET")) {
				queryString.append(" trx." + modelObject.getMaxAmountCcyName() + " >= "
						+ modelObject.getMaxAmountCcyValue1() + " AND");
			}
			if (modelObject.getMaxAmountCcyOptions().equals("BW")) {
				queryString.append(" trx." + modelObject.getMaxAmountCcyName() + " BETWEEN "
						+ modelObject.getMaxAmountCcyValue1() + " AND " + modelObject.getMaxAmountCcyValue2() + " AND");
			}
		}

		if (modelObject.getMaxAmountExpValue1() != null) {
			if (modelObject.getMaxAmountExpOptions().equals("LTET")) {
				queryString.append(" trx." + modelObject.getMaxAmountExpName() + " <= "
						+ modelObject.getMaxAmountExpValue1() + " AND");
			}
			if (modelObject.getMaxAmountExpOptions().equals("GTET")) {
				queryString.append(" trx." + modelObject.getMaxAmountExpName() + " >= "
						+ modelObject.getMaxAmountExpValue1() + " AND");
			}
			if (modelObject.getMaxAmountExpOptions().equals("BW")) {
				queryString.append(" trx." + modelObject.getMaxAmountExpName() + " BETWEEN "
						+ modelObject.getMaxAmountExpValue1() + " AND " + modelObject.getMaxAmountExpValue2() + " AND");
			}
		}
		if (!modelObject.getExposuredateValue().equals("")) {
			if (modelObject.getExposuredateOptions().equals("LTET")) {
				queryString.append(" TRUNC(trx." + modelObject.getExposuredateName() + ") <= TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("GTET")) {
				queryString.append(" TRUNC(trx." + modelObject.getExposuredateName() + ") >= TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("ET")) {
				queryString.append(" TRUNC(trx." + modelObject.getExposuredateName() + ") = TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("BW")) {
				queryString.append(" TRUNC(trx." + modelObject.getExposuredateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getExposuredateValue2() + "','yyyy-mm-dd') AND");
			}

		}

		if (!modelObject.getMaturitydateValue1().equals("")) {
			if (modelObject.getMaturitydateOptions().equals("LTET")) {
				queryString.append(" TRUNC(trx." + modelObject.getMaturitydateName() + ") <= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("GTET")) {
				queryString.append(" TRUNC(trx." + modelObject.getMaturitydateName() + ") >= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("ET")) {
				queryString.append(" TRUNC(trx." + modelObject.getMaturitydateName() + ") = TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("BW")) {
				queryString.append(" TRUNC(trx." + modelObject.getMaturitydateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getMaturitydateValue2() + "','yyyy-mm-dd') AND");
			}

		}

		if (!(modelObject.getRiskCoverType() == -1)) {
			queryString.append(
					" d." + modelObject.getRiskCoverTypeName() + " = " + modelObject.getRiskCoverType() + " AND");
		}

		if (modelObject.getDistAmountCcyValue1() != null) {
			if (modelObject.getDistAmountCcyOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistAmountCcyName() + " <= "
						+ modelObject.getDistAmountCcyValue1() + " AND");
			}
			if (modelObject.getDistAmountCcyOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistAmountCcyName() + " >= "
						+ modelObject.getDistAmountCcyValue1() + " AND");
			}
			if (modelObject.getDistAmountCcyOptions().equals("BW")) {
				queryString.append(
						" d." + modelObject.getDistAmountCcyName() + " BETWEEN " + modelObject.getDistAmountCcyValue1()
								+ " AND " + modelObject.getDistAmountCcyValue2() + " AND");
			}
		}

		if (modelObject.getDistAmountExpValue1() != null) {
			if (modelObject.getDistAmountExpOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistAmountExpName() + " <= "
						+ modelObject.getDistAmountExpValue1() + " AND");
			}
			if (modelObject.getDistAmountExpOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistAmountExpName() + " >= "
						+ modelObject.getDistAmountExpValue1() + " AND");
			}
			if (modelObject.getDistAmountExpOptions().equals("BW")) {
				queryString.append(
						" d." + modelObject.getDistAmountExpName() + " BETWEEN " + modelObject.getDistAmountExpValue1()
								+ " AND " + modelObject.getDistAmountExpValue2() + " AND");
			}
		}

		if (modelObject.getDistFeeAmtValue1() != null) {
			if (modelObject.getDistFeeAmtOptions().equals("LTET")) {
				queryString.append(
						" d." + modelObject.getDistFeeAmtName() + " <= " + modelObject.getDistFeeAmtValue1() + " AND");
			}
			if (modelObject.getDistFeeAmtOptions().equals("GTET")) {
				queryString.append(
						" d." + modelObject.getDistFeeAmtName() + " >= " + modelObject.getDistFeeAmtValue1() + " AND");
			}
			if (modelObject.getDistFeeAmtOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistFeeAmtName() + " BETWEEN "
						+ modelObject.getDistFeeAmtValue1() + " AND " + modelObject.getDistFeeAmtValue2() + " AND");
			}
		}

		if (modelObject.getDistSkimAmtValue1() != null) {
			if (modelObject.getDistSkimAmtOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " <= "
						+ modelObject.getDistSkimAmtValue1() + " AND");
			}
			if (modelObject.getDistSkimAmtOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " >= "
						+ modelObject.getDistSkimAmtValue1() + " AND");
			}
			if (modelObject.getDistSkimAmtOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " BETWEEN "
						+ modelObject.getDistSkimAmtValue1() + " AND " + modelObject.getDistSkimAmtValue2() + " AND");
			}
		}

		if (modelObject.getDistCustExpAmtValue1() != null) {
			if (modelObject.getDistCustExpAmtOptions().equals("LTET")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " <= " + modelObject.getDistCustExpAmtValue1()
						+ " AND");
			}
			if (modelObject.getDistCustExpAmtOptions().equals("GTET")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " >= "
						+ modelObject.getDistCustExpAmtValue1() + " AND");
			}
			if (modelObject.getDistCustExpAmtOptions().equals("BW")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " BETWEEN "
						+ modelObject.getDistCustExpAmtValue1() + " AND " + modelObject.getDistCustExpAmtValue2()
						+ " AND");
			}
		}

		if (!(modelObject.getDistActionType() == -1L)) {
			queryString
					.append(" d." + modelObject.getDistActionName() + " = " + modelObject.getDistActionType() + " AND");
		}

		if (!modelObject.getDistLstActdateValue1().equals("")) {
			if (modelObject.getDistLstActdateOptions().equals("LTET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ")FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) <= TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("GTET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ")FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) >= TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("ET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ") FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) = TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("BW")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ") FROM CORRRISKADMIN.TRX_LOG l "
								+ "WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) BETWEEN TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
								+ modelObject.getDistLstActdateValue2() + "','yyyy-mm-dd') AND");
			}

		}
		String whereClause = queryString.toString();
		return whereClause;
	}

	public String whereClausePB(DistributionAllDetailDtoClass modelObject) {
		StringBuilder queryString = new StringBuilder("WHERE");
		if (!(modelObject.getDistType() == -1L)) {
			queryString.append(" d." + modelObject.getDistName() + " = " + modelObject.getDistType() + " AND");
		}

		if (!modelObject.getDistRefNoValue().equals("")) {
			if (modelObject.getDistRefNoOptions().equals("SW")) {
				queryString.append(" d." + modelObject.getDistRefNoName() + " LIKE ('" + modelObject.getDistRefNoValue()
						+ "%') AND");
			}
			if (modelObject.getDistRefNoOptions().equals("CT")) {
				queryString.append(" d." + modelObject.getDistRefNoName() + " LIKE ('%"
						+ modelObject.getDistRefNoValue() + "%') AND");
			}
			if (modelObject.getDistRefNoOptions().equals("ET")) {
				queryString.append(
						" d." + modelObject.getDistRefNoName() + "='" + modelObject.getDistRefNoValue() + "' AND");
			}
		}

		if (modelObject.getDistCbValue() != -1) {
			if (modelObject.getDistCbOptions().equals("SW")) {
				queryString.append(
						" d." + modelObject.getDistCbName() + " LIKE ('" + modelObject.getDistCbValue() + "%') AND");
			}
			if (modelObject.getDistCbOptions().equals("CT")) {
				queryString.append(
						" d." + modelObject.getDistCbName() + " LIKE ('%" + modelObject.getDistCbValue() + "%') AND");
			}
			if (modelObject.getDistCbOptions().equals("ET")) {
				queryString.append(" d." + modelObject.getDistCbName() + "=" + modelObject.getDistCbValue() + " AND");
			}
		}

		if (modelObject.getDistPcnt() != null) {
			if (modelObject.getDistPcntOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " <= " + modelObject.getDistPcnt() + " AND");
			}
			if (modelObject.getDistPcntOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " >= " + modelObject.getDistPcnt() + " AND");
			}

			if (modelObject.getDistPcntOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistPcntName() + " BETWEEN " + modelObject.getDistPcnt()
						+ " AND " + modelObject.getDistPcnt2() + " AND");
			}
		}

		if (modelObject.getDistCustValue() != -1) {
			if (modelObject.getDistCustOptions().equals("SW")) {
				queryString.append(" TRXCUST." + modelObject.getDistCustName() + " LIKE ('"
						+ modelObject.getDistCustValue() + "%') AND");
			}
			if (modelObject.getDistCustOptions().equals("CT")) {
				queryString.append(" TRXCUST." + modelObject.getDistCustName() + " LIKE ('%"
						+ modelObject.getDistCustValue() + "%') AND");
			}
			if (modelObject.getDistCustOptions().equals("ET")) {
				queryString.append(
						" TRXCUST." + modelObject.getDistCustName() + "=" + modelObject.getDistCustValue() + " AND");
			}
		}

		if (modelObject.getMaxAmountCcyValue1() != null) {
			if (modelObject.getMaxAmountCcyOptions().equals("LTET")) {
				queryString.append(" pb." + modelObject.getMaxAmountCcyName() + " <= "
						+ modelObject.getMaxAmountCcyValue1() + " AND");
			}
			if (modelObject.getMaxAmountCcyOptions().equals("GTET")) {
				queryString.append(" pb." + modelObject.getMaxAmountCcyName() + " >= "
						+ modelObject.getMaxAmountCcyValue1() + " AND");
			}
			if (modelObject.getMaxAmountCcyOptions().equals("BW")) {
				queryString.append(" pb." + modelObject.getMaxAmountCcyName() + " BETWEEN "
						+ modelObject.getMaxAmountCcyValue1() + " AND " + modelObject.getMaxAmountCcyValue2() + " AND");
			}
		}

		if (modelObject.getMaxAmountExpValue1() != null) {
			if (modelObject.getMaxAmountExpOptions().equals("LTET")) {
				queryString.append(" pb." + modelObject.getMaxAmountExpName() + " <= "
						+ modelObject.getMaxAmountExpValue1() + " AND");
			}
			if (modelObject.getMaxAmountExpOptions().equals("GTET")) {
				queryString.append(" pb." + modelObject.getMaxAmountExpName() + " >= "
						+ modelObject.getMaxAmountExpValue1() + " AND");
			}
			if (modelObject.getMaxAmountExpOptions().equals("BW")) {
				queryString.append(" pb." + modelObject.getMaxAmountExpName() + " BETWEEN "
						+ modelObject.getMaxAmountExpValue1() + " AND " + modelObject.getMaxAmountExpValue2() + " AND");
			}
		}
		if (!modelObject.getExposuredateValue().equals("")) {
			if (modelObject.getExposuredateOptions().equals("LTET")) {
				queryString.append(" TRUNC(pb." + modelObject.getExposuredateName() + ") <= TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("GTET")) {
				queryString.append(" TRUNC(pb." + modelObject.getExposuredateName() + ") >= TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("ET")) {
				queryString.append(" TRUNC(pb." + modelObject.getExposuredateName() + ") = TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getExposuredateOptions().equals("BW")) {
				queryString.append(" TRUNC(pb." + modelObject.getExposuredateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getExposuredateValue() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getExposuredateValue2() + "','yyyy-mm-dd') AND");
			}

		}

		if (!modelObject.getMaturitydateValue1().equals("")) {
			if (modelObject.getMaturitydateOptions().equals("LTET")) {
				queryString.append(" TRUNC(pb." + modelObject.getMaturitydateName() + ") <= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("GTET")) {
				queryString.append(" TRUNC(pb." + modelObject.getMaturitydateName() + ") >= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("ET")) {
				queryString.append(" TRUNC(pb." + modelObject.getMaturitydateName() + ") = TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getMaturitydateOptions().equals("BW")) {
				queryString.append(" TRUNC(pb." + modelObject.getMaturitydateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getMaturitydateValue2() + "','yyyy-mm-dd') AND");
			}

		}

		if (!(modelObject.getRiskCoverType() == -1)) {
			queryString.append(
					" d." + modelObject.getRiskCoverTypeName() + " = " + modelObject.getRiskCoverType() + " AND");
		}

		if (modelObject.getDistAmountCcyValue1() != null) {
			if (modelObject.getDistAmountCcyOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistAmountCcyName() + " <= "
						+ modelObject.getDistAmountCcyValue1() + " AND");
			}
			if (modelObject.getDistAmountCcyOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistAmountCcyName() + " >= "
						+ modelObject.getDistAmountCcyValue1() + " AND");
			}
			if (modelObject.getDistAmountCcyOptions().equals("BW")) {
				queryString.append(
						" d." + modelObject.getDistAmountCcyName() + " BETWEEN " + modelObject.getDistAmountCcyValue1()
								+ " AND " + modelObject.getDistAmountCcyValue2() + " AND");
			}
		}

		if (modelObject.getDistAmountExpValue1() != null) {
			if (modelObject.getDistAmountExpOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistAmountExpName() + " <= "
						+ modelObject.getDistAmountExpValue1() + " AND");
			}
			if (modelObject.getDistAmountExpOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistAmountExpName() + " >= "
						+ modelObject.getDistAmountExpValue1() + " AND");
			}
			if (modelObject.getDistAmountExpOptions().equals("BW")) {
				queryString.append(
						" d." + modelObject.getDistAmountExpName() + " BETWEEN " + modelObject.getDistAmountExpValue1()
								+ " AND " + modelObject.getDistAmountExpValue2() + " AND");
			}
		}

		if (modelObject.getDistFeeAmtValue1() != null) {
			if (modelObject.getDistFeeAmtOptions().equals("LTET")) {
				queryString.append(
						" d." + modelObject.getDistFeeAmtName() + " <= " + modelObject.getDistFeeAmtValue1() + " AND");
			}
			if (modelObject.getDistFeeAmtOptions().equals("GTET")) {
				queryString.append(
						" d." + modelObject.getDistFeeAmtName() + " >= " + modelObject.getDistFeeAmtValue1() + " AND");
			}
			if (modelObject.getDistFeeAmtOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistFeeAmtName() + " BETWEEN "
						+ modelObject.getDistFeeAmtValue1() + " AND " + modelObject.getDistFeeAmtValue2() + " AND");
			}
		}

		if (modelObject.getDistSkimAmtValue1() != null) {
			if (modelObject.getDistSkimAmtOptions().equals("LTET")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " <= "
						+ modelObject.getDistSkimAmtValue1() + " AND");
			}
			if (modelObject.getDistSkimAmtOptions().equals("GTET")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " >= "
						+ modelObject.getDistSkimAmtValue1() + " AND");
			}
			if (modelObject.getDistSkimAmtOptions().equals("BW")) {
				queryString.append(" d." + modelObject.getDistSkimAmtName() + " BETWEEN "
						+ modelObject.getDistSkimAmtValue1() + " AND " + modelObject.getDistSkimAmtValue2() + " AND");
			}
		}
		if (modelObject.getDistCustExpAmtValue1() != null) {
			if (modelObject.getDistCustExpAmtOptions().equals("LTET")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " <= " + modelObject.getDistCustExpAmtValue1()
						+ " AND");
			}
			if (modelObject.getDistCustExpAmtOptions().equals("GTET")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " >= "
						+ modelObject.getDistCustExpAmtValue1() + " AND");
			}
			if (modelObject.getDistCustExpAmtOptions().equals("BW")) {
				queryString.append(" (SELECT EXPCB." + modelObject.getDistCustExpAmtName() + " FROM "
						+ "			CORRRISKADMIN.DL_APP_TRX_DIST_EXP_CB expcb "
						+ "		JOIN CORRRISKADMIN.DL_APP_TRX_DIST_CB dacb ON "
						+ "			EXPCB.DL_APP_TRX_DIST_CB_SYS_SEQ = dacb.DL_APP_TRX_DIST_CB_SYS_SEQ "
						+ "		WHERE DACB.CB_SYS_SEQ = d.CUST_SYS_SEQ "
						+ "			AND DACB.DL_SYS_SEQ = d.TRX_DIST_SYS_SEQ "
						+ "			AND dacb.ACTR_TYPE_SYS_SEQ = "+env.getProperty("actor.cust")+" AND DACB.IS_BLK_LMT = 1 "
						+ "			AND EXPCB.LMT_TYPE_SYS_SEQ = "+env.getProperty("limit.tradeFinanceFacilityNetCb")+" )" + " BETWEEN "
						+ modelObject.getDistCustExpAmtValue1() + " AND " + modelObject.getDistCustExpAmtValue2()
						+ " AND");
			}
		}
		
		
		if (!(modelObject.getDistActionType() == -1L)) {
			queryString
					.append(" d." + modelObject.getDistActionName() + " = " + modelObject.getDistActionType() + " AND");
		}

		if (!modelObject.getDistLstActdateValue1().equals("")) {

			if (modelObject.getDistLstActdateOptions().equals("LTET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ")FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) <= TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("GTET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ")FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) >= TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("ET")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ") FROM CORRRISKADMIN.TRX_LOG l "
								+ " WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) = TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND");
			}
			if (modelObject.getDistLstActdateOptions().equals("BW")) {
				queryString.append(
						" (SELECT max(l." + modelObject.getDistLstActdateName() + ") FROM CORRRISKADMIN.TRX_LOG l "
								+ "WHERE l.TRX_LOG_REC_ID = d.TRX_DIST_SYS_SEQ) BETWEEN TO_DATE('"
								+ modelObject.getDistLstActdateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
								+ modelObject.getDistLstActdateValue2() + "','yyyy-mm-dd') AND");
			}

		}
		String whereClause = queryString.toString();
		return whereClause;
	}

	@Override
	public boolean exportReport(DistributionAllDetailDtoClass modelObject, String sql) {
		boolean bResult = true;
		List<DistributionAllDetailDBClass> model = jdbcTemplate.query(sql,
				new BeanPropertyRowMapper(DistributionAllDetailDBClass.class));
		if (model.isEmpty()) {
			emptyReportHandler(modelObject);
			bResult = false;
			return bResult;
		}
		System.out.println("queryString: " + sql);
		System.out.println("pppppppppp " + model.get(0).distType);
		Map<String, Object> parameters = new HashMap();
		parameters.put("ReportTitle", "Distribution All Detail Report");
		parameters.put("User", modelObject.getCurentUserName());
		parameters.put("Site", modelObject.getCurrentSiteCode());
		if (modelObject.getReportOutput().equals("pdf")) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/operations/Distribution/DistributionAllDetail/DistributionAllDetailReport.jrxml");

			} catch (Throwable e) {
				e.printStackTrace();
			}
		} else if ((modelObject.getReportOutput().equals("xls"))) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/operations/Distribution/DistributionAllDetail/DistributionAllDetailReport.jrxml");
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return bResult;
	}

	@Override
	public boolean databaseEntry(DistributionAllDetailDtoClass modelObject) {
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

	public boolean emptyReportHandler(DistributionAllDetailDtoClass modelObject) {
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
