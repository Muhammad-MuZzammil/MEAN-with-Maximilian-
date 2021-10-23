package com.corrtec.core.security.user;

public class UserLoginDto {

	private long sysSeq;

	private String email;

	private String name;

	private String password;

	private String username;

	public UserLoginDto(long sysSeq, String email, String name, String password, String username) {
		super();
		this.sysSeq = sysSeq;
		this.email = email;
		this.name = name;
		this.password = password;
		this.username = username;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
