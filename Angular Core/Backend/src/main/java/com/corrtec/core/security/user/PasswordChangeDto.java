package com.corrtec.core.security.user;

public class PasswordChangeDto {
	private long sysSeq;
	private String username;
	private long pin;
	private String password;
	private String oldPassword;
	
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
	public long getPin() {
		return pin;
	}
	public void setPin(long pin) {
		this.pin = pin;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	
}