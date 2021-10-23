package com.corrtec.core.configuration.scheduling.runningprocess;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleService;

@Service
public class RunningProcessService extends BaseService<ScheduleModel> {
	
	
private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	private ScheduleService schedulerService;
	RunningProcessRepository runningProcessRepository;
	ILoggerService logger;
	
	
	@Autowired
	private ProcessSchedulerConfiguration processSchedulerConfiguration;
	
	@Autowired
	public RunningProcessService(ScheduleService schedulerService,RunningProcessRepository runningProcessRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(runningProcessRepository,logger);
		this.tableID = EnmSysTable.PROCESS_SCHEDULE; // Setting base class's TableID / ModuleID for audit logging
		this.runningProcessRepository = runningProcessRepository;
		this.logger = logger;
		this.schedulerService = schedulerService;
	}




	@Override
	public long getSysSeq(ScheduleModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getSysSeq();

	}
	@Override
	public void setStatus(ScheduleModel objModel, int s) {
		// TODO Auto-generated method stub
		objModel.setStatus(s);
	}
	@Override
	public int getStatus(ScheduleModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getStatus();
	}
	@Override
	public int getVersionNo(ScheduleModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getVersionNo();
	}
	@Override
	public void setVersionNo(ScheduleModel objModel, int v) {
		// TODO Auto-generated method stub
		objModel.setVersionNo(v);
		
	}

	
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public List<RunningProcessGridDto> getRunningProcessData() {

		return runningProcessRepository.fetchRunningProcessData();

	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void stopProcess(Long scheduleSysSeq) {

		boolean isScheduledProcess = processSchedulerConfiguration.isItScheduledProcess(scheduleSysSeq);
		
		if(isScheduledProcess) {
			processSchedulerConfiguration.stopManualProcess(scheduleSysSeq);
		}
		else if(!isScheduledProcess) {
//			ScheduleModel scheduleModel = schedulerService.getDetail(scheduleSysSeq);
//			schedulerService.update(scheduleSysSeq, scheduleModel);
			processSchedulerConfiguration.cancelSchedulerFromRunningProcess(scheduleSysSeq);
		}
		
	}
	
	
	
	
}
