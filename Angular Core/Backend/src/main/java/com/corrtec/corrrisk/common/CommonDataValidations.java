/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseObject;

/**
 * Class for performing generic DataValidations used in all operations
 * objects.
 * 
 * @author Asad Sheikh
 * @param <T>
 */
@Component
public abstract class CommonDataValidations<T> extends BaseObject {

	

	
	public CommonDataValidations() {

	}

	/**
	 * This would be the main entry point method for the Data Validations in each
	 * operations entity.
	 * It would be invoked during the Transaction modify/update method.
	 * @see com.corrtec.corrrisk.transaction.TransDataValidations;
	 * @author Asad Sheikh
	 */
	public boolean performDataValidations(T modelObject) {

		boolean bResult;

		bResult = this.ValidateAmounts(modelObject);

		bResult = this.ValidateDates(modelObject);
		
		bResult = this.OtherValidations(modelObject);

//		bResult = true;
		return bResult;

	}

	/**
	 * This would be the main method for the validation of amounts, and exposure
	 * related amounts. Specific implementation needs to be done in the derived /
	 * child class.
	 * @see com.corrtec.corrrisk.transaction.TransDataValidations;
	 * @author Asad Sheikh
	 * @param <T> Entity model of the deal type (TransactioModel, DistributionModel
	 *            etc)
	 */

	public abstract boolean ValidateAmounts(T modelObject);

	/**
	 * This method validates the different dates of a deal type (using it's own
	 * parameters for date calculations)
	 * @author Asad Sheikh
	 * @param <T>
	 * @see com.corrtec.corrrisk.transaction.TransDataValidations
	 */
	public abstract boolean ValidateDates(T modelObject);
	
	
	/**
	 * This method checks validations of transaction other than dates and amounts.
	 * @param modelObject
	 * @return
	 * @see com.corrtec.corrrisk.transaction.TransDataValidations;
	 */
	public abstract boolean OtherValidations(T modelObject);

}
