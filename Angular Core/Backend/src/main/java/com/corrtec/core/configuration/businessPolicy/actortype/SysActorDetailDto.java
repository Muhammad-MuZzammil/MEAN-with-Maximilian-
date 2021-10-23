package com.corrtec.core.configuration.businessPolicy.actortype;



/**
 * @author Natesh Kumar
 *
 */

public class SysActorDetailDto {

	
	private long sysSeq;
	
	private String actorCode;
	
	private String actorName;
	
	private Long systemSysSeq;
	
	private Long lmtCategorySysSeq;
	
	private String systemName;
	
	private String lmtCategoryName;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getActorCode() {
		return actorCode;
	}

	public void setActorCode(String actorCode) {
		this.actorCode = actorCode;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}

	public Long getSystemSysSeq() {
		return systemSysSeq;
	}

	public void setSystemSysSeq(Long systemSysSeq) {
		this.systemSysSeq = systemSysSeq;
	}

	public Long getLmtCategorySysSeq() {
		return lmtCategorySysSeq;
	}

	public void setLmtCategorySysSeq(Long lmtCategorySysSeq) {
		this.lmtCategorySysSeq = lmtCategorySysSeq;
	}

	public String getSystemName() {
		return systemName;
	}

	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}

	public String getLmtCategoryName() {
		return lmtCategoryName;
	}

	public void setLmtCategoryName(String lmtCategoryName) {
		this.lmtCategoryName = lmtCategoryName;
	}

	
	
	
}
