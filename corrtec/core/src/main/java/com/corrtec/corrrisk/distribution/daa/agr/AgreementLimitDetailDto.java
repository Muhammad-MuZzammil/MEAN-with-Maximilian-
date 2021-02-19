package com.corrtec.corrrisk.distribution.daa.agr;

public interface AgreementLimitDetailDto {

	Long getLimitDetailSysSeq();

	Long getParentLimitDetailSysSeq();

	Long getLimitEntitySysSeq();

	String getLimitKey();

	String getCode();

	String getCodeValue();

	String getCodeValueSysSeq();

}
