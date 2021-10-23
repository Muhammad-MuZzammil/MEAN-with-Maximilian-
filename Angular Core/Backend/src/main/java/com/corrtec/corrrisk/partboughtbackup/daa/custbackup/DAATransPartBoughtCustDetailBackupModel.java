package com.corrtec.corrrisk.partboughtbackup.daa.custbackup;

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
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;

@Entity
@Table(name = "DL_APP_TRX_PB_DTL_CB_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCustDetailBackupModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_DTL_CB_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "DL_APP_TRX_PB_CB_SYS_SEQ")
	private long daaTrxPbCbSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ")
	private long cbLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private long prntCBLimitDetailSysSeq;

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
//	@JoinColumn(name = "CB_LIMIT_DET_SYS_SEQ", referencedColumnName = "CB_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
//	private CBLimitDetailModel cbLimitDetailModel;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_APP_TRX_PB_CB_SYS_SEQ", nullable = false, insertable = true, updatable = false)
//	private DAATransPartBoughtCustModel daaTransPartBoughtCustModel;
}