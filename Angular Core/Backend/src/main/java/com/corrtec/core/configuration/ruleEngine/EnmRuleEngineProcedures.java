/**
 * 
 */
package com.corrtec.core.configuration.ruleEngine;

/**
 * This is the Enum for listing all the DB stored procedures which would be used
 * in the Rule Engine.
 * 
 * @author Asad Sheikh
 *
 */
public enum EnmRuleEngineProcedures {

	SEARCH_PCAPS_FOR_TRANS ("CRLMTADMIN.P_SEARCH_PF_LIMIT_TRX"),
	GENERATE_PCAPS_WHERE_CLAUSE ("CRLMTADMIN.P_GENERATE_WHERE_CLAUSE"),
	EXECUTE_PCAPS_WHERE_CLAUSE ("CRLMTADMIN.P_EXECUTE_WHERE_CLAUSE");

	private final String procName;

	private EnmRuleEngineProcedures(String procedureName) {
		this.procName = procedureName;
	}

	public String getProcName() {
		return procName;
	}

}
