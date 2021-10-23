package com.corrtec.corrrisk.messaging.common.message;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.fasterxml.jackson.annotation.JsonFormat;

public class MessageGridDto {

	private long sysSeq;
	private Integer id;

//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy hh:mm:ss")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date sentOn;

	private Long dealStatus;

	private String msgSubject;

	private String msgDetail;

	private Byte read;
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy hh:mm:ss")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date readOn;
	private Long readBy;
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private Long trxDistSeq;
	private Long trxAmendSysSeq;
	private Long trxPbAmendSysSeq;
	private Long trxDistAmendSysSeq;
	private Long dealTypeSysSeq;
	private String component;
	private String routerPath;
	private String actionUrl;
	private Integer fldrCod;
	private String fldrKey;
	private String stsList;
	private String name;

	public MessageGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MessageGridDto(long sysSeq, Integer id, Date sentOn, Long dealStatus, String msgSubject, String msgDetail,
			Byte read, Date readOn, Long readBy, Long trxSysSeq, Long trxPbSysSeq, Long trxDistSeq, Long trxAmendSysSeq,
			Long trxPbAmendSysSeq, Long trxDistAmendSysSeq, Long dealTypeSysSeq, String component, String routerPath,
			String actionUrl, Integer fldrCod, String fldrKey, String stsList, String name) {
		super();
		this.sysSeq = sysSeq;
		this.id = id;
		this.sentOn = sentOn;
		this.dealStatus = dealStatus;
		this.msgSubject = msgSubject;
		this.msgDetail = msgDetail;
		this.read = read;
		this.readOn = readOn;
		this.readBy = readBy;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxDistSeq = trxDistSeq;
		this.trxAmendSysSeq = trxAmendSysSeq;
		this.trxPbAmendSysSeq = trxPbAmendSysSeq;
		this.trxDistAmendSysSeq = trxDistAmendSysSeq;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.component = component;
		this.routerPath = routerPath;
		this.actionUrl = actionUrl;
		this.fldrCod = fldrCod;
		this.fldrKey = fldrKey;
		this.stsList = stsList;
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

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Date getSentOn() {
		return sentOn;
	}

	public void setSentOn(Date sentOn) {
		this.sentOn = sentOn;
	}

	public Long getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(Long dealStatus) {
		this.dealStatus = dealStatus;
	}

	public String getMsgSubject() {
		return msgSubject;
	}

	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}

	public String getMsgDetail() {
		return msgDetail;
	}

	public void setMsgDetail(String msgDetail) {
		this.msgDetail = msgDetail;
	}

	public Byte getRead() {
		return read;
	}

	public void setRead(Byte read) {
		this.read = read;
	}

	public Date getReadOn() {
		return readOn;
	}

	public void setReadOn(Date readOn) {
		this.readOn = readOn;
	}

	public Long getReadBy() {
		return readBy;
	}

	public void setReadBy(Long readBy) {
		this.readBy = readBy;
	}

	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public String getComponent() {
		return component;
	}

	public void setComponent(String component) {
		this.component = component;
	}

	public String getRouterPath() {
		return routerPath;
	}

	public void setRouterPath(String routerPath) {
		this.routerPath = routerPath;
	}

	public String getActionUrl() {
		return actionUrl;
	}

	public void setActionUrl(String actionUrl) {
		this.actionUrl = actionUrl;
	}

	public Integer getFldrCod() {
		return fldrCod;
	}

	public void setFldrCod(Integer fldrCod) {
		this.fldrCod = fldrCod;
	}

	public String getFldrKey() {
		return fldrKey;
	}

	public void setFldrKey(String fldrKey) {
		this.fldrKey = fldrKey;
	}

	public String getStsList() {
		return stsList;
	}

	public void setStsList(String stsList) {
		this.stsList = stsList;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public Long getTrxDistSeq() {
		return trxDistSeq;
	}

	public void setTrxDistSeq(Long trxDistSeq) {
		this.trxDistSeq = trxDistSeq;
	}

	public Long getTrxAmendSysSeq() {
		return trxAmendSysSeq;
	}

	public void setTrxAmendSysSeq(Long trxAmendSysSeq) {
		this.trxAmendSysSeq = trxAmendSysSeq;
	}

	public Long getTrxPbAmendSysSeq() {
		return trxPbAmendSysSeq;
	}

	public void setTrxPbAmendSysSeq(Long trxPbAmendSysSeq) {
		this.trxPbAmendSysSeq = trxPbAmendSysSeq;
	}

	public Long getTrxDistAmendSysSeq() {
		return trxDistAmendSysSeq;
	}

	public void setTrxDistAmendSysSeq(Long trxDistAmendSysSeq) {
		this.trxDistAmendSysSeq = trxDistAmendSysSeq;
	}

}
