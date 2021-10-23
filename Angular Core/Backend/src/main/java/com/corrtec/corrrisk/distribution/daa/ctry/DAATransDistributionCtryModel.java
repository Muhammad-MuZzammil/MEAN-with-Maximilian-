package com.corrtec.corrrisk.distribution.daa.ctry;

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
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.distribution.DistributionModel;

/**
 * @author Muhammad Muzzammil created Table name
 */

@Entity
@Table(name = "DL_APP_TRX_DIST_CTRY", schema = "CORRRISKADMIN")
public class DAATransDistributionCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_DIST_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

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

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaTransDistributionCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCtryDetailModel> daaTransDistributionCtryDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCtryDetailOptionalModel> daaTransDistributionCtryDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionCtryExposureModel> daaTransDistributionCtryExposureModel = new ArrayList<>();

	@Column(name = "UW_SYS_SEQ")
	private Long uwSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	
	public void addCtryDetailRow(DAATransDistributionCtryDetailModel ctryDetailRow) {
		this.daaTransDistributionCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransDistributionCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransDistributionCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransDistributionCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransDistributionCtryModel(this);
	}

	public void addCtryExposureRow(DAATransDistributionCtryExposureModel ctryExposureRow) {
		this.daaTransDistributionCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransDistributionCtryModel(this);
	}

	public List<DAATransDistributionCtryDetailModel> getDaaTransDistributionCtryDetailModel() {
		return daaTransDistributionCtryDetailModel;
	}

	public void setDaaTransDistributionCtryDetailModel(
			List<DAATransDistributionCtryDetailModel> daaTransDistributionCtryDetailModel) {
		this.daaTransDistributionCtryDetailModel = daaTransDistributionCtryDetailModel;
	}

	public List<DAATransDistributionCtryDetailOptionalModel> getDaaTransDistributionCtryDetailOptionalModel() {
		return daaTransDistributionCtryDetailOptionalModel;
	}

	public void setDaaTransDistributionCtryDetailOptionalModel(
			List<DAATransDistributionCtryDetailOptionalModel> daaTransDistributionCtryDetailOptionalModel) {
		this.daaTransDistributionCtryDetailOptionalModel = daaTransDistributionCtryDetailOptionalModel;
	}

	public List<DAATransDistributionCtryExposureModel> getDaaTransDistributionCtryExposureModel() {
		return daaTransDistributionCtryExposureModel;
	}

	public void setDaaTransDistributionCtryExposureModel(
			List<DAATransDistributionCtryExposureModel> daaTransDistributionCtryExposureModel) {
		this.daaTransDistributionCtryExposureModel = daaTransDistributionCtryExposureModel;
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

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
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
	
	

}
