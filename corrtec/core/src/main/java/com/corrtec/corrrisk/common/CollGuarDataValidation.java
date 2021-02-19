package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import java.util.Date;

import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;

/**
 * Interface for performing generic DataValidations used in all operations
 * objects where collateral and guaranteer are involved.
 * @see com.corrtec.corrrisk.transaction.TransDataValidations;
 * @author ammar
 *
 */
public interface CollGuarDataValidation {
	
	
	/**
	 * This method performs data validations while guaranteer is added or updated or parent is updated.
	 * @param transId
	 * @param objAmount
	 * @param modelobj
	 * @return
	 * @ com.corrtec.corrrisk.transaction.TransDataValidations;
	 */
	public boolean performGuaranteerDataValidations(Long transId, BigDecimal objAmount, TransGuarantorModel modelobj);
	
	
	/**
	 * This method performs data validations while collateral is added or updated or parent is updated.
	 * @param transId
	 * @param objAmount
	 * @param modelobj
	 * @return
	 * @ com.corrtec.corrrisk.transaction.TransDataValidations;
	 */
	public boolean performCollateralDataValidations(Long transId, BigDecimal objAmount, TransCollateralModel modelobj);


	
}
