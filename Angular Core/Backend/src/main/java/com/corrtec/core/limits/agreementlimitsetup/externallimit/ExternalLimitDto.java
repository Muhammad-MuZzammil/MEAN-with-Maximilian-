package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

/**
 * @author M. ALI
 *
 */

@SuppressWarnings("serial")

public class ExternalLimitDto implements Serializable {
	
	private Long sysSeq;
	private Long agreementSysSeq;
	private AgreementLimitModel agreementLimit;
	private String agreementCode;
	
	private Long uwSysSeq;
	private CounterPartyModel counterPartyModel;
	private String cbCode;
	
	private Integer lmtEntity;
	private String limitKey;
	private String limitName;
	private BigDecimal allocationAmt;
	private BigDecimal allocationAmtCV;
	private BigDecimal utilizeAmtCV;
	private BigDecimal blockAmtCV;
	private Integer hierarchy;
	private BigDecimal submitAmtCV;	
	private Integer isAutoCreated;	
	private String code;
	private String codeValue;
	private String codeValueDesc;
	private Integer limitState;
	private String codeValueSysSeq;
	private Long parentSysSeq;
	private BigDecimal availableAmt;
	private int status;
	private int versionNo;
	
	private String whereClause;
	private String whereClauseDescr;
	

	
	public ExternalLimitDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ExternalLimitDto(Long sysSeq, Long agreementSysSeq, String agreementCode,
			Long uwSysSeq, String cbCode, Integer lmtEntity, String limitKey,
			String limitName, BigDecimal allocationAmt, BigDecimal allocationAmtCV, BigDecimal utilizeAmtCV,
			BigDecimal blockAmtCV, Integer hierarchy, BigDecimal submitAmtCV, Integer isAutoCreated, String code,
			String codeValue, String codeValueDesc, Integer limitState, String codeValueSysSeq, Long parentSysSeq, int status, int versionNo, String whereClause, String whereClauseDescr
			) {
		super();
		this.sysSeq = sysSeq;
		this.agreementSysSeq = agreementSysSeq;
		this.agreementLimit = agreementLimit;
		this.agreementCode = agreementCode;
		this.uwSysSeq = uwSysSeq;
		this.counterPartyModel = counterPartyModel;
		this.cbCode = cbCode;
		this.lmtEntity = lmtEntity;
		this.limitKey = limitKey;
		this.limitName = limitName;
		this.allocationAmt = allocationAmt;
		this.allocationAmtCV = allocationAmtCV;
		this.utilizeAmtCV = utilizeAmtCV;
		this.blockAmtCV = blockAmtCV;
		this.hierarchy = hierarchy;
		this.submitAmtCV = submitAmtCV;
		this.isAutoCreated = isAutoCreated;
		this.code = code;
		this.codeValue = codeValue;
		this.codeValueDesc = codeValueDesc;
		this.limitState = limitState;
		this.codeValueSysSeq = codeValueSysSeq;
		this.parentSysSeq =  parentSysSeq;
		this.status = status;
		this.versionNo = versionNo;
		this.whereClause = whereClause;
		this.whereClauseDescr = whereClauseDescr;
		
		
	}



	public Long getSysSeq() {
		return sysSeq;
	}



	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}



	public Long getAgreementSysSeq() {
		return agreementSysSeq;
	}



	public void setAgreementSysSeq(Long agreementSysSeq) {
		this.agreementSysSeq = agreementSysSeq;
	}



	public AgreementLimitModel getAgreementLimit() {
		return agreementLimit;
	}



	public void setAgreementLimit(AgreementLimitModel agreementLimit) {
		this.agreementLimit = agreementLimit;
	}



	public String getAgreementCode() {
		return agreementCode;
	}



	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}



	public Long getUwSysSeq() {
		return uwSysSeq;
	}



	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}



	public CounterPartyModel getCounterPartyModel() {
		return counterPartyModel;
	}



	public void setCounterPartyModel(CounterPartyModel counterPartyModel) {
		this.counterPartyModel = counterPartyModel;
	}



	public String getCbCode() {
		return cbCode;
	}



	public void setCbCode(String cbCode) {
		this.cbCode = cbCode;
	}



	public Integer getLmtEntity() {
		return lmtEntity;
	}



	public void setLmtEntity(Integer lmtEntity) {
		this.lmtEntity = lmtEntity;
	}



	public String getLimitKey() {
		return limitKey;
	}



	public void setLimitKey(String limitKey) {
		this.limitKey = limitKey;
	}



	public String getLimitName() {
		return limitName;
	}



	public void setLimitName(String limitName) {
		this.limitName = limitName;
	}



	public BigDecimal getAllocationAmt() {
		return allocationAmt;
	}



	public void setAllocationAmt(BigDecimal allocationAmt) {
		this.allocationAmt = allocationAmt;
	}



	public BigDecimal getAllocationAmtCV() {
		return allocationAmtCV;
	}



	public void setAllocationAmtCV(BigDecimal allocationAmtCV) {
		this.allocationAmtCV = allocationAmtCV;
	}



	public BigDecimal getUtilizeAmtCV() {
		return utilizeAmtCV;
	}



	public void setUtilizeAmtCV(BigDecimal utilizeAmtCV) {
		this.utilizeAmtCV = utilizeAmtCV;
	}



	public BigDecimal getBlockAmtCV() {
		return blockAmtCV;
	}



	public void setBlockAmtCV(BigDecimal blockAmtCV) {
		this.blockAmtCV = blockAmtCV;
	}



	public Integer getHierarchy() {
		return hierarchy;
	}



	public void setHierarchy(Integer hierarchy) {
		this.hierarchy = hierarchy;
	}



	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}



	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
	}



	public Integer getIsAutoCreated() {
		return isAutoCreated;
	}



	public void setIsAutoCreated(Integer isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}



	public String getCode() {
		return code;
	}



	public void setCode(String code) {
		this.code = code;
	}



	public String getCodeValue() {
		return codeValue;
	}



	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}



	public String getCodeValueDesc() {
		return codeValueDesc;
	}



	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}



	public Integer getLimitState() {
		return limitState;
	}



	public void setLimitState(Integer limitState) {
		this.limitState = limitState;
	}



	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}



	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}



	public Long getParentSysSeq() {
		return parentSysSeq;
	}



	public void setParentSysSeq(Long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
	}



	public BigDecimal getAvailableAmt() {
		return new BigDecimal(0.00);
	}



	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}


	public String getWhereClause() {
		return whereClause;
	}


	public void setWhereClause(String whereClause) {
		this.whereClause = whereClause;
	}


	public String getWhereClauseDescr() {
		return whereClauseDescr;
	}


	public void setWhereClauseDescr(String whereClauseDescr) {
		this.whereClauseDescr = whereClauseDescr;
	}



	
	
	
}
