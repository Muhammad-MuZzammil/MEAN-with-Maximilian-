package com.corrtec.core.configuration.scheduling.runningprocess;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;



public interface RunningProcessRepository extends BaseRepository<ScheduleModel, Long>, CustomizedBaseRepository<ScheduleModel, Long> {
	
//	 @Query("SELECT SM.scheduleCode, SM.processSysSeq, pm.processName, SM.versionNo, SM.isExecuting, SM.isQueued, SM.isManual, SM.isActionBased"
//	 		+ "FROM ScheduleModel SM "
//	 		+ "JOIN SM.processModel pm "  
//			+ "WHERE SM.isExecuting = 1 OR SM.isQueued = 1 ")
//	 List<RunningProcessGridDto> fetchRunningProcessData();

	 
	 @Query("SELECT NEW com.corrtec.core.configuration.scheduling.runningprocess.RunningProcessGridDto( "
			 + "SM.sysSeq, SM.scheduleCode, SM.processSysSeq, pm.processName, SM.versionNo, SM.isExecuting, SM.isQueued, SM.isManual, SM.isActionBased) "
			 + "FROM ScheduleModel SM JOIN SM.processModel pm "
			 + "WHERE SM.isExecuting = 1 OR SM.isQueued = 1 ")
			 List<RunningProcessGridDto> fetchRunningProcessData();
}
