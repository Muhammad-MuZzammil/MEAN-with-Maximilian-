package com.corrtec.corrrisk.distamend.daa.agr;

import java.util.ArrayList;
import java.util.List;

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
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;

/**
 * @author SGD
 */


@Entity
@Table(name = "DL_APP_TRX_DA_AGR", schema = "CORRRISKADMIN")
public class DAATransDistributionAmendAgrModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_DA_AGR_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;

	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;


	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel dealActorModel;
	
	@Column(name = "UW_SYS_SEQ")
	private long uwSysSeq;


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	
	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy="daaTransDistributionAmendAgrModel", cascade=CascadeType.ALL)
	private List<DAATransDistributionAmendAgrDetailModel> daaTransDistributionAmendAgrDetailModel = new ArrayList<>();
	
	@OneToMany(mappedBy="daaTransDistributionAmendAgrModel", cascade=CascadeType.ALL)
	private List<DAATransDistributionAmendAgrExposureModel> daaTransDistributionAmendAgrExposureModel = new ArrayList<>();

	
	public DAATransDistributionAmendAgrModel() {
		super();
	}

    public void addAgrDetailRow(DAATransDistributionAmendAgrDetailModel agrDetailRow) {
    	this.daaTransDistributionAmendAgrDetailModel.add(agrDetailRow);
    	agrDetailRow.setDaaTransDistributionAmendAgrModel(this);
    }


    public void addAgrExposureRow(DAATransDistributionAmendAgrExposureModel agrExposureRow) {
    	this.daaTransDistributionAmendAgrExposureModel.add(agrExposureRow);
    	agrExposureRow.setDaaTransDistributionAmendAgrModel(this);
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


	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SysActortypeModel getDealActorModel() {
		return dealActorModel;
	}

	public void setDealActorModel(SysActortypeModel dealActorModel) {
		this.dealActorModel = dealActorModel;
	}

	public long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	
	public CounterPartyModel getUwModel() {
		return uwModel;
	}

	public void setUwModel(CounterPartyModel uwModel) {
		this.uwModel = uwModel;
	}

	public List<DAATransDistributionAmendAgrDetailModel> getDaaTransDistributionAmendAgrDetailModel() {
		return daaTransDistributionAmendAgrDetailModel;
	}

	public void setDaaTransDistributionAmendAgrDetailModel(
			List<DAATransDistributionAmendAgrDetailModel> daaTransDistributionAmendAgrDetailModel) {
		this.daaTransDistributionAmendAgrDetailModel = daaTransDistributionAmendAgrDetailModel;
	}

	public List<DAATransDistributionAmendAgrExposureModel> getDaaTransDistributionAmendAgrExposureModel() {
		return daaTransDistributionAmendAgrExposureModel;
	}

	public void setDaaTransDistributionAmendAgrExposureModel(
			List<DAATransDistributionAmendAgrExposureModel> daaTransDistributionAmendAgrExposureModel) {
		this.daaTransDistributionAmendAgrExposureModel = daaTransDistributionAmendAgrExposureModel;
	}
	
	

	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result
				+ ((daaTransDistributionAmendAgrDetailModel == null) ? 0 : daaTransDistributionAmendAgrDetailModel.hashCode());
		result = prime * result + ((daaTransDistributionAmendAgrExposureModel == null) ? 0
				: daaTransDistributionAmendAgrExposureModel.hashCode());
		result = prime * result + ((dealActorModel == null) ? 0 : dealActorModel.hashCode());
		result = prime * result + (int) (dealSysSeq ^ (dealSysSeq >>> 32));
		result = prime * result + (int) (dealTypeSysSeq ^ (dealTypeSysSeq >>> 32));
		result = prime * result + isBlockLimit;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((uwModel == null) ? 0 : uwModel.hashCode());
		result = prime * result + (int) (uwSysSeq ^ (uwSysSeq >>> 32));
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
		DAATransDistributionAmendAgrModel other = (DAATransDistributionAmendAgrModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (daaTransDistributionAmendAgrDetailModel == null) {
			if (other.daaTransDistributionAmendAgrDetailModel != null)
				return false;
		} else if (!daaTransDistributionAmendAgrDetailModel.equals(other.daaTransDistributionAmendAgrDetailModel))
			return false;
		if (daaTransDistributionAmendAgrExposureModel == null) {
			if (other.daaTransDistributionAmendAgrExposureModel != null)
				return false;
		} else if (!daaTransDistributionAmendAgrExposureModel.equals(other.daaTransDistributionAmendAgrExposureModel))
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
		if (isBlockLimit != other.isBlockLimit)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (uwModel == null) {
			if (other.uwModel != null)
				return false;
		} else if (!uwModel.equals(other.uwModel))
			return false;
		if (uwSysSeq != other.uwSysSeq)
			return false;
		return true;
	}

		
}
