package com.corrtec.corrrisk.partbought.daa.ctry;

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

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PB_CTRY", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCtryModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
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

	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCtryDetailModel> daaTransPartBoughtCtryDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCtryDetailOptionalModel> daaTransPartBoughtCtryDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCtryExposureModel> daaTransPartBoughtCtryExposureModel = new ArrayList<>();

	public void addCtryDetailRow(DAATransPartBoughtCtryDetailModel ctryDetailRow) {
		this.daaTransPartBoughtCtryDetailModel.add(ctryDetailRow);
		ctryDetailRow.setDaaTransPartBoughtCtryModel(this);
	}

	public void addCtryDetailOptionalRow(DAATransPartBoughtCtryDetailOptionalModel ctryDetailOptionalRow) {
		this.daaTransPartBoughtCtryDetailOptionalModel.add(ctryDetailOptionalRow);
		ctryDetailOptionalRow.setDaaTransPartBoughtCtryModel(this);
	}

	public void addCtryExposureRow(DAATransPartBoughtCtryExposureModel ctryExposureRow) {
		this.daaTransPartBoughtCtryExposureModel.add(ctryExposureRow);
		ctryExposureRow.setDaaTransPartBoughtCtryModel(this);
	}

	public List<DAATransPartBoughtCtryDetailModel> getDaaTransPartBoughtCtryDetailModel() {
		return daaTransPartBoughtCtryDetailModel;
	}

	public void setDaaTransPartBoughtCtryDetailModel(List<DAATransPartBoughtCtryDetailModel> daaTransPartBoughtCtryDetailModel) {
		//this.daaTransPartBoughtCtryDetailModel = daaTransPartBoughtCtryDetailModel;
		this.daaTransPartBoughtCtryDetailModel.addAll( daaTransPartBoughtCtryDetailModel);
		daaTransPartBoughtCtryDetailModel.forEach(t->{
			t.setDaaTransPartBoughtCtryModel(this);
					});
	}

	public List<DAATransPartBoughtCtryDetailOptionalModel> getDaaTransPartBoughtCtryDetailOptionalModel() {
		return daaTransPartBoughtCtryDetailOptionalModel;
	}

	public void setDaaTransPartBoughtCtryDetailOptionalModel(List<DAATransPartBoughtCtryDetailOptionalModel> daaTransPartBoughtCtryDetailOptionalModel) {
		//this.daaTransPartBoughtCtryDetailOptionalModel = daaTransPartBoughtCtryDetailOptionalModel;
		this.daaTransPartBoughtCtryDetailOptionalModel.addAll( daaTransPartBoughtCtryDetailOptionalModel);
		daaTransPartBoughtCtryDetailOptionalModel.forEach(t->{
			t.setDaaTransPartBoughtCtryModel(this);
					});
	}

	public List<DAATransPartBoughtCtryExposureModel> getDaaTransPartBoughtCtryExposureModel() {
		return daaTransPartBoughtCtryExposureModel;
	}

	public void setDaaTransPartBoughtCtryExposureModel(	List<DAATransPartBoughtCtryExposureModel> daaTransPartBoughtCtryExposureModel) {
		//this.daaTransPartBoughtCtryExposureModel = daaTransPartBoughtCtryExposureModel;
		this.daaTransPartBoughtCtryExposureModel.addAll( daaTransPartBoughtCtryExposureModel);
		daaTransPartBoughtCtryExposureModel.forEach(t->{
			t.setDaaTransPartBoughtCtryModel(this);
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

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

}
