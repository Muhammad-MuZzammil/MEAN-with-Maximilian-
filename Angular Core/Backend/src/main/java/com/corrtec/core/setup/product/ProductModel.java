package com.corrtec.core.setup.product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;
import com.corrtec.core.setup.feepriority.FeePriorityModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.producttype.ProductTypeModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Product'. it stores
 * data for all type of Products (Loans, LCs, Bonds etc). <br>
 * It has foreign key relationships with 'Product Type' and 'LGD' entities.
 * 
 * @author Afreen Ekraam
 * @see com.corrtec.core.setup.lgd.LGDModel
 * @see com.corrtec.core.setup.producttype.ProductTypeModel
 */

@Entity
@Table(name = "prdct", schema = "crsetupadmin")

public class ProductModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PRD_SYS_SEQ")
	private long sysSeq;

	@Column(name = "PRD_CODE", columnDefinition = "char(16)", unique = true)
	private String productCode;

	@Column(name = "PRD_NAME", length = 35, nullable = false)
	private String productName;

	@Column(name = "INTERFACECODE", length = 100, nullable = true)
	private String InterfaceCode;

	@Column(name = "FCILTY_CODE ", length = 16, nullable = true)
	private String fciltyCode;

	@Column(name = "INCDNTAL_DEAL_INDCTR", length = 2, nullable = true)
	private Integer incidentalDealIndicator;

	@Column(name = "LGD_SYS_SEQ", length = 10, nullable = true)
	private long lgdSysSeq;

	@Column(name = "BU_SYS_SEQ", length = 10, nullable = true)
	private long buSysSeq;

	@Column(name = "PRD_CATGRY", length = 2, nullable = true)
	private Integer productCategory;

	@Column(name = "RSK_DISTSETLMT_PERD", length = 10, nullable = true)
	private long rskDisPerd;

	@Column(name = "RSK_WEGT_FCTR", precision = 28, scale = 5, nullable = true)
	private BigDecimal riskWeightingPercentage;

	@Column(name = "PRD_LRS", length = 10, nullable = true)
	private long prdLrs;

	@Column(name = "IS_LIQUI_AFTRDAYS", nullable = true)
	private Integer isLiqAftDays;

	@Column(name = "LIQUI_AFTRDAYS", length = 10, nullable = true)
	private long liqAfterDays;

	@Column(name = "IS_ASST_CATGRU", nullable = true)
	private Integer isAssetCatogory;

	@Column(name = "IS_BAL_SHEET", nullable = true)
	private Integer isBalSheet;

	@Column(name = "FINACE_ACC", length = 50, nullable = true)
	private String financialAccounting;

	@Column(name = "MNGMT_ACC ", length = 50, nullable = true)
	private String managementtAccounting;

	@Column(name = "MIN_FEEBPPA", precision = 10, scale = 3, nullable = true)
	private BigDecimal minFeebppa;

	@Column(name = "PRODTYPE_SYS_SEQ", length = 10, nullable = true)
	private long productTypeSysSeq;

	@Column(name = "IS_CHNG_RSKWEGHTED_FCTR", nullable = true)
	private Integer isChRskWgdFactr;

	@Column(name = "IS_SILET_GUAR_EXPDATE", nullable = true)
	private Integer isSilentGuaranteeExpDate;

	@Column(name = "MIN_BPS", precision = 18, scale = 9, nullable = true)
	private BigDecimal minBps;

	@Column(name = "MAX_BPS", precision = 18, scale = 9, nullable = true)
	private BigDecimal maxBps;

	@Column(name = "CCY_SYS_SEQ", length = 10, nullable = true)
	private long ccySysSeq;

	@Column(name = "MIN_AMT", precision = 18, scale = 9, nullable = true)
	private BigDecimal minAmt;

	@Column(name = "MAX_AMT", precision = 18, scale = 9, nullable = true)
	private BigDecimal maxAmt;

	@Column(name = "OLD_PRODTYPE_SYSSEQ", length = 16, nullable = true)
	private Long oldProdSysSeq;

	@Column(name = "OLD_LGD_SYSSEQ", length = 16, nullable = true)
	private Long oldLgdSysSeq;

	@Column(name = "IS_LGD_REVALREQ", nullable = true)
	private Integer isLgdRevalReq;

	@Column(name = "IS_PRODTYPEP_REVALREQ", nullable = true)
	private Integer isProdTypepRevalreq;

	@Column(name = "STATUS", length = 10, nullable = false)
	private int status;

	@Version
	@Column(name = "VERSION_NO", length = 10, nullable = false)
	private int versionNo;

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

	public String getFciltyCode() {
		return fciltyCode;
	}

	public void setFciltyCode(String fciltyCode) {
		this.fciltyCode = fciltyCode;
	}

	public Integer getIncidentalDealIndicator() {
		return incidentalDealIndicator;
	}

	public void setIncidentalDealIndicator(Integer incidentalDealIndicator) {
		this.incidentalDealIndicator = incidentalDealIndicator;
	}

	public long getLgdSysSeq() {
		return lgdSysSeq;
	}

	public void setLgdSysSeq(long lgdSysSeq) {
		this.lgdSysSeq = lgdSysSeq;
	}

	public long getBuSysSeq() {
		return buSysSeq;
	}

	public void setBuSysSeq(long buSysSeq) {
		this.buSysSeq = buSysSeq;
	}

	public Integer getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(Integer productCategory) {
		this.productCategory = productCategory;
	}

	public long getRskDisPerd() {
		return rskDisPerd;
	}

	public void setRskDisPerd(long rskDisPerd) {
		this.rskDisPerd = rskDisPerd;
	}

	public BigDecimal getRiskWeightingPercentage() {
		return riskWeightingPercentage;
	}

	public void setRiskWeightingPercentage(BigDecimal riskWeightingPercentage) {
		this.riskWeightingPercentage = riskWeightingPercentage;
	}

	public long getPrdLrs() {
		return prdLrs;
	}

	public void setPrdLrs(long prdLrs) {
		this.prdLrs = prdLrs;
	}

	public Integer getIsLiqAftDays() {
		return isLiqAftDays;
	}

	public void setIsLiqAftDays(Integer isLiqAftDays) {
		this.isLiqAftDays = isLiqAftDays;
	}

	public long getLiqAfterDays() {
		return liqAfterDays;
	}

	public void setLiqAfterDays(long liqAfterDays) {
		this.liqAfterDays = liqAfterDays;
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

	public BigDecimal getMinFeebppa() {
		return minFeebppa;
	}

	public void setMinFeebppa(BigDecimal minFeebppa) {
		this.minFeebppa = minFeebppa;
	}

	public long getProductTypeSysSeq() {
		return productTypeSysSeq;
	}

	public void setProductTypeSysSeq(long productTypeSysSeq) {
		this.productTypeSysSeq = productTypeSysSeq;
	}

	public Integer getIsChRskWgdFactr() {
		return isChRskWgdFactr;
	}

	public void setIsChRskWgdFactr(Integer isChRskWgdFactr) {
		this.isChRskWgdFactr = isChRskWgdFactr;
	}

	public Integer getIsSilentGuaranteeExpDate() {
		return isSilentGuaranteeExpDate;
	}

	public void setIsSilentGuaranteeExpDate(Integer isSilentGuaranteeExpDate) {
		this.isSilentGuaranteeExpDate = isSilentGuaranteeExpDate;
	}

	public BigDecimal getMinBps() {
		return minBps;
	}

	public void setMinBps(BigDecimal minBps) {
		this.minBps = minBps;
	}

	public BigDecimal getMaxBps() {
		return maxBps;
	}

	public void setMaxBps(BigDecimal maxBps) {
		this.maxBps = maxBps;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public BigDecimal getMinAmt() {
		return minAmt;
	}

	public void setMinAmt(BigDecimal minAmt) {
		this.minAmt = minAmt;
	}

	public BigDecimal getMaxAmt() {
		return maxAmt;
	}

	public void setMaxAmt(BigDecimal maxAmt) {
		this.maxAmt = maxAmt;
	}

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

	public Integer getIsLgdRevalReq() {
		return isLgdRevalReq;
	}

	public void setIsLgdRevalReq(Integer isLgdRevalReq) {
		this.isLgdRevalReq = isLgdRevalReq;
	}

	public Integer getIsProdTypepRevalreq() {
		return isProdTypepRevalreq;
	}

	public void setIsProdTypepRevalreq(Integer isProdTypepRevalreq) {
		this.isProdTypepRevalreq = isProdTypepRevalreq;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "LGD_SYS_SEQ", referencedColumnName = "LGD_SYS_SEQ", insertable = false, updatable = false)
	private LGDModel lgdModel;

	public LGDModel getLgdModel() {
		return lgdModel;
	}

	public void setLgdModel(LGDModel lgdModel) {
		this.lgdModel = lgdModel;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "PRODTYPE_SYS_SEQ", referencedColumnName = "PRODTYPE_SYS_SEQ", insertable = false, updatable = false)
	private ProductTypeModel productTypeModel;

	public ProductTypeModel getProductTypeModel() {
		return productTypeModel;
	}

	public void setProductTypeModel(ProductTypeModel productTypeModel) {
		this.productTypeModel = productTypeModel;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	@JsonIgnore
	@OneToMany(mappedBy = "productModel", targetEntity = ApplicableFeeModel.class)
	private List<ApplicableFeeModel> applicableFeeModel;

	public List<ApplicableFeeModel> getApplicableFeeModel() {
		return applicableFeeModel;
	}

	public void setApplicableFeeModel(List<ApplicableFeeModel> applicableFeeModel) {
		this.applicableFeeModel = applicableFeeModel;
	}

	@JsonIgnore
	@OneToMany(mappedBy = "feepriorityProductModel", targetEntity = FeePriorityModel.class)
	private List<FeePriorityModel> feePriorityModel;

	public List<FeePriorityModel> getFeePriorityModel() {
		return feePriorityModel;
	}

	public void setFeePriorityModel(List<FeePriorityModel> feePriorityModel) {
		this.feePriorityModel = feePriorityModel;
	}

	public ProductModel() {
		super();
	}

	public ProductModel(long sysSeq, String productCode, String productName, String interfaceCode, String fciltyCode,
			Integer incidentalDealIndicator, long lgdSysSeq, long buSysSeq, Integer productCategory, long rskDisPerd,
			BigDecimal riskWeightingPercentage, long prdLrs, Integer isLiqAftDays, long liqAfterDays,
			Integer isAssetCatogory, Integer isBalSheet, String financialAccounting, String managementtAccounting,
			BigDecimal minFeebppa, long productTypeSysSeq, Integer isChRskWgdFactr, Integer isSilentGuaranteeExpDate,
			BigDecimal minBps, BigDecimal maxBps, long ccySysSeq, BigDecimal minAmt, BigDecimal maxAmt,
			Long oldProdSysSeq, Long oldLgdSysSeq, Integer isLgdRevalReq, Integer isProdTypepRevalreq, int status,
			int versionNo, LGDModel lgdModel, ProductTypeModel productTypeModel, StatusModel statusModel,
			List<ApplicableFeeModel> applicableFeeModel, List<FeePriorityModel> feePriorityModel) {
		super();
		this.sysSeq = sysSeq;
		this.productCode = productCode;
		this.productName = productName;
		InterfaceCode = interfaceCode;
		this.fciltyCode = fciltyCode;
		this.incidentalDealIndicator = incidentalDealIndicator;
		this.lgdSysSeq = lgdSysSeq;
		this.buSysSeq = buSysSeq;
		this.productCategory = productCategory;
		this.rskDisPerd = rskDisPerd;
		this.riskWeightingPercentage = riskWeightingPercentage;
		this.prdLrs = prdLrs;
		this.isLiqAftDays = isLiqAftDays;
		this.liqAfterDays = liqAfterDays;
		this.isAssetCatogory = isAssetCatogory;
		this.isBalSheet = isBalSheet;
		this.financialAccounting = financialAccounting;
		this.managementtAccounting = managementtAccounting;
		this.minFeebppa = minFeebppa;
		this.productTypeSysSeq = productTypeSysSeq;
		this.isChRskWgdFactr = isChRskWgdFactr;
		this.isSilentGuaranteeExpDate = isSilentGuaranteeExpDate;
		this.minBps = minBps;
		this.maxBps = maxBps;
		this.ccySysSeq = ccySysSeq;
		this.minAmt = minAmt;
		this.maxAmt = maxAmt;
		this.oldProdSysSeq = oldProdSysSeq;
		this.oldLgdSysSeq = oldLgdSysSeq;
		this.isLgdRevalReq = isLgdRevalReq;
		this.isProdTypepRevalreq = isProdTypepRevalreq;
		this.status = status;
		this.versionNo = versionNo;
		this.lgdModel = lgdModel;
		this.productTypeModel = productTypeModel;
		this.statusModel = statusModel;
		this.applicableFeeModel = applicableFeeModel;
		this.feePriorityModel = feePriorityModel;
	}

}
