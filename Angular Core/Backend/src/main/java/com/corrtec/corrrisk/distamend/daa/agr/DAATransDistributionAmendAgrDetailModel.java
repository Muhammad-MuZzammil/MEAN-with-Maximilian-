package com.corrtec.corrrisk.distamend.daa.agr;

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

import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

/**
 * @author SGD
 */

@Entity
@Table(name = "DL_APP_TRX_DA_DTL_AGR", schema = "CORRRISKADMIN")
public class DAATransDistributionAmendAgrDetailModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_AP_TRX_DA_DTL_AGR_SYS_SEQ")
	private long sysSeq;

	@Column(name = "LIMIT_DET_SYS_SEQ")
	private Long limitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long prntLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel limitTypeModel;

	@Transient
	private Byte isGross;

	@Column(name = "NONEXISTING_OPTIONAL_LIMIT")
	private Byte isNonExistingOptionalLimit;

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_TRX_DA_AGR_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAATransDistributionAmendAgrModel daaTransDistributionAmendAgrModel;

	public DAATransDistributionAmendAgrDetailModel() {
		super();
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

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public DAATransDistributionAmendAgrModel getDaaTransDistributionAmendAgrModel() {
		return daaTransDistributionAmendAgrModel;
	}

	public void setDaaTransDistributionAmendAgrModel(DAATransDistributionAmendAgrModel daaTransDistributionAmendAgrModel) {
		this.daaTransDistributionAmendAgrModel = daaTransDistributionAmendAgrModel;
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

	public Long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(Long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}

	public Long getPrntLimitDetailSysSeq() {
		return prntLimitDetailSysSeq;
	}

	public void setPrntLimitDetailSysSeq(Long prntLimitDetailSysSeq) {
		this.prntLimitDetailSysSeq = prntLimitDetailSysSeq;
	}

	public SysLimittypeModel getLimitTypeModel() {
		return limitTypeModel;
	}

	public void setLimitTypeModel(SysLimittypeModel limitTypeModel) {
		this.limitTypeModel = limitTypeModel;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((codeValueSysSeq == null) ? 0 : codeValueSysSeq.hashCode());
		result = prime * result
				+ ((daaTransDistributionAmendAgrModel == null) ? 0 : daaTransDistributionAmendAgrModel.hashCode());
		result = prime * result + ((isGross == null) ? 0 : isGross.hashCode());
		result = prime * result + ((isNonExistingOptionalLimit == null) ? 0 : isNonExistingOptionalLimit.hashCode());
		result = prime * result + ((limitDetailSysSeq == null) ? 0 : limitDetailSysSeq.hashCode());
		result = prime * result + ((limitTypeModel == null) ? 0 : limitTypeModel.hashCode());
		result = prime * result + ((limitTypeSysSeq == null) ? 0 : limitTypeSysSeq.hashCode());
		result = prime * result + ((prntLimitDetailSysSeq == null) ? 0 : prntLimitDetailSysSeq.hashCode());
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
		DAATransDistributionAmendAgrDetailModel other = (DAATransDistributionAmendAgrDetailModel) obj;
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
		if (daaTransDistributionAmendAgrModel == null) {
			if (other.daaTransDistributionAmendAgrModel != null)
				return false;
		} else if (!daaTransDistributionAmendAgrModel.equals(other.daaTransDistributionAmendAgrModel))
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
		if (limitDetailSysSeq == null) {
			if (other.limitDetailSysSeq != null)
				return false;
		} else if (!limitDetailSysSeq.equals(other.limitDetailSysSeq))
			return false;
		if (limitTypeModel == null) {
			if (other.limitTypeModel != null)
				return false;
		} else if (!limitTypeModel.equals(other.limitTypeModel))
			return false;
		if (limitTypeSysSeq == null) {
			if (other.limitTypeSysSeq != null)
				return false;
		} else if (!limitTypeSysSeq.equals(other.limitTypeSysSeq))
			return false;
		if (prntLimitDetailSysSeq == null) {
			if (other.prntLimitDetailSysSeq != null)
				return false;
		} else if (!prntLimitDetailSysSeq.equals(other.prntLimitDetailSysSeq))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}


}