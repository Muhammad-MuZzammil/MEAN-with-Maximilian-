package com.corrtec.corrrisk.common.enums;

import com.corrtec.corrrisk.common.constants.ConstCustomerGroup;;

public enum EnumCustomerGroup {
	
	SC(ConstCustomerGroup.SC),
	TP(ConstCustomerGroup.TP),
	IN(ConstCustomerGroup.IN);
	
	
	private EnumCustomerGroup(long customerGroupSysSeq) {
		this.customerGroupSysSeq = customerGroupSysSeq;
	}
	
	
	private final long customerGroupSysSeq;
	
	public long getCustomerGroupSysSeq() {
		return customerGroupSysSeq;
	}
	
	
	
	

}
