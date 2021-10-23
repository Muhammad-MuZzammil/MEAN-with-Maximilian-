/**
 * 
 */
package com.corrtec.corrrisk.common.fileupload;

import java.math.BigDecimal;

/**
 * This is the model for the Document (File) Upload component, which would be used in various
 * operations modules.
 * <br> This model has a property dealType, which indicates the type of the deal to which a 
 * file / document is attached. 
 * @author Ammar Hussain
 * 
 */

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Version;

@Entity
@Table(name = "trx_file_doc", schema = "corrriskadmin")
public class FileUploadModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "FILE_SYS_SEQ", nullable = false, precision = 10)
	private Long sysSeq;

	@Column(name = "DEAL_SYS_SEQ", nullable = false, precision = 10)
	private Long linkedDealSysSeq;

	@Column(name = "DEAL_TYPE", nullable = false, length = 3)
	private String linkedDealType;

	@Column(name = "FILE_NAME", length = 100, nullable = false)
	private String fileName;

	@Column(name = "FILE_DESC", length = 255, nullable = true)
	private String fileDescription;

	@Column(name = "FILE_TYPE", length = 10, nullable = false)
	private String fileType;

	@Column(name = "FILE_SIZE", nullable = true)
	private BigDecimal fileSize;

	@Lob
	@Column(name = "FILE_RAW", columnDefinition = "BLOB")
	private byte[] fileRaw;
	// @ComponentScan(basePackages = "com.corrtec")

	@Version
	@Column(name = "VERSION_NO", nullable = false, precision = 10)
	private Long versionNo;

	public FileUploadModel() {

	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getLinkedDealSysSeq() {
		return linkedDealSysSeq;
	}

	public void setLinkedDealSysSeq(long linkedDealSysSeq) {
		this.linkedDealSysSeq = linkedDealSysSeq;
	}

	public String getLinkedDealType() {
		return linkedDealType;
	}

	public void setLinkedDealType(String linkedDealType) {
		this.linkedDealType = linkedDealType;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileDescription() {
		return fileDescription;
	}

	public void setFileDescription(String fileDescription) {
		this.fileDescription = fileDescription;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public BigDecimal getFileSize() {
		return fileSize;
	}

	public void setFileSize(BigDecimal fileSize) {
		this.fileSize = fileSize;
	}

	public byte[] getFileRaw() {
		return fileRaw;
	}

	public void setFileRaw(byte[] fileRaw) {
		this.fileRaw = fileRaw;
	}

	public Long getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(Long versionNo) {
		this.versionNo = versionNo;
	}

}
