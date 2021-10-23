package com.corrtec.corrrisk.violations.common.dtos;

import java.util.List;

public class LimitCheckWindowDto {

	private Long dealViolationSysSeq;
	private String comments;
	private Byte extApprover;
	private String externalComments;
	private List<LimitCheckMasterWindowDto> limitCheckMasterWindowDto;
	private List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos;

	public LimitCheckWindowDto() {
		super();
	}

	public List<LimitCheckMasterWindowDto> getLimitCheckMasterWindowDto() {
		return limitCheckMasterWindowDto;
	}

	public void setLimitCheckMasterWindowDto(List<LimitCheckMasterWindowDto> limitCheckMasterWindowDto) {
		this.limitCheckMasterWindowDto = limitCheckMasterWindowDto;
	}

	public List<LimitCheckDetailWindowDto> getLimitCheckDetailWindowDtos() {
		return limitCheckDetailWindowDtos;
	}

	public void setLimitCheckDetailWindowDtos(List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos) {
		this.limitCheckDetailWindowDtos = limitCheckDetailWindowDtos;
	}

	public Long getDealViolationSysSeq() {
		return dealViolationSysSeq;
	}

	public void setDealViolationSysSeq(Long dealViolationSysSeq) {
		this.dealViolationSysSeq = dealViolationSysSeq;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Byte getExtApprover() {
		return extApprover;
	}

	public void setExtApprover(Byte isExtApprover) {
		this.extApprover = isExtApprover;
	}

	public String getExternalComments() {
		return externalComments;
	}

	public void setExternalComments(String externalComments) {
		this.externalComments = externalComments;
	}

}
