package com.corrtec.corrrisk.common.enums;

import com.corrtec.corrrisk.common.ConstLimitEntity;

/**
 * @author Syed Ghulam Dastagir
 */


public enum EnumLimitEntity {

	LT(ConstLimitEntity.LT),
	BU(ConstLimitEntity.BU),
	CG(ConstLimitEntity.CG),
	SC(ConstLimitEntity.SC),
	TM(ConstLimitEntity.TM),
	FT(ConstLimitEntity.FT),
	OE(ConstLimitEntity.OE),
	CY(ConstLimitEntity.CY),
	CB(ConstLimitEntity.CB),
	UW(ConstLimitEntity.UW),
	PD(ConstLimitEntity.PD),
	BF(ConstLimitEntity.BF),
	AC(ConstLimitEntity.AC),
	ST(ConstLimitEntity.ST),
	LG(ConstLimitEntity.LG),
	PC(ConstLimitEntity.PC),
	CT(ConstLimitEntity.CT),
	CS(ConstLimitEntity.CS),
	TN(ConstLimitEntity.TN);
	

	private final long limitEntitySysSeq;

	private EnumLimitEntity(long limitEntitySysSeq) {
		this.limitEntitySysSeq = limitEntitySysSeq;
	}

	public long getLimitEntitySysSeq() {
		return limitEntitySysSeq;
	}
	
}
