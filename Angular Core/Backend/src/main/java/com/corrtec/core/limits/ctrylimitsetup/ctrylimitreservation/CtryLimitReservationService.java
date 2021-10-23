package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;


import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.limits.base.LimitBaseService;

@Service
public class CtryLimitReservationService extends LimitBaseService<CtryLimitReservationUVModel,CtryLimitReservationModel> {

	@Autowired
	CtryLimitReservationUVRepository ctryLimitReservationUVRepository;
	CtryLimitReservationRepository ctryLimitReservationRepository;
	CtryLimitReservationMapper ctryLimitReservationMapper;
	
//	@Autowired
//	CtryLimitUVRepository ctryLimitUVRepository;
//	@Autowired
//	CtryLimitDetailUVRepository ctryLimitDetailUVRepository;
//	
	@Autowired
	public CtryLimitReservationService(CtryLimitReservationUVRepository ctryLimitReservationUVRepository, CtryLimitReservationRepository ctryLimitReservationRepository,
			CtryLimitReservationMapper ctryLimitReservationMapper, @Qualifier("limitLogService") ILoggerService logger) {
		super(ctryLimitReservationUVRepository,ctryLimitReservationRepository, logger);
		this.tableID = EnmSysTable.CTRY_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.ctryLimitReservationUVRepository = ctryLimitReservationUVRepository;
		this.ctryLimitReservationRepository = ctryLimitReservationRepository;
		this.ctryLimitReservationMapper = ctryLimitReservationMapper;

	}
	
	@Override
	public long getSysSeq(CtryLimitReservationUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CtryLimitReservationUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(CtryLimitReservationUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CtryLimitReservationUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CtryLimitReservationUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(CtryLimitReservationUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(CtryLimitReservationModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(CtryLimitReservationModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(CtryLimitReservationModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public CtryLimitReservationModel mapUnverifiedModelToVerifiedModel(CtryLimitReservationUVModel unverifiedModel) {
		System.out.println("Reservation Type ----> "+unverifiedModel.getReservationType());
		return ctryLimitReservationMapper.ctryLimitReservationUVModelToCtryLimitReservationModel(unverifiedModel);
	}

	@Override
	public CtryLimitReservationUVModel mapVerifiedModelToUnverifiedModel(CtryLimitReservationModel verifiedModel) {
		return ctryLimitReservationMapper.ctryLimitReservationModelToCtryLimitReservationUVModel(verifiedModel);
	}

	public List<CtryLimitReservationModel> getCtryLimitReservationByRsrvSysSeq(Long reservationSysSeq) {
		
		return ctryLimitReservationRepository.getCtryLimitReservationBySysSeq(reservationSysSeq);
	}

	public void saveList(List<CtryLimitReservationModel> lstCtryLimitReservationModel) {
		 ctryLimitReservationRepository.saveAll(lstCtryLimitReservationModel);
		
	}




}
