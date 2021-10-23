package com.corrtec.corrrisk.daa.common;

import java.util.List;

public class ActorLimitsNotDefinedException extends RuntimeException {

	private static final long serialVersionUID = 5992951560601490683L;
	private Long actorTypeSysSeq;
	private Long actorSysSeq;
	private Long LimitTypeSysSeq;
	private String actorTypeName;
	private String actorCode;
	private String LimitTypeName;
	private String formattedMessage;

	List<ActorLimitsNotDefinedException> innerExceptions;

	public ActorLimitsNotDefinedException() {

	}

	public ActorLimitsNotDefinedException(List<ActorLimitsNotDefinedException> innerExceptions) {
		super();
		this.innerExceptions = innerExceptions;
	}

	public ActorLimitsNotDefinedException(Long actorTypeSysSeq, Long actorSysSeq, Long limitTypeSysSeq) {
		super();
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.actorSysSeq = actorSysSeq;
		LimitTypeSysSeq = limitTypeSysSeq;
	}

	public Long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(Long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public Long getActorSysSeq() {
		return actorSysSeq;
	}

	public void setActorSysSeq(Long actorSysSeq) {
		this.actorSysSeq = actorSysSeq;
	}

	public Long getLimitTypeSysSeq() {
		return LimitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		LimitTypeSysSeq = limitTypeSysSeq;
	}

	public String getActorTypeName() {
		return actorTypeName;
	}

	public void setActorTypeName(String actorTypeName) {
		this.actorTypeName = actorTypeName;
	}

	public String getActorCode() {
		return actorCode;
	}

	public void setActorCode(String actorCode) {
		this.actorCode = actorCode;
	}

	public String getLimitTypeName() {
		return LimitTypeName;
	}

	public void setLimitTypeName(String limitTypeName) {
		LimitTypeName = limitTypeName;
	}

	public String getFormattedMessage() {
		return formattedMessage;
	}

	public void setFormattedMessage(String formattedMessage) {
		this.formattedMessage = formattedMessage;
	}

	public List<ActorLimitsNotDefinedException> getInnerExceptions() {
		return innerExceptions;
	}

	public void setInnerExceptions(List<ActorLimitsNotDefinedException> innerExceptions) {
		this.innerExceptions = innerExceptions;
	}

}
