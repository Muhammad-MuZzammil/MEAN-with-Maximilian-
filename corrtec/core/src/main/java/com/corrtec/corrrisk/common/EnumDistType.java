package com.corrtec.corrrisk.common;

public enum EnumDistType {

	Insurer(0),
	Participant(1),
	InstitutionalGuarantee(2),
	Other(3),
	Contingent(4);

	private final int distType;

	private EnumDistType(int distType) {
		this.distType = distType;
	}

	public int getDistType() {
		return distType;
	}
}
