package com.corrtec.core.security.user;

public class PinChangeDto {
	private long sysSeq;
	private String username;
	private long pin;
	private long oldPin;
	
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
	public long getOldPin() {
		return oldPin;
	}
	public void setOldPin(long oldPin) {
		this.oldPin = oldPin;
	}

}
