package com.corrtec.core.common.auditlog;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;

@Service
public interface ILoggerService {
	public SetupLogModel add(long recordID, EnmSysTable tableID, EnmSysTask taskID);
	public Page<SetupLogDto> getGrid(Pageable pageable, long tableID, long recordID);
	public SetupLogModel addSystemUserLog(long recordID, EnmSysTable tableID, EnmSysTask taskID);
	
}
