package com.corrtec.corrrisk.transactionamendment.daa.ctry;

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
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TA_CTRY", schema = "CORRRISKADMIN")
public class DAATransAmendCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TA_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionAmendmentModel transAmendModel;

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

	@OneToMany(mappedBy = "daaTransAmendCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCtryDetailModel> daaTransAmendCtryDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransAmendCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCtryDetailOptionalModel> daaTransAmendCtryDetailOptionalModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransAmendCtryModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendCtryExposureModel> daaTransAmendCtryExposureModel = new HashSet<>();


	public void addCtryDetailRow(DAATransAmendCtryDetailModel ctryDetailRow) {
		this.daaTransAmendCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransAmendCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransAmendCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransAmendCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransAmendCtryModel(this);
	}

	public void addCtryExposureRow(DAATransAmendCtryExposureModel ctryExposureRow) {
		this.daaTransAmendCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransAmendCtryModel(this);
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

	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public TransactionModel getTransModel() {
		return transModel;
	}

	public void setTransModel(TransactionModel transModel) {
		this.transModel = transModel;
	}

	public TransactionAmendmentModel getTransAmendModel() {
		return transAmendModel;
	}

	public void setTransAmendModel(TransactionAmendmentModel transAmendModel) {
		this.transAmendModel = transAmendModel;
	}

	public long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public CountryModel getCtryModel() {
		return ctryModel;
	}

	public void setCtryModel(CountryModel ctryModel) {
		this.ctryModel = ctryModel;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public SysActortypeModel getDealActorModel() {
		return dealActorModel;
	}

	public void setDealActorModel(SysActortypeModel dealActorModel) {
		this.dealActorModel = dealActorModel;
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

	public Set<DAATransAmendCtryDetailModel> getDaaTransAmendCtryDetailModel() {
		return daaTransAmendCtryDetailModel;
	}

	public void setDaaTransAmendCtryDetailModel(Set<DAATransAmendCtryDetailModel> daaTransAmendCtryDetailModel) {
		this.daaTransAmendCtryDetailModel = daaTransAmendCtryDetailModel;
	}

	public Set<DAATransAmendCtryDetailOptionalModel> getDaaTransAmendCtryDetailOptionalModel() {
		return daaTransAmendCtryDetailOptionalModel;
	}

	public void setDaaTransAmendCtryDetailOptionalModel(
			Set<DAATransAmendCtryDetailOptionalModel> daaTransAmendCtryDetailOptionalModel) {
		this.daaTransAmendCtryDetailOptionalModel = daaTransAmendCtryDetailOptionalModel;
	}

	public Set<DAATransAmendCtryExposureModel> getDaaTransAmendCtryExposureModel() {
		return daaTransAmendCtryExposureModel;
	}

	public void setDaaTransAmendCtryExposureModel(Set<DAATransAmendCtryExposureModel> daaTransAmendCtryExposureModel) {
		this.daaTransAmendCtryExposureModel = daaTransAmendCtryExposureModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + ((ctryModel == null) ? 0 : ctryModel.hashCode());
		result = prime * result + (int) (ctrySysSeq ^ (ctrySysSeq >>> 32));
		result = prime * result
				+ ((daaTransAmendCtryDetailModel == null) ? 0 : daaTransAmendCtryDetailModel.hashCode());
		result = prime * result + ((daaTransAmendCtryDetailOptionalModel == null) ? 0
				: daaTransAmendCtryDetailOptionalModel.hashCode());
		result = prime * result
				+ ((daaTransAmendCtryExposureModel == null) ? 0 : daaTransAmendCtryExposureModel.hashCode());
		result = prime * result + ((dealActorModel == null) ? 0 : dealActorModel.hashCode());
		result = prime * result + (int) (dealSysSeq ^ (dealSysSeq >>> 32));
		result = prime * result + (int) (dealTypeSysSeq ^ (dealTypeSysSeq >>> 32));
		result = prime * result + ((guarSysSeq == null) ? 0 : guarSysSeq.hashCode());
		result = prime * result + isBlockLimit;
		result = prime * result + (int) (parentDealSysSeq ^ (parentDealSysSeq >>> 32));
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((transAmendModel == null) ? 0 : transAmendModel.hashCode());
		result = prime * result + ((transModel == null) ? 0 : transModel.hashCode());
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
		DAATransAmendCtryModel other = (DAATransAmendCtryModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (ctryModel == null) {
			if (other.ctryModel != null)
				return false;
		} else if (!ctryModel.equals(other.ctryModel))
			return false;
		if (ctrySysSeq != other.ctrySysSeq)
			return false;
		if (daaTransAmendCtryDetailModel == null) {
			if (other.daaTransAmendCtryDetailModel != null)
				return false;
		} else if (!daaTransAmendCtryDetailModel.equals(other.daaTransAmendCtryDetailModel))
			return false;
		if (daaTransAmendCtryDetailOptionalModel == null) {
			if (other.daaTransAmendCtryDetailOptionalModel != null)
				return false;
		} else if (!daaTransAmendCtryDetailOptionalModel.equals(other.daaTransAmendCtryDetailOptionalModel))
			return false;
		if (daaTransAmendCtryExposureModel == null) {
			if (other.daaTransAmendCtryExposureModel != null)
				return false;
		} else if (!daaTransAmendCtryExposureModel.equals(other.daaTransAmendCtryExposureModel))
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
		if (parentDealSysSeq != other.parentDealSysSeq)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (transAmendModel == null) {
			if (other.transAmendModel != null)
				return false;
		} else if (!transAmendModel.equals(other.transAmendModel))
			return false;
		if (transModel == null) {
			if (other.transModel != null)
				return false;
		} else if (!transModel.equals(other.transModel))
			return false;
		return true;
	}

	
	
	
}
