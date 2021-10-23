package com.corrtec.core.setup.standardcomment;

/**
 * This is the Dto for the Grid Screen of the business entity 'Standard Comments / Remarks'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Zeeshan Ali
 * @see com.corrtec.core.setup.standardcomment.StandardCommentModel
 */
public class StandardCommentGridDto {

	private long sysSeq;

	private String standardCommentCode;

	private String standardCommentHeading;

	private String statusDescr;

	public StandardCommentGridDto() {

	}

	public StandardCommentGridDto(long sysSeq, String standardCommentCode, String standardCommentHeading,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.standardCommentCode = standardCommentCode;
		this.standardCommentHeading = standardCommentHeading;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getStandardCommentCode() {
		return standardCommentCode;
	}

	public void setStandardCommentCode(String standardCommentCode) {
		this.standardCommentCode = standardCommentCode;
	}

	public String getStandardCommentHeading() {
		return standardCommentHeading;
	}

	public void setStandardCommentHeading(String standardCommentHeading) {
		this.standardCommentHeading = standardCommentHeading;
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
		result = prime * result + ((standardCommentCode == null) ? 0 : standardCommentCode.hashCode());
		result = prime * result + ((standardCommentHeading == null) ? 0 : standardCommentHeading.hashCode());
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
		StandardCommentGridDto other = (StandardCommentGridDto) obj;
		if (standardCommentCode == null) {
			if (other.standardCommentCode != null)
				return false;
		} else if (!standardCommentCode.equals(other.standardCommentCode))
			return false;
		if (standardCommentHeading == null) {
			if (other.standardCommentHeading != null)
				return false;
		} else if (!standardCommentHeading.equals(other.standardCommentHeading))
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
		return "StandardCommentDto [sysSeq=" + sysSeq + ", standardCommentCode=" + standardCommentCode
				+ ", standardCommentHeading=" + standardCommentHeading + ", statusDescr=" + statusDescr + "]";
	}

}
