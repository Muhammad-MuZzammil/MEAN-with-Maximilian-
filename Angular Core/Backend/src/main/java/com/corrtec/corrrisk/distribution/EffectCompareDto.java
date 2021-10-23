package com.corrtec.corrrisk.distribution;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
public interface EffectCompareDto {
	

	String getBfdistAmendRefNo();
	Date getBfstDate();
	Date getBfMaturityDt();
	Date getBfvalueDt();
	Long getBfmatGraceDays();
	Date getBfexpSettleDate();
	BigDecimal getBfamount();
	BigDecimal getBfamountCv();
	BigDecimal getBfdistPcnt();
	BigDecimal getBfbalAmount();
	BigDecimal getBfbalAmountCv();
	BigDecimal getBfinsPremAmt();
	BigDecimal getBfinsPremAmtCntrval();
	BigDecimal getBfanulizeInsPremBppa();
	BigDecimal getBfinsSkimBppa();
	BigDecimal getBfinsSkimAmt();
	BigDecimal getBfinsSkimAmtCntrval();
	Long getBfDistType();
	
	String getAfdistAmendRefNo();
	Date getAfstDate();
	Date getAfMaturityDt();
	Date getAfvalueDt();
	Long getAfmatGraceDays();
	Date getAfexpSettleDate();
	BigDecimal getAfamount();
	BigDecimal getAfamountCv();
	BigDecimal getAfdistPcnt();
	BigDecimal getAfbalAmount();
	BigDecimal getAfbalAmountCv();
	BigDecimal getAfinsPremAmt();
	BigDecimal getAfinsPremAmtCntrval();
	BigDecimal getAfanulizeInsPremBppa();
	BigDecimal getAfinsSkimBppa();
	BigDecimal getAfinsSkimAmt();
	BigDecimal getAfinsSkimAmtCntrval();
	Long getAfDistType();
	String getBfCcyCode();
	String getAfCcyCode();
      
}
