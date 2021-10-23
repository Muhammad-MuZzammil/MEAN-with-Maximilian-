package com.corrtec.core.setup.cu;
import java.io.Serializable;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;


@SuppressWarnings("serial")
public class CUGridDto implements Serializable{
	
	private Long sysSeq;

	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{cu.cuCode.pattern}")
	@Size( max=16, message="{cu.cuCode.size}")
	@NotBlank(message="{cu.cuCode.notBlank}")
	private String cuCode;

	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{cu.cuName.pattern}")
	@Size( max=35, message="{cu.cuName.size}")
	@NotBlank(message="{cu.cuName.notBlank}")
	private String cuName;

	private String statusDescr;

	@Override
	public String toString() {
		return "CUGridDto [sysSeq=" + sysSeq + ", cuCode=" + cuCode + ", cuName=" + cuName + ", statusDescr="
				+ statusDescr + "]";
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

}
