package com.corrtec.corrrisk.dealaction;

import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;

public class DealActionListDto {
	
	
	private long sysSeq;
	
	
	private int actionCode;
	
	private EnumDealType dealType;
	
	private EnumDealActionPerformed actionPerformedOnlimit;
	
	
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	public int getActionCode() {
		return actionCode;
	}
	public void setActionCode(int actionCode) {
		this.actionCode = actionCode;
	}
	public EnumDealType getDealType() {
		return dealType;
	}
	public void setDealType(EnumDealType dealType) {
		this.dealType = dealType;
	}
	public EnumDealActionPerformed getActionPerformedOnlimit() {
		return actionPerformedOnlimit;
	}
	public void setActionPerformedOnlimit(EnumDealActionPerformed actionPerformedOnlimit) {
		this.actionPerformedOnlimit = actionPerformedOnlimit;
	}
	

}
