package com.corrtec.core.setup.goods;

public class GoodsLookupDto {

	private long sysSeq;

	private String gdsCode;

	private String gdsName;

	private Long status;

	private String statusDescr;
	
	private byte gdsIsRequiredComments;

	public GoodsLookupDto() {

	}

	

	public GoodsLookupDto(long sysSeq, String gdsCode, String gdsName, Long status, String statusDescr,
			byte gdsIsRequiredComments) {
		super();
		this.sysSeq = sysSeq;
		this.gdsCode = gdsCode;
		this.gdsName = gdsName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.gdsIsRequiredComments = gdsIsRequiredComments;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getGdsCode() {
		return gdsCode;
	}

	public void setGdsCode(String gdsCode) {
		this.gdsCode = gdsCode;
	}

	public String getGdsName() {
		return gdsName;
	}

	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}
	
	

	public byte getGdsIsRequiredComments() {
		return gdsIsRequiredComments;
	}



	public void setGdsIsRequiredComments(byte gdsIsRequiredComments) {
		this.gdsIsRequiredComments = gdsIsRequiredComments;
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
