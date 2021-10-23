package com.corrtec.core.setup.counterparty;

public class CounterPartyLookupForCBLimitDto {

	private long sysSeq;
	
	private String cbcode;
	
	private String cbname;
	
	private String cbPrntName;

	private Long ctrySysSeq;

	private long leSysSeq;

	private String leCode;

	private long cuSysSeq;
	
	private String cuCode;
	
	private String cuName;
	
	private Long status;
	
	private String statusDescr;

	public CounterPartyLookupForCBLimitDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public CounterPartyLookupForCBLimitDto(long sysSeq, String cbcode, String cbname, Long ctrySysSeq, long leSysSeq,
			String leCode, long cuSysSeq, String cuCode, String cuName, Long status, String statusDescr, String cbPrntName) {
		super();
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
		this.ctrySysSeq = ctrySysSeq;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.cbPrntName = cbPrntName;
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

	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}

	
	
	public String getCbPrntName() {
		return cbPrntName;
	}



	public void setCbPrntName(String cbPrntName) {
		this.cbPrntName = cbPrntName;
	}



	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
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



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((cbPrntName == null) ? 0 : cbPrntName.hashCode());
		result = prime * result + ((cbcode == null) ? 0 : cbcode.hashCode());
		result = prime * result + ((cbname == null) ? 0 : cbname.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((cuCode == null) ? 0 : cuCode.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + (int) (cuSysSeq ^ (cuSysSeq >>> 32));
		result = prime * result + ((leCode == null) ? 0 : leCode.hashCode());
		result = prime * result + (int) (leSysSeq ^ (leSysSeq >>> 32));
		result = prime * result + ((status == null) ? 0 : status.hashCode());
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
		CounterPartyLookupForCBLimitDto other = (CounterPartyLookupForCBLimitDto) obj;
		if (cbPrntName == null) {
			if (other.cbPrntName != null)
				return false;
		} else if (!cbPrntName.equals(other.cbPrntName))
			return false;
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
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (cuCode == null) {
			if (other.cuCode != null)
				return false;
		} else if (!cuCode.equals(other.cuCode))
			return false;
		if (cuName == null) {
			if (other.cuName != null)
				return false;
		} else if (!cuName.equals(other.cuName))
			return false;
		if (cuSysSeq != other.cuSysSeq)
			return false;
		if (leCode == null) {
			if (other.leCode != null)
				return false;
		} else if (!leCode.equals(other.leCode))
			return false;
		if (leSysSeq != other.leSysSeq)
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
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



	
	
}
