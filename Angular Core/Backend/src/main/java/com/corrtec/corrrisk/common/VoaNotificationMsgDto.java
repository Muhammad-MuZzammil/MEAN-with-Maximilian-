package com.corrtec.corrrisk.common;

import java.util.Date;

public interface VoaNotificationMsgDto {

	public long getDealSysSeq();
	public String getContractRefNo();
	public Date getAppValDate();
	public long getDays();
	public int getStatus();
	
}
