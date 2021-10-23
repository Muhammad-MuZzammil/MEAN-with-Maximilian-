package com.corrtec.corrrisk.partboughtammendment.daa.cust;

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
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PBA_CB", schema = "CORRRISKADMIN")
public class DAATransPartBoughtAmendCustModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PBA_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_AMD_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtAmmendmentModel PartBoughtAmmendmentModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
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

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCustDetailModel> daaTransPartBoughtAmendCustDetailModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCustDetailOptionalModel> daaTransPartBoughtAmendCustDetailOptionalModel = new ArrayList<>();

	@OneToMany(mappedBy = "daaTransPartBoughtAmendCustModel", cascade = CascadeType.ALL)
	private List<DAATransPartBoughtAmendCustExposureModel> daaTransPartBoughtAmendCustExposureModel = new ArrayList<>();

	public DAATransPartBoughtAmendCustModel() {
		super();
	}

	public long getParentSysSeq() {
		return parentSysSeq;
	}

	public void setParentSysSeq(long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
	}

	public void addCustDetailRow(DAATransPartBoughtAmendCustDetailModel custDetailRow) {
		this.daaTransPartBoughtAmendCustDetailModel.add(custDetailRow);
		custDetailRow.setDaaTransPartBoughtAmendCustModel(this);
	}

	public void addCustDetailOptionalRow(DAATransPartBoughtAmendCustDetailOptionalModel custDetailOptionalRow) {
		this.daaTransPartBoughtAmendCustDetailOptionalModel.add(custDetailOptionalRow);
		custDetailOptionalRow.setDaaTransPartBoughtAmendCustModel(this);
	}

	public void addCustExposureRow(DAATransPartBoughtAmendCustExposureModel custExposureRow) {
		this.daaTransPartBoughtAmendCustExposureModel.add(custExposureRow);
		custExposureRow.setDaaTransPartBoughtAmendCustModel(this);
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

	public List<DAATransPartBoughtAmendCustDetailModel> getDaaTransPartBoughtAmendCustDetailModel() {
		return daaTransPartBoughtAmendCustDetailModel;
	}

	public void setDaaTransPartBoughtAmendCustDetailModel(
			List<DAATransPartBoughtAmendCustDetailModel> daaTransPartBoughtAmendCustDetailModel) {
		this.daaTransPartBoughtAmendCustDetailModel = daaTransPartBoughtAmendCustDetailModel;
	}

	public List<DAATransPartBoughtAmendCustDetailOptionalModel> getDaaTransPartBoughtAmendCustDetailOptionalModel() {
		return daaTransPartBoughtAmendCustDetailOptionalModel;
	}

	public void setDaaTransPartBoughtAmendCustDetailOptionalModel(
			List<DAATransPartBoughtAmendCustDetailOptionalModel> daaTransPartBoughtAmendCustDetailOptionalModel) {
		this.daaTransPartBoughtAmendCustDetailOptionalModel = daaTransPartBoughtAmendCustDetailOptionalModel;
	}

	public List<DAATransPartBoughtAmendCustExposureModel> getDaaTransPartBoughtAmendCustExposureModel() {
		return daaTransPartBoughtAmendCustExposureModel;
	}

	public void setDaaTransPartBoughtAmendCustExposureModel(
			List<DAATransPartBoughtAmendCustExposureModel> daaTransPartBoughtAmendCustExposureModel) {
		this.daaTransPartBoughtAmendCustExposureModel = daaTransPartBoughtAmendCustExposureModel;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + (int) (cbSysSeq ^ (cbSysSeq >>> 32));
		result = prime * result
				+ ((daaTransPartBoughtAmendCustDetailModel == null) ? 0 : daaTransPartBoughtAmendCustDetailModel.hashCode());
		result = prime * result
				+ ((daaTransPartBoughtAmendCustExposureModel == null) ? 0 : daaTransPartBoughtAmendCustExposureModel.hashCode());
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
		DAATransPartBoughtAmendCustModel other = (DAATransPartBoughtAmendCustModel) obj;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (cbSysSeq != other.cbSysSeq)
			return false;
		if (daaTransPartBoughtAmendCustDetailModel == null) {
			if (other.daaTransPartBoughtAmendCustDetailModel != null)
				return false;
		} else if (!daaTransPartBoughtAmendCustDetailModel.equals(other.daaTransPartBoughtAmendCustDetailModel))
			return false;
		if (daaTransPartBoughtAmendCustExposureModel == null) {
			if (other.daaTransPartBoughtAmendCustExposureModel != null)
				return false;
		} else if (!daaTransPartBoughtAmendCustExposureModel.equals(other.daaTransPartBoughtAmendCustExposureModel))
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
