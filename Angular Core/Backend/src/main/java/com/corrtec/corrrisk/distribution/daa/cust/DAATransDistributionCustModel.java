package com.corrtec.corrrisk.distribution.daa.cust;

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
import com.corrtec.corrrisk.distribution.DistributionModel;

/**
 * @author Muhammad Muzzammil created Table name
 */

@Entity
@Table(name = "DL_APP_TRX_DIST_CB", schema = "CORRRISKADMIN")
public class DAATransDistributionCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_DIST_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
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

	@OneToMany(mappedBy = "daaTransDistributionCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCustDetailModel> daaTransDistributionCustDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCustDetailOptionalModel> daaTransDistributionCustDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionCustModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCustExposureModel> daaTransDistributionCustExposureModel = new ArrayList<>();

	@Column(name = "UW_SYS_SEQ")
	private Long uwSysSeq;


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	public DAATransDistributionCustModel() {
		super();
	}

	public void addCustDetailRow(DAATransDistributionCustDetailModel custDetailRow) {
		this.daaTransDistributionCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransDistributionCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransDistributionCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransDistributionCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransDistributionCustModel(this);
	}

	public void addCustExposureRow(DAATransDistributionCustExposureModel custExposureRow) {
		this.daaTransDistributionCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransDistributionCustModel(this);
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

	public List<DAATransDistributionCustDetailModel> getDaaTransDistributionCustDetailModel() {
		return daaTransDistributionCustDetailModel;
	}

	public void setDaaTransDistributionCustDetailModel(
			List<DAATransDistributionCustDetailModel> daaTransDistributionCustDetailModel) {
		this.daaTransDistributionCustDetailModel = daaTransDistributionCustDetailModel;
	}

	public List<DAATransDistributionCustDetailOptionalModel> getDaaTransDistributionCustDetailOptionalModel() {
		return daaTransDistributionCustDetailOptionalModel;
	}

	public void setDaaTransDistributionCustDetailOptionalModel(
			List<DAATransDistributionCustDetailOptionalModel> daaTransDistributionCustDetailOptionalModel) {
		this.daaTransDistributionCustDetailOptionalModel = daaTransDistributionCustDetailOptionalModel;
	}

	public List<DAATransDistributionCustExposureModel> getDaaTransDistributionCustExposureModel() {
		return daaTransDistributionCustExposureModel;
	}

	public void setDaaTransDistributionCustExposureModel(
			List<DAATransDistributionCustExposureModel> daaTransDistributionCustExposureModel) {
		this.daaTransDistributionCustExposureModel = daaTransDistributionCustExposureModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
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
				+ ((daaTransDistributionCustDetailModel == null) ? 0 : daaTransDistributionCustDetailModel.hashCode());
		result = prime * result + ((daaTransDistributionCustExposureModel == null) ? 0
				: daaTransDistributionCustExposureModel.hashCode());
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
		DAATransDistributionCustModel other = (DAATransDistributionCustModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (cbSysSeq != other.cbSysSeq)
			return false;
		if (daaTransDistributionCustDetailModel == null) {
			if (other.daaTransDistributionCustDetailModel != null)
				return false;
		} else if (!daaTransDistributionCustDetailModel.equals(other.daaTransDistributionCustDetailModel))
			return false;
		if (daaTransDistributionCustExposureModel == null) {
			if (other.daaTransDistributionCustExposureModel != null)
				return false;
		} else if (!daaTransDistributionCustExposureModel.equals(other.daaTransDistributionCustExposureModel))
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
