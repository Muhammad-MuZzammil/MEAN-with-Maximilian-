package com.corrtec.core.configuration.ruleEngine.contingentcondition;

public enum EnmUWConditionType {
	FIELDVSFIELD(1),
	FIELDVSVALUE(2),
	DIFFBETWEEN(3);
	
	private final int conditionType;

	private EnmUWConditionType(int conditionType) {
		this.conditionType = conditionType;
	}

	public int getConditionType() {
		return conditionType;
	}
}
