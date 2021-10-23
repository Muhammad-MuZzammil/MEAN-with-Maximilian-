package com.corrtec.corrrisk.partboughtammendment.daa.pf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_PBA_DTL_PF", schema = "CORRRISKADMIN")
public class DAAPartBoughtAmendPfDetailModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PBA_DTL_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "PF_LIMIT_DET_SYS_SEQ")
	private Long pfLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long prntPFLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@Transient
	private Byte isGross;

	@Column(name = "NONEXISTING_OPTIONAL_LIMIT")
	private Byte isNonExistingOptionalLimit;

	@Column(name = "IS_LIMIT_CHANGE")
	private Byte isLimitChange;

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "PF_LIMIT_DET_SYS_SEQ", referencedColumnName = "PF_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private PortfolioLimitDetailModel pfLimitDetailModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_PBA_PF_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAAPartBoughtAmendPfModel daaPartBoughtAmendPfModel;

	public DAAPartBoughtAmendPfDetailModel() {
		super();

	}

	
	
	public Byte getIsLimitChange() {
		return isLimitChange;
	}



	public void setIsLimitChange(Byte isLimitChange) {
		this.isLimitChange = isLimitChange;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPfLimitDetailSysSeq() {
		return pfLimitDetailSysSeq;
	}

	public void setPfLimitDetailSysSeq(Long pfLimitDetailSysSeq) {
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
	}

	public Long getPrntPFLimitDetailSysSeq() {
		return prntPFLimitDetailSysSeq;
	}

	public void setPrntPFLimitDetailSysSeq(Long prntPFLimitDetailSysSeq) {
		this.prntPFLimitDetailSysSeq = prntPFLimitDetailSysSeq;
	}

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	public Byte getIsGross() {
		return isGross;
	}

	public void setIsGross(Byte isGross) {
		this.isGross = isGross;
	}

	public PortfolioLimitDetailModel getPfLimitDetailModel() {
		return pfLimitDetailModel;
	}

	public void setPfLimitDetailModel(PortfolioLimitDetailModel pfLimitDetailModel) {
		this.pfLimitDetailModel = pfLimitDetailModel;
	}

	public DAAPartBoughtAmendPfModel getDaaPartBoughtAmendPfModel() {
		return daaPartBoughtAmendPfModel;
	}

	public void setDaaPartBoughtAmendPfModel(DAAPartBoughtAmendPfModel daaPartBoughtPfModel) {
		this.daaPartBoughtAmendPfModel = daaPartBoughtPfModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Byte getIsNonExistingOptionalLimit() {
		return isNonExistingOptionalLimit;
	}

	public void setIsNonExistingOptionalLimit(Byte isNonExistingOptionalLimit) {
		this.isNonExistingOptionalLimit = isNonExistingOptionalLimit;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((codeValueSysSeq == null) ? 0 : codeValueSysSeq.hashCode());
		result = prime * result + ((daaPartBoughtAmendPfModel == null) ? 0 : daaPartBoughtAmendPfModel.hashCode());
		result = prime * result + ((isGross == null) ? 0 : isGross.hashCode());
		result = prime * result + ((isNonExistingOptionalLimit == null) ? 0 : isNonExistingOptionalLimit.hashCode());
		result = prime * result + ((limitTypeSysSeq == null) ? 0 : limitTypeSysSeq.hashCode());
		result = prime * result + ((pfLimitDetailModel == null) ? 0 : pfLimitDetailModel.hashCode());
		result = prime * result + ((pfLimitDetailSysSeq == null) ? 0 : pfLimitDetailSysSeq.hashCode());
		result = prime * result + ((prntPFLimitDetailSysSeq == null) ? 0 : prntPFLimitDetailSysSeq.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DAAPartBoughtAmendPfDetailModel other = (DAAPartBoughtAmendPfDetailModel) obj;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (codeValueSysSeq == null) {
			if (other.codeValueSysSeq != null)
				return false;
		} else if (!codeValueSysSeq.equals(other.codeValueSysSeq))
			return false;
		if (daaPartBoughtAmendPfModel == null) {
			if (other.daaPartBoughtAmendPfModel != null)
				return false;
		} else if (!daaPartBoughtAmendPfModel.equals(other.daaPartBoughtAmendPfModel))
			return false;
		if (isGross == null) {
			if (other.isGross != null)
				return false;
		} else if (!isGross.equals(other.isGross))
			return false;
		if (isNonExistingOptionalLimit == null) {
			if (other.isNonExistingOptionalLimit != null)
				return false;
		} else if (!isNonExistingOptionalLimit.equals(other.isNonExistingOptionalLimit))
			return false;
		if (limitTypeSysSeq == null) {
			if (other.limitTypeSysSeq != null)
				return false;
		} else if (!limitTypeSysSeq.equals(other.limitTypeSysSeq))
			return false;
		if (pfLimitDetailModel == null) {
			if (other.pfLimitDetailModel != null)
				return false;
		} else if (!pfLimitDetailModel.equals(other.pfLimitDetailModel))
			return false;
		if (pfLimitDetailSysSeq == null) {
			if (other.pfLimitDetailSysSeq != null)
				return false;
		} else if (!pfLimitDetailSysSeq.equals(other.pfLimitDetailSysSeq))
			return false;
		if (prntPFLimitDetailSysSeq == null) {
			if (other.prntPFLimitDetailSysSeq != null)
				return false;
		} else if (!prntPFLimitDetailSysSeq.equals(other.prntPFLimitDetailSysSeq))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

}