/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

/**
 * @author asadsheikh
 *
 */
public enum EnmAutoAppRuleConditionType {

	FIELDVSFIELD(1), FIELDVSVALUE(2), DIFFBETWEEN(3);

	private final int conditionType;

	private EnmAutoAppRuleConditionType(int conditionType) {
		this.conditionType = conditionType;
	}

	public int getConditionType() {
		return conditionType;
	}
}