package com.corrtec.corrrisk.partboughtbackup.daa.pfbackup;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;


@Entity
@Table(name = "DL_APP_PB_PF_BK", schema = "CORRRISKADMIN")
public class DAAPartBoughtPfBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PB_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
//	private PartBoughtModel partBoughtModel;

	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaPartBoughtPfModel", cascade = CascadeType.ALL)
//	private Set<DAAPartBoughtPfDetailModel> daaPartBoughtPfDetailModel = new HashSet<>();

//	@OneToMany(mappedBy = "daaPartBoughtPfModel", cascade = CascadeType.ALL)
//	private Set<DAAPartBoughtPfExposureModel> daaPartBoughtPfExposureModel = new HashSet<>();
}