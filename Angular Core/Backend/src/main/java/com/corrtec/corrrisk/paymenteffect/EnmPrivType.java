package com.corrtec.corrrisk.paymenteffect;

public enum EnmPrivType {
	APPROVE(10),
	APPROVE_AND_POST(20),
	INPROCESSDU(30),
	InProcessAU(40),
	MatureAndPaid(50),
	NONE(0);
	
	
	private  final int privID; 

	private EnmPrivType(int privID) {
		this.privID = privID;
	}

	public long getTaskID() {
		return privID;
	}

}
