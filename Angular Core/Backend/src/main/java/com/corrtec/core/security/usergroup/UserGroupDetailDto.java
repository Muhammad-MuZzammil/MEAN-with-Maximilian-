package com.corrtec.core.security.usergroup;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * This is the Dto for the Detail Screen of the security entity 'User Group' <br>
 * It contains data attributes which are required on the UI Detail screen. 
 * @author Taimoor Adil
 * @see com.corrtec.core.security.usergroup.UserGroupModel
 */
public class UserGroupDetailDto {

	private long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{usergroup.groupCode.pattern}")
	@Size( max=50, message="{usergroup.groupCode.size}")
	@NotBlank(message="{usergroup.groupCode.notBlank}")
	private String groupCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{usergroup.groupName.pattern}")
	@Size(max=250, message="{usergroup.groupName.size}")
	@NotBlank(message="{usergroup.groupName.notBlank}")
	private String groupName;
	
	@NotNull(message="{usergroup.status.notNull}")
	private int status;	
	private String statusDescr;
	
	private byte groupType;
	
	private Long siteSysSeq;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{usergroup.siteCode.pattern}")
//	@Size( max=16, message="{usergroup.siteCode.size}")
//	@NotBlank(message="{usergroup.siteCode.notBlank}")
	private String siteCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{usergroup.siteName.pattern}")
//	@Size( max=50, message="{usergroup.siteName.size}")
//	@NotBlank(message="{applicant.appCode.notBlank}")
	private String siteName;
	//private Long sitepolicysysseq;
	
	private Long policySysSeq;
	private String policyName;
	
	private byte isReflectChanges;
	private byte isStmGnt;
	
	private int versionNo;

	public UserGroupDetailDto() {}

	

	
	public UserGroupDetailDto(long sysSeq,
			@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{usergroup.groupCode.pattern}") @Size(max = 50, message = "{usergroup.groupCode.size}") @NotBlank(message = "{usergroup.groupCode.notBlank}") String groupCode,
			@Size(max = 250, message = "{usergroup.groupName.size}") @NotBlank(message = "{usergroup.groupName.notBlank}") String groupName,
			@NotNull(message = "{usergroup.status.notNull}") int status, String statusDescr, byte groupType,
			Long siteSysSeq, String siteCode, String siteName, Long policySysSeq,
			String policyName, byte isReflectChanges, byte isStmGnt, int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.groupCode = groupCode;
		this.groupName = groupName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.groupType = groupType;
		this.siteSysSeq = siteSysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
	//	this.sitepolicysysseq = sitepolicysysseq;
		this.policySysSeq = policySysSeq;
		this.policyName = policyName;
		this.isReflectChanges = isReflectChanges;
		this.isStmGnt = isStmGnt;
		this.versionNo = versionNo;
	}




	

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public byte getGroupType() {
		return groupType;
	}

	public void setGroupType(byte groupType) {
		this.groupType = groupType;
	}

	public Long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public byte getIsReflectChanges() {
		return isReflectChanges;
	}

	public void setIsReflectChanges(byte isReflectChanges) {
		this.isReflectChanges = isReflectChanges;
	}

	public byte getIsStmGnt() {
		return isStmGnt;
	}

	public void setIsStmGnt(byte isStmGnt) {
		this.isStmGnt = isStmGnt;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	



	
	
	
}
