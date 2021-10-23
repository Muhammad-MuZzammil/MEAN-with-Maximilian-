package com.corrtec.core.limits.cblimitshare;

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
import com.corrtec.core.limits.cblimit.CBLimitUVRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVService;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * @author SGD
 *
 */

@Service
public class CBLimitShareService extends LimitBaseService<CBLimitReservationUVModel, CBLimitReservationModel> {

	CBLimitShareUVRepository cbLimitShareUVRepository;
	CBLimitShareRepository cbLimitShareRepository;
	CBLimitShareMapper cbLimitShareMapper;
	CBLimitReservationUVService cbLimitReservationUVService;

	@Autowired
	CBLimitDetailUVRepository cBLimitDetailUVRepository;
	@Autowired
	CBLimitUVRepository cBLimitUVRepository;
	
	@Autowired
	public CBLimitShareService(CBLimitShareUVRepository cbLimitShareUVRepository,
			CBLimitShareRepository cbLimitShareRepository, CBLimitShareMapper cbLimitShareMapper, CBLimitReservationUVService cbLimitReservationUVService,
			@Qualifier("limitLogService") ILoggerService logger) {
		super(cbLimitShareUVRepository, cbLimitShareRepository, logger);
		this.tableID = EnmSysTable.CB_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.cbLimitShareUVRepository = cbLimitShareUVRepository;
		this.cbLimitShareRepository = cbLimitShareRepository;
		this.cbLimitShareMapper = cbLimitShareMapper;
		this.cbLimitReservationUVService=cbLimitReservationUVService;

	}

	@Override
	public long getSysSeq(CBLimitReservationUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CBLimitReservationUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(CBLimitReservationUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CBLimitReservationUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CBLimitReservationUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(CBLimitReservationUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(CBLimitReservationModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(CBLimitReservationModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(CBLimitReservationModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public CBLimitReservationModel mapUnverifiedModelToVerifiedModel(CBLimitReservationUVModel unverifiedModel) {
		return cbLimitShareMapper.cbLimitShareUVModelToCBLimitShareModel(unverifiedModel);
	}

	@Override
	public CBLimitReservationUVModel mapVerifiedModelToUnverifiedModel(CBLimitReservationModel verifiedModel) {
		return cbLimitShareMapper.cbLimitShareModelToCBLimitShareUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitReservationUVModel update(long id, CBLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.MODIFY_LIMIT_SHARE;
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(objModel.getCbLmtDetailSysSeq());
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitReservationUVModel add(CBLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_LIMIT_SHARE;
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(objModel.getCbLmtDetailSysSeq());
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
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
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(pvlsysSeq);
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		super.delete(pvlsysSeq, pviversionNo);

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_SHARE;
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(sysSeq);
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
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
		
		cbLimitReservationUVService.updateReservatoinEffectsOnCBLimitDetail(sysSeq);
		
		return returnedSysSeq;
		

	}

	public Page<LimitTypeFacilityLookupFromCBLimitShareDto> getLimitTypeFacilityLookupFromCBLimitShare(
			Long cblimitSysSeq, Pageable pageable) {
		return cbLimitShareRepository.findLimitTypeFacilityLookupFromCBLimitShare(cblimitSysSeq, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CBLimitReservationUVModel> getGrid(Long cbLmtDetailSysSeq) {

		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.VIEW, isTestProfile());
		return cbLimitShareUVRepository.findAllByCbLmtDetailSysSeq(cbLmtDetailSysSeq);

	}
	
	public CBLimitReservationUVModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		CBLimitReservationUVModel tretModel = null;
		CBLimitUVModel tmodelObject = cBLimitUVRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = cBLimitUVRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}

}
