package com.corrtec.corrrisk.partbought.daa.cust;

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
import com.corrtec.corrrisk.partbought.PartBoughtModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PB_CB", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
	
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

	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCustDetailModel> daaTransPartBoughtCustDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCustDetailOptionalModel> daaTransPartBoughtCustDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtCustExposureModel> daaTransPartBoughtCustExposureModel = new ArrayList<>();

	public DAATransPartBoughtCustModel() {
		super();
	}

	public void addCustDetailRow(DAATransPartBoughtCustDetailModel custDetailRow) {
		this.daaTransPartBoughtCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransPartBoughtCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransPartBoughtCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransPartBoughtCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransPartBoughtCustModel(this);
	}

	public void addCustExposureRow(DAATransPartBoughtCustExposureModel custExposureRow) {
		this.daaTransPartBoughtCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransPartBoughtCustModel(this);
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

	public List<DAATransPartBoughtCustDetailModel> getDaaTransPartBoughtCustDetailModel() {
		return daaTransPartBoughtCustDetailModel;
	}

	public void setDaaTransPartBoughtCustDetailModel(List<DAATransPartBoughtCustDetailModel> daaTransPartBoughtCustDetailModel) {
		this.daaTransPartBoughtCustDetailModel.addAll( daaTransPartBoughtCustDetailModel);
		daaTransPartBoughtCustDetailModel.forEach(t->{
			t.setDaaTransPartBoughtCustModel(this);
		});
	}

	public List<DAATransPartBoughtCustDetailOptionalModel> getDaaTransPartBoughtCustDetailOptionalModel() {
		return daaTransPartBoughtCustDetailOptionalModel;
	}

	public void setDaaTransPartBoughtCustDetailOptionalModel(List<DAATransPartBoughtCustDetailOptionalModel> daaTransPartBoughtCustDetailOptionalModel) {
		//this.daaTransPartBoughtCustDetailOptionalModel = daaTransPartBoughtCustDetailOptionalModel;
		this.daaTransPartBoughtCustDetailOptionalModel.addAll( daaTransPartBoughtCustDetailOptionalModel);
		daaTransPartBoughtCustDetailOptionalModel.forEach(t->{
			t.setDaaTransPartBoughtCustModel(this);
		});
		
	}

	public List<DAATransPartBoughtCustExposureModel> getDaaTransPartBoughtCustExposureModel() {
		return daaTransPartBoughtCustExposureModel;
	}

	public void setDaaTransPartBoughtCustExposureModel(List<DAATransPartBoughtCustExposureModel> daaTransPartBoughtCustExposureModel) {
		//this.daaTransPartBoughtCustExposureModel = daaTransPartBoughtCustExposureModel;
		this.daaTransPartBoughtCustExposureModel.addAll( daaTransPartBoughtCustExposureModel);
		daaTransPartBoughtCustExposureModel.forEach(t->{
			t.setDaaTransPartBoughtCustModel(this);
		});
		
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + (int) (cbSysSeq ^ (cbSysSeq >>> 32));
		result = prime * result
				+ ((daaTransPartBoughtCustDetailModel == null) ? 0 : daaTransPartBoughtCustDetailModel.hashCode());
		result = prime * result
				+ ((daaTransPartBoughtCustExposureModel == null) ? 0 : daaTransPartBoughtCustExposureModel.hashCode());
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
		DAATransPartBoughtCustModel other = (DAATransPartBoughtCustModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (cbSysSeq != other.cbSysSeq)
			return false;
		if (daaTransPartBoughtCustDetailModel == null) {
			if (other.daaTransPartBoughtCustDetailModel != null)
				return false;
		} else if (!daaTransPartBoughtCustDetailModel.equals(other.daaTransPartBoughtCustDetailModel))
			return false;
		if (daaTransPartBoughtCustExposureModel == null) {
			if (other.daaTransPartBoughtCustExposureModel != null)
				return false;
		} else if (!daaTransPartBoughtCustExposureModel.equals(other.daaTransPartBoughtCustExposureModel))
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
