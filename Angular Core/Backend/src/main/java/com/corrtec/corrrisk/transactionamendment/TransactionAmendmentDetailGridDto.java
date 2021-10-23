package com.corrtec.corrrisk.transactionamendment;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public interface TransactionAmendmentDetailGridDto {
	
	Long getSysSeq(); 
	Long getParentTrxSysSeq();
	
	Long getCpSysSeq();
	String getCpCode();
	String getCpName();
	
	Long getBranchSysSeq();
	String getBranchCode();
	String getBranchName();
	
	
	String getContrRefNo();
	
	String getTrxType();
	
	String getTfsRefNo();
	
	Long getIcrSysSeq();
	String getIcrCode();
	String getIcrName();
	
	Long getDcrSysSeq();
	String getDcrCode();
	String getDcrName();
	
	BigDecimal getAmount();
	BigDecimal getAmountCv();
	Date getMatDate();
	Long getSecStatus();
	String getSecStatusDescr();
	String getCcyCode();
}
