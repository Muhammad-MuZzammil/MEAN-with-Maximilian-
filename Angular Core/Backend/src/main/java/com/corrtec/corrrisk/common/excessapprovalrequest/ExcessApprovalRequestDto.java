package com.corrtec.corrrisk.common.excessapprovalrequest;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.security.user.UserModel;
import com.fasterxml.jackson.annotation.JsonFormat;

public class ExcessApprovalRequestDto {

	private long sysSeq;

	private Long dlTypeSysSeq;

	private Long trxSysSeq;
	
	private Long trxAmdSysSeq;
	
	private Long trxPbSysSeq;
	
	private Long trxPbAmdSysSeq;

	private Long trxDistSysSeq;

	private String commentText;

	private int status;

	private Date rqstDate;

	private int excessFor;

	private int excessRqstType;

	private BigDecimal balAmount;

	private BigDecimal balAmountCv;

	private String dealTypeCode;

	private String dealTypeName;

	private int commentType;

//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy'  'HH:mm:ss")
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date commentTimeStamp;

	private Long commentUserSysSeq;

	private String siteCode;

	private String parentDealType;

	private Long parentDealStatus;

	private String parentDealStatusDescr;

	private Long parentDealSysSeq;

	private Long commentStatus;

	private String childDealType;

	private Long childDealStatus;

	private String childDealStatusDescr;

	private Long childDealSysSeq;

	public ExcessApprovalRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ExcessApprovalRequestDto(long sysSeq, Long dlTypeSysSeq, Long trxSysSeq, Long trxAmdSysSeq, Long trxPbSysSeq, Long trxPbAmdSysSeq,
			Long trxDistSysSeq, String commentText, int status, Date rqstDate, int excessFor, int excessRqstType,
			BigDecimal balAmount, BigDecimal balAmountCv, String dealTypeCode, String dealTypeName) {
		
		
		this.sysSeq = sysSeq;
		this.dlTypeSysSeq = dlTypeSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.trxDistSysSeq = trxDistSysSeq;
		this.commentText = commentText;
		this.status = status;
		this.rqstDate = rqstDate;
		this.excessFor = excessFor;
		this.excessRqstType = excessRqstType;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.dealTypeCode = dealTypeCode;
		this.dealTypeName = dealTypeName;
	}
	


	public ExcessApprovalRequestDto(int commentType, Date commentTimeStamp, Long commentUserSysSeq, String siteCode,
			String parentDealType, Long parentDealStatus, String parentDealStatusDescr, Long parentDealSysSeq,
			Long commentStatus, String childDealType, Long childDealStatus, String childDealStatusDescr,
			Long childDealSysSeq) {
		super();
		this.commentType = commentType;
		this.commentTimeStamp = commentTimeStamp;
		this.commentUserSysSeq = commentUserSysSeq;
		this.siteCode = siteCode;
		this.parentDealType = parentDealType;
		this.parentDealStatus = parentDealStatus;
		this.parentDealStatusDescr = parentDealStatusDescr;
		this.parentDealSysSeq = parentDealSysSeq;
		this.commentStatus = commentStatus;
		this.childDealType = childDealType;
		this.childDealStatus = childDealStatus;
		this.childDealStatusDescr = childDealStatusDescr;
		this.childDealSysSeq = childDealSysSeq;
	}


	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}

	public void setDlTypeSysSeq(Long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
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

	public Long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(Long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Date getRqstDate() {
		return rqstDate;
	}

	public void setRqstDate(Date rqstDate) {
		this.rqstDate = rqstDate;
	}

	public int getExcessFor() {
		return excessFor;
	}

	public void setExcessFor(int excessFor) {
		this.excessFor = excessFor;
	}

	public int getExcessRqstType() {
		return excessRqstType;
	}

	public void setExcessRqstType(int excessRqstType) {
		this.excessRqstType = excessRqstType;
	}

	public BigDecimal getBalAmount() {
		return balAmount;
	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}

	public BigDecimal getBalAmountCv() {
		return balAmountCv;
	}

	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}

	public String getDealTypeCode() {
		return dealTypeCode;
	}

	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
	}

	public String getDealTypeName() {
		return dealTypeName;
	}

	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}

	public int getCommentType() {
		return commentType;
	}

	public void setCommentType(int commentType) {
		this.commentType = commentType;
	}

	public Date getCommentTimeStamp() {
		return commentTimeStamp;
	}

	public void setCommentTimeStamp(Date commentTimeStamp) {
		this.commentTimeStamp = commentTimeStamp;
	}

	public Long getCommentUserSysSeq() {
		return commentUserSysSeq;
	}

	public void setCommentUserSysSeq(Long commentUserSysSeq) {
		this.commentUserSysSeq = commentUserSysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getParentDealType() {
		return parentDealType;
	}

	public void setParentDealType(String parentDealType) {
		this.parentDealType = parentDealType;
	}

	public Long getParentDealStatus() {
		return parentDealStatus;
	}

	public void setParentDealStatus(Long parentDealStatus) {
		this.parentDealStatus = parentDealStatus;
	}

	public String getParentDealStatusDescr() {
		return parentDealStatusDescr;
	}

	public void setParentDealStatusDescr(String parentDealStatusDescr) {
		this.parentDealStatusDescr = parentDealStatusDescr;
	}

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public Long getCommentStatus() {
		return commentStatus;
	}

	public void setCommentStatus(Long commentStatus) {
		this.commentStatus = commentStatus;
	}

	public String getChildDealType() {
		return childDealType;
	}

	public void setChildDealType(String childDealType) {
		this.childDealType = childDealType;
	}

	public Long getChildDealStatus() {
		return childDealStatus;
	}

	public void setChildDealStatus(Long childDealStatus) {
		this.childDealStatus = childDealStatus;
	}

	public String getChildDealStatusDescr() {
		return childDealStatusDescr;
	}

	public void setChildDealStatusDescr(String childDealStatusDescr) {
		this.childDealStatusDescr = childDealStatusDescr;
	}

	public Long getChildDealSysSeq() {
		return childDealSysSeq;
	}

	public void setChildDealSysSeq(Long childDealSysSeq) {
		this.childDealSysSeq = childDealSysSeq;
	}

	
	
	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}


	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}


	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}


	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}


	@Override
	public String toString() {
		return "ExcessApprovalRequestDto [sysSeq=" + sysSeq + ", dlTypeSysSeq=" + dlTypeSysSeq + ", trxSysSeq="
				+ trxSysSeq + ", trxAmdSysSeq=" + trxAmdSysSeq + ", trxPbSysSeq=" + trxPbSysSeq + ", trxPbAmdSysSeq="
				+ trxPbAmdSysSeq + ", trxDistSysSeq=" + trxDistSysSeq + ", commentText=" + commentText + ", status="
				+ status + ", rqstDate=" + rqstDate + ", excessFor=" + excessFor + ", excessRqstType=" + excessRqstType
				+ ", balAmount=" + balAmount + ", balAmountCv=" + balAmountCv + ", dealTypeCode=" + dealTypeCode
				+ ", dealTypeName=" + dealTypeName + ", commentType=" + commentType + ", commentTimeStamp="
				+ commentTimeStamp + ", commentUserSysSeq=" + commentUserSysSeq + ", siteCode=" + siteCode
				+ ", parentDealType=" + parentDealType + ", parentDealStatus=" + parentDealStatus
				+ ", parentDealStatusDescr=" + parentDealStatusDescr + ", parentDealSysSeq=" + parentDealSysSeq
				+ ", commentStatus=" + commentStatus + ", childDealType=" + childDealType + ", childDealStatus="
				+ childDealStatus + ", childDealStatusDescr=" + childDealStatusDescr + ", childDealSysSeq="
				+ childDealSysSeq + "]";
	}


//	@Override
//	public String toString1() {
//		return "ExcessApprovalRequestDto [sysSeq=" + sysSeq + ", dlTypeSysSeq=" + dlTypeSysSeq + ", trxSysSeq="
//				+ trxSysSeq + ", trxPbSysSeq=" + trxPbSysSeq + ", trxDistSysSeq=" + trxDistSysSeq + ", commentText="
//				+ commentText + ", status=" + status + ", rqstDate=" + rqstDate + ", excessFor=" + excessFor
//				+ ", excessRqstType=" + excessRqstType + ", balAmount=" + balAmount + ", balAmountCv=" + balAmountCv
//				+ ", dealTypeCode=" + dealTypeCode + ", dealTypeName=" + dealTypeName + ", commentType=" + commentType
//				+ ", commentTimeStamp=" + commentTimeStamp + ", commentUserSysSeq=" + commentUserSysSeq
//				+ ",   siteCode=" + siteCode + ", parentDealType=" + parentDealType + ", parentDealStatus="
//				+ parentDealStatus + ", parentDealStatusDescr=" + parentDealStatusDescr + ", parentDealSysSeq="
//				+ parentDealSysSeq + ", commentStatus=" + commentStatus + ", childDealType=" + childDealType
//				+ ", childDealStatus=" + childDealStatus + ", childDealStatusDescr=" + childDealStatusDescr
//				+ ", childDealSysSeq=" + childDealSysSeq + "]";
//	}

//	@Override
//	public String toString() {
//		return "ExcessApprovalRequestDto [sysSeq=" + sysSeq + ", dlTypeSysSeq=" + dlTypeSysSeq + ", trxSysSeq="
//				+ trxSysSeq + ", trxPbSysSeq=" + trxPbSysSeq + ", trxDistSysSeq=" + trxDistSysSeq + ", commentText="
//				+ commentText + ", status=" + status + ", rqstDate=" + rqstDate + ", excessFor=" + excessFor
//				+ ", excessRqstType=" + excessRqstType + ", balAmount=" + balAmount + ", balAmountCv=" + balAmountCv
//				+ ", dealTypeCode=" + dealTypeCode + ", dealTypeName=" + dealTypeName + "]";
//	}

}
