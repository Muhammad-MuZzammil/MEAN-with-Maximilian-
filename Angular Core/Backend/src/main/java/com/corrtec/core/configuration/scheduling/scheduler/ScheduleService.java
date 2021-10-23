package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.auditlog.SetupLogService;
import com.corrtec.core.configuration.scheduling.manualprocess.ManualProcessGridDto;
import com.corrtec.core.exception.CorrCustomException;

@Service
public class ScheduleService extends BaseService<ScheduleModel> {

	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");

	ScheduleRepository scheduleRepository;
	

	@Autowired
	private SetupLogService setupLogService;

	ILoggerService logger;
	ProcessSchedulerConfiguration processSchedulerConfiguration;

	@Autowired
	public ScheduleService(ScheduleRepository scheduleRepository,
			ProcessSchedulerConfiguration processSchedulerConfiguration,
			@Qualifier("setupLogService") ILoggerService logger) { // want
		super(scheduleRepository, logger);
		this.tableID = EnmSysTable.PROCESS_SCHEDULE; // Setting base class's TableID / ModuleID for audit logging
		this.scheduleRepository = scheduleRepository;

		this.processSchedulerConfiguration = processSchedulerConfiguration;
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

//	SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);
	@Transactional(propagation = Propagation.SUPPORTS)
	public ScheduleModel getSchedulerDetail(long sysSeq) {

//		tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
//		SchedulerModel schedulerModel = todoRecipientsRepository
//				.findByMsgTemplateSysSeq(msgTemplate);

		ScheduleModel scheduleModel = this.getDetail(sysSeq);

		return scheduleModel;

	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public List<ScheduleModel> getVerifiedSchedules() {

//		tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
//		SchedulerModel schedulerModel = todoRecipientsRepository
//				.findByMsgTemplateSysSeq(msgTemplate);

		List<ScheduleModel> schedulesysSeqList = scheduleRepository.findVerifiedSchedules();

		return schedulesysSeqList;

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ScheduleModel getScheduleModel(Long scheduleSysSeq) {

		return scheduleRepository.getScheduleModel(scheduleSysSeq);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ProcessScheduleLookupDto> getLookupForProcessSchedule(Pageable pageable) {

		return scheduleRepository.findProcessesForSchedule(pageable);
	}

	@Override
	@Transactional(propagation = Propagation.REQUIRED)
	public ScheduleModel update(long scheduleSysSeq, ScheduleModel objModel) {

		objModel = super.update(scheduleSysSeq, objModel);
		processSchedulerConfiguration.cancelScheduler(objModel.getSysSeq());
		objModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
		objModel.setIsQueued(GlobalConstants.BYTE_FALSE);
		return objModel;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public ScheduleModel deactivateSchedule(ScheduleModel objModel) {


		objModel = super.updateStatus(objModel.getSysSeq(), objModel.getVersionNo(), EnmSysTask.Deactivate,
				EnmSysStatus.Deactivated);
		processSchedulerConfiguration.cancelScheduler(objModel.getSysSeq());
		objModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
		objModel.setIsQueued(GlobalConstants.BYTE_FALSE);
		return objModel;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public ScheduleModel verifySchedule(long scheduleSysSeq, int versionNo) {
		setupLogService.getLogTimeGMT();
		ScheduleModel objModel = (ScheduleModel) super.updateStatus(scheduleSysSeq, versionNo, EnmSysTask.VERIFY,
				EnmSysStatus.Verified);
//		objModel.setIsQueued(GlobalConstants.BYTE_TRUE);
		processSchedulerConfiguration.scheduleANewJob(objModel.getSysSeq(), objModel.getProcessSysSeq(),
				objModel.getCronExpression());

		return objModel;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public ScheduleModel activateSchedule(long scheduleSysSeq, int versionNo) {

		ScheduleModel scheduleRetModel = super.updateStatus(scheduleSysSeq, versionNo, EnmSysTask.Activate,
				EnmSysStatus.Verified);
//		scheduleRetModel.setIsQueued(GlobalConstants.BYTE_TRUE);
		processSchedulerConfiguration.scheduleANewJob(scheduleRetModel.getSysSeq(), scheduleRetModel.getProcessSysSeq(),
				scheduleRetModel.getCronExpression());

		return scheduleRetModel;

	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void deleteSchedule(long scheduleSysSeq) {

		ScheduleModel objModel = this.getDetail(scheduleSysSeq);
		if (objModel.getIsExecuting() == GlobalConstants.BYTE_FALSE) {
			super.delete(objModel.getSysSeq(), objModel.getVersionNo());
			processSchedulerConfiguration.cancelScheduler(objModel.getSysSeq());
		} else {
			throw new CorrCustomException("schedule.cannotDeleteRecord", null);

		}

	}

	@Transactional(propagation = Propagation.REQUIRED)
	public ScheduleModel updateScheduleOnExecution(ScheduleModel objModel) {

		return scheduleRepository.save(objModel);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ScheduleModel findDetailById(long sysSeq) {
//		return scheduleRepository2.findScheduleModel(sysSeq);
		return scheduleRepository.findById(sysSeq).get();
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public List<ScheduleGridDto> getScheduleGrid() {

		return scheduleRepository.findScheduleGrid();

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteRandomRowInSysProcessScheduler(Long scheduleSysSeq) {

		scheduleRepository.deleteRowBySysSeq(scheduleSysSeq);

	}

}