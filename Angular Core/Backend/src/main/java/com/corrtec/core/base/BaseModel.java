/**
 * 
 */
package com.corrtec.core.base;

/**
 * @author asad
 *
 */

public class BaseModel extends BaseObject{

	protected int iBaseModel;

	@Override
	public String toString() {
		return "BaseModel [iBaseModel=" + iBaseModel + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + iBaseModel;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		BaseModel other = (BaseModel) obj;
		if (iBaseModel != other.iBaseModel)
			return false;
		return true;
	}
	
	
	
	

}
