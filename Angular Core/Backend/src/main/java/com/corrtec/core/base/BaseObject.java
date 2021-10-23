/**
 * 
 */
package com.corrtec.core.base;

/**
 * @author asad
 *
 */
public class BaseObject {

	protected int iBaseObject;

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + iBaseObject;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BaseObject other = (BaseObject) obj;
		if (iBaseObject != other.iBaseObject)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "BaseObject [iBaseObject=" + iBaseObject + "]";
	}
	
	
}
