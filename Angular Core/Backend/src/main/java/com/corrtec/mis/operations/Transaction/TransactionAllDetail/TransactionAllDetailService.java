package com.corrtec.mis.operations.Transaction.TransactionAllDetail;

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

import com.corrtec.core.configuration.params.sysParams.SysParamsDetailDto;
import com.corrtec.core.configuration.params.sysParams.SysParamsMapper;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsRepository;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.mis.common.CommonQueryMaker;
import org.springframework.core.env.Environment;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.common.ReportEntry.ReportEntryRepository;

@Service
public class TransactionAllDetailService extends CommonQueryMaker<TransactionAllDetailDto> {

	JdbcTemplate jdbcTemplate;
	ReportExporter reportExporter;
	ReportEntryRepository reportEntryRepository;

	@Autowired
	private Environment env;

	@Autowired
	private MessageSource messageSource;
	
	@Autowired
	SysParamsService sysParamsService;
	
	@Autowired
	SysParamsMapper sysParamsMapper;

	@Autowired
	public TransactionAllDetailService(JdbcTemplate jdbcTemplate, ReportExporter reportExporter,
			ReportEntryRepository reportEntryRepository) {
		this.jdbcTemplate = jdbcTemplate;
		this.reportExporter = reportExporter;
		this.reportEntryRepository = reportEntryRepository;
	}

	@Override
	public String selectClause() {

		String selectClause = "";

		selectClause = "SELECT" + "	t.TRX_SYS_SEQ systemRefNoName," + "	sts.STS_DESC status," + "	(CASE"
				+ "		WHEN t.IS_BID_DEAL = 1 THEN 'BID'" + "		ELSE 'CREDIT'" + "	END) bidCredit," + "	(CASE"
				+ "		WHEN t.IS_REFR_REQ = 1 THEN 'Yes'" + "		ELSE 'No'" + "	END) referredRequired," + "	(CASE"
				+ "		WHEN t.IS_APPR_STP = 1 THEN 'Yes'" + "		ELSE 'No'" + "	END) dealApprovedUnderUolStp,"
				+ "	'N/A' oneOffDeal," + "	(" + "	SELECT" + "		COUNT(*)" + "	FROM"
				+ "		CORRRISKADMIN.TRX_AMD trxamd" + "	WHERE"
				+ "		TRXAMD.TRX_SYS_SEQ = t.TRX_SYS_SEQ) ammendmendsInProcess," + "	(" + "	SELECT"
				+ "		COUNT(*)" + "	FROM" + "		CORRRISKADMIN.TRX_AMD trxamd" + "	WHERE"
				+ "		TRXAMD.TRX_SYS_SEQ = t.TRX_SYS_SEQ) transactionHistory," + "	(CASE"
				+ "		WHEN cu.CU_CODE IS NOT NULL THEN cu.CU_CODE" + "		ELSE 'N/A'"
				+ "	END) controllingUnitName," + "	(CASE" + "		WHEN site.SITE_CODE IS NOT NULL THEN site.SITE_CODE"
				+ "		ELSE 'N/A'" + "	END) bookingBranchName," + "	(CASE"
				+ "		WHEN t.CONTR_REF_NO IS NOT NULL THEN t.CONTR_REF_NO" + "		ELSE 'N/A'"
				+ "	END) contractRefNo," + " (CASE WHEN PRDCT.PRD_CATGRY = 1 THEN 'FUNDED' ELSE 'UNFUNDED' END) As productCategory," + "	(CASE"
				+ "		WHEN t.OTH_REF_NO IS NOT NULL THEN t.OTH_REF_NO" + "		ELSE 'N/A'" + "	END) otherRefNo,"
				+ "	(CASE" + "		WHEN cb.CBCODE IS NOT NULL THEN cb.CBCODE" + "		ELSE 'N/A'"
				+ "	END) counterpartyCode," + "	(CASE" + "		WHEN cb.CBNAME IS NOT NULL THEN cb.CBNAME"
				+ "		ELSE 'N/A'" + "	END) counterpartyName," + "	t.CP_BRANCH_NAME counterpartyBranchName,"
				+ "	(CASE" + "		WHEN CUST.CBCODE IS NOT NULL THEN CUST.CBCODE" + "		ELSE 'N/A'"
				+ "	END) customerCode," + "	(CASE" + "		WHEN cust.CBNAME IS NOT NULL THEN cust.CBNAME"
				+ "		ELSE 'N/A'" + "	END) customerName," + "	(CASE"
				+ "		WHEN CUSTUCR.UCR_CODE IS NOT NULL THEN CUSTUCR.UCR_CODE" + "		ELSE 'N/A'"
				+ "	END) customerRiskRatingIG," + "	(CASE"
				+ "		WHEN CBTYPE.CPTYPE_NAME IS NOT NULL THEN CBTYPE.CPTYPE_NAME" + "		ELSE 'N/A'"
				+ "	END) counterPartyType," + "	PCP.CBCODE parentOfficeCode," + "	PCP.CBNAME parentOfficeName,"
				+ "	pcpucr.UCR_CODE parentOfficeRiskRatingIG," + "	PCPTYPE.CPTYPE_CODE parentOfficeCounterParty,"
				+ "	t.INCDNT_DL_INDCTR incidentialDeal," + "	(CASE"
				+ "		WHEN dcr.CTRY_NAME IS NOT NULL THEN dcr.CTRY_NAME" + "		ELSE 'N/A'" + "	END) dcrName,"
				+ "	(CASE" + "		WHEN DCRRGN.REGN_NAME IS NOT NULL THEN DCRRGN.REGN_NAME" + "		ELSE 'N/A'"
				+ "	END) dcrRegion," + "	(CASE" + "		WHEN DCRUCR.UCR_CODE IS NOT NULL THEN DCRUCR.UCR_CODE"
				+ "		ELSE 'N/A'" + "	END) dcrRiskRatingIG," + "	(CASE"
				+ "		WHEN icr.CTRY_NAME IS NOT NULL THEN icr.CTRY_NAME" + "		ELSE 'N/A'" + "	END) icrName,"
				+ "	(CASE" + "		WHEN ICRRGN.REGN_NAME IS NOT NULL THEN ICRRGN.REGN_NAME" + "		ELSE 'N/A'"
				+ "	END) icrRegion," + "	(CASE" + "		WHEN ICRUCR.UCR_CODE IS NOT NULL THEN ICRUCR.UCR_CODE"
				+ "		ELSE 'N/A'" + "	END) icrRiskRatingIG," + "	(CASE"
				+ "		WHEN PRDCT.PRD_NAME IS NOT NULL THEN PRDCT.PRD_NAME" + "		ELSE 'N/A'"
				+ "	END) productName," + "	t.ORIG_ST_DATE originalExposureDate," + "	t.ST_DATE exposureDate,"
				+ "	t.VALUE_DATE valueDate," + "	t.EXP_DATE lcExpiryDate,"
				+ "	t.LAST_SHIP_DATE latestShipmentDate," + "	t.DEFF_PY_DAYS tenorPeriod,"
				+ "	(CASE WHEN t.DOC_DAYS IS NOT NULL THEN t.DOC_DAYS ELSE 0 END) documentationDays,"
				+ "	t.MAT_DATE maturityDate," + "	t.DEFF_PY_DAYS dealTenor," + "	(" + "	SELECT"
				+ "		TRXLOG.TRX_LOG_ACT_DT_TM" + "	FROM" + "		CORRRISKADMIN.TRX_LOG trxlog" + "	WHERE"
				+ "		TRXLOG.TRX_LOG_REC_ID = t.TRX_SYS_SEQ"
				+ "		AND TRXLOG.TRX_LOG_TSK_ID = 710) finalPaymentDate,"
				+ "	(CASE WHEN t.AUTO_LQDT_DAYS IS NOT NULL THEN t.AUTO_LQDT_DAYS ELSE 0 END) autoLiquidateAfter,"
				+ "	(CASE" + "		WHEN t.IS_OPEN_END = 1 THEN 'Yes'" + "		ELSE 'No'" + "	END) openEndedTenor,"
				+ "	(" + "	SELECT" + "		COUNT(*)" + "	FROM" + "		corrriskadmin.MTRTY_SCH sch" + "	WHERE"
				+ "		sch.TRX_SYS_SEQ = t.TRX_SYS_SEQ) maturityScheduleCreated," + "	(CASE"
				+ "		WHEN ccy.CCY_CODE IS NOT NULL THEN ccy.CCY_CODE" + "		ELSE 'N/A'" + "	END) ccyCode,"
				+ "	t.AMOUNT transcationAmount," + "	t.MAX_TRX_AMOUNT maxTrxAmountinTransCcy,"
				+ "	t.MAX_TRX_AMOUNT_CV maxTrxAmountCVinUSD," + "	t.PREV_BAL_AMOUNT prvsTransBalAmountTransCCY,"
				+ "	t.PREV_BAL_AMOUNT_CV prvsTransBalAmountCVUSD," + "	t.BAL_AMOUNT transBalanceAmountinTransCCY,"
				+ "	t.BAL_AMOUNT_CV transBalanceAmountCVinUSD," + "	(" + "	SELECT" + "		EXPCB.GROSS_EXP"
				+ "	FROM" + "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb"
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.cust") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCb") + " )" + "	custGrossExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		EXPCB.GROSS_EXP_CV" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.cust") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCb") + " )" + "		custGrossExpAmountCV," + "	("
				+ "	SELECT" + "		EXPCB.NET_EXP" + "	FROM" + "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb"
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.cust") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " )" + "		custNetExpAmountTransCCY," + "	("
				+ "	SELECT" + "		EXPCB.NET_EXP_CV" + "	FROM" + "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb"
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.cust") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " )" + "		custNetExpAmountCV," + "	("
				+ "	SELECT" + "		EXPCB.GROSS_EXP" + "	FROM" + "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb"
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.PCP_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.pcp") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCb") + " )" + "		prntOfcGrossExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		EXPCB.GROSS_EXP_CV" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.PCP_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.pcp") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCb") + " )" + "		prntOfcGrossExpAmountCV,"
				+ "	(" + "	SELECT" + "		EXPCB.NET_EXP" + "	FROM" + "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb"
				+ "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.PCP_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.pcp") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " )" + "		prntOfcNetExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		EXPCB.NET_EXP_CV" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
				+ "		expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + "	WHERE"
				+ "		DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACB.CB_SYS_SEQ = T.PCP_SYS_SEQ"
				+ "		AND DACB.IS_BLK_LMT = 1" + "		AND dacb.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.pcp") + "		AND EXPCB.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCb") + " )" + "		prntOfcNetExpAmountCV," + "	("
				+ "	SELECT" + "		(EXPCTRY.GROSS_EXP)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.DCR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.dcr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCtry") + " )" + "		dcrGrossExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		(EXPCTRY.GROSS_EXP_CV)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.DCR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.dcr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCtry") + " )" + "		dcrGrossExpAmountCV," + "	("
				+ "	SELECT" + "		(EXPCTRY.NET_EXP)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.DCR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.dcr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + "		dcrNetExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		(EXPCTRY.NET_EXP_CV)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.DCR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.dcr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + "		dcrNetExpAmountCV," + "	("
				+ "	SELECT" + "		(EXPCTRY.GROSS_EXP)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.ICR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.icr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCtry") + " )" + "		icrGrossExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		(EXPCTRY.GROSS_EXP_CV)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.ICR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.icr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityGrossCtry") + " )" + "		icrGrossExpAmountCV," + "	("
				+ "	SELECT" + "		(EXPCTRY.NET_EXP)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.ICR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.icr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + "		icrNetExpAmountTransCCY,"
				+ "	(" + "	SELECT" + "		(EXPCTRY.NET_EXP_CV)" + "	FROM"
				+ "		CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expCTRY" + "	JOIN CORRRISKADMIN.DL_APP_TRX_CTRY daCTRY ON"
				+ "		expCTRY.DL_APP_TRX_CTRY_SYS_SEQ = daCTRY.DL_APP_TRX_CTRY_SYS_SEQ" + "	WHERE"
				+ "		DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND DACTRY.CTRY_SYS_SEQ = T.ICR_SYS_SEQ"
				+ "		AND DACTRY.IS_BLK_LMT = 1" + "		AND daCTRY.ACTR_TYPE_SYS_SEQ = "
				+ env.getProperty("actor.icr") + "		AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
				+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + "		icrNetExpAmountCV," + "	("
				+ "	SELECT" + "		SYSPARAM.BASE_CCY" + "	FROM" + "		CRSETUPADMIN.SYSPARAMS sysparam"
				+ "	WHERE" + "		SYSPARAM.SYS_PARAM_SEQ = 1) systemBaseCcy," + "	t.AMOUNT_CV trxamountCVinUsd,"
				+ "	t.TOLRNCEAMT toleranceAmountinTransCCY," + "	t.TOLRNCEAMTCV toleranceAmountCVinUSD,"
				+ "	t.FEE_AMT feeAmountinUSD," + "	t.ANULIZE_FEE_BPA annualizedFeeBPPS,"
				+ "	t.ANULIZE_FEE_CNTRVAL annualizedFeeAmountinUSD,"
				+ "	t.TOTAL_GROS_MRGN grossTotalMarginAmountinUSD," + "	t.TOTAL_NET_MRGN netTotalMarginAmountinUSD,"
				+ "	(" + "	SELECT" + "		SUM(CLTRL.EFF_CLTRL_AMOUNT)" + "	FROM"
				+ "		CORRRISKADMIN.TRX_CLTRL cltrl" + "	WHERE"
				+ "		CLTRL.TRX_SYS_SEQ = t.TRX_SYS_SEQ) applCltrlAmountTrancCCY," + "	(" + "	SELECT"
				+ "		SUM(CLTRL.EFF_CLTRL_AMOUNT_CV)" + "	FROM" + "		CORRRISKADMIN.TRX_CLTRL cltrl" + "	WHERE"
				+ "		CLTRL.TRX_SYS_SEQ = t.TRX_SYS_SEQ) applCltrlAmountCVUSD," + "	(" + "	SELECT"
				+ "		SUM(CLTRL.EFF_CLTRL_AMOUNT)" + "	FROM" + "		CORRRISKADMIN.TRX_CLTRL cltrl" + "	WHERE"
				+ "		CLTRL.TRX_SYS_SEQ = t.TRX_SYS_SEQ) effCltrlAmountTrancCCY," + "	(" + "	SELECT"
				+ "		SUM(CLTRL.EFF_CLTRL_AMOUNT_CV)" + "	FROM" + "		CORRRISKADMIN.TRX_CLTRL cltrl" + "	WHERE"
				+ "		CLTRL.TRX_SYS_SEQ = t.TRX_SYS_SEQ) effCltrlAmountCVUSD," + "	(" + "	SELECT"
				+ "		COUNT(*)" + "	FROM" + "		CORRRISKADMIN.TRX_DIST dist" + "	WHERE"
				+ "		DIST.TRX_SYS_SEQ = t.TRX_SYS_SEQ) distibutionsWithThisDeal," + "	(" + "	SELECT"
				+ "		COUNT(*)" + "	FROM" + "		CORRRISKADMIN.PRTIAL_PYMENT pp" + "	WHERE"
				+ "		pp.TRX_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND t.SEC_STATUS != 710 ) paymentsInProcess," + "	("
				+ "	SELECT" + "		COUNT(*)" + "	FROM" + "		CORRRISKADMIN.PRTIAL_PYMENT pp" + "	WHERE"
				+ "		TRX_SYS_SEQ = t.TRX_SYS_SEQ" + "		AND STATUS = 260) approvedAndPostedPayments,"
				+ "	(CASE" + "		WHEN GDS.GDS_NAME IS NOT NULL THEN GDS.GDS_NAME" + "		ELSE 'N/A'"
				+ "	END) goodsCommodityName," + "	(CASE" + "		WHEN SCTR.SCTR_NAME IS NOT NULL THEN SCTR.SCTR_NAME"
				+ "		ELSE 'N/A'" + "	END) sectorDeskName," + "	(CASE"
				+ "		WHEN APP.APP_NAME IS NOT NULL THEN APP.APP_NAME" + "		ELSE 'N/A'" + "	END) applicantName,"
				+ "	(CASE" + "		WHEN BENE.BENE_NAME IS NOT NULL THEN BENE.BENE_NAME" + "		ELSE 'N/A'"
				+ "	END) beneficiaryName," + "	BENECTRY.CTRY_NAME beneficiaryHOCountry," + "	(CASE"
				+ "		WHEN CTTYPE.CTTYPE_NAME IS NOT NULL THEN CTTYPE.CTTYPE_NAME" + "		ELSE 'N/A'"
				+ "	END) clientType," + "	(CASE" + "		WHEN ADVBNK.CBNAME IS NOT NULL THEN ADVBNK.CBNAME"
				+ "		ELSE 'N/A'" + "	END) advisingBank," + "	(CASE"
				+ "		WHEN LGD.LGD_NAME IS NOT NULL THEN LGD.LGD_NAME" + "		ELSE 'N/A'" + "	END) lgdCode,"
				+ "	t.APP_VAL_DATE validityOfApprovalDate";
		return selectClause;

	}

	@Override
	public String JoinClause(TransactionAllDetailDto modelObject) {
		String joinClause = "";
		joinClause = " FROM CORRRISKADMIN.TRX t" + " JOIN CRSETUPADMIN.CTRY dcr ON"
				+ " t.DCR_SYS_SEQ = dcr.CTRY_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.CTRY icr ON"
				+ " t.ICR_SYS_SEQ = icr.CTRY_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.CTRY icr2 ON"
				+ " t.ICR2_SYS_SEQ = icr2.CTRY_SYS_SEQ" + " JOIN CRSETUPADMIN.REGN dcrrgn ON"
				+ " dcr.REGN_SYS_SEQ = dcrrgn.REGN_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.REGN icrrgn ON"
				+ " icr.REGN_SYS_SEQ = icrrgn.REGN_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.REGN icr2rgn ON"
				+ " icr2.REGN_SYS_SEQ = icr2rgn.REGN_SYS_SEQ" + " JOIN CRSETUPADMIN.SITE site ON"
				+ " t.BR_SYS_SEQ = site.SITE_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.SCTR sctr ON"
				+ " t.SCTR_SYS_SEQ = SCTR.SCTR_SYS_SEQ" + " JOIN CRSETUPADMIN.CB cb ON"
				+ " t.CP_SYS_SEQ = cb.CB_SYS_SEQ" + " JOIN CRSETUPADMIN.CB cust ON"
				+ " t.CUST_SYS_SEQ = cust.CB_SYS_SEQ" + " JOIN CRSETUPADMIN.PRDCT prdct ON"
				+ " t.PROD_SYS_SEQ = PRDCT.PRD_SYS_SEQ" + " JOIN CRSETUPADMIN.PRODTYPE prodtype ON"
				+ " PRDCT.PRODTYPE_SYS_SEQ = PRODTYPE.PRODTYPE_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.CPTYPE cbtype ON"
				+ " cb.CPT_SYS_SEQ = cbtype.CPTYPE_SYS_SEQ" + " JOIN CRSETUPADMIN.CCY ccy ON"
				+ " t.CCY_SYS_SEQ = ccy.CCY_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.BENE bene ON"
				+ " t.BENE_SYS_SEQ = bene.BENE_SYS_SEQ" + " LEFT JOIN CRSETUPADMIN.CTRY benectry ON"
				+ " BENE.CTRY_SYS_SEQ = BENECTRY.CTRY_SYS_SEQ" + " JOIN CRSETUPADMIN.SYSSTS sts ON"
				+ " t.SEC_STATUS = sts.STS_SYS_SEQ" + " JOIN CRSETUPADMIN.CU cu ON" + " t.CU_SYS_SEQ = cu.CU_SYS_SEQ"
				+ " JOIN CRSETUPADMIN.UCR custucr ON" + " CUST.UCR_SYS_SEQ = CUSTUCR.UCR_SYS_SEQ"
				+ " JOIN CRSETUPADMIN.UCR dcrucr ON" + " dcr.UCR_SYS_SEQ = DCRUCR.UCR_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.UCR icrucr ON" + " icr.UCR_SYS_SEQ = ICRUCR.UCR_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.GOODS gds ON" + " t.GDS_SYS_SEQ = gds.GDS_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.APP app ON" + " t.APPL_SYS_SEQ = app.APP_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.CB advbnk ON" + " t.ADV_CB_SYS_SEQ = ADVBNK.CB_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.CTTYPE cttype ON" + " t.CTTYPE_SYS_SEQ = CTTYPE.CTTYPE_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.LGD lgd ON" + " t.LGD_SYS_SEQ = lgd.LGD_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.CB pcp ON" + " t.PCP_SYS_SEQ = cb.CB_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.CPTYPE pcptype ON" + " PCP.CPT_SYS_SEQ = PCPTYPE.CPTYPE_SYS_SEQ"
				+ " LEFT JOIN CRSETUPADMIN.UCR pcpucr ON" + " pcp.UCR_SYS_SEQ = PCPUCR.UCR_SYS_SEQ";

		return joinClause;
	}

	@Override
	public String whereClause(TransactionAllDetailDto modelObject) {

		StringBuilder queryString = new StringBuilder("WHERE");

		if (!modelObject.getContractRefNoValue().equals("")) {
			if (modelObject.getContractRefNoOptions().equals("SW")) {
				queryString.append(" t." + modelObject.getContractRefNoName() + " LIKE ('"
						+ modelObject.getContractRefNoValue() + "%')" + " AND");
			}
			if (modelObject.getContractRefNoOptions().equals("CT")) {
				queryString.append(" t." + modelObject.getContractRefNoName() + " LIKE ('%"
						+ modelObject.getContractRefNoValue() + "%')" + " AND");
			}
			if (modelObject.getContractRefNoOptions().equals("ET")) {
				queryString.append(" t." + modelObject.getContractRefNoName() + "='"
						+ modelObject.getContractRefNoValue() + "' AND");
			}
		}

		if (!modelObject.getOtherRefNoValue().equals("")) {
			if (modelObject.getOtherRefNoOptions().equals("SW")) {
				queryString.append(" t." + modelObject.getOtherRefNoName() + " LIKE ('"
						+ modelObject.getOtherRefNoValue() + "%')" + " AND");
			}
			if (modelObject.getOtherRefNoOptions().equals("CT")) {
				queryString.append(" t." + modelObject.getOtherRefNoName() + " LIKE ('%"
						+ modelObject.getOtherRefNoValue() + "%')" + " AND");
			}
			if (modelObject.getOtherRefNoOptions().equals("ET")) {
				queryString.append(
						" t." + modelObject.getOtherRefNoName() + "='" + modelObject.getOtherRefNoValue() + "' AND");
			}
		}

//		if (!modelObject.getTfsLcfNoValue().equals("")) {
//			if (modelObject.getTfsLcNoOptions().equals("SW")) {
//				queryString.append(" t." + modelObject.getTfsLcNoName() + " LIKE ('"
//						+ modelObject.getTfsLcfNoValue() + "%')" + " AND");
//			}
//			if (modelObject.getTfsLcNoOptions().equals("CT")) {
//				queryString.append(" t." + modelObject.getTfsLcNoName() + " LIKE ('%"
//						+ modelObject.getTfsLcfNoValue() + "%')" + " AND");
//			}
//			if (modelObject.getTfsLcNoOptions().equals("ET")) {
//				queryString.append(
//						" t." + modelObject.getTfsLcNoName() + "=" + modelObject.getTfsLcfNoValue() + " AND");
//			}
//		}

		if (modelObject.getDcrRegionValue() != -1) {
			if (modelObject.getDcrRegionOptions().equals("SW")) {
				queryString.append(" DCRRGN." + modelObject.getDcrRegionName() + " LIKE ('"
						+ modelObject.getDcrRegionValue() + "%')" + " AND");
			}
			if (modelObject.getDcrRegionOptions().equals("CT")) {
				queryString.append(" DCRRGN." + modelObject.getDcrRegionName() + " LIKE ('%"
						+ modelObject.getDcrRegionValue() + "%')" + " AND");
			}
			if (modelObject.getDcrRegionOptions().equals("ET")) {
				queryString.append(
						" DCRRGN." + modelObject.getDcrRegionName() + "=" + modelObject.getDcrRegionValue() + " AND");
			}
		}

		if (modelObject.getIcrRegionValue() != -1) {
			if (modelObject.getIcrRegionOptions().equals("SW")) {
				queryString.append(" ICRRGN." + modelObject.getIcrRegionName() + " LIKE ('"
						+ modelObject.getIcrRegionValue() + "%')" + " AND");
			}
			if (modelObject.getIcrRegionOptions().equals("CT")) {
				queryString.append(" ICRRGN." + modelObject.getIcrRegionName() + " LIKE ('%"
						+ modelObject.getIcrRegionValue() + "%')" + " AND");
			}
			if (modelObject.getIcrRegionOptions().equals("ET")) {
				queryString.append(
						" ICRRGN." + modelObject.getIcrRegionName() + "=" + modelObject.getIcrRegionValue() + " AND");
			}
		}

		if (modelObject.getSiteValue() != -1) {
			if (modelObject.getSiteOptions().equals("SW")) {
				queryString.append(" site." + modelObject.getSiteName() + " LIKE ('" + modelObject.getSiteValue()
						+ "%')" + " AND");
			}
			if (modelObject.getSiteOptions().equals("CT")) {
				queryString.append(" site." + modelObject.getSiteName() + " LIKE ('%" + modelObject.getSiteValue()
						+ "%')" + " AND");
			}
			if (modelObject.getSiteOptions().equals("ET")) {
				queryString.append(" site." + modelObject.getSiteName() + "=" + modelObject.getSiteValue() + " AND");
			}
		}

		if (modelObject.getSectorValue() != -1) {
			if (modelObject.getSectorOptions().equals("SW")) {
				queryString.append(" SCTR." + modelObject.getSectorName() + " LIKE ('" + modelObject.getSectorValue()
						+ "%')" + " AND");
			}
			if (modelObject.getSectorOptions().equals("CT")) {
				queryString.append(" SCTR." + modelObject.getSectorName() + " LIKE ('%" + modelObject.getSectorValue()
						+ "%')" + " AND");
			}
			if (modelObject.getSectorOptions().equals("ET")) {
				queryString
						.append(" SCTR." + modelObject.getSectorName() + "=" + modelObject.getSectorValue() + " AND");
			}
		}

		if (modelObject.getCounterpartyValue() != -1) {
			if (modelObject.getCounterpartyOptions().equals("SW")) {
				queryString.append(" cb." + modelObject.getCounterpartyName() + " LIKE ('"
						+ modelObject.getCounterpartyValue() + "%')" + " AND");
			}
			if (modelObject.getCounterpartyOptions().equals("CT")) {
				queryString.append(" cb." + modelObject.getCounterpartyName() + " LIKE ('%"
						+ modelObject.getCounterpartyValue() + "%')" + " AND");
			}
			if (modelObject.getCounterpartyOptions().equals("ET")) {
				queryString.append(
						" cb." + modelObject.getCounterpartyName() + "=" + modelObject.getCounterpartyValue() + " AND");
			}
		}
//String a = env.getProperty("actor.cust");
		if (modelObject.getCustomerValue() != -1) {
			if (modelObject.getCustomerOptions().equals("SW")) {
				queryString.append(" CUST." + modelObject.getCustomerName() + " LIKE ('"
						+ modelObject.getCustomerValue() + "%')" + " AND");
			}
			if (modelObject.getCustomerOptions().equals("CT")) {
				queryString.append(" CUST." + modelObject.getCustomerName() + " LIKE ('%"
						+ modelObject.getCustomerValue() + "%')" + " AND");
			}
			if (modelObject.getCustomerOptions().equals("ET")) {
				queryString.append(
						" CUST." + modelObject.getCustomerName() + "=" + modelObject.getCustomerValue() + " AND");
			}
		}

		if (modelObject.getProductValue() != -1) {
			if (modelObject.getProductOptions().equals("SW")) {
				queryString.append(" PRDCT." + modelObject.getProductName() + " LIKE ('" + modelObject.getProductValue()
						+ "%')" + " AND");
			}
			if (modelObject.getProductOptions().equals("CT")) {
				queryString.append(" PRDCT." + modelObject.getProductName() + " LIKE ('%"
						+ modelObject.getProductValue() + "%')" + " AND");
			}
			if (modelObject.getProductOptions().equals("ET")) {
				queryString.append(
						" PRDCT." + modelObject.getProductName() + "=" + modelObject.getProductValue() + " AND");
			}
		}

		if (!modelObject.getValuedateValue1().equals("")) {
			if (modelObject.getValuedateOptions().equals("LTET")) {
				queryString.append(" TRUNC(t." + modelObject.getValuedateName() + ") <= TO_DATE('"
						+ modelObject.getValuedateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getValuedateOptions().equals("GTET")) {
				queryString.append(" TRUNC(t." + modelObject.getValuedateName() + ") >= TO_DATE('"
						+ modelObject.getValuedateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getValuedateOptions().equals("ET")) {
				queryString.append(" TRUNC(t." + modelObject.getValuedateName() + ") = TO_DATE('"
						+ modelObject.getValuedateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getValuedateOptions().equals("BW")) {
				queryString.append(" TRUNC(t." + modelObject.getValuedateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getValuedateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getValuedateValue2() + "','yyyy-mm-dd')" + " AND");
			}
		}

		if (modelObject.getProductTypeValue() != -1) {
			if (modelObject.getProductTypeOptions().equals("SW")) {
				queryString.append(" PRODTYPE." + modelObject.getProductTypeName() + " LIKE ('"
						+ modelObject.getProductTypeValue() + "%')" + " AND");
			}
			if (modelObject.getProductTypeOptions().equals("CT")) {
				queryString.append(" PRODTYPE." + modelObject.getProductTypeName() + " LIKE ('%"
						+ modelObject.getProductTypeValue() + "%')" + " AND");
			}
			if (modelObject.getProductTypeOptions().equals("ET")) {
				queryString.append(" PRODTYPE." + modelObject.getProductTypeName() + "="
						+ modelObject.getProductTypeValue() + " AND");
			}
		}

		if (!modelObject.getTransactionType().equals("") && !modelObject.getTransactionType().equals("3")) {
			queryString.append(
					" t." + modelObject.getTransactionTypeName() + " = " + modelObject.getTransactionType() + " AND");
		}

		if (!modelObject.getLastShipmentdateValue1().equals("")) {
			if (modelObject.getLastShipmentdateOptions().equals("LTET")) {
				queryString.append(" TRUNC(t." + modelObject.getLastShipmentdateName() + ") <= TO_DATE('"
						+ modelObject.getLastShipmentdateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getLastShipmentdateOptions().equals("GTET")) {
				queryString.append(" TRUNC(t." + modelObject.getLastShipmentdateName() + ") >= TO_DATE('"
						+ modelObject.getLastShipmentdateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getLastShipmentdateOptions().equals("ET")) {
				queryString.append(" TRUNC(t." + modelObject.getLastShipmentdateName() + ") = TO_DATE('"
						+ modelObject.getLastShipmentdateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getLastShipmentdateOptions().equals("BW")) {
				queryString.append(" TRUNC(t." + modelObject.getLastShipmentdateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getLastShipmentdateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getLastShipmentdateValue2() + "','yyyy-mm-dd')" + " AND");
			}
		}

		if (modelObject.getCounterpartyTypeValue() != -1) {
			if (modelObject.getCounterpartyTypeOptions().equals("SW")) {
				queryString.append(" CBTYPE." + modelObject.getCounterpartyTypeName() + " LIKE ('"
						+ modelObject.getCounterpartyTypeValue() + "%')" + " AND");
			}
			if (modelObject.getCounterpartyTypeOptions().equals("CT")) {
				queryString.append(" CBTYPE." + modelObject.getCounterpartyTypeName() + " LIKE ('%"
						+ modelObject.getCounterpartyTypeValue() + "%')" + " AND");
			}
			if (modelObject.getCounterpartyTypeOptions().equals("ET")) {
				queryString.append(" CBTYPE." + modelObject.getCounterpartyTypeName() + "="
						+ modelObject.getCounterpartyTypeValue() + " AND");
			}
		}

		if (!modelObject.getExposuredateValue1().equals("")) {
			if (modelObject.getExposuredateOptions().equals("LTET")) {
				queryString.append(" TRUNC(t." + modelObject.getExposuredateName() + ") <= TO_DATE('"
						+ modelObject.getExposuredateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getExposuredateOptions().equals("GTET")) {
				queryString.append(" TRUNC(t." + modelObject.getExposuredateName() + ") >= TO_DATE('"
						+ modelObject.getExposuredateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getExposuredateOptions().equals("ET")) {
				queryString.append(" TRUNC(t." + modelObject.getExposuredateName() + ") = TO_DATE('"
						+ modelObject.getExposuredateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getExposuredateOptions().equals("BW")) {
				queryString.append(" TRUNC(t." + modelObject.getExposuredateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getExposuredateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getExposuredateValue2() + "','yyyy-mm-dd')" + " AND");
			}
		}

		if (!modelObject.getMaturitydateValue1().equals("")) {
			if (modelObject.getMaturitydateOptions().equals("LTET")) {
				queryString.append(" TRUNC(t." + modelObject.getMaturitydateName() + ") <= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getMaturitydateOptions().equals("GTET")) {
				queryString.append(" TRUNC(t." + modelObject.getMaturitydateName() + ") >= TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getMaturitydateOptions().equals("ET")) {
				queryString.append(" TRUNC(t." + modelObject.getMaturitydateName() + ") = TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd')" + " AND");
			}
			if (modelObject.getMaturitydateOptions().equals("BW")) {
				queryString.append(" TRUNC(t." + modelObject.getMaturitydateName() + ") BETWEEN TO_DATE('"
						+ modelObject.getMaturitydateValue1() + "','yyyy-mm-dd') AND TO_DATE('"
						+ modelObject.getMaturitydateValue2() + "','yyyy-mm-dd')" + " AND");
			}
		}

		if (modelObject.getCurrencyValue() != -1) {
			if (modelObject.getCurrencyOptions().equals("SW")) {
				queryString.append(" CCY." + modelObject.getCurrencyName() + " LIKE ('" + modelObject.getCurrencyValue()
						+ "%')" + " AND");
			}
			if (modelObject.getCurrencyOptions().equals("CT")) {
				queryString.append(" CCY." + modelObject.getCurrencyName() + " LIKE ('%"
						+ modelObject.getCurrencyValue() + "%')" + " AND");
			}
			if (modelObject.getCurrencyOptions().equals("ET")) {
				queryString.append(
						" CCY." + modelObject.getCurrencyName() + "=" + modelObject.getCurrencyValue() + " AND");
			}
		}

		if (modelObject.getAmountValue1() != null) {
			if (modelObject.getAmountOptions().equals("LTET")) {
				queryString
						.append(" t." + modelObject.getAmountName() + " <= " + modelObject.getAmountValue1() + " AND");
			}
			if (modelObject.getAmountOptions().equals("GTET")) {
				queryString
						.append(" t." + modelObject.getAmountName() + " >= " + modelObject.getAmountValue1() + " AND");
			}
			if (modelObject.getAmountOptions().equals("BW")) {
				queryString.append(" t." + modelObject.getAmountName() + " BETWEEN " + modelObject.getAmountValue1()
						+ " AND " + modelObject.getAmountValue2() + " AND");
			}
		}

		if (modelObject.getReservationRequired() != -1 && modelObject.getReservationRequired() != 3) {
			queryString.append(" t." + modelObject.getReservationRequiredName() + "="
					+ modelObject.getReservationRequired() + " AND");
		}

		if (modelObject.getBeneficiaryValue() != -1) {
			if (modelObject.getBeneficiaryOptions().equals("SW")) {
				queryString.append(" t." + modelObject.getBeneficiaryName() + " LIKE ('"
						+ modelObject.getBeneficiaryValue() + "%')" + " AND");
			}
			if (modelObject.getBeneficiaryOptions().equals("CT")) {
				queryString.append(" t." + modelObject.getBeneficiaryName() + " LIKE ('%"
						+ modelObject.getBeneficiaryValue() + "%')" + " AND");
			}
			if (modelObject.getBeneficiaryOptions().equals("ET")) {
				queryString.append(
						" t." + modelObject.getBeneficiaryName() + "=" + modelObject.getBeneficiaryValue() + " AND");
			}
		}

		if (!modelObject.getStatusValue().equals("") && !modelObject.getStatusValue().equals("1")) {
			queryString.append(
					" t." + modelObject.getStatusName() + " IN (" + modelObject.getStatusValue() + ")" + " AND");
		}

		if (!modelObject.getCtrySysSeq().equals("")) {
			queryString
					.append(" t." + modelObject.getCtryName() + " IN (" + modelObject.getCtrySysSeq() + ")" + " AND");
		}

		if (!modelObject.getBeneHOctrySysSeq().equals("")) {
			queryString.append(" BENE." + modelObject.getBeneHOctryName() + " IN (" + modelObject.getBeneHOctrySysSeq()
					+ ")" + " AND");
		}

		if (modelObject.getDcrexposureValue1() != null) {
			if (modelObject.getDcrexposureOptions().equals("LTET")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getDcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.DCR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.dcr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " <= "
						+ modelObject.getDcrexposureValue1() + " AND");
			}
			if (modelObject.getDcrexposureOptions().equals("GTET")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getDcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.DCR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.dcr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " >= "
						+ modelObject.getDcrexposureValue1() + " AND");
			}
			if (modelObject.getDcrexposureOptions().equals("BW")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getDcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.DCR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.dcr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " BETWEEN "
						+ modelObject.getDcrexposureValue1() + " AND " + modelObject.getDcrexposureValue2() + " AND");
			}
		}

		if (modelObject.getIcrexposureValue1() != null) {
			if (modelObject.getIcrexposureOptions().equals("LTET")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getIcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.ICR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.icr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " <= "
						+ modelObject.getIcrexposureValue1() + " AND");
			}
			if (modelObject.getIcrexposureOptions().equals("GTET")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getIcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.ICR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.icr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " >= "
						+ modelObject.getIcrexposureValue1() + " AND");
			}
			if (modelObject.getIcrexposureOptions().equals("BW")) {
				queryString.append(" ( SELECT EXPCTRY." + modelObject.getIcrexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CTRY expctry" + " JOIN CORRRISKADMIN.DL_APP_TRX_CTRY dactry ON"
						+ " EXPCTRY.DL_APP_TRX_CTRY_SYS_SEQ = dactry.DL_APP_TRX_CTRY_SYS_SEQ" + " WHERE"
						+ " DACTRY.CTRY_SYS_SEQ = t.ICR_SYS_SEQ" + " AND DACTRY.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACTRY.IS_BLK_LMT = 1" + " AND daCTRY.ACTR_TYPE_SYS_SEQ = "
						+ env.getProperty("actor.icr") + " AND EXPCTRY.LMT_TYPE_SYS_SEQ = "
						+ env.getProperty("limit.tradeFinanceFacilityNetCtry") + " )" + " BETWEEN "
						+ modelObject.getIcrexposureValue1() + " AND " + modelObject.getIcrexposureValue2() + " AND");
			}
		}

		if (modelObject.getCounterpartyexposureValue1() != null) {
			if (modelObject.getCounterpartyexposureOptions().equals("LTET")) {
				queryString.append(" ( SELECT EXPCB." + modelObject.getCounterpartyexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + " JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
						+ " expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + " WHERE"
						+ " DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" + " AND DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACB.IS_BLK_LMT = 1" + " AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
						+ " AND EXPCB.LMT_TYPE_SYS_SEQ = " + env.getProperty("limit.tradeFinanceFacilityNetCb") + " )"
						+ " <= " + modelObject.getCounterpartyexposureValue1() + " AND");
			}
			if (modelObject.getCounterpartyexposureOptions().equals("GTET")) {
				queryString.append(" ( SELECT EXPCB." + modelObject.getCounterpartyexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + " JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
						+ " expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + " WHERE"
						+ " DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" + " AND DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACB.IS_BLK_LMT = 1" + " AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
						+ " AND EXPCB.LMT_TYPE_SYS_SEQ = " + env.getProperty("limit.tradeFinanceFacilityNetCb") + " )"
						+ " >= " + modelObject.getCounterpartyexposureValue1() + " AND");
			}
			if (modelObject.getCounterpartyexposureOptions().equals("BW")) {
				queryString.append(" ( SELECT EXPCB." + modelObject.getCounterpartyexposureName() + " FROM"
						+ " CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" + " JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON"
						+ " expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" + " WHERE"
						+ " DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" + " AND DACB.DL_SYS_SEQ = t.TRX_SYS_SEQ"
						+ " AND DACB.IS_BLK_LMT = 1" + " AND dacb.ACTR_TYPE_SYS_SEQ = " + env.getProperty("actor.cust")
						+ " AND EXPCB.LMT_TYPE_SYS_SEQ = " + env.getProperty("limit.tradeFinanceFacilityNetCb") + " )"
						+ " BETWEEN " + modelObject.getCounterpartyexposureValue1() + " AND "
						+ modelObject.getIcrexposureValue2() + " AND");
			}
		}

//		if (modelObject.getTotalmarginValue1() != null) {
//			if (modelObject.getTotalmarginOptions().equals("LTET")) {
//				queryString
//						.append(" ( SELECT EXPCB." + modelObject.getTotalmarginName()+ " FROM" + 
//								" CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" +
//								" JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON" +
//								" expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" +
//								" WHERE" + 
//								" DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" +
//								" AND DACB.IS_BLK_LMT = 1" +
//								" AND EXPCB.LMT_TYPE_SYS_SEQ = 18)" + " <=" +modelObject.getTotalmarginValue1() + " AND");
//			}
//			if (modelObject.getTotalmarginOptions().equals("GTET")) {
//				queryString
//						.append(" ( SELECT EXPCB." + modelObject.getTotalmarginName() + " FROM" + 
//								" CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" +
//								" JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON" +
//								" expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" +
//								" WHERE" + 
//								" DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" +
//								" AND DACB.IS_BLK_LMT = 1" +
//								" AND EXPCB.LMT_TYPE_SYS_SEQ = 18)" + " >=" + modelObject.getTotalmarginValue1() + " AND");
//			}
//			if (modelObject.getTotalmarginOptions().equals("BW")) {
//				queryString.append(" ( SELECT EXPCB." + modelObject.getTotalmarginName() + " FROM" + 
//						" CORRRISKADMIN.DL_APP_TRX_EXP_CB expcb" +
//						" JOIN CORRRISKADMIN.DL_APP_TRX_CB dacb ON" +
//						" expcb.DL_APP_TRX_CB_SYS_SEQ = dacb.DL_APP_TRX_CB_SYS_SEQ" +
//						" WHERE" + 
//						" DACB.CB_SYS_SEQ = T.CUST_SYS_SEQ" +
//						" AND DACB.IS_BLK_LMT = 1" +
//						" AND EXPCB.LMT_TYPE_SYS_SEQ = 18)" + " BETWEEN " + modelObject.getTotalmarginValue1()
//						+ " AND " + modelObject.getTotalmarginValue2() + " AND");
//			}
//		}

		if (modelObject.getCollateralTypeValue() != -1) {
			if (modelObject.getCollateralTypeOptions().equals("SW")) {
				queryString.append(
						" ( SELECT COUNT(*) FROM CORRRISKADMIN.TRX_CLTRL CLTRL WHERE t.TRX_SYS_SEQ = CLTRL.TRX_SYS_SEQ AND"
								+ " CLTRL." + modelObject.getCollateralTypeName() + " LIKE ('"
								+ modelObject.getCollateralTypeValue() + "%')" + " ) > 0" + " AND");
			}
			if (modelObject.getCollateralTypeOptions().equals("CT")) {
				queryString.append(
						" ( SELECT COUNT(*) FROM CORRRISKADMIN.TRX_CLTRL CLTRL WHERE t.TRX_SYS_SEQ = CLTRL.TRX_SYS_SEQ AND"
								+ " CLTRL." + modelObject.getCollateralTypeName() + " LIKE ('%"
								+ modelObject.getCollateralTypeValue() + "%')" + " ) > 0" + " AND");
			}
			if (modelObject.getCollateralTypeOptions().equals("ET")) {
				queryString.append(
						" ( SELECT COUNT(*) FROM CORRRISKADMIN.TRX_CLTRL CLTRL WHERE t.TRX_SYS_SEQ = CLTRL.TRX_SYS_SEQ AND"
								+ " CLTRL." + modelObject.getCollateralTypeName() + "="
								+ modelObject.getCollateralTypeValue() + " ) > 0" + " AND");
			}
		}

//		queryString.append(" (" + 
//				" SELECT" + 
//				" COUNT(*)" + 
//				" FROM" + 
//				" corrriskadmin.MTRTY_SCH" + 
//				" WHERE" + 
//				" TRX_SYS_SEQ = :trx_SysSeq) > 0");
//		
//		

		String whereClause = queryString.toString();
		return whereClause;
	}

	@Override
	public boolean exportReport(TransactionAllDetailDto modelObject, String sql) {
		boolean bResult = true;
		System.out.println("queryString: " + sql);
		List<transactionAllDetailDBClass> model = jdbcTemplate.query(sql,
				new BeanPropertyRowMapper(transactionAllDetailDBClass.class));
		System.out.println("Afreen Report " + model.size());
		if (model.isEmpty()) {
			emptyReportHandler(modelObject);
			bResult = false;
			return bResult;
		}
		SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);
		SysParamsDetailDto sysParamsDetailDto = sysParamsMapper.sysParamsModelToParamsDetailDto(sysParamsModel);
		Map<String, Object> parameters = new HashMap();
		parameters.put("ReportTitle", "Transaction All Detail Report");
		parameters.put("User", modelObject.getCurentUserName());
		parameters.put("Site", modelObject.getCurrentSiteCode());
		parameters.put("BaseCcy", sysParamsDetailDto.getSbcCode());
		if (modelObject.getReportOutput().equals("pdf")) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/formats/transactionAllDetailReport.jrxml");

			} catch (Throwable e) {
				bResult = false;
				e.printStackTrace();
			}
		} else if ((modelObject.getReportOutput().equals("xls"))) {
			try {
				reportExporter.exportReport(parameters, model, modelObject.getFileName(), modelObject.getReportOutput(),
						"src/main/resources/files",
						"src/main/java/com/corrtec/mis/formats/transactionAllDetailReport.jrxml");
			} catch (Throwable e) {
				bResult = false;
				e.printStackTrace();
			}
		}
		return bResult;
	}

	@Override
	public boolean databaseEntry(TransactionAllDetailDto modelObject) {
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

	public boolean emptyReportHandler(TransactionAllDetailDto modelObject) {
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
