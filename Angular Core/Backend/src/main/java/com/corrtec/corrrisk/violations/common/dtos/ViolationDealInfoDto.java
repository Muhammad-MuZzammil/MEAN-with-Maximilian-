package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;
import java.util.Date;

public class ViolationDealInfoDto {

	private Long dealActionSysSeq;
	private Long dealSysSeq;
	private Long dealType;
	private Long dealTenor;
	private String comments;
	private BigDecimal dealAmt;
	private BigDecimal dealAmtCV;
	private BigDecimal dealBalanceAmt;
	private BigDecimal dealBalanceAmtCV;
	private Long dealCcySysSeq;
	private String dealContrRefNo;
	private Date dealMatDate;
	private Date dealStartDate;
	private long dealStatus;
	private Byte isExternalApproval;
	private String extApprComments;
	private Byte isOverride;
	private int isReport;
	private Long userSysSeq;
	private Long userCUSysSeq;
	private Long dealViolationSysSeq;
	private Long parentDealSysSeq;

	private Long autoApprovalRuleSysSeq; // This special field would be used only in the case of STP / Auto Approval
											// workflow execution

	public ViolationDealInfoDto() {
		super();
	}

	public Long getDealActionSysSeq() {
		return dealActionSysSeq;
	}

	public void setDealActionSysSeq(Long dealActionSysSeq) {
		this.dealActionSysSeq = dealActionSysSeq;
	}

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public Long getDealType() {
		return dealType;
	}

	public void setDealType(Long dealType) {
		this.dealType = dealType;
	}

	public Long getDealTenor() {
		return dealTenor;
	}

	public void setDealTenor(Long dealTenor) {
		this.dealTenor = dealTenor;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public BigDecimal getDealAmt() {
		return dealAmt;
	}

	public void setDealAmt(BigDecimal dealAmt) {
		this.dealAmt = dealAmt;
	}

	public BigDecimal getDealAmtCV() {
		return dealAmtCV;
	}

	public void setDealAmtCV(BigDecimal dealAmtCV) {
		this.dealAmtCV = dealAmtCV;
	}

	public BigDecimal getDealBalanceAmt() {
		return dealBalanceAmt;
	}

	public void setDealBalanceAmt(BigDecimal dealBalanceAmt) {
		this.dealBalanceAmt = dealBalanceAmt;
	}

	public BigDecimal getDealBalanceAmtCV() {
		return dealBalanceAmtCV;
	}

	public void setDealBalanceAmtCV(BigDecimal dealBalanceAmtCV) {
		this.dealBalanceAmtCV = dealBalanceAmtCV;
	}

	public Long getDealCcySysSeq() {
		return dealCcySysSeq;
	}

	public void setDealCcySysSeq(Long dealCcySysSeq) {
		this.dealCcySysSeq = dealCcySysSeq;
	}

	public String getDealContrRefNo() {
		return dealContrRefNo;
	}

	public void setDealContrRefNo(String dealContrRefNo) {
		this.dealContrRefNo = dealContrRefNo;
	}

	public Date getDealMatDate() {
		return dealMatDate;
	}

	public void setDealMatDate(Date dealMatDate) {
		this.dealMatDate = dealMatDate;
	}

	public Date getDealStartDate() {
		return dealStartDate;
	}

	public void setDealStartDate(Date dealStartDate) {
		this.dealStartDate = dealStartDate;
	}

	public long getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(long dealStatus) {
		this.dealStatus = dealStatus;
	}

	public Byte getIsExternalApproval() {
		return isExternalApproval;
	}

	public void setIsExternalApproval(Byte isExternalApproval) {
		this.isExternalApproval = isExternalApproval;
	}

	public String getExtApprComments() {
		return extApprComments;
	}

	public void setExtApprComments(String extApprComments) {
		this.extApprComments = extApprComments;
	}

	public Byte getIsOverride() {
		return isOverride;
	}

	public void setIsOverride(Byte isOverride) {
		this.isOverride = isOverride;
	}

	public int getIsReport() {
		return isReport;
	}

	public void setIsReport(int isReport) {
		this.isReport = isReport;
	}

	public Long getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(Long userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public Long getDealViolationSysSeq() {
		return dealViolationSysSeq;
	}

	public void setDealViolationSysSeq(Long dealViolationSysSeq) {
		this.dealViolationSysSeq = dealViolationSysSeq;
	}

	public Long getUserCUSysSeq() {
		return userCUSysSeq;
	}

	public void setUserCUSysSeq(Long userCUSysSeq) {
		this.userCUSysSeq = userCUSysSeq;
	}

	public Long getAutoApprovalRuleSysSeq() {
		return autoApprovalRuleSysSeq;
	}

	public void setAutoApprovalRuleSysSeq(Long autoApprovalRuleSysSeq) {
		this.autoApprovalRuleSysSeq = autoApprovalRuleSysSeq;
	}

}
