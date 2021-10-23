package com.corrtec.core.setup.feepriority;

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

@Entity
@Table(name="feeprirtybsis", schema="crsetupadmin")
public class FeePriorityModel  extends BaseModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="FPB_SYS_SEQ")
	private long sysSeq;
	
	@Column(name="TBL_ID", length=20, nullable=true)
	private long tblID;
	
	@Column(name="PRNT_ROW_SYSSEQ", length=20, nullable=false)
	private long parentRowSysSeq;
	
	@Column(name="PRICNG_FR", length=10, nullable=false)
	private long setuppricingFor;
	
	@Column(name="PRIRTY", length=10, nullable=false)
	private long priority;
	
	@Version
	@Column(name="VERSION_NO", length=10, nullable=false)
	private int versionNo;

	
	
	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getTblID() {
		return tblID;
	}

	public void setTblID(long tblID) {
		this.tblID = tblID;
	}

	public long getParentRowSysSeq() {
		return parentRowSysSeq;
	}

	public void setParentRowSysSeq(long parentRowSysSeq) {
		this.parentRowSysSeq = parentRowSysSeq;
	}

	public long getSetuppricingFor() {
		return setuppricingFor;
	}

	public void setSetuppricingFor(long setuppricingFor) {
		this.setuppricingFor = setuppricingFor;
	}

	public long getPriority() {
		return priority;
	}

	public void setPriority(long priority) {
		this.priority = priority;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	@ManyToOne(optional=true)
	@JoinColumn(name="PRNT_ROW_SYSSEQ", referencedColumnName="PRD_SYS_SEQ", insertable=false, updatable=false)
	private ProductModel feepriorityProductModel;



	public ProductModel getFeepriorityProductModel() {
		return feepriorityProductModel;
	}

	public void setFeepriorityProductModel(ProductModel feepriorityProductModel) {
		this.feepriorityProductModel = feepriorityProductModel;
	}

	public FeePriorityModel(long sysSeq, long tblID, long parentRowSysSeq, long setuppricingFor, long priority,
			int versionNo, ProductModel feepriorityProductModel) {
		super();
		this.sysSeq = sysSeq;
		this.tblID = tblID;
		this.parentRowSysSeq = parentRowSysSeq;
		this.setuppricingFor = setuppricingFor;
		this.priority = priority;
		this.versionNo = versionNo;
		this.feepriorityProductModel = feepriorityProductModel;
	}
	
	
	public FeePriorityModel()
	{
		super();
	}


	 

}
