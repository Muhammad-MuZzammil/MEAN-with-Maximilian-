package com.corrtec.corrrisk.partboughtbackup.daa.pfbackup;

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
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;


@Entity
@Table(name = "DL_APP_PB_DTL_PF_BK", schema = "CORRRISKADMIN")
public class DAAPartBoughtPfDetailBackupModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PB_DTL_PF_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "DL_APP_PB_PF_SYS_SEQ")
	private long daaTrxPbPfSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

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

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;

//	@ManyToOne(optional = false)
//	@JoinColumn(name = "PF_LIMIT_DET_SYS_SEQ", referencedColumnName = "PF_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
//	private PortfolioLimitDetailModel pfLimitDetailModel;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_APP_PB_PF_SYS_SEQ", nullable = false, insertable = true, updatable = false)
//	private DAAPartBoughtPfModel daaPartBoughtPfModel;
}