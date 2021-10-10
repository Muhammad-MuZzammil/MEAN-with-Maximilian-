package com.corrtec.corrrisk.transaction.daa.pf;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PF", schema = "CORRRISKADMIN")
public class DAATransPfModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaTransPfModel", cascade = CascadeType.ALL)
	private Set<DAATransPfDetailModel> daaTransPfDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransPfModel", cascade = CascadeType.ALL)
	private Set<DAATransPfExposureModel> daaTransPfExposureModel = new HashSet<>();

	public DAATransPfModel() {
		super();
	}

	public void addPfDetailRow(DAATransPfDetailModel pfDetailRow) {
		this.daaTransPfDetailModel.add(pfDetailRow);
		pfDetailRow.setDaaTransPfModel(this);
	}

	public void addPfExposureRow(DAATransPfExposureModel pfExposureRow) {
		this.daaTransPfExposureModel.add(pfExposureRow);
		pfExposureRow.setDaaTransPfModel(this);

	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public long getPfSysSeq() {
		return pfSysSeq;
	}

	public void setPfSysSeq(long pfSysSeq) {
		this.pfSysSeq = pfSysSeq;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

	public Set<DAATransPfDetailModel> getDaaTransPfDetailModel() {
		return daaTransPfDetailModel;
	}

	public void setDaaTransPfDetailModel(Set<DAATransPfDetailModel> daaTransPfDetailModel) {
		this.daaTransPfDetailModel.addAll(daaTransPfDetailModel);
		daaTransPfDetailModel.forEach(t->{
			t.setDaaTransPfModel(this);
		});

	}

	public Set<DAATransPfExposureModel> getDaaTransPfExposureModel() {
		return daaTransPfExposureModel;
	}

	public void setDaaTransPfExposureModel(Set<DAATransPfExposureModel> daaTransPfExposureModel) {
		this.daaTransPfExposureModel.addAll(daaTransPfExposureModel);
		daaTransPfExposureModel.forEach(t->{
			t.setDaaTransPfModel(this);
			t.setSubmittedAmt(BigDecimal.ZERO);
			t.setSubmittedAmtCV(BigDecimal.ZERO);
			t.setBlockedAmt(BigDecimal.ZERO);
			t.setBlockedAmtCV(BigDecimal.ZERO);
			t.setUtilizedAmt(BigDecimal.ZERO);
			t.setUtilizedAmtCV(BigDecimal.ZERO);
			t.setMitigationAmt(BigDecimal.ZERO);
			t.setMitigatedAmtCV(BigDecimal.ZERO); 
		});
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
