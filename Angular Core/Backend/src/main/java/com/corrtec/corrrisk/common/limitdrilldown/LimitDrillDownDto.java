/**
 * 
 */
package com.corrtec.corrrisk.common.limitdrilldown;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * This Dto is intended to return all deals (T,PB, etc) associated with a Limit record.<br>
 * This would be filled-in by a native Query call therefore, it needs to be an interface. 
 * @author asadsheikh
 *
 */

public interface LimitDrillDownDto {
	
	String getDealTypeName();
	
	long getDealSysSeq();
	
	String getCustomerCode();
	
	String getCustomerName();
	
	String getSiteName();
	
	String getContractRefNo();
	
	String getDcrCode();
	
	String getIcrCode();
	
	BigDecimal getExposureAmount();
	
	BigDecimal getExposureAmountCv();
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MMM-yyyy")
	Date getOpeningDate();
	
	//This could cause problems for NULL maturity date.
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MMM-yyyy")
	Date getMaturityDate();
	
	String getProductCode();
	
	String getCurrencyCode();
	
	String getDistFacilityName();

}
