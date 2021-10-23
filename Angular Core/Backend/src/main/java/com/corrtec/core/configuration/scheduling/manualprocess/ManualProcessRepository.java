package com.corrtec.core.configuration.scheduling.manualprocess;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.process.ProcessModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;


	
	@Repository
	public interface ManualProcessRepository
			extends BaseRepository<ProcessModel, Long>, CustomizedBaseRepository<ProcessModel, Long> {

//	@Query("SELECT PM FROM ProcessModel PM "  
//			+ "WHERE PM.isAllowManual = 1 ")
//	Page<ProcessModel> findManualGridData(Pageable pageable);
	
//	@Query("SELECT NEW com.corrtec.core.configuration.scheduling.scheduler.ProcessScheduleLookupDto( "
//			+ "PM.sysSeq, PM.processCode, PM.processName) "
//			+ "FROM ProcessModel PM "
//			+ "WHERE PM.isEnable = 1 ")
//	List<ProcessScheduleLookupDto> findProcessesForSchedule(Pageable pageable);
		
		
		

		
		 @Query("SELECT NEW com.corrtec.core.configuration.scheduling.manualprocess.ManualProcessGridDto( "
		 + "PM.processCode, PM.processName, PM.isAllowManual, sm.sysSeq, PM.sysSeq, sm.isExecuting, sm.isQueued, sm.isManual) "
		 + "FROM ProcessModel PM LEFT OUTER JOIN PM.scheduleModel sm ON sm.isManual=1 "
		 + "WHERE PM.isAllowManual = 1 ")
		 List<ManualProcessGridDto> findManualGridData();
		 
		 
		 
		 
		 @Query("SELECT SM FROM ScheduleModel SM "  
					+ "WHERE SM.isManual = 1 AND SM.processSysSeq = :processSysSeq ")
		 ScheduleModel isProcessAlreadyinDB(@Param("processSysSeq") Long processSysSeq);
}
