package com.corrtec.corrrisk.common;

public class ResrvSelectedDto {

	private Long lmtDetailSysSeq;
	private Long resrvSelectedSysSeq;
	private Long actorTypeSysSeq;
	private Long daadSysSeq;
	
	public ResrvSelectedDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public ResrvSelectedDto(Long lmtDetailSysSeq, Long resrvSelectedSysSeq,
			Long actorTypeSysSeq, Long daadSysSeq) {
		super();
		this.lmtDetailSysSeq = lmtDetailSysSeq;
		this.resrvSelectedSysSeq = resrvSelectedSysSeq;
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.daadSysSeq=daadSysSeq;
	}

	public Long getLmtDetailSysSeq() {
		return lmtDetailSysSeq;
	}
	public void setLmtDetailSysSeq(Long lmtDetailSysSeq) {
		this.lmtDetailSysSeq = lmtDetailSysSeq;
	}
	public Long getResrvSelectedSysSeq() {
		return resrvSelectedSysSeq;
	}
	public void setResrvSelectedSysSeq(Long resrvSelectedSysSeq) {
		this.resrvSelectedSysSeq = resrvSelectedSysSeq;
	}

	public Long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}
	public void setActorTypeSysSeq(Long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}
	public Long getDaadSysSeq() {
		return daadSysSeq;
	}
	public void setDaadSysSeq(Long daadSysSeq) {
		this.daadSysSeq = daadSysSeq;
	}
}
