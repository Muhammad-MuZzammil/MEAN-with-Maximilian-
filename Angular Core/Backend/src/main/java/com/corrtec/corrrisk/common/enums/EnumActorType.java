package com.corrtec.corrrisk.common.enums;

import com.corrtec.corrrisk.common.ConstActorType;

/**
 * @author Syed Ghulam Dastagir
 */

public enum EnumActorType {

	C(ConstActorType.C), CP(ConstActorType.CP), CUST(ConstActorType.CUST), PCP(ConstActorType.PCP),
	DCR(ConstActorType.DCR), ICR(ConstActorType.ICR), ICR2(ConstActorType.ICR2), GCP(ConstActorType.GCP),
	GCUST(ConstActorType.GCUST), GPCP(ConstActorType.GPCP), GDCR(ConstActorType.GDCR), GICR(ConstActorType.GICR),
	GICR2(ConstActorType.GICR2), CAP(ConstActorType.CAP), UW(ConstActorType.UW);

	private final long actorTypeSysSeq;

	private EnumActorType(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;

	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}
}
