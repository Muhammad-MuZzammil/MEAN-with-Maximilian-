package com.corrtec.corrrisk.partboughtbackup.daa.custbackup;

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
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailOptionalModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;

@Entity
@Table(name = "DL_APP_TRX_PB_CB_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCustBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_CB_SYS_SEQ")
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

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
//	private SysActortypeModel dealActorModel;

	@Column(name = "CB_SYS_SEQ")
	private long cbSysSeq;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CB_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel cpModel;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCustDetailModel> daaTransPartBoughtCustDetailModel = new ArrayList<>();

//	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCustDetailOptionalModel> daaTransPartBoughtCustDetailOptionalModel = new ArrayList<>();

//	@OneToMany(mappedBy = "daaTransPartBoughtCustModel", cascade = CascadeType.ALL)
//	private List<DAATransPartBoughtCustExposureModel> daaTransPartBoughtCustExposureModel = new ArrayList<>();
}