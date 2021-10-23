package com.corrtec.core.setup.product;

/**
 * This is the Dto for the Grid Screen of the business entity 'Product'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Natesh Kumar
 * @see com.corrtec.core.setup.product.ProductModel
 */

public class ProductGridDto {

	private long sysSeq;

	private String productCode;

	private String productName;

	private String statusDescr;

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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public ProductGridDto() {
	}

	public ProductGridDto(long sysSeq, String productCode, String productName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.productCode = productCode;
		this.productName = productName;
		this.statusDescr = statusDescr;
	}

}
