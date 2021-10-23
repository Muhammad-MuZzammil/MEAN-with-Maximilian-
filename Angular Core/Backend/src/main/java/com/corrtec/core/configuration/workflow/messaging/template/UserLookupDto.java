package com.corrtec.core.configuration.workflow.messaging.template;

public class UserLookupDto {
	private long sysSeq;
	private String username;
	private String email;
	private int status;
	private String statusDescr;
	
	
	

	

	public UserLookupDto(long sysSeq, String username, String email, int status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.username = username;
		this.email = email;
		this.status = status;
		this.statusDescr = statusDescr;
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

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	

}
