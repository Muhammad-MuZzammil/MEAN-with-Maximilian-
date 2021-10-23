package com.corrtec.core.security.user;

public class UserLookupDto {

	private long sysSeq;

	private String username;

	private String email;

	private Long status;
	
	private String statusDescr;
    private String name;
	
	public UserLookupDto()
	{
		
	}
	
	

	public UserLookupDto(long sysSeq, String username, String email, Long status, String statusDescr, String name) {
		super();
		this.sysSeq = sysSeq;
		this.username = username;
		this.email = email;
		this.status = status;
		this.statusDescr = statusDescr;
		this.name = name;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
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

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	
}
