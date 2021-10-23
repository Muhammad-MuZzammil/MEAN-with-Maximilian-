package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import java.util.Date;

public interface DealLookupGrid {

	long getSysSeq();
	Long getParentSysSeq();

	BigDecimal getAmount();
	BigDecimal getAmountCv();
	
	BigDecimal getMaxTrxAmount();
	BigDecimal getMaxTrxAmountCv();

	Long getBrSysSeq();
	String getBrSiteName();

	Long getCcySysSeq();
	String getCcyCode();

	String getContrRefNo();

	Long getCpSysSeq();
	String getCpCode();
	String getCpName();

	Long getCuSysSeq();
	String getCuName();

	Long getDcrSysSeq();
	String getDcrName();

	Long getLeSysSeq();
	String getLeName();

	Date getMatDate();
	
	Date getOrigStDate();

	String getTfsRefNo();
	String getTrxType();

	int getStatus();
	String getStatusDescr();

	Integer getIsBidDeal();
	String getBid_Credit_Deal();

	Integer getIsDetached();

	Integer getIsInterfaceDeal();

	Long getSecStatus();
	String getSecStatusDescr();
	
	//FOR DEAL LOCKING MECHANISM BY NK
	int getIslockByOtherUser();
	int getIsLock();
	int getIsAllowedLinkedToBid();
	
}
