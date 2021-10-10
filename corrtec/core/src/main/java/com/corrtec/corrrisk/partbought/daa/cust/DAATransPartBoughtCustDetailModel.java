package com.corrtec.corrrisk.partbought.daa.cust;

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
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PB_DTL_CB", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCustDetailModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_DTL_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ")
	private long cbLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private long prntCBLimitDetailSysSeq;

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

	@Column(name = "RESRV_SYS_SEQ")
	private Long reservationSysSeq;

	
	@ManyToOne(optional = false)
	@JoinColumn(name = "CB_LIMIT_DET_SYS_SEQ", referencedColumnName = "CB_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CBLimitDetailModel cbLimitDetailModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_TRX_PB_CB_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAATransPartBoughtCustModel daaTransPartBoughtCustModel;

	public DAATransPartBoughtCustDetailModel() {
		super();
	}

	
	
	public Long getReservationSysSeq() {
		return reservationSysSeq;
	}



	public void setReservationSysSeq(Long reservationSysSeq) {
		this.reservationSysSeq = reservationSysSeq;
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

	public long getPrntCBLimitDetailSysSeq() {
		return prntCBLimitDetailSysSeq;
	}

	public void setPrntCBLimitDetailSysSeq(long prntCBLimitDetailSysSeq) {
		this.prntCBLimitDetailSysSeq = prntCBLimitDetailSysSeq;
	}

	public Long getCbLimitDetailSysSeq() {
		return cbLimitDetailSysSeq;
	}

	public void setCbLimitDetailSysSeq(Long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}

	public CBLimitDetailModel getCbLimitDetailModel() {
		return cbLimitDetailModel;
	}

	public void setCbLimitDetailModel(CBLimitDetailModel cbLimitDetailModel) {
		this.cbLimitDetailModel = cbLimitDetailModel;
	}

	public DAATransPartBoughtCustModel getDaaTransPartBoughtCustModel() {
		return daaTransPartBoughtCustModel;
	}

	public void setDaaTransPartBoughtCustModel(DAATransPartBoughtCustModel daaTransPartBoughtCustModel) {
		this.daaTransPartBoughtCustModel = daaTransPartBoughtCustModel;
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



	public SysLimittypeModel getLimitTypeModel() {
		return limitTypeModel;
	}



	public void setLimitTypeModel(SysLimittypeModel limitTypeModel) {
		this.limitTypeModel = limitTypeModel;
	}



	public void setCbLimitDetailSysSeq(long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((cbLimitDetailModel == null) ? 0 : cbLimitDetailModel.hashCode());
		result = prime * result + (int) (cbLimitDetailSysSeq ^ (cbLimitDetailSysSeq >>> 32));
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((codeValueSysSeq == null) ? 0 : codeValueSysSeq.hashCode());
		result = prime * result + ((daaTransPartBoughtCustModel == null) ? 0 : daaTransPartBoughtCustModel.hashCode());
		result = prime * result + ((isGross == null) ? 0 : isGross.hashCode());
		result = prime * result + ((isNonExistingOptionalLimit == null) ? 0 : isNonExistingOptionalLimit.hashCode());
		result = prime * result + ((limitTypeModel == null) ? 0 : limitTypeModel.hashCode());
		result = prime * result + ((limitTypeSysSeq == null) ? 0 : limitTypeSysSeq.hashCode());
		result = prime * result + (int) (prntCBLimitDetailSysSeq ^ (prntCBLimitDetailSysSeq >>> 32));
		result = prime * result + ((reservationSysSeq == null) ? 0 : reservationSysSeq.hashCode());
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
		DAATransPartBoughtCustDetailModel other = (DAATransPartBoughtCustDetailModel) obj;
		if (cbLimitDetailModel == null) {
			if (other.cbLimitDetailModel != null)
				return false;
		} else if (!cbLimitDetailModel.equals(other.cbLimitDetailModel))
			return false;
		if (cbLimitDetailSysSeq != other.cbLimitDetailSysSeq)
			return false;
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
		if (daaTransPartBoughtCustModel == null) {
			if (other.daaTransPartBoughtCustModel != null)
				return false;
		} else if (!daaTransPartBoughtCustModel.equals(other.daaTransPartBoughtCustModel))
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
		if (prntCBLimitDetailSysSeq != other.prntCBLimitDetailSysSeq)
			return false;
		if (reservationSysSeq == null) {
			if (other.reservationSysSeq != null)
				return false;
		} else if (!reservationSysSeq.equals(other.reservationSysSeq))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}


}