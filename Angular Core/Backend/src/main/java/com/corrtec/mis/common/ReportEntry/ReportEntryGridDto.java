package com.corrtec.mis.common.ReportEntry;

import java.util.Date;

public class ReportEntryGridDto {

	private Long sysSeq;

	private String fileName;

	private String fileType;

	private Date createdDate;

	private String errDescr;

	private Long rptSysSeq;

	public String rptName;

	public ReportEntryGridDto() {

	}

	public ReportEntryGridDto(Long sysSeq, String fileName, String fileType, Date createdDate, String errDescr,
			Long rptSysSeq, String rptName) {
		super();
		this.sysSeq = sysSeq;
		this.fileName = fileName;
		this.fileType = fileType;
		this.createdDate = createdDate;
		this.errDescr = errDescr;
		this.rptSysSeq = rptSysSeq;
		this.rptName = rptName;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getErrDescr() {
		return errDescr;
	}

	public void setErrDescr(String errDescr) {
		this.errDescr = errDescr;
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

}
