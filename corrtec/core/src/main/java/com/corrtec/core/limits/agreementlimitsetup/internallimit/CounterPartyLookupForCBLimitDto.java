package com.corrtec.core.limits.agreementlimitsetup.internallimit;


public class CounterPartyLookupForCBLimitDto {

	private long sysSeq;
	
	private String cbcode;
	
	private String cbname;
	
	private String swiftCode;
	
	private String wwid;
	
	private String cbtype;
	
	private String ctryName;
	
	private String statusDescr;

	public CounterPartyLookupForCBLimitDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	public CounterPartyLookupForCBLimitDto(long sysSeq, String cbcode, String cbname, String swiftCode, String wwid,
			String cbtype, String ctryName, String statusDescr) {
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


}
