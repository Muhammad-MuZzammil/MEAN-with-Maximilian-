package com.corrtec.corrrisk.transaction.daa.cust;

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

import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_CB", schema = "CORRRISKADMIN")
public class DAATransCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;
	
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

	@OneToMany(mappedBy = "daaTransCustModel", cascade = CascadeType.ALL)
	private Set<DAATransCustDetailModel> daaTransCustDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransCustModel", cascade = CascadeType.ALL)
	private Set<DAATransCustDetailOptionalModel> daaTransCustDetailOptionalModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransCustModel", cascade = CascadeType.ALL)
	private Set<DAATransCustExposureModel> daaTransCustExposureModel = new HashSet<>();

	public DAATransCustModel() {
		super();
	}

	public void addCustDetailRow(DAATransCustDetailModel custDetailRow) {
		this.daaTransCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransCustModel(this);
	}

	public void addCustExposureRow(DAATransCustExposureModel custExposureRow) {
		this.daaTransCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransCustModel(this);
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

	public Set<DAATransCustDetailModel> getDaaTransCustDetailModel() {
		return daaTransCustDetailModel;
	}

	public void setDaaTransCustDetailModel(Set<DAATransCustDetailModel> daaTransCustDetailModel) {
		
		this.daaTransCustDetailModel.addAll(daaTransCustDetailModel);
		daaTransCustDetailModel.forEach(t->{
			t.setDaaTransCustModel(this);
		});
		//custDetailRow.setDaaTransCustModel(this);
		
	}

	public Set<DAATransCustExposureModel> getDaaTransCustExposureModel() {
		return daaTransCustExposureModel;
	}

	public void setDaaTransCustExposureModel(Set<DAATransCustExposureModel> daaTransCustExposureModel) {
		this.daaTransCustExposureModel.addAll(daaTransCustExposureModel);
		daaTransCustExposureModel.forEach(t->{
			t.setDaaTransCustModel(this);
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

	public Set<DAATransCustDetailOptionalModel> getDaaTransCustDetailOptionalModel() {
		return daaTransCustDetailOptionalModel;
	}

	public void setDaaTransCustDetailOptionalModel(Set<DAATransCustDetailOptionalModel> daaTransCustDetailOptionalModel) {
		this.daaTransCustDetailOptionalModel.addAll(daaTransCustDetailOptionalModel);
		daaTransCustDetailOptionalModel.forEach(t->{
			t.setDaaTransCustModel(this);
		});
	}

}
