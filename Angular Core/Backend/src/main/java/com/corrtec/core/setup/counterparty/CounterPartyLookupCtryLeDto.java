package com.corrtec.core.setup.counterparty;

public class CounterPartyLookupCtryLeDto {

	private long sysSeq;
	
	private String cbcode;
	
	private String cbname;
	
	private long ctrySysSeq;
	
	private String ctryCode;
	
	private String ctryName;
	
	private long leSysSeq;

	private String leCode;

	private long cuSysSeq;
	
	private String cuCode;
	
	private String cuName;
	
	private Long status;
	
	private String statusDescr;

	public CounterPartyLookupCtryLeDto()
	{
		
	}
	
	public CounterPartyLookupCtryLeDto(long sysSeq, String cbcode, String cbname, long ctrySysSeq, String ctryCode,
			String ctryName, long leSysSeq, String leCode, long cuSysSeq, String cuCode, String cuName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.status = status;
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

	public long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public String getCtryCode() {
		return ctryCode;
	}

	public void setCtryCode(String ctryCode) {
		this.ctryCode = ctryCode;
	}

	public String getCtryName() {
		return ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}

	public long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	
	
}
