package com.corrtec.core.setup.product;

public class ProductLookupDto {

	private long sysSeq;

	private String productCode;

	private String productName;

	private Long status;

	private String statusDescr;

	private long lgdSysSeq;

	private String lgdName;

	private Integer productCategory;

	private Integer incidentalDealIndicator;

	public ProductLookupDto() {
	}

	public ProductLookupDto(long sysSeq, String productCode, String productName, Long status, String statusDescr,
			long lgdSysSeq, String lgdName, Integer productCategory, Integer incidentalDealIndicator) {
		super();
		this.sysSeq = sysSeq;
		this.productCode = productCode;
		this.productName = productName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.lgdSysSeq = lgdSysSeq;
		this.lgdName = lgdName;
		this.productCategory = productCategory;
		this.incidentalDealIndicator = incidentalDealIndicator;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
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

	public long getLgdSysSeq() {
		return lgdSysSeq;
	}

	public void setLgdSysSeq(long lgdSysSeq) {
		this.lgdSysSeq = lgdSysSeq;
	}

	public String getLgdName() {
		return lgdName;
	}

	public void setLgdName(String lgdName) {
		this.lgdName = lgdName;
	}

	public Integer getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(Integer productCategory) {
		this.productCategory = productCategory;
	}

	public Integer getIncidentalDealIndicator() {
		return incidentalDealIndicator;
	}

	public void setIncidentalDealIndicator(Integer incidentalDealIndicator) {
		this.incidentalDealIndicator = incidentalDealIndicator;
	}

}
