package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

public class CtryLimitSysSeqDto {

	private Long sysSeq;
	private String codeValue;
	private int reservationType;
	
	public CtryLimitSysSeqDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CtryLimitSysSeqDto(int reservationType,Long sysSeq, String codeValue) {
		super();
		this.sysSeq = sysSeq;
		this.codeValue =  (codeValue.indexOf(",")>=0) ? codeValue.substring(0, codeValue.indexOf(",")-1) : codeValue;
		this.reservationType = reservationType;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCodeValue() {
		return codeValue;
	}

	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	public int getReservationType() {
		return reservationType;
	}

	public void setReservationType(int reservationType) {
		this.reservationType = reservationType;
	}	
	
	
}
