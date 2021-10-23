package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;

/**
 * @author m. ali
 *
 */

@NamedStoredProcedureQueries({
		@NamedStoredProcedureQuery(name = ContingentConditionSetUVModel.GENERATE_WHERE_CLAUSE, procedureName = "CORRRISKADMIN.CONTINGENT_WHERECLAUSE", parameters = {
				@StoredProcedureParameter(type = Long.class, name = "V_CONDSET_SYS_SEQ", mode = ParameterMode.IN),
				@StoredProcedureParameter(type = String.class, name = "V_WHEREOUT", mode = ParameterMode.OUT),
				@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) }) })

@Entity
@Table(name = "AGR_EXLIMIT_COND_SET_UV", schema = "crlmtadmin",
uniqueConstraints = {
		@UniqueConstraint(
				columnNames = { "CONDSET_NAME", "AGR_EXT_SYS_SEQ"  },
				name = "AGR_EXLIMIT_COND_SET_UV_UN"
				)
		})
public class ContingentConditionSetUVModel extends BaseModel {

	// Stored Procedure names to be used for NamedStoreProcedureQueries
	public static final String GENERATE_WHERE_CLAUSE = "GENERATE_CNTG_WHERE_CLAUSE";

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AGR_CONDSET_SYS_SEQ")
	private Long sysSeq;

	@Column(name = "AGR_EXT_SYS_SEQ")
	private Long contingentExtSysSeq;

	@Column(name = "COND_RELATON")
	private String condOperator;

	@Column(name = "IS_EX")
	private Integer isExclusive;

	@Column(name = "COND_DESCR")
	private String condDescr;

	@Column(name = "WHERE_CLAUSE", length = 1000)
	private String whereClause;

	@Column(name = "CONDSET_NAME")
	private String condSetName;

	@Column(name = "CUMM_ALLOC_AMT", precision = 20, scale = 3)
	private BigDecimal cummAlloc;

	@Column(name = "CUMM_ALLOC_AMT_CV", precision = 20, scale = 3)
	private BigDecimal cummAllocCV;

	@Column(name = "UTLZ_AMT_CV", precision = 20, scale = 3)
	private BigDecimal utlzAmtCV;

	@Column(name = "BLK_AMT_CV", precision = 20, scale = 3)
	private BigDecimal blkAmtCV;

	@Column(name = "SMT_AMT_CV", precision = 20, scale = 3)
	private BigDecimal submitAmtCV;

	@Column(name = "CODE", length = 50)
	private String code;

	@Column(name = "CODE_VALUE", length = 100)
	private String codeValue;

	@Column(name = "CODE_VALUE_SYS_SEQ", length = 255)
	private String codeValueSysSeq;

	@Column(name = "CODE_VALUE_DESC", length = 255)
	private String codeValueDesc;

	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "AGR_EXT_SYS_SEQ", referencedColumnName = "AGR_EXT_SYS_SEQ", insertable = false, updatable = false)
	private ExternalLimitUVModel externalLimitModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getContingentExtSysSeq() {
		return contingentExtSysSeq;
	}

	public void setContingentExtSysSeq(Long portfolioSysSeq) {
		this.contingentExtSysSeq = portfolioSysSeq;
	}

	public String getCondOperator() {
		return condOperator;
	}

	public void setCondOperator(String condOperator) {
		this.condOperator = condOperator;
	}

	public Integer getIsExclusive() {
		return isExclusive;
	}

	public void setIsExclusive(Integer isExclusive) {
		this.isExclusive = isExclusive;
	}

	public String getCondDescr() {
		return condDescr;
	}

	public void setCondDescr(String condDescr) {
		this.condDescr = condDescr;
	}

	public String getCondSetName() {
		return condSetName;
	}

	public void setCondSetName(String condSetName) {
		this.condSetName = condSetName;
	}

	public ExternalLimitUVModel getExternalLimitModel() {
		return externalLimitModel;
	}

	public void setExternalLimitModel(ExternalLimitUVModel externalLimitModel) {
		this.externalLimitModel = externalLimitModel;
	}

	public BigDecimal getCummAlloc() {
		return cummAlloc;
	}

	public void setCummAlloc(BigDecimal cummAlloc) {
		this.cummAlloc = cummAlloc;
	}

	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}

	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}

	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}

	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}

	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}

	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}

	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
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

	public String getWhereClause() {
		return whereClause;
	}

	public void setWhereClause(String whereClause) {
		this.whereClause = whereClause;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

}
