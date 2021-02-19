package com.corrtec.corrrisk.common.enums;

public enum EnumLimitCategory {

	CtryLimit(1010),
	CustLimit(1020),
	UWLimit(1030),
	CapLimit(1040),
	CorpLimit(1060),
	TrsrtLimit(1070);
	
	private final long limitCategorySysSeq;
	
	private EnumLimitCategory(long limitCategorySysSeq) {
		this.limitCategorySysSeq = limitCategorySysSeq;
	}
	
	
	public long getEnumLimitCategory()
	{
		return limitCategorySysSeq;
	}
	
	
}
