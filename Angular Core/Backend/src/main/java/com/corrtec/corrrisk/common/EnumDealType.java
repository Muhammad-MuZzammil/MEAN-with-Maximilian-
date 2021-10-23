package com.corrtec.corrrisk.common;

import com.corrtec.corrrisk.common.constants.ConstDealType;;
public enum EnumDealType {

	T(ConstDealType.T), 
	TA(ConstDealType.TA),
	PB(ConstDealType.PB),
	PBA(ConstDealType.PBA),
	D(ConstDealType.D),
	DA(ConstDealType.DA),
	MS(ConstDealType.MS),
	
	 EACOUNTRY(ConstDealType.EACOUNTRY),
	 EACUSTOMER (ConstDealType.EACUSTOMER),
	 EAMENUSYSSEQCUSTOMER(ConstDealType.EAMENUSYSSEQCUSTOMER),
	 EAMENUSYSSEQCOUNTRY (ConstDealType.EAMENUSYSSEQCOUNTRY),

	EAPBMENUSYSSEQCUSTOMER (ConstDealType.EAPBMENUSYSSEQCUSTOMER),
	EAPBMENUSYSSEQCOUNTRY (ConstDealType.EAPBMENUSYSSEQCOUNTRY),
	PDTMENUSYSSEQ (ConstDealType.PDTMENUSYSSEQ),
	PDPBMENUSYSSEQ(ConstDealType.PDPBMENUSYSSEQ);
	
	private final long dealTypeSysSeq;

	private EnumDealType(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public Integer  getIntegerDealTypeSysSeq() {
		Integer in = (int) (long)dealTypeSysSeq;
		return in;
	}
	
	public Integer  getIntDealTypeSysSeq() {
		return(int) dealTypeSysSeq;
	}
	public long getDealTypeSysSeq() {
		return (long)dealTypeSysSeq;
	}
	
	
}
