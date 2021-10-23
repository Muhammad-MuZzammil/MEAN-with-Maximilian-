package com.corrtec.mis.common.ReportEntry;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.lgd.LGDModel;

@Entity
@Table(name = "REPORT_ENTRY", schema = "corrriskadmin")
public class ReportEntryModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RPT_ENT_SYS_SEQ", nullable = false)
	private Long sysSeq;

	@Column(name = "USR_SYS_SEQ", nullable = false)
	private Long userSysSeq;

	@Column(name = "TBL_ID", nullable = false)
	private Long tblId;

	@Column(name = "RPT_SYS_SEQ", nullable = false)
	private Long rptSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "RPT_SYS_SEQ", referencedColumnName = "RPT_SYS_SEQ", insertable = false, updatable = false)
	private SysReportModel sysReportModel;

	@Column(name = "FILE_NAME", nullable = false)
	private String fileName;

	@Column(name = "FILE_TYPE", nullable = false)
	private String fileType;

	@Column(name = "FILE_DIRECTORY", nullable = false)
	private String fileDirectory;

	@Column(name = "CREATED_DATE")
	private Date createdDate;

	@Column(name = "REQST_DATE")
	private Date requestDate;

	@Column(name = "ERR_DESCR")
	private String errDescr;

	@Lob
	@Column(name = "FILE_RAW", columnDefinition = "BLOB")
	private byte[] fileRaw;

	public ReportEntryModel()
	{
		
	}
	
	public ReportEntryModel(Long sysSeq, Long userSysSeq, Long tblId, Long rptSysSeq, SysReportModel sysReportModel,
			String fileName, String fileType, String fileDirectory, Date createdDate, Date requestDate, String errDescr,
			byte[] fileRaw) {
		super();
		this.sysSeq = sysSeq;
		this.userSysSeq = userSysSeq;
		this.tblId = tblId;
		this.rptSysSeq = rptSysSeq;
		this.sysReportModel = sysReportModel;
		this.fileName = fileName;
		this.fileType = fileType;
		this.fileDirectory = fileDirectory;
		this.createdDate = createdDate;
		this.requestDate = requestDate;
		this.errDescr = errDescr;
		this.fileRaw = fileRaw;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(Long userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public Long getTblId() {
		return tblId;
	}

	public void setTblId(Long tblId) {
		this.tblId = tblId;
	}

	public Long getRptSysSeq() {
		return rptSysSeq;
	}

	public void setRptSysSeq(Long rptSysSeq) {
		this.rptSysSeq = rptSysSeq;
	}

	public SysReportModel getSysReportModel() {
		return sysReportModel;
	}

	public void setSysReportModel(SysReportModel sysReportModel) {
		this.sysReportModel = sysReportModel;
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

	public String getFileDirectory() {
		return fileDirectory;
	}

	public void setFileDirectory(String fileDirectory) {
		this.fileDirectory = fileDirectory;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	public String getErrDescr() {
		return errDescr;
	}

	public void setErrDescr(String errDescr) {
		this.errDescr = errDescr;
	}

	public byte[] getFileRaw() {
		return fileRaw;
	}

	public void setFileRaw(byte[] fileRaw) {
		this.fileRaw = fileRaw;
	}

	
}
