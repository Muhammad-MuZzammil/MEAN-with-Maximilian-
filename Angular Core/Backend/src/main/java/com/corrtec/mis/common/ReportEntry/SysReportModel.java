package com.corrtec.mis.common.ReportEntry;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SYS_RPT", schema = "CRLMTMETA")
public class SysReportModel {

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RPT_SYS_SEQ", nullable = false)
	private Long rptSysSeq;

	@Column(name = "RPT_NAME", nullable = false)
	private String rptName;

	@Column(name = "RPT_DESCR")
	private String rptDescr;

	@Column(name = "RPT_CAT_ID")
	private Long rptCatid;

	@Column(name = "RPT_GRP_DESCR")
	private String rptGrpDescr;

	public SysReportModel() {

	}

	public SysReportModel(Long rptSysSeq, String rptName, String rptDescr, Long rptCatid, String rptGrpDescr) {
		super();
		this.rptSysSeq = rptSysSeq;
		this.rptName = rptName;
		this.rptDescr = rptDescr;
		this.rptCatid = rptCatid;
		this.rptGrpDescr = rptGrpDescr;
	}

	public Long getRptSysSeq() {
		return rptSysSeq;
	}

	public void setRptSysSeq(Long rptSysSeq) {
		this.rptSysSeq = rptSysSeq;
	}

	public String getRptName() {
		return rptName;
	}

	public void setRptName(String rptName) {
		this.rptName = rptName;
	}

	public String getRptDescr() {
		return rptDescr;
	}

	public void setRptDescr(String rptDescr) {
		this.rptDescr = rptDescr;
	}

	public Long getRptCatid() {
		return rptCatid;
	}

	public void setRptCatid(Long rptCatid) {
		this.rptCatid = rptCatid;
	}

	public String getRptGrpDescr() {
		return rptGrpDescr;
	}

	public void setRptGrpDescr(String rptGrpDescr) {
		this.rptGrpDescr = rptGrpDescr;
	}

}