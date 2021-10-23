package com.corrtec.corrrisk.transaction.daa.ctry;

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
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_CTRY", schema = "CORRRISKADMIN")
public class DAATransCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;
	
	@Column(name = "CTRY_SYS_SEQ")
	private long ctrySysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel ctryModel;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel dealActorModel;

	@Column(name = "GUAR_SYS_SEQ")
	private Long guarSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaTransCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransCtryDetailModel> daaTransCtryDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransCtryDetailOptionalModel> daaTransCtryDetailOptionalModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransCtryExposureModel> daaTransCtryExposureModel = new HashSet<>();

	@ManyToOne(optional = false)
	@JoinColumn(name = "DL_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private TransactionModel transactionModel;

	public void addCtryDetailRow(DAATransCtryDetailModel ctryDetailRow) {
		this.daaTransCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransCtryModel(this);
	}

	public void addCtryExposureRow(DAATransCtryExposureModel ctryExposureRow) {
		this.daaTransCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransCtryModel(this);
	}

	public Set<DAATransCtryDetailModel> getDaaTransCtryDetailModel() {
		return daaTransCtryDetailModel;
	}

	public void setDaaTransCtryDetailModel(Set<DAATransCtryDetailModel> daaTransCtryDetailModel) {
		this.daaTransCtryDetailModel.addAll(daaTransCtryDetailModel);
		daaTransCtryDetailModel.forEach(t->{
			t.setDaaTransCtryModel(this);
		});
	}

	public Set<DAATransCtryExposureModel> getDaaTransCtryExposureModel() {
		return daaTransCtryExposureModel;
	}

	public void setDaaTransCtryExposureModel(Set<DAATransCtryExposureModel> daaTransCtryExposureModel) {
		this.daaTransCtryExposureModel.addAll(daaTransCtryExposureModel);
		daaTransCtryExposureModel.forEach(t->{
			t.setDaaTransCtryModel(this);
			
			t.setSubmittedAmt(BigDecimal.ZERO);
			t.setSubmittedAmtCv(BigDecimal.ZERO);
			t.setBlockedAmt(BigDecimal.ZERO);
			t.setBlockedAmtCv(BigDecimal.ZERO);
			t.setUtilizedAmt(BigDecimal.ZERO);
			t.setUtilizedAmtCv(BigDecimal.ZERO);
			t.setMitigationAmt(BigDecimal.ZERO);
			t.setMitigationAmtCv(BigDecimal.ZERO);
			
		});
	}

	public Set<DAATransCtryDetailOptionalModel> getDaaTransCtryDetailOptionalModel() {
		return daaTransCtryDetailOptionalModel;
	}

	public void setDaaTransCtryDetailOptionalModel(Set<DAATransCtryDetailOptionalModel> daaTransCtryDetailOptionalModel) {
		this.daaTransCtryDetailOptionalModel.addAll(daaTransCtryDetailOptionalModel);
		daaTransCtryDetailOptionalModel.forEach(t->{
			t.setDaaTransCtryModel(this);
		});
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

	public long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public Long getGuarSysSeq() {
		return guarSysSeq;
	}

	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + ((ctryModel == null) ? 0 : ctryModel.hashCode());
		result = prime * result + (int) (ctrySysSeq ^ (ctrySysSeq >>> 32));
		result = prime * result + ((daaTransCtryDetailModel == null) ? 0 : daaTransCtryDetailModel.hashCode());
		result = prime * result + ((daaTransCtryExposureModel == null) ? 0 : daaTransCtryExposureModel.hashCode());
		result = prime * result + ((dealActorModel == null) ? 0 : dealActorModel.hashCode());
		result = prime * result + (int) (dealSysSeq ^ (dealSysSeq >>> 32));
		result = prime * result + (int) (dealTypeSysSeq ^ (dealTypeSysSeq >>> 32));
		result = prime * result + ((guarSysSeq == null) ? 0 : guarSysSeq.hashCode());
		result = prime * result + isBlockLimit;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		DAATransCtryModel other = (DAATransCtryModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (ctryModel == null) {
			if (other.ctryModel != null)
				return false;
		} else if (!ctryModel.equals(other.ctryModel))
			return false;
		if (ctrySysSeq != other.ctrySysSeq)
			return false;
		if (daaTransCtryDetailModel == null) {
			if (other.daaTransCtryDetailModel != null)
				return false;
		} else if (!daaTransCtryDetailModel.equals(other.daaTransCtryDetailModel))
			return false;
		if (daaTransCtryExposureModel == null) {
			if (other.daaTransCtryExposureModel != null)
				return false;
		} else if (!daaTransCtryExposureModel.equals(other.daaTransCtryExposureModel))
			return false;
		if (dealActorModel == null) {
			if (other.dealActorModel != null)
				return false;
		} else if (!dealActorModel.equals(other.dealActorModel))
			return false;
		if (dealSysSeq != other.dealSysSeq)
			return false;
		if (dealTypeSysSeq != other.dealTypeSysSeq)
			return false;
		if (guarSysSeq == null) {
			if (other.guarSysSeq != null)
				return false;
		} else if (!guarSysSeq.equals(other.guarSysSeq))
			return false;
		if (isBlockLimit != other.isBlockLimit)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

}
