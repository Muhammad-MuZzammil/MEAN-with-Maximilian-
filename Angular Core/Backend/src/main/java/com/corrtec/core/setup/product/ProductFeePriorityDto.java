package com.corrtec.core.setup.product;

public class ProductFeePriorityDto {

	
	private long sysSeq;
	
	private long setuppricingFor;
	
	private long priority;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getSetuppricingFor() {
		return setuppricingFor;
	}

	public void setSetuppricingFor(long setuppricingFor) {
		this.setuppricingFor = setuppricingFor;
	}

	public long getPriority() {
		return priority;
	}

	public void setPriority(long priority) {
		this.priority = priority;
	}

	public ProductFeePriorityDto(long sysSeq, long setuppricingFor, long priority) {
		super();
		this.sysSeq = sysSeq;
		this.setuppricingFor = setuppricingFor;
		this.priority = priority;
	}

	public ProductFeePriorityDto() {
		super();
	}
	
}
