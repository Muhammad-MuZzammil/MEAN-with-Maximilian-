package com.corrtec.corrrisk.transactionamendment.daa.cust;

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

import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TA_CB", schema = "CORRRISKADMIN")
public class DAATransAmendCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TA_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionAmendmentModel transAmendModel;

	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "GUAR_SYS_SEQ")
	private Long guarSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel dealActorModel;

	@Column(name = "CB_SYS_SEQ")
	private long cbSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CB_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel cpModel;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaTransAmendCustModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCustDetailModel> daaTransAmendCustDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransAmendCustModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCustDetailOptionalModel> daaTransAmendCustDetailOptionalModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransAmendCustModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCustExposureModel> daaTransAmendCustExposureModel = new HashSet<>();

	public DAATransAmendCustModel() {
		super();
	}

	public void addCustDetailRow(DAATransAmendCustDetailModel custDetailRow) {
		this.daaTransAmendCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransAmendCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransAmendCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransAmendCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransAmendCustModel(this);
	}

	public void addCustExposureRow(DAATransAmendCustExposureModel custExposureRow) {
		this.daaTransAmendCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransAmendCustModel(this);
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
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

	public Long getGuarSysSeq() {
		return guarSysSeq;
	}

	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public long getCbSysSeq() {
		return cbSysSeq;
	}

	public void setCbSysSeq(long cbSysSeq) {
		this.cbSysSeq = cbSysSeq;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

	public Set<DAATransAmendCustDetailModel> getDaaTransAmendCustDetailModel() {
		return daaTransAmendCustDetailModel;
	}

	public void setDaaTransAmendCustDetailModel(Set<DAATransAmendCustDetailModel> daaTransAmendCustDetailModel) {
		this.daaTransAmendCustDetailModel = daaTransAmendCustDetailModel;
	}

	public Set<DAATransAmendCustExposureModel> getDaaTransAmendCustExposureModel() {
		return daaTransAmendCustExposureModel;
	}

	public void setDaaTransAmendCustExposureModel(Set<DAATransAmendCustExposureModel> daaTransAmendCustExposureModel) {
		this.daaTransAmendCustExposureModel = daaTransAmendCustExposureModel;
	}

	public Set<DAATransAmendCustDetailOptionalModel> getDaaTransAmendCustDetailOptionalModel() {
		return daaTransAmendCustDetailOptionalModel;
	}

	public void setDaaTransAmendCustDetailOptionalModel(
			Set<DAATransAmendCustDetailOptionalModel> daaTransAmendCustDetailOptionalModel) {
		this.daaTransAmendCustDetailOptionalModel = daaTransAmendCustDetailOptionalModel;
	}

}
