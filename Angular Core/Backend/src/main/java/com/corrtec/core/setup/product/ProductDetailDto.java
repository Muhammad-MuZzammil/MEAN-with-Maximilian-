package com.corrtec.core.setup.product;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

/**
 * This is the Dto for the Detail screen of the business entity 'Product' <br>
 * It contains data attributes which are required on the UI detail screen.
 * 
 * @author Natesh Kumar
 * @see com.corrtec.core.setup.product.ProductModel
 */
public class ProductDetailDto {

	private long sysSeq;

	@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{product.prdCode.pattern}")
	@Size(max = 16, message = "{product.prdCode.size}")
	@NotBlank(message = "{product.prdCode.notBlank}")
	private String productCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{product.prdName.pattern}")
	@Size(max = 35, message = "{product.prdName.size}")
	@NotBlank(message = "{product.prdName.notBlank}")
	private String productName;

	private String InterfaceCode;

	private Integer incidentalDealIndicator;

	private Integer productCategory;

	private BigDecimal riskWeightingPercentage;

	private String financialAccounting;

	private String managementtAccounting;

	private Integer isSilentGuaranteeExpDate;

	private Integer isAssetCatogory;

	private Integer isBalSheet;

	@NotNull(message = "{product.status.notNull}")
	private long status;

	private String statusDescr;

	private int versionNo;

	private long productTypeSysSeq;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{product.prdTypeName.pattern}")
//	@Size( max=50, message="{product.prdTypeName.size}")
	@NotBlank(message = "{product.prdTypeName.notBlank}")
	private String productTypeName;

	private long lgdSysSeq;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{product.prdLgdName.pattern}")
//	@Size( max=35, message="{product.prdLgdName.size}")
//	@NotBlank(message="{product.prdLgdName.notBlank}")
	private String lgdName;
	private Long oldProdSysSeq;

	private Long oldLgdSysSeq;

	public ProductDetailDto() {

	}

	public ProductDetailDto(long sysSeq, String productCode, String productName, String interfaceCode,
			Integer incidentalDealIndicator, Integer productCategory, BigDecimal riskWeightingPercentage,
			String financialAccounting, String managementtAccounting, Integer isSilentGuaranteeExpDate,
			Integer isAssetCatogory, long status, String statusDescr, int versionNo, long productTypeSysSeq,
			String productTypeName, long lgdSysSeq, String lgdName, Integer isBalSheet, Long oldProdSysSeq,
			Long oldLgdSysSeq) {
		super();
		this.sysSeq = sysSeq;
		this.productCode = productCode;
		this.productName = productName;
		InterfaceCode = interfaceCode;
		this.incidentalDealIndicator = incidentalDealIndicator;
		this.productCategory = productCategory;
		this.riskWeightingPercentage = riskWeightingPercentage;
		this.financialAccounting = financialAccounting;
		this.managementtAccounting = managementtAccounting;
		this.isSilentGuaranteeExpDate = isSilentGuaranteeExpDate;
		this.isAssetCatogory = isAssetCatogory;
		this.status = status;
		this.isBalSheet = isBalSheet;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
		this.productTypeSysSeq = productTypeSysSeq;
		this.productTypeName = productTypeName;
		this.lgdSysSeq = lgdSysSeq;
		this.lgdName = lgdName;
		this.oldProdSysSeq = oldProdSysSeq;
		this.oldLgdSysSeq = oldLgdSysSeq;
	}

//	public ProductDetailDto(ProductModel productModel) {
//	
//		super();
//		
//		this.sysSeq = productModel.getSysSeq();
//		this.productCode = productModel.getProductCode();
//		this.productName = productModel.getProductName();
//		InterfaceCode = productModel.getInterfaceCode();
//		this.incidentalDealIndicator = productModel.getIncidentalDealIndicator();
//		this.productCategory = productModel.getProductCategory();
//		this.financialAccounting = productModel.getFinancialAccounting();
//		this.managementtAccounting = productModel.getManagementtAccounting();
//		this.isSilentGuaranteeExpDate = productModel.getIsSilentGuaranteeExpDate();
//		this.status = productModel.getStatus();
//		this.statusDescr = productModel.getStatusModel().getStatusDescr();
//		this.versionNo = productModel.getVersionNo();
//		this.productTypeSysSeq = productModel.getProductTypeSysSeq();
//		this.productTypeName = productModel.getProductTypeModel().getProductTypeName();
//		this.lgdSysSeq = productModel.getLgdSysSeq();
//		this.lgdName = productModel.getLgdModel().getLgdName();
//		this.isAssetCatogory = productModel.getIsAssetCatogory();
//		this.riskWeightingPercentage = productModel.getRiskWeightingPercentage();
//	
//		
//	}

	public Long getOldProdSysSeq() {
		return oldProdSysSeq;
	}

	public void setOldProdSysSeq(Long oldProdSysSeq) {
		this.oldProdSysSeq = oldProdSysSeq;
	}

	public Long getOldLgdSysSeq() {
		return oldLgdSysSeq;
	}

	public void setOldLgdSysSeq(Long oldLgdSysSeq) {
		this.oldLgdSysSeq = oldLgdSysSeq;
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

	public String getInterfaceCode() {
		return InterfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
		InterfaceCode = interfaceCode;
	}

	public Integer getIncidentalDealIndicator() {
		return incidentalDealIndicator;
	}

	public void setIncidentalDealIndicator(Integer incidentalDealIndicator) {
		this.incidentalDealIndicator = incidentalDealIndicator;
	}

	public Integer getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(Integer productCategory) {
		this.productCategory = productCategory;
	}

	public BigDecimal getRiskWeightingPercentage() {
		return riskWeightingPercentage;
	}

	public void setRiskWeightingPercentage(BigDecimal riskWeightingPercentage) {
		this.riskWeightingPercentage = riskWeightingPercentage;
	}

	public String getFinancialAccounting() {
		return financialAccounting;
	}

	public void setFinancialAccounting(String financialAccounting) {
		this.financialAccounting = financialAccounting;
	}

	public String getManagementtAccounting() {
		return managementtAccounting;
	}

	public void setManagementtAccounting(String managementtAccounting) {
		this.managementtAccounting = managementtAccounting;
	}

	public Integer getIsSilentGuaranteeExpDate() {
		return isSilentGuaranteeExpDate;
	}

	public void setIsSilentGuaranteeExpDate(Integer isSilentGuaranteeExpDate) {
		this.isSilentGuaranteeExpDate = isSilentGuaranteeExpDate;
	}

	public Integer getIsAssetCatogory() {
		return isAssetCatogory;
	}

	public void setIsAssetCatogory(Integer isAssetCatogory) {
		this.isAssetCatogory = isAssetCatogory;
	}

	public Integer getIsBalSheet() {
		return isBalSheet;
	}

	public void setIsBalSheet(Integer isBalSheet) {
		this.isBalSheet = isBalSheet;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public long getProductTypeSysSeq() {
		return productTypeSysSeq;
	}

	public void setProductTypeSysSeq(long productTypeSysSeq) {
		this.productTypeSysSeq = productTypeSysSeq;
	}

	public String getProductTypeName() {
		return productTypeName;
	}

	public void setProductTypeName(String productTypeName) {
		this.productTypeName = productTypeName;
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

}