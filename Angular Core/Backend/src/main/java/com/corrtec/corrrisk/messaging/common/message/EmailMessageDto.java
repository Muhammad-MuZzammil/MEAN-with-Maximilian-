package com.corrtec.corrrisk.messaging.common.message;

public class EmailMessageDto {

	private String to_Address;
	private String bcc_Address;
	private String cc_Address;
	private String subject;
	private String body;

	public EmailMessageDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmailMessageDto(String to_Address, String bcc_Address, String cc_Address, String subject, String body) {
		super();
		this.to_Address = to_Address;
		this.bcc_Address = bcc_Address;
		this.cc_Address = cc_Address;
		this.subject = subject;
		this.body = body;
	}

	public String getTo_Address() {
		return to_Address;
	}

	public void setTo_Address(String to_Address) {
		this.to_Address = to_Address;
	}

	public String getBcc_Address() {
		return bcc_Address;
	}

	public void setBcc_Address(String bcc_Address) {
		this.bcc_Address = bcc_Address;
	}

	public String getCc_Address() {
		return cc_Address;
	}

	public void setCc_Address(String cc_Address) {
		this.cc_Address = cc_Address;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

}
