package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;

public class CommittedLimitsDetailDto {

	private Integer committedLimitCcySysSeq;
	private BigDecimal committedLimitCcyRate;
	private BigDecimal committedLimitAmt;
	private BigDecimal committedLimitAmtCV;
	private String committedLimitComments;
	private String actorName;
	private String commitedLimitCcyCode;

	public CommittedLimitsDetailDto() {
		super();

	}

	public CommittedLimitsDetailDto(Integer committedLimitCcySysSeq, BigDecimal committedLimitCcyRate,
			BigDecimal committedLimitAmt, BigDecimal committedLimitAmtCV, String committedLimitComments,
			String actorName, String commitedLimitCcyCode) {
		super();
		this.committedLimitCcySysSeq = committedLimitCcySysSeq;
		this.committedLimitCcyRate = committedLimitCcyRate;
		this.committedLimitAmt = committedLimitAmt;
		this.committedLimitAmtCV = committedLimitAmtCV;
		this.committedLimitComments = committedLimitComments;
		this.actorName = actorName;
		this.commitedLimitCcyCode=commitedLimitCcyCode;
	}

	public Integer getCommittedLimitCcySysSeq() {
		return committedLimitCcySysSeq;
	}

	public void setCommittedLimitCcySysSeq(Integer committedLimitCcySysSeq) {
		this.committedLimitCcySysSeq = committedLimitCcySysSeq;
	}

	public BigDecimal getCommittedLimitCcyRate() {
		return committedLimitCcyRate;
	}

	public void setCommittedLimitCcyRate(BigDecimal committedLimitCcyRate) {
		this.committedLimitCcyRate = committedLimitCcyRate;
	}

	public BigDecimal getCommittedLimitAmt() {
		return committedLimitAmt;
	}

	public void setCommittedLimitAmt(BigDecimal committedLimitAmt) {
		this.committedLimitAmt = committedLimitAmt;
	}

	public BigDecimal getCommittedLimitAmtCV() {
		return committedLimitAmtCV;
	}

	public void setCommittedLimitAmtCV(BigDecimal committedLimitAmtCV) {
		this.committedLimitAmtCV = committedLimitAmtCV;
	}

	public String getCommittedLimitComments() {
		return committedLimitComments;
	}

	public void setCommittedLimitComments(String committedLimitComments) {
		this.committedLimitComments = committedLimitComments;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}

	public String getCommitedLimitCcyCode() {
		return commitedLimitCcyCode;
	}

	public void setCommitedLimitCcyCode(String commitedLimitCcyCode) {
		this.commitedLimitCcyCode = commitedLimitCcyCode;
	}

	
	

}
