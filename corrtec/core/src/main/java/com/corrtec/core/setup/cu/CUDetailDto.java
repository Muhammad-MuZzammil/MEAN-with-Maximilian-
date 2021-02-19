package com.corrtec.core.setup.cu;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;


@SuppressWarnings("serial")
public class CUDetailDto implements Serializable{

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="CU_SYS_SEQ")
	private long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{cu.cuCode.pattern}")
	@Size( max=16, message="{cu.cuCode.size}")
	@NotBlank(message="{cu.cuCode.notBlank}")
	@Column(name="CU_CODE", columnDefinition="char(16)")
	private String cuCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{cu.cuName.pattern}")
	@Size( max=35, message="{cu.cuName.size}")
	@NotBlank(message="{cu.cuName.notBlank}")
	@Column(name="CU_NAME", columnDefinition="char(35)")
	private String cuName;

	private Long leSysSeq;
	
	private String leCode;
	
	private String leName;
	
	private int versionNo;
	
	private int status;

	private String statusDescr;
	
	
	
	@Override
	public String toString() {
		return "CUDetailDto [sysSeq=" + sysSeq + ", cuCode=" + cuCode + ", cuName=" + cuName + ", leSysSeq=" + leSysSeq
				+ ", leCode=" + leCode + ", leName=" + leName + ", versionNo=" + versionNo + ", statusDescr="
				+ statusDescr + ", status=" + status + "]";
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getCuCode() {
		return cuCode;
	}
	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}
	public String getCuName() {
		return cuName;
	}
	public void setCuName(String cuName) {
		this.cuName = cuName;
	}
	public Long getLeSysSeq() {
		return leSysSeq;
	}
	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}
	public String getLeCode() {
		return leCode;
	}
	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}
	public String getLeName() {
		return leName;
	}
	public void setLeName(String leName) {
		this.leName = leName;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	
}
