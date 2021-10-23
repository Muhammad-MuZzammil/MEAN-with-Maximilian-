package com.corrtec.core.configuration.scheduling.manualprocess;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.process.ProcessModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleService;;



@Service
public class ManualProcessService extends BaseService<ProcessModel> {
	
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	
	ScheduleService schedulerService;
	ProcessSchedulerConfiguration processSchedulerConfiguration;
	
	ManualProcessRepository manualProcessRepository;
	ILoggerService logger;
	
	@Autowired
	public ManualProcessService(ManualProcessRepository manualProcessRepository,
			ScheduleService schedulerService,ProcessSchedulerConfiguration processSchedulerConfiguration,
			@Qualifier("setupLogService") ILoggerService logger) { // want
		super(manualProcessRepository,logger);
		this.tableID = EnmSysTable.PROCESS_SCHEDULE; // Setting base class's TableID / ModuleID for audit logging
		this.manualProcessRepository = manualProcessRepository;
		this.schedulerService = schedulerService;
		this.processSchedulerConfiguration = processSchedulerConfiguration;
	}

	@Override
	public long getSysSeq(ProcessModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}




	@Override
	public void setStatus(ProcessModel objModel, int s) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public int getStatus(ProcessModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}




	@Override
	public int getVersionNo(ProcessModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}




	@Override
	public void setVersionNo(ProcessModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}

	
	@Transactional(propagation = Propagation.SUPPORTS)
	public List<ManualProcessGridDto>  getManualGridData() {
		
		return manualProcessRepository.findManualGridData();
		
	}
	
	
	@Transactional(propagation = Propagation.SUPPORTS)
	public ScheduleModel  isProcessAlreadyRequestedToRun(Long processSysSeq) {
		
		return manualProcessRepository.isProcessAlreadyinDB(processSysSeq);
		
	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ScheduleModel addSchedulerRecordInDB(Long processSysSeq, boolean isActionBased) {
		Date date = new Date();
		
		ScheduleModel scheduleModel = new ScheduleModel();
		
		
		scheduleModel.setScheduleCode(date.toString());
		scheduleModel.setScheduleName(date.toString());
		scheduleModel.setProcessSysSeq(processSysSeq);
		scheduleModel.setCronExpression("0 * * * * *");
		scheduleModel.setStatus(10);
		scheduleModel.setVersionNo(0);
		scheduleModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
		scheduleModel.setIsQueued(GlobalConstants.BYTE_TRUE);
		if(!isActionBased) {
			scheduleModel.setIsManual(GlobalConstants.BYTE_TRUE);
			scheduleModel.setIsActionBased(GlobalConstants.BYTE_FALSE);
		} else { 
			scheduleModel.setIsManual(GlobalConstants.BYTE_FALSE);
			scheduleModel.setIsActionBased(GlobalConstants.BYTE_TRUE);
		}
		
		ScheduleModel scheduleModle = schedulerService.add(scheduleModel);
		scheduleModel = schedulerService.getScheduleModel(scheduleModle.getSysSeq());
		
		return scheduleModel;
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void executeProcessManually(Long scheduleSysSeq,Long processSysSeq) {
	
	ScheduleModel scheduleModel = addSchedulerRecordInDB(processSysSeq, false);
	System.out.println("scheduleModel1================>"+scheduleModel.getSysSeq());
	
		JobParametersBuilder parameters = new JobParametersBuilder(); 
		processSchedulerConfiguration.executeManualProcess(scheduleModel.getSysSeq(), processSysSeq, parameters);
//		try {
//	  		Thread.sleep(20000);
//	  	} catch (InterruptedException e) {
//	  		// TODO Auto-generated catch block
//	  		e.printStackTrace();
//	  	}
		
		
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void executeProcessOnAction(Long processSysSeq, JobParametersBuilder parameters) {
	
	ScheduleModel scheduleModel = addSchedulerRecordInDB(processSysSeq, true);
	System.out.println("scheduleModel1================>"+scheduleModel.getSysSeq());
	
		processSchedulerConfiguration.executeManualProcess(scheduleModel.getSysSeq(), processSysSeq, parameters);
//		try {
//	  		Thread.sleep(20000);
//	  	} catch (InterruptedException e) {
//	  		// TODO Auto-generated catch block
//	  		e.printStackTrace();
//	  	}
		
		
		
	}
	

}
