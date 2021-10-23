package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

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
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PBA_CTRY", schema = "CORRRISKADMIN")
public class DAATransPartBoughtAmendCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PBA_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_AMD_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtAmmendmentModel partBoughtAmmendmentModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;

	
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

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCtryDetailModel> daaTransPartBoughtAmendCtryDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCtryDetailOptionalModel> daaTransPartBoughtAmendCtryDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCtryExposureModel> daaTransPartBoughtAmendCtryExposureModel = new ArrayList<>();

	
	
	public long getParentSysSeq() {
		return parentSysSeq;
	}

	public void setParentSysSeq(long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
	}

	public void addCtryDetailRow(DAATransPartBoughtAmendCtryDetailModel ctryDetailRow) {
		this.daaTransPartBoughtAmendCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransPartBoughtAmendCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransPartBoughtAmendCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransPartBoughtAmendCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransPartBoughtAmendCtryModel(this);
	}

	public void addCtryExposureRow(DAATransPartBoughtAmendCtryExposureModel ctryExposureRow) {
		this.daaTransPartBoughtAmendCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransPartBoughtAmendCtryModel(this);
	}

	public List<DAATransPartBoughtAmendCtryDetailModel> getDaaTransPartBoughtAmendCtryDetailModel() {
		return daaTransPartBoughtAmendCtryDetailModel;
	}

	public void setDaaTransPartBoughtAmendCtryDetailModel(
			List<DAATransPartBoughtAmendCtryDetailModel> daaTransPartBoughtAmendCtryDetailModel) {
		this.daaTransPartBoughtAmendCtryDetailModel = daaTransPartBoughtAmendCtryDetailModel;
	}

	public List<DAATransPartBoughtAmendCtryDetailOptionalModel> getDaaTransPartBoughtAmendCtryDetailOptionalModel() {
		return daaTransPartBoughtAmendCtryDetailOptionalModel;
	}

	public void setDaaTransPartBoughtAmendCtryDetailOptionalModel(
			List<DAATransPartBoughtAmendCtryDetailOptionalModel> daaTransPartBoughtAmendCtryDetailOptionalModel) {
		this.daaTransPartBoughtAmendCtryDetailOptionalModel = daaTransPartBoughtAmendCtryDetailOptionalModel;
	}

	public List<DAATransPartBoughtAmendCtryExposureModel> getDaaTransPartBoughtAmendCtryExposureModel() {
		return daaTransPartBoughtAmendCtryExposureModel;
	}

	public void setDaaTransPartBoughtAmendCtryExposureModel(
			List<DAATransPartBoughtAmendCtryExposureModel> daaTransPartBoughtAmendCtryExposureModel) {
		this.daaTransPartBoughtAmendCtryExposureModel = daaTransPartBoughtAmendCtryExposureModel;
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

}
