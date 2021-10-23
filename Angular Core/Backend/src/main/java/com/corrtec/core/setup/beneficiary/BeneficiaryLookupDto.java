package com.corrtec.core.setup.beneficiary;

public class BeneficiaryLookupDto {

	private Long sysSeq;

	private String beneCode;

	private String beneName;

	private int status;

	private String statusDescr;
	
	private String hoCtryName;

	public BeneficiaryLookupDto() {

	}

	

	public BeneficiaryLookupDto(Long sysSeq, String beneCode, String beneName, int status, String statusDescr,
			String hoCtryName) {
		super();
		this.sysSeq = sysSeq;
		this.beneCode = beneCode;
		this.beneName = beneName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.hoCtryName = hoCtryName;
	}



	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getBeneCode() {
		return beneCode;
	}

	public void setBeneCode(String beneCode) {
		this.beneCode = beneCode;
	}
	
	

	public String getHoCtryName() {
		return hoCtryName;
	}



	public void setHoCtryName(String hoCtryName) {
		this.hoCtryName = hoCtryName;
	}



	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
}
