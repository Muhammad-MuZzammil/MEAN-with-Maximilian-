package com.corrtec.corrrisk.distamend.daa.ctry;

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
import com.corrtec.corrrisk.distamend.DistributionAmendModel;

/**
 * @author SGD created Table name
 */

@Entity
@Table(name = "DL_APP_TRX_DA_CTRY", schema = "CORRRISKADMIN")
public class DAATransDistributionAmendCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_DA_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_DIST_AMD_SYS_SEQ", insertable = false, updatable = false)
	private DistributionAmendModel distAmendModel;
	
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

	@OneToMany(mappedBy = "daaTransDistributionAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCtryDetailModel> daaTransDistributionAmendCtryDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCtryDetailOptionalModel> daaTransDistributionAmendCtryDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransDistributionAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransDistributionAmendCtryExposureModel> daaTransDistributionAmendCtryExposureModel = new ArrayList<>();

	@Column(name = "UW_SYS_SEQ")
	private Long uwSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	
	public void addCtryDetailRow(DAATransDistributionAmendCtryDetailModel ctryDetailRow) {
		this.daaTransDistributionAmendCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransDistributionAmendCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransDistributionAmendCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransDistributionAmendCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransDistributionAmendCtryModel(this);
	}

	public void addCtryExposureRow(DAATransDistributionAmendCtryExposureModel ctryExposureRow) {
		this.daaTransDistributionAmendCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransDistributionAmendCtryModel(this);
	}

	public List<DAATransDistributionAmendCtryDetailModel> getDaaTransDistributionAmendCtryDetailModel() {
		return daaTransDistributionAmendCtryDetailModel;
	}

	public void setDaaTransDistributionAmendCtryDetailModel(
			List<DAATransDistributionAmendCtryDetailModel> daaTransDistributionCtryDetailModel) {
		this.daaTransDistributionAmendCtryDetailModel = daaTransDistributionCtryDetailModel;
	}

	public List<DAATransDistributionAmendCtryDetailOptionalModel> getDaaTransDistributionAmendCtryDetailOptionalModel() {
		return daaTransDistributionAmendCtryDetailOptionalModel;
	}

	public void setDaaTransDistributionAmendCtryDetailOptionalModel(
			List<DAATransDistributionAmendCtryDetailOptionalModel> daaTransDistributionCtryDetailOptionalModel) {
		this.daaTransDistributionAmendCtryDetailOptionalModel = daaTransDistributionCtryDetailOptionalModel;
	}

	public List<DAATransDistributionAmendCtryExposureModel> getDaaTransDistributionAmendCtryExposureModel() {
		return daaTransDistributionAmendCtryExposureModel;
	}

	public void setDaaTransDistributionAmendCtryExposureModel(
			List<DAATransDistributionAmendCtryExposureModel> daaTransDistributionCtryExposureModel) {
		this.daaTransDistributionAmendCtryExposureModel = daaTransDistributionCtryExposureModel;
	}

		
	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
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
