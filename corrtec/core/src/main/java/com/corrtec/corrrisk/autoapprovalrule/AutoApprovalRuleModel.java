/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import javax.persistence.Column;
import javax.persistence.Entity;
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

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetUVModel;
import com.corrtec.core.configuration.ruleEngine.rulemodeappfor.RuleModeAppForModel;

/**
 * @author Asad Sheikh
 * This is the master class file for the auto approval / stp rule.
 * @see com.corrtec.core.configuration.ruleEngine.rulemodeappfor.RuleModeAppForModel
 */

@NamedStoredProcedureQueries({
	
	@NamedStoredProcedureQuery(
			name = AutoApprovalRuleModel.GENERATE_WHERE_CLAUSE, 
			procedureName = "CORRRISKADMIN.AUTO_APP_WHERECLAUSE", 
			parameters = {
					@StoredProcedureParameter(type = Long.class, name = "V_AUTOAPP_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = String.class, name = "V_WHEREOUT", mode = ParameterMode.OUT),
					@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) 
			}), 
	
	@NamedStoredProcedureQuery(
			name = AutoApprovalRuleModel.SEARCH_APP_AUTO_APP_RULE, 
			procedureName = "CORRRISKADMIN.SEARCH_APP_AUTO_APP_RULE", 
			resultClasses = AutoApprovalRuleModel.class,
			parameters = {
						@StoredProcedureParameter(type = Long.class, name = "V_TRX_SYS_SEQ", mode = ParameterMode.IN),
						@StoredProcedureParameter(type = Integer.class, name = "V_DL_TYPE_SYS_SEQ", mode = ParameterMode.IN),
						@StoredProcedureParameter(type = void.class, name = "P_AUTO_APP_RULE", mode = ParameterMode.REF_CURSOR),
						@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) 
			})
})

@Entity
@Table(schema = "corrriskadmin", name = "AUTO_APP_RULE")
public class AutoApprovalRuleModel extends BaseModel {

	// Stored Procedure names to be used for NamedStoreProcedureQueries
	public static final String GENERATE_WHERE_CLAUSE = "GENERATE_WHERE_CLAUSE";
	public static final String SEARCH_APP_AUTO_APP_RULE = "SEARCH_APP_AUTO_APP_RULE";
		
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AUTO_APP_RULE_SYS_SEQ")
	private Long sysSeq;

	@Column(name = "AUTO_APP_RULE_CODE", length = 16, nullable = false)
	private String autoApprovalRuleCode;

	@Column(name = "AUTO_APP_RULE_DESC", length = 35)
	private String autoApprovalRuleDescr;

	@Column(name = "RULE_PRIORITY", precision = 2, scale = 0, nullable = false)
	private int priority;

	@Column(name = "STATUS", precision = 10, scale = 0, nullable = false)
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column(name = "VERSION_NO", precision = 10, scale = 0, nullable = false)
	private int versionNo;

	@Column(name = "WHERE_CLAUSE", length = 2000)
	private String whereClause;

	@Column(name = "WHERE_CLAUSE_DESCR", length = 4000)
	private String whereClauseDescr;

	@Column(name = "RULE_MODE_AF_SYS_SEQ", precision = 10)
	private Long rulModAppSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "RULE_MODE_AF_SYS_SEQ", referencedColumnName = "RUL_MOD_AF_SYSSEQ", insertable = false, updatable = false)
	private RuleModeAppForModel rulModeAppForModel; //The rule engine meta table

	@Column(name = "COND_SET_OP", length = 3)
	private String ConditionSetOperator;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getAutoApprovalRuleCode() {
		return autoApprovalRuleCode;
	}

	public void setAutoApprovalRuleCode(String autoApprovalRuleCode) {
		this.autoApprovalRuleCode = autoApprovalRuleCode;
	}

	public String getAutoApprovalRuleDescr() {
		return autoApprovalRuleDescr;
	}

	public void setAutoApprovalRuleDescr(String autoApprovalRuleDescr) {
		this.autoApprovalRuleDescr = autoApprovalRuleDescr;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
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

	public Long getRulModAppSysSeq() {
		return rulModAppSysSeq;
	}

	public void setRulModAppSysSeq(Long rulModAppSysSeq) {
		this.rulModAppSysSeq = rulModAppSysSeq;
	}

	public RuleModeAppForModel getRulModeAppForModel() {
		return rulModeAppForModel;
	}

	public void setRulModeAppForModel(RuleModeAppForModel rulModeAppForModel) {
		this.rulModeAppForModel = rulModeAppForModel;
	}

	public String getConditionSetOperator() {
		return ConditionSetOperator;
	}

	public void setConditionSetOperator(String conditionSetOperator) {
		ConditionSetOperator = conditionSetOperator;
	}

}
