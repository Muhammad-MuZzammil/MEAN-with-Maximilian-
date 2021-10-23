package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVService;

/**
 * @author SGD
 *
 */

@Service
public class CtryLimitShareService extends LimitBaseService<CtryLimitReservationUVModel, CtryLimitReservationModel> {

	CtryLimitShareUVRepository ctryLimitShareUVRepository;
	CtryLimitShareRepository ctryLimitShareRepository;
	CtryLimitShareMapper ctryLimitShareMapper;
	CtryLimitReservationUVService ctryLimitReservationUVService;

	@Autowired
	CtryLimitUVRepository ctryLimitUVRepository;
	@Autowired
	CtryLimitDetailUVRepository ctryLimitDetailUVRepository;
	@Autowired
	public CtryLimitShareService(CtryLimitShareUVRepository ctryLimitShareUVRepository,
			CtryLimitShareRepository ctryLimitShareRepository, CtryLimitShareMapper ctryLimitShareMapper, CtryLimitReservationUVService ctryLimitReservationUVService,
			@Qualifier("limitLogService") ILoggerService logger) {
		super(ctryLimitShareUVRepository, ctryLimitShareRepository, logger);
		this.tableID = EnmSysTable.CB_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.ctryLimitShareUVRepository = ctryLimitShareUVRepository;
		this.ctryLimitShareRepository = ctryLimitShareRepository;
		this.ctryLimitShareMapper = ctryLimitShareMapper;
		this.ctryLimitReservationUVService = ctryLimitReservationUVService;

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
		return ctryLimitShareMapper.ctryLimitShareUVModelToCtryLimitShareModel(unverifiedModel);
	}

	@Override
	public CtryLimitReservationUVModel mapVerifiedModelToUnverifiedModel(CtryLimitReservationModel verifiedModel) {
		return ctryLimitShareMapper.ctryLimitShareModelToCtryLimitShareUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CtryLimitReservationUVModel update(long id, CtryLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.MODIFY_LIMIT_SHARE;
		Optional<CtryLimitDetailUVModel> cBLimitDetailUVModel = ctryLimitDetailUVRepository.findById(objModel.getCtryLmtDetailSysSeq());
		Optional<CtryLimitUVModel> cBLimitUVModel = ctryLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CtryLimitReservationUVModel add(CtryLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_LIMIT_SHARE;
		Optional<CtryLimitDetailUVModel> cBLimitDetailUVModel = ctryLimitDetailUVRepository.findById(objModel.getCtryLmtDetailSysSeq());
		Optional<CtryLimitUVModel> cBLimitUVModel = ctryLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.add(objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID = EnmSysTask.DELETE_LIMIT_SHARE;
		Optional<CtryLimitDetailUVModel> cBLimitDetailUVModel = ctryLimitDetailUVRepository.findById(pvlsysSeq);
		Optional<CtryLimitUVModel> cBLimitUVModel = ctryLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		super.delete(pvlsysSeq, pviversionNo);
		
		if(ctryLimitShareRepository.existsById(pvlsysSeq)) {
			ctryLimitShareRepository.deleteById(pvlsysSeq);
		}


	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_SHARE;
		Optional<CtryLimitDetailUVModel> cBLimitDetailUVModel = ctryLimitDetailUVRepository.findById(sysSeq);
		Optional<CtryLimitUVModel> cBLimitUVModel = ctryLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.revertChanges(sysSeq, versionNo);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.VERIFY_LIMIT_SHARE;
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		ctryLimitReservationUVService.updateReservatoinEffectsOnCtryLimitDetail(sysSeq);
		return returnedSysSeq;
	}

	public Page<LimitTypeFacilityLookupFromCtryLimitShareDto> getLimitTypeFacilityLookupFromCtryLimitShare(
			Long ctryLimitSysSeq, Pageable pageable) {
		return ctryLimitShareRepository.findLimitTypeFacilityLookupFromCtryLimitShare(ctryLimitSysSeq, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CtryLimitReservationUVModel> getGrid(Long ctryLmtDetailSysSeq) {

		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.VIEW, isTestProfile());
		return ctryLimitShareUVRepository.findAllByCtryLmtDetailSysSeq(ctryLmtDetailSysSeq);

	}
	
	public CtryLimitReservationUVModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		CtryLimitReservationUVModel tretModel = null;
		CtryLimitUVModel tmodelObject = ctryLimitUVRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = ctryLimitUVRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}

}
