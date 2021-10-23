package com.corrtec.core.security.user;

/**
 * This is the Dto for the Grid Screen of the security entity 'User' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Shahid Siddiqui
 * @see com.corrtec.core.security.user.UserModel
 */
public class UserGridDto {
	
	private long sysSeq;

	private String name;

	private String username;
	
	private int status;

	private String statusDescr;

	private String siteName;
	
	private String siteCode;
	
public UserGridDto() {
		
	}


public UserGridDto(long sysSeq, String name, String username, String statusDescr, String siteName, String siteCode) {
	super();
	this.sysSeq = sysSeq;
	this.name = name;
	this.username = username;
	this.statusDescr = statusDescr;
	this.siteName = siteName;
	this.siteCode = siteCode;
}


public long getSysSeq() {
	return sysSeq;
}

public void setSysSeq(long sysSeq) {
	this.sysSeq = sysSeq;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getStatusDescr() {
	return statusDescr;
}

public String getUsername() {
	return username;
}

public void setUsername(String username) {
	this.username = username;
}



public int getStatus() {
	return status;
}


public void setStatus(int status) {
	this.status = status;
}


public void setStatusDescr(String statusDescr) {
	this.statusDescr = statusDescr;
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

}
