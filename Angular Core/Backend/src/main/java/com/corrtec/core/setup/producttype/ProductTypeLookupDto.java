package com.corrtec.core.setup.producttype;

public class ProductTypeLookupDto {
	
	private long sysSeq;

	private String productTypeCode;

	private String productTypeName;

	private Long status;
	
	private String statusDescr;
	
	public ProductTypeLookupDto()
	{
		
	}
	public ProductTypeLookupDto(long sysSeq, String productTypeCode, String productTypeName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.productTypeCode = productTypeCode;
		this.productTypeName = productTypeName;
		this.status = status;
		this.statusDescr = statusDescr;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getProductTypeCode() {
		return productTypeCode;
	}
	public void setProductTypeCode(String productTypeCode) {
		this.productTypeCode = productTypeCode;
	}
	public String getProductTypeName() {
		return productTypeName;
	}
	public void setProductTypeName(String productTypeName) {
		this.productTypeName = productTypeName;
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
