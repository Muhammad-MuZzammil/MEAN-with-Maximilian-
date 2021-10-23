package com.corrtec.corrrisk.partboughtbackup.daa.ctrybackup;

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
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;

@Entity
@Table(name = "DL_APP_TRX_PB_DTL_CTRY_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCtryDetailBackupModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_DTL_CTRY_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ")
	private long daaTrxPbCtrySysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long ctryLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long parentLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
//	private SysLimittypeModel limitTypeModel;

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

//	@ManyToOne(optional = false)
//	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
//	private CtryLimitDetailModel ctryLimitDetailModel;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ", nullable = false, insertable = true, updatable = false)
//	private DAATransPartBoughtCtryModel daaTransPartBoughtCtryModel;
}