package com.corrtec.core.setup.applicablefee;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.core.setup.riskfeetype.RiskFeeTypeModel;

/**
 * This is the POJO / model class for the business entity 'Product Applicable
 * Fees' (A child entity of 'Product' entity)
 * 
 * @author Afreek Ekram
 * @see com.corrtec.core.setup.product.ProductModel
 *
 */
@Entity
@Table(name = "prdctappfee", schema = "crsetupadmin")

public class ApplicableFeeModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "APPFEE_SYSSEQ")
	private long sysSeq;

	@Column(name = "PRNT_ROW_SYSSEQ", length = 20)
	private long prntRowSysSeq;

	@Column(name = "RSKFEE_TYPE_SYSSEQ", length = 20, nullable = false)
	private long riskFeeTypeSysSeq;

	@Column(name = "PRD_FEETYPE", length = 2)
	private Integer prdFeeType;

	@Column(name = "IS_MADTRY", nullable = false)
	private Integer isMandatory;

	@Column(name = "TBL_ID", length = 20, nullable = true)
	private long tblID;

	@Column(name = "REC_SYSSEQ", length = 20, nullable = true)
	private long recSysSeq;

	@Column(name = "STUP_OBJ", length = 20, nullable = true)
	private long stupObj;

	@Version
	@Column(name = "VERSION_NO", length = 10, nullable = false)
	private int versionNo;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getPrntRowSysSeq() {
		return prntRowSysSeq;
	}

	public void setPrntRowSysSeq(long prntRowSysSeq) {
		this.prntRowSysSeq = prntRowSysSeq;
	}

	public long getRiskFeeTypeSysSeq() {
		return riskFeeTypeSysSeq;
	}

	public void setRiskFeeTypeSysSeq(long riskFeeTypeSysSeq) {
		this.riskFeeTypeSysSeq = riskFeeTypeSysSeq;
	}

	public Integer getPrdFeeType() {
		return prdFeeType;
	}

	public void setPrdFeeType(Integer prdFeeType) {
		this.prdFeeType = prdFeeType;
	}

	public Integer getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(Integer isMandatory) {
		this.isMandatory = isMandatory;
	}

	public long getTblID() {
		return tblID;
	}

	public void setTblID(long tblID) {
		this.tblID = tblID;
	}

	public long getRecSysSeq() {
		return recSysSeq;
	}

	public void setRecSysSeq(long recSysSeq) {
		this.recSysSeq = recSysSeq;
	}

	public long getStupObj() {
		return stupObj;
	}

	public void setStupObj(long stupObj) {
		this.stupObj = stupObj;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "RSKFEE_TYPE_SYSSEQ", referencedColumnName = "RSKFEE_TYPE_SYSSEQ", insertable = false, updatable = false)
	private RiskFeeTypeModel riskFeeTypeModel;

	public RiskFeeTypeModel getRiskFeeTypeModel() {
		return riskFeeTypeModel;
	}

	public void setRiskFeeTypeModel(RiskFeeTypeModel riskFeeTypeModel) {
		this.riskFeeTypeModel = riskFeeTypeModel;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "REC_SYSSEQ", referencedColumnName = "PRD_SYS_SEQ", insertable = false, updatable = false)
	private ProductModel productModel;

	public ProductModel getProductModel() {
		return productModel;
	}

	public void setProductModel(ProductModel productModel) {
		this.productModel = productModel;
	}

	public ApplicableFeeModel() {
		super();
	}

	public ApplicableFeeModel(long sysSeq, long prntRowSysSeq, long riskFeeTypeSysSeq, Integer prdFeeType,
			Integer isMandatory, long tblID, long recSysSeq, long stupObj, int versionNo,
			RiskFeeTypeModel riskFeeTypeModel, ProductModel productModel) {
		super();
		this.sysSeq = sysSeq;
		this.prntRowSysSeq = prntRowSysSeq;
		this.riskFeeTypeSysSeq = riskFeeTypeSysSeq;
		this.prdFeeType = prdFeeType;
		this.isMandatory = isMandatory;
		this.tblID = tblID;
		this.recSysSeq = recSysSeq;
		this.stupObj = stupObj;
		this.versionNo = versionNo;
		this.riskFeeTypeModel = riskFeeTypeModel;
		this.productModel = productModel;
	}

}
