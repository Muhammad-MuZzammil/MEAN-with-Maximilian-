package com.corrtec.corrrisk.common.fileupload;

import javax.persistence.Column;

public class FileUploadUpdateDto {
	private Long sysSeq;

	private String fileDescription;

	public FileUploadUpdateDto(Long sysSeq, String fileDescription) {
		super();
		this.sysSeq = sysSeq;
		this.fileDescription = fileDescription;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getFileDescription() {
		return fileDescription;
	}

	public void setFileDescription(String fileDescription) {
		this.fileDescription = fileDescription;
	}

}
