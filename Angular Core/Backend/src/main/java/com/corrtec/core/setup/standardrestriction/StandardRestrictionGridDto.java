package com.corrtec.core.setup.standardrestriction;

/**
 * This is the Dto for the Grid Screen of the business entity 'Standard Restrictions'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Zeeshan Ali
 * @see com.corrtec.core.setup.standardrestriction.StandardRestrictionModel
 */
public class StandardRestrictionGridDto {

	private long sysSeq;

	private String standardRestrictionCode;

	private String standardRestrictionName;

	private String statusDescr;

	public StandardRestrictionGridDto() {

	}

	public StandardRestrictionGridDto(long sysSeq, String standardRestrictionCode, String standardRestrictionName,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.standardRestrictionCode = standardRestrictionCode;
		this.standardRestrictionName = standardRestrictionName;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getStandardRestrictionCode() {
		return standardRestrictionCode;
	}

	public void setStandardRestrictionCode(String standardRestrictionCode) {
		this.standardRestrictionCode = standardRestrictionCode;
	}

	public String getStandardRestrictionName() {
		return standardRestrictionName;
	}

	public void setStandardRestrictionName(String standardRestrictionName) {
		this.standardRestrictionName = standardRestrictionName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((standardRestrictionCode == null) ? 0 : standardRestrictionCode.hashCode());
		result = prime * result + ((standardRestrictionName == null) ? 0 : standardRestrictionName.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
		StandardRestrictionGridDto other = (StandardRestrictionGridDto) obj;
		if (standardRestrictionCode == null) {
			if (other.standardRestrictionCode != null)
				return false;
		} else if (!standardRestrictionCode.equals(other.standardRestrictionCode))
			return false;
		if (standardRestrictionName == null) {
			if (other.standardRestrictionName != null)
				return false;
		} else if (!standardRestrictionName.equals(other.standardRestrictionName))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "StandardRestrictionGridDto [sysSeq=" + sysSeq + ", standardRestrictionCode=" + standardRestrictionCode
				+ ", standardRestrictionName=" + standardRestrictionName + ", statusDescr=" + statusDescr + "]";
	}

}
