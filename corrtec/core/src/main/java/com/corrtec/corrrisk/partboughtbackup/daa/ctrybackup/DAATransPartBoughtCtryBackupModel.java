package com.corrtec.corrrisk.partboughtbackup.daa.ctrybackup;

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
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailOptionalModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;

@Entity
@Table(name = "DL_APP_TRX_PB_CTRY_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCtryBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ")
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

	@Column(name = "CTRY_SYS_SEQ")
	private long ctrySysSeq;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel ctryModel;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
//	private SysActortypeModel dealActorModel;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCtryDetailModel> daaTransPartBoughtCtryDetailModel = new ArrayList<>();

//	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCtryDetailOptionalModel> daaTransPartBoughtCtryDetailOptionalModel = new ArrayList<>();

//	@OneToMany(mappedBy = "daaTransPartBoughtCtryModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCtryExposureModel> daaTransPartBoughtCtryExposureModel = new ArrayList<>();
}