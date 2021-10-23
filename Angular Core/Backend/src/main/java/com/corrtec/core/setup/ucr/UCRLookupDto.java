package com.corrtec.core.setup.ucr;

public class UCRLookupDto {

	private long sysSeq;

	private String ucrCode;

	private String ucrDescr;

	private int status;
	
	private String statusDescr;
	
   private String ucrSpRating;
	
	private String ucrMoodyRating;
	
	
	

	public UCRLookupDto()
	{
		
	}
	
	public UCRLookupDto(long sysSeq, String ucrCode, String ucrDescr, int status, String statusDescr,String ucrSpRating,
			String ucrMoodyRating) {
		super();
		this.sysSeq = sysSeq;
		this.ucrCode = ucrCode;
		this.ucrDescr = ucrDescr;
		this.status = status;
		this.statusDescr = statusDescr;
		this.ucrSpRating = ucrSpRating;
		this.ucrMoodyRating = ucrMoodyRating;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getUcrCode() {
		return ucrCode;
	}

	public void setUcrCode(String ucrCode) {
		this.ucrCode = ucrCode;
	}

	public String getUcrDescr() {
		return ucrDescr;
	}

	public void setUcrDescr(String ucrDescr) {
		this.ucrDescr = ucrDescr;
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
	public String getUcrSpRating() {
		return ucrSpRating;
	}

	public void setUcrSpRating(String ucrSpRating) {
		this.ucrSpRating = ucrSpRating;
	}

	public String getUcrMoodyRating() {
		return ucrMoodyRating;
	}

	public void setUcrMoodyRating(String ucrMoodyRating) {
		this.ucrMoodyRating = ucrMoodyRating;
	}



}
