package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

public enum EnmPfConditionType {
	FIELDVSFIELD(1),
	FIELDVSVALUE(2),
	DIFFBETWEEN(3);
	
	private final int conditionType;

	private EnmPfConditionType(int conditionType) {
		this.conditionType = conditionType;
	}

	public int getConditionType() {
		return conditionType;
	}
}
