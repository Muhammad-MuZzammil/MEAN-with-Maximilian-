/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * This is the Dto for the Grid screen of the business entity 'Portfolio Limit'
 * <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel();
 */

@SuppressWarnings("serial")
public interface PortfolioLimitGridDto extends Serializable {

	Long getSysSeq();

	String getPortfolioCode();

	String getPortfolioName();

	BigDecimal getCummAllocCV();

	BigDecimal getNonCummAllocCV();

	BigDecimal getTempAllocCV();

	BigDecimal getBlkAmtCV();

	BigDecimal getUtlzAmtCV();

	BigDecimal getMtgAmtCv();

	BigDecimal getSubmitAmtCV();

	Long getStatus();

	String getStatusDescr();

	String getCodeValueDesc();

	BigDecimal getAvailableRes();

	BigDecimal getTotalAlloc();

	BigDecimal getAvailableAmt();

	String getPfCodeName();

	Integer getIsUnlmtd();

	Integer getIsDsplInGrid();

}
