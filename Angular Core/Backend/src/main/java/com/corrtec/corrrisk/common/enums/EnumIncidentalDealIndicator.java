package com.corrtec.corrrisk.common.enums;

public enum EnumIncidentalDealIndicator {
	
	Comprehensive(1),
	Country(2),
	Customer(3),
	None(4);

	private EnumIncidentalDealIndicator(long incidentalDealIndicator) {
		this.incidentalDealIndicator = incidentalDealIndicator;
	}
	
	private final long incidentalDealIndicator;

	public long getIncidentalDealIndicator() {
		return incidentalDealIndicator;
	}

	
	
	
	
	
	
	
}
