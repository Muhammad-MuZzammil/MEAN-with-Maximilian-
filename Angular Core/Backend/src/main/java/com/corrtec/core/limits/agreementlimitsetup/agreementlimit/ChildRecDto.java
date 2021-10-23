package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import java.io.Serializable;
import java.math.BigDecimal;

@SuppressWarnings("serial")
public class ChildRecDto implements Serializable{
	
	private Long childRecSysSeq;
	private int versionNo;
	
	public ChildRecDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ChildRecDto(Long childRecSysSeq, int versionNo) {
		super();
		this.childRecSysSeq = childRecSysSeq;
		this.versionNo = versionNo;
	}
	public Long getChildRecSysSeq() {
		return childRecSysSeq;
	}
	public void setChildRecSysSeq(Long childRecSysSeq) {
		this.childRecSysSeq = childRecSysSeq;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	
	

}
