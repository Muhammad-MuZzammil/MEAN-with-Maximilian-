/**
 * 
 */
package com.corrtec.corrrisk.common;

import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseObject;

/**
 * Class for performing generic business validations used in all operations objects.
 * @author Asad Sheikh
 */
@Component
public abstract class CommonBusinessValidations extends BaseObject{

	/**
	 * 
	 */
	public CommonBusinessValidations() {
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * This would be the main entry point method for the business validations in each operations entity.
	 * @author Asad Sheikh 
	 */
	public abstract boolean PerformBusinessValidations(Object modelObject);

}
