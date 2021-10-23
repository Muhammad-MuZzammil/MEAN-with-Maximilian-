package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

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
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TRX_PBA_DTL_CTRY", schema = "CORRRISKADMIN")
public class DAATransPartBoughtAmendCtryDetailModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PBA_DTL_CTRY_SYSSEQ")
	private long sysSeq;

	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long ctryLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long parentLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel limitTypeModel;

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

	@Column(name = "RESRV_SYS_SEQ")
	private Long reservationSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CtryLimitDetailModel ctryLimitDetailModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_TRX_PBA_CTRY_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAATransPartBoughtAmendCtryModel daaTransPartBoughtAmendCtryModel;

	
	
	public Byte getIsLimitChange() {
		return isLimitChange;
	}

	public void setIsLimitChange(Byte isLimitChange) {
		this.isLimitChange = isLimitChange;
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

	public DAATransPartBoughtAmendCtryModel getDaaTransPartBoughtAmendCtryModel() {
		return daaTransPartBoughtAmendCtryModel;
	}

	public void setDaaTransPartBoughtAmendCtryModel(DAATransPartBoughtAmendCtryModel daaTransPartBoughtAmendCtryModel) {
		this.daaTransPartBoughtAmendCtryModel = daaTransPartBoughtAmendCtryModel;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getParentLimitDetailSysSeq() {
		return parentLimitDetailSysSeq;
	}

	public void setParentLimitDetailSysSeq(Long parentLimitDetailSysSeq) {
		this.parentLimitDetailSysSeq = parentLimitDetailSysSeq;
	}

	public Long getCtryLimitDetailSysSeq() {
		return ctryLimitDetailSysSeq;
	}

	public void setCtryLimitDetailSysSeq(Long ctryLimitDetailSysSeq) {
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
	}

	public CtryLimitDetailModel getCtryLimitDetailModel() {
		return this.ctryLimitDetailModel;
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

	public Long getReservationSysSeq() {
		return reservationSysSeq;
	}

	public void setReservationSysSeq(Long reservationSysSeq) {
		this.reservationSysSeq = reservationSysSeq;
	}
	
	

}
