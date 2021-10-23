package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;


/**
 * @author M. ALI
 *
 */

@NamedStoredProcedureQueries({
	@NamedStoredProcedureQuery(
		name = ExternalLimitModel.SEARCH_APP_UNDERWRITER_LOOKUP, 
		procedureName = "CORRRISKADMIN.SEARCH_APP_CONTG_EXT_UW", 
		resultClasses = ExternalLimitModel.class,
		parameters = {
					@StoredProcedureParameter(type = Long.class, name = "V_TRX_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = Integer.class, name = "V_DL_TYPE_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = Long.class, name = "V_AGR_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = void.class, name = "P_EXT_UW_SET", mode = ParameterMode.REF_CURSOR),
					@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) 
			}
	)})		 


@Entity
@Table(name = "AGR_LMT_EXT", schema = "crlmtadmin")
public class ExternalLimitModel extends BaseModel{

	public static final String SEARCH_APP_UNDERWRITER_LOOKUP = "SEARCH_APP_UNDERWRITER_LOOKUP";
	
	@Id
	@Column(name = "AGR_EXT_SYS_SEQ")
	private Long sysSeq;

	@Column(name = "AGR_LMT_SYSSEQ")
	private Long agreementSysSeq;

	@ManyToOne(optional = true)
	@JoinColumn(name = "AGR_LMT_SYSSEQ", referencedColumnName = "AGR_LMT_SYSSEQ", insertable = false, updatable = false)
	private AgreementLimitModel agreementLimit;	

	@Column(name = "UW_SYSSEQ")
	private Long uwSysSeq;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "UW_SYSSEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel counterPartyModel;
	
	@Column(name = "LMT_ENTY_SYS_SEQ")
	private Integer lmtEntity;
	
	@Column(name = "LMT_KEY")
	private String limitKey;
	
	@Column(name = "LMT_NAME")
	private String limitName;
	
	@Column(name = "ALLOC_AMT")
	private BigDecimal allocationAmt;
	
	@Column(name = "ALLOC_AMT_CV")
	private BigDecimal allocationAmtCV;

	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utilizeAmtCV;


	@Column(name = "BLK_AMT_CV")
	private BigDecimal blockAmtCV;
	
	@Column(name = "HIERARCHY")
	private Integer hierarchy;
	
	
	@Column(name = "SMT_AMT_CV")
	private BigDecimal submitAmtCV;	
	
	@Column(name = "IS_AUTO_CREATED")
	private Integer isAutoCreated;	
	
	@Column(name = "CODE")
	private String code;
	
	@Column(name = "CODE_VALUE")
	private String codeValue;
	
	@Column(name = "CODE_VALUE_DESC")
	private String codeValueDesc;
	
	@Column(name = "LMT_STATE")   
	private Integer limitState;
									
	@Column(name = "CODE_VALUE_SYS_SEQ")
	private String codeValueSysSeq;
	
	@Column(name = "PRNT_SYSSEQ")
	private Long parentSysSeq;

	@Column(name = "STATUS")
	private int status;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@Column (name ="VERSION_NO")
	private int versionNo;
	
	@Column(name = "WHERE_CLAUSE")
	private String whereClause;

	@Column(name = "WHERE_CLAUSE_DESCR")
	private String whereClauseDescr;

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

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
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