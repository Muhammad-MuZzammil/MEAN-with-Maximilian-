package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import java.util.Date;

public interface AppResrvDtoInterface {

	String getActorDescrGroup();

	String getActorDescrHead();

	String getLimitName();

	String getCodeValueSysSeq();

	Long getLimitDetailSysSeq();

	Long getReservationSysSeq();

	String getResrvType();

	BigDecimal getAllocAmtCv();

	BigDecimal getBlockAmtCv();

	BigDecimal getUtilizedAmtCV();
	
	Date getExpiryDate();
	
	String getShortPurpose();
	
	String getLongPurpose();
	
	String getRestrictions();
	
	long getActorTypeSysSeq();
	
	Long getDaadSysSeq();
	
	BigDecimal getAvailableReservedAmt();
	
	byte getSelected();

}

