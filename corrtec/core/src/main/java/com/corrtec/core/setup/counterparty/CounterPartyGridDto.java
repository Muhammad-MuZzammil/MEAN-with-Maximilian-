package com.corrtec.core.setup.counterparty;

/**
 * This is the Dto for the Grid Screen of the business entity 'Counter Party'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Natesh Kumar
 * @see com.corrtec.core.setup.counterparty.CounterPartyModel
 */

public class CounterPartyGridDto {

	private long sysSeq;
	
	private String cbcode;
	
	private String cbname;
	
	private String swiftCode;
	
	private String wwid;
	
	private String cbtype;
	
	private String ctryName;
	
	private String statusDescr;

	public CounterPartyGridDto() {}

	public CounterPartyGridDto(long sysSeq, String cbcode, String cbname, String swiftCode, String wwid, String cbtype,
			String ctryName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
		this.swiftCode = swiftCode;
		this.wwid = wwid;
		this.cbtype = cbtype;
		this.ctryName = ctryName;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCbcode() {
		return cbcode;
	}

	public void setCbcode(String cbcode) {
		this.cbcode = cbcode;
	}

	public String getCbname() {
		return cbname;
	}

	public void setCbname(String cbname) {
		this.cbname = cbname;
	}

	public String getSwiftCode() {
		return swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	public String getWwid() {
		return wwid;
	}

	public void setWwid(String wwid) {
		this.wwid = wwid;
	}

	public String getCbtype() {
		return cbtype;
	}

	public void setCbtype(String cbtype) {
		this.cbtype = cbtype;
	}

	public String getCtryName() {
		return ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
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
		result = prime * result + ((cbcode == null) ? 0 : cbcode.hashCode());
		result = prime * result + ((cbname == null) ? 0 : cbname.hashCode());
		result = prime * result + ((cbtype == null) ? 0 : cbtype.hashCode());
		result = prime * result + ((ctryName == null) ? 0 : ctryName.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + ((swiftCode == null) ? 0 : swiftCode.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((wwid == null) ? 0 : wwid.hashCode());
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
		CounterPartyGridDto other = (CounterPartyGridDto) obj;
		if (cbcode == null) {
			if (other.cbcode != null)
				return false;
		} else if (!cbcode.equals(other.cbcode))
			return false;
		if (cbname == null) {
			if (other.cbname != null)
				return false;
		} else if (!cbname.equals(other.cbname))
			return false;
		if (cbtype == null) {
			if (other.cbtype != null)
				return false;
		} else if (!cbtype.equals(other.cbtype))
			return false;
		if (ctryName == null) {
			if (other.ctryName != null)
				return false;
		} else if (!ctryName.equals(other.ctryName))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (swiftCode == null) {
			if (other.swiftCode != null)
				return false;
		} else if (!swiftCode.equals(other.swiftCode))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (wwid == null) {
			if (other.wwid != null)
				return false;
		} else if (!wwid.equals(other.wwid))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "CounterPartyGridDto [sysSeq=" + sysSeq + ", cbcode=" + cbcode + ", cbname=" + cbname + ", swiftCode="
				+ swiftCode + ", wwid=" + wwid + ", cbtype=" + cbtype + ", ctryName=" + ctryName + ", statusDescr="
				+ statusDescr + "]";
	}
	
	
	
	
	
}
