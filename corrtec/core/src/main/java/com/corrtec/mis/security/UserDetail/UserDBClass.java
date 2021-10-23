package com.corrtec.mis.security.UserDetail;

import java.util.Date;

public class UserDBClass {

	public String userSysSeqName;
	public long userSysSeqValue;
	public String userSysSeqOptions;
	public String userName;
	public String userId;
	public String siteSysSeqName;
	public long siteSysSeqValue;
	public String siteSysSeqOptions;
	public String dateName;
	public String dateValue;
	public String dateValue2;
	public Date lastLogin;
	public String dateOptions;
	public String statusName;
	public int statusValue;
	public String reportType;
	public String reportOutput;
	public String fileName;
	public String siteCode;
	public String statusDesc;
	public Date activeFrom;
	public Date activeTo;
	public int activeDays;
	public String groupCode;
	public String groupName;
	public String siteAddress;
	public String curentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	public long rptSysSeq;
	public long tblId;

	public UserDBClass() {

	}

	public UserDBClass(String userSysSeqName, long userSysSeqValue, String userSysSeqOptions, String userName,
			String userId, String siteSysSeqName, long siteSysSeqValue, String siteSysSeqOptions, String dateName,
			String dateValue, String dateValue2, Date lastLogin, String dateOptions, String statusName, int statusValue,
			String reportType, String reportOutput, String fileName, String siteCode, String statusDesc,
			Date activeFrom, Date activeTo, int activeDays, String groupCode, String groupName, String siteAddress,
			String curentUserName, long currentUserSysSeq, String currentSiteCode, long rptSysSeq, long tblId) {
		super();
		this.userSysSeqName = userSysSeqName;
		this.userSysSeqValue = userSysSeqValue;
		this.userSysSeqOptions = userSysSeqOptions;
		this.userName = userName;
		this.userId = userId;
		this.siteSysSeqName = siteSysSeqName;
		this.siteSysSeqValue = siteSysSeqValue;
		this.siteSysSeqOptions = siteSysSeqOptions;
		this.dateName = dateName;
		this.dateValue = dateValue;
		this.dateValue2 = dateValue2;
		this.lastLogin = lastLogin;
		this.dateOptions = dateOptions;
		this.statusName = statusName;
		this.statusValue = statusValue;
		this.reportType = reportType;
		this.reportOutput = reportOutput;
		this.fileName = fileName;
		this.siteCode = siteCode;
		this.statusDesc = statusDesc;
		this.activeFrom = activeFrom;
		this.activeTo = activeTo;
		this.activeDays = activeDays;
		this.groupCode = groupCode;
		this.groupName = groupName;
		this.siteAddress = siteAddress;
		this.curentUserName = curentUserName;
		this.currentUserSysSeq = currentUserSysSeq;
		this.currentSiteCode = currentSiteCode;
		this.rptSysSeq = rptSysSeq;
		this.tblId = tblId;
	}

	public String getUserSysSeqName() {
		return userSysSeqName;
	}

	public void setUserSysSeqName(String userSysSeqName) {
		this.userSysSeqName = userSysSeqName;
	}

	public long getUserSysSeqValue() {
		return userSysSeqValue;
	}

	public void setUserSysSeqValue(long userSysSeqValue) {
		this.userSysSeqValue = userSysSeqValue;
	}

	public String getUserSysSeqOptions() {
		return userSysSeqOptions;
	}

	public void setUserSysSeqOptions(String userSysSeqOptions) {
		this.userSysSeqOptions = userSysSeqOptions;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSiteSysSeqName() {
		return siteSysSeqName;
	}

	public void setSiteSysSeqName(String siteSysSeqName) {
		this.siteSysSeqName = siteSysSeqName;
	}

	public long getSiteSysSeqValue() {
		return siteSysSeqValue;
	}

	public void setSiteSysSeqValue(long siteSysSeqValue) {
		this.siteSysSeqValue = siteSysSeqValue;
	}

	public String getSiteSysSeqOptions() {
		return siteSysSeqOptions;
	}

	public void setSiteSysSeqOptions(String siteSysSeqOptions) {
		this.siteSysSeqOptions = siteSysSeqOptions;
	}

	public String getDateName() {
		return dateName;
	}

	public void setDateName(String dateName) {
		this.dateName = dateName;
	}

	public String getDateValue() {
		return dateValue;
	}

	public void setDateValue(String dateValue) {
		this.dateValue = dateValue;
	}

	public String getDateValue2() {
		return dateValue2;
	}

	public void setDateValue2(String dateValue2) {
		this.dateValue2 = dateValue2;
	}

	public Date getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(Date lastLogin) {
		this.lastLogin = lastLogin;
	}

	public String getDateOptions() {
		return dateOptions;
	}

	public void setDateOptions(String dateOptions) {
		this.dateOptions = dateOptions;
	}

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public int getStatusValue() {
		return statusValue;
	}

	public void setStatusValue(int statusValue) {
		this.statusValue = statusValue;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public String getReportOutput() {
		return reportOutput;
	}

	public void setReportOutput(String reportOutput) {
		this.reportOutput = reportOutput;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public Date getActiveFrom() {
		return activeFrom;
	}

	public void setActiveFrom(Date activeFrom) {
		this.activeFrom = activeFrom;
	}

	public Date getActiveTo() {
		return activeTo;
	}

	public void setActiveTo(Date activeTo) {
		this.activeTo = activeTo;
	}

	public int getActiveDays() {
		return activeDays;
	}

	public void setActiveDays(int activeDays) {
		this.activeDays = activeDays;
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

	public String getSiteAddress() {
		return siteAddress;
	}

	public void setSiteAddress(String siteAddress) {
		this.siteAddress = siteAddress;
	}

	public String getCurentUserName() {
		return curentUserName;
	}

	public void setCurentUserName(String curentUserName) {
		this.curentUserName = curentUserName;
	}

	public long getCurrentUserSysSeq() {
		return currentUserSysSeq;
	}

	public void setCurrentUserSysSeq(long currentUserSysSeq) {
		this.currentUserSysSeq = currentUserSysSeq;
	}

	public String getCurrentSiteCode() {
		return currentSiteCode;
	}

	public void setCurrentSiteCode(String currentSiteCode) {
		this.currentSiteCode = currentSiteCode;
	}

	public long getRptSysSeq() {
		return rptSysSeq;
	}

	public void setRptSysSeq(long rptSysSeq) {
		this.rptSysSeq = rptSysSeq;
	}

	public long getTblId() {
		return tblId;
	}

	public void setTblId(long tblId) {
		this.tblId = tblId;
	}

}