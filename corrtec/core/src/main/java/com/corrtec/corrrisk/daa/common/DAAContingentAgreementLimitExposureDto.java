/**
 * 
 */
package com.corrtec.corrrisk.daa.common;

import java.math.BigDecimal;

/**
 * This Dto would provide the data for the exposure section in the detail screens of
 * ONLY Contingent Risk Distribution Type (from the Agreement limit hierarchy)
 * 
 * @author Asad Sheikh
 */

public interface DAAContingentAgreementLimitExposureDto {

	long getDealSysSeq();
	long getDealDAASysSeq();

	String getDealDAActorTypeCode();
	String getDealDAActorTypeName();

	String getDealDAActorCode();
	String getDealDAActorName();

	String getLimitTypeCode();
	String getLimitTypeName();

	Byte getIsGrossLmt();

	BigDecimal getExposureAmount();
	BigDecimal getExposureAmountCv();

	BigDecimal getExposureAmount2();
	BigDecimal getExposureAmountCv2();

	String getGridHeader();

}
