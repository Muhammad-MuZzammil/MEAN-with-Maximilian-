package com.corrtec.core.setup.customergroup;

public class CustomerGroupLookupDto {
	private long sysSeq;

	private String customerGroupCode;

	private String customerGroupName;

	private Long status;
	
	private String statusDescr;

	public CustomerGroupLookupDto()
	{
		
	}
	
	public CustomerGroupLookupDto(long sysSeq, String customerGroupCode, String customerGroupName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.customerGroupCode = customerGroupCode;
		this.customerGroupName = customerGroupName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCustomerGroupCode() {
		return customerGroupCode;
	}

	public void setCustomerGroupCode(String customerGroupCode) {
		this.customerGroupCode = customerGroupCode;
	}

	public String getCustomerGroupName() {
		return customerGroupName;
	}

	public void setCustomerGroupName(String customerGroupName) {
		this.customerGroupName = customerGroupName;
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
