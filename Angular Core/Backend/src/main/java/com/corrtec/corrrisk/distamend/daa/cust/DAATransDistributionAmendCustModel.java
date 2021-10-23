package com.corrtec.corrrisk.distamend.daa.cust;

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
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.distamend.DistributionAmendModel;
import com.corrtec.corrrisk.distribution.DistributionModel;

/**
 * @author SGD
 */

@Entity
@Table(name = "DL_APP_TRX_DA_CB", schema = "CORRRISKADMIN")
public class DAATransDistributionAmendCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_DA_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_DIST_AMD_SYS_SEQ", insertable = false, updatable = false)
	private DistributionAmendModel distAmendModel;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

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

	@OneToMany(mappedBy = "daaTransDistributionAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCustDetailModel> daaTransDistributionAmendCustDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCustDetailOptionalModel> daaTransDistributionAmendCustDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCustExposureModel> daaTransDistributionAmendCustExposureModel = new ArrayList<>();

	@Column(name = "UW_SYS_SEQ")
	private Long uwSysSeq;


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	public DAATransDistributionAmendCustModel() {
		super();
	}

	public void addCustDetailRow(DAATransDistributionAmendCustDetailModel custDetailRow) {
		this.daaTransDistributionAmendCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransDistributionAmendCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransDistributionAmendCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransDistributionAmendCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransDistributionAmendCustModel(this);
	}

	public void addCustExposureRow(DAATransDistributionAmendCustExposureModel custExposureRow) {
		this.daaTransDistributionAmendCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransDistributionAmendCustModel(this);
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

	public List<DAATransDistributionAmendCustDetailModel> getDaaTransDistributionAmendCustDetailModel() {
		return daaTransDistributionAmendCustDetailModel;
	}

	public void setDaaTransDistributionAmendCustDetailModel(
			List<DAATransDistributionAmendCustDetailModel> daaTransDistributionAmendCustDetailModel) {
		this.daaTransDistributionAmendCustDetailModel = daaTransDistributionAmendCustDetailModel;
	}

	public List<DAATransDistributionAmendCustDetailOptionalModel> getDaaTransDistributionAmendCustDetailOptionalModel() {
		return daaTransDistributionAmendCustDetailOptionalModel;
	}

	public void setDaaTransDistributionAmendCustDetailOptionalModel(
			List<DAATransDistributionAmendCustDetailOptionalModel> daaTransDistributionAmendCustDetailOptionalModel) {
		this.daaTransDistributionAmendCustDetailOptionalModel = daaTransDistributionAmendCustDetailOptionalModel;
	}

	public List<DAATransDistributionAmendCustExposureModel> getDaaTransDistributionAmendCustExposureModel() {
		return daaTransDistributionAmendCustExposureModel;
	}

	public void setDaaTransDistributionAmendCustExposureModel(
			List<DAATransDistributionAmendCustExposureModel> daaTransDistributionAmendCustExposureModel) {
		this.daaTransDistributionAmendCustExposureModel = daaTransDistributionAmendCustExposureModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public Long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	public CounterPartyModel getUwModel() {
		return uwModel;
	}

	public void setUwModel(CounterPartyModel uwModel) {
		this.uwModel = uwModel;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + (int) (cbSysSeq ^ (cbSysSeq >>> 32));
		result = prime * result
				+ ((daaTransDistributionAmendCustDetailModel == null) ? 0 : daaTransDistributionAmendCustDetailModel.hashCode());
		result = prime * result + ((daaTransDistributionAmendCustExposureModel == null) ? 0
				: daaTransDistributionAmendCustExposureModel.hashCode());
		result = prime * result + (int) (dealSysSeq ^ (dealSysSeq >>> 32));
		result = prime * result + (int) (dealTypeSysSeq ^ (dealTypeSysSeq >>> 32));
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
		DAATransDistributionAmendCustModel other = (DAATransDistributionAmendCustModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (cbSysSeq != other.cbSysSeq)
			return false;
		if (daaTransDistributionAmendCustDetailModel == null) {
			if (other.daaTransDistributionAmendCustDetailModel != null)
				return false;
		} else if (!daaTransDistributionAmendCustDetailModel.equals(other.daaTransDistributionAmendCustDetailModel))
			return false;
		if (daaTransDistributionAmendCustExposureModel == null) {
			if (other.daaTransDistributionAmendCustExposureModel != null)
				return false;
		} else if (!daaTransDistributionAmendCustExposureModel.equals(other.daaTransDistributionAmendCustExposureModel))
			return false;
		if (dealSysSeq != other.dealSysSeq)
			return false;
		if (dealTypeSysSeq != other.dealTypeSysSeq)
			return false;
		if (isBlockLimit != other.isBlockLimit)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

}
