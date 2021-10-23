package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import java.util.Date;

public class AppResrvDto {

	private String actorDescrGroup;

	private String actorDescrHead;

	private String limitName;

	private String codeValueSysSeq;

	private Long limitDetailSysSeq;

	private Long reservationSysSeq;

	private String resrvType;

	private BigDecimal allocAmtCv;

	private BigDecimal blockAmtCv;

	private BigDecimal utilizedAmtCV;

	private Date expiryDate;

	private String shortPurpose;

	private String longPurpose;

	private String restrictions;

	private long actorTypeSysSeq;

	private Long daadSysSeq;

	private BigDecimal availableReservedAmt;

	private byte selected;

	public AppResrvDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public AppResrvDto(String actorDescrGroup, String actorDescrHead, String limitName, String codeValueSysSeq,
			Long limitDetailSysSeq, Long reservationSysSeq, String resrvType, BigDecimal allocAmtCv,
			BigDecimal blockAmtCv, BigDecimal utilizedAmtCV, Date expiryDate, String shortPurpose, String longPurpose,
			String restrictions, long actorTypeSysSeq, Long daadSysSeq, BigDecimal availableReservedAmt,
			byte selected) {
		super();
		this.actorDescrGroup = actorDescrGroup;
		this.actorDescrHead = actorDescrHead;
		this.limitName = limitName;
		this.codeValueSysSeq = codeValueSysSeq;
		this.limitDetailSysSeq = limitDetailSysSeq;
		this.reservationSysSeq = reservationSysSeq;
		this.resrvType = resrvType;
		this.allocAmtCv = allocAmtCv;
		this.blockAmtCv = blockAmtCv;
		this.utilizedAmtCV = utilizedAmtCV;
		this.expiryDate = expiryDate;
		this.shortPurpose = shortPurpose;
		this.longPurpose = longPurpose;
		this.restrictions = restrictions;
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.daadSysSeq = daadSysSeq;
		this.availableReservedAmt = availableReservedAmt;
		this.selected = selected;
	}



	public String getActorDescrGroup() {
		return actorDescrGroup;
	}

	public void setActorDescrGroup(String actorDescrGroup) {
		this.actorDescrGroup = actorDescrGroup;
	}

	public String getActorDescrHead() {
		return actorDescrHead;
	}

	public void setActorDescrHead(String actorDescrHead) {
		this.actorDescrHead = actorDescrHead;
	}

	public String getLimitName() {
		return limitName;
	}

	public void setLimitName(String limitName) {
		this.limitName = limitName;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

	public Long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(Long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}

	public Long getReservationSysSeq() {
		return reservationSysSeq;
	}

	public void setReservationSysSeq(Long reservationSysSeq) {
		this.reservationSysSeq = reservationSysSeq;
	}

	public String getResrvType() {
		return resrvType;
	}

	public void setResrvType(String resrvType) {
		this.resrvType = resrvType;
	}

	public BigDecimal getAllocAmtCv() {
		return allocAmtCv;
	}

	public void setAllocAmtCv(BigDecimal allocAmtCv) {
		this.allocAmtCv = allocAmtCv;
	}

	public BigDecimal getBlockAmtCv() {
		return blockAmtCv;
	}

	public void setBlockAmtCv(BigDecimal blockAmtCv) {
		this.blockAmtCv = blockAmtCv;
	}

	public BigDecimal getUtilizedAmtCV() {
		return utilizedAmtCV;
	}

	public void setUtilizedAmtCV(BigDecimal utilizedAmtCV) {
		this.utilizedAmtCV = utilizedAmtCV;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getShortPurpose() {
		return shortPurpose;
	}

	public void setShortPurpose(String shortPurpose) {
		this.shortPurpose = shortPurpose;
	}

	public String getLongPurpose() {
		return longPurpose;
	}

	public void setLongPurpose(String longPurpose) {
		this.longPurpose = longPurpose;
	}

	public String getRestrictions() {
		return restrictions;
	}

	public void setRestrictions(String restrictions) {
		this.restrictions = restrictions;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public Long getDaadSysSeq() {
		return daadSysSeq;
	}

	public void setDaadSysSeq(Long daadSysSeq) {
		this.daadSysSeq = daadSysSeq;
	}

	public BigDecimal getAvailableReservedAmt() {
		return availableReservedAmt;
	}

	public void setAvailableReservedAmt(BigDecimal availableReservedAmt) {
		this.availableReservedAmt = availableReservedAmt;
	}

	public byte getSelected() {
		return selected;
	}

	public void setSelected(byte selected) {
		this.selected = selected;
	}
	
	

}
