package com.corrtec.corrrisk.violations.common.dtos;

public class OverrideInfoDto {

	private Byte override;
	private String comments;
	private Byte extApprover;
	private String externalComments;
	private Long dealViolationSysSeq;

	public OverrideInfoDto() {
		super();
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getExternalComments() {
		return externalComments;
	}

	public void setExternalComments(String externalComments) {
		this.externalComments = externalComments;
	}

	public Long getDealViolationSysSeq() {
		return dealViolationSysSeq;
	}

	public void setDealViolationSysSeq(Long dealViolationSysSeq) {
		this.dealViolationSysSeq = dealViolationSysSeq;
	}

	public Byte getOverride() {
		return override;
	}

	public void setOverride(Byte override) {
		this.override = override;
	}

	public Byte getExtApprover() {
		return extApprover;
	}

	public void setExtApprover(Byte extApprover) {
		this.extApprover = extApprover;
	}

}
