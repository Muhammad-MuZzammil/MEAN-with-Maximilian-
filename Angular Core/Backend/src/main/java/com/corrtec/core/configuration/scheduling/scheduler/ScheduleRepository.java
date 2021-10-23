package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface ScheduleRepository
		extends BaseRepository<ScheduleModel, Long>, CustomizedBaseRepository<ScheduleModel, Long> {
	
	
	@Query("SELECT SM FROM ScheduleModel SM JOIN SM.statusModel STSM "
			+ "WHERE STSM.sysSeq = 30 AND SM.isManual = 0 ")
	List<ScheduleModel> findVerifiedSchedules();
	
	@Query("SELECT SM FROM ScheduleModel SM "
			+ "WHERE SM.sysSeq =:scheduleSysSeq")
	ScheduleModel getScheduleModel(@Param("scheduleSysSeq") Long scheduleSysSeq);
	
	
//	@Query("SELECT NEW com.corrtec.core.configuration.scheduler.ProcessScheduleLookupDto( "
//			+ "SM.sysSeq, SM.processSysSeq, PM.processCode, PM.processName, SM.status, STM.statusDescr) "
//			+ "FROM ScheduleModel SM JOIN SM.processModel PM JOIN SM.statusModel STM "
//			+ "WHERE PM.isEnable = 1 ")
//	List<ProcessScheduleLookupDto> findProcessesForSchedule(Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.core.configuration.scheduling.scheduler.ProcessScheduleLookupDto( "
			+ "PM.sysSeq, PM.processCode, PM.processName) "
			+ "FROM ProcessModel PM "
			+ "WHERE PM.isEnable = 1 ")
	List<ProcessScheduleLookupDto> findProcessesForSchedule(Pageable pageable);
	
	
	
	
	@Query("SELECT NEW com.corrtec.core.configuration.scheduling.scheduler.ScheduleGridDto( "
			 + "SM.sysSeq, pm.sysSeq, pm.processCode, pm.processName, SM.scheduleCode, SM.scheduleName, "
			 + "SM.cronExpression, SM.readableCron, SM.isExecuting, SM.lastExecution, "
			 + "SM.nextExecution, SM.versionNo, stsm.sysSeq, stsm.statusDescr) "
			 + "FROM ScheduleModel SM JOIN SM.statusModel stsm JOIN SM.processModel pm "
			 + "WHERE SM.isManual = 0 AND SM.isActionBased = 0 ")
			 List<ScheduleGridDto> findScheduleGrid();
	
	
	
	@Modifying
	@Query("DELETE FROM ScheduleModel SM WHERE SM.sysSeq = :scheduleSysSeq ")
	void deleteRowBySysSeq(@Param("scheduleSysSeq") Long scheduleSysSeq);

	
}