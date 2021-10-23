/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.math.BigDecimal;

/**
 * This Dto is intended to return all counts associated with a Transaction /
 * Participation Boughts, which needs to be displayed on the UI detail
 * screens.<br>
 * Field like Distribution Count, Guarantee Count and Amount, In-process payment
 * amounts, Linked Bid Amounts etc; all these miscellaneous amounts and counts
 * are returned in this Dto, and these can be used on various operations
 * screens, as and when required.
 * This would be filled-in by a native Query call therefore, it needs to be an interface. 
 * @author asadsheikh
 *
 */

public interface DetailScreenCountsDto {

	long getDealSysSeq();

	int getDistibutionCount();

	int getAmendmentCount();
	
	int getDealHistoryCount();

	int getInProcessAmendmentCount();

	int getPostedPaymentCount();

	BigDecimal getPostedPaymentAmount();

	BigDecimal getPostedPaymentAmountCv();

	int getInProcessPaymentCount();

	BigDecimal getInProcessPaymentAmount();

	BigDecimal getInProcessPaymentAmountCv();

	BigDecimal getInProcessCreditDealAmount();

	BigDecimal getInProcessCreditDealAmountCv();

	BigDecimal getLinkedCreditDealAmount();

	BigDecimal getLinkedCreditDealAmountCv();
	
	
	int getGuarantorCount();

	BigDecimal getGuarantorAmountCv();

	int getCollateralCount();

	BigDecimal getCollateralAmountCv();
	
	BigDecimal getBidInProcessMatSchAmount();
	
	BigDecimal getBidInProcessMatSchAmountCv();
	
	BigDecimal getActiveDistAmount();
	
	BigDecimal getActiveDistAmountCv();

	BigDecimal getMaxTransAmount();
	
	BigDecimal getMaxTransAmountCv();
	
	BigDecimal getBalanceAmount();
	
	BigDecimal getBalanceAmountCv();
	
	
}
