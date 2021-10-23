package com.corrtec.core.limits.cblimitreservation;

import java.math.BigDecimal;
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

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.base.LimitDetailBaseRepository;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.cblimit.CBLimitMapper;
import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimit.CBLimitRepository;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimit.CBLimitUVRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailMapper;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;

/**
 * @author m. ali
 *
 */
@Service
public class CBLimitReservationUVService extends LimitBaseService<CBLimitReservationUVModel, CBLimitReservationModel> {

	@Autowired
	CBLimitReservationUVRepository cbLimitReservationUVRepository;
	CBLimitReservationRepository cbLimitReservationRepository;
	CBLimitReservationMapper cbLimitReservationMapper;
	
	@Autowired
	CBLimitDetailUVRepository cBLimitDetailUVRepository;
	@Autowired
	CBLimitUVRepository cBLimitUVRepository;
	@Autowired
	public CBLimitReservationUVService(CBLimitReservationUVRepository cbLimitReservationUVRepository,
			CBLimitReservationRepository cbLimitReservationRepository,
			CBLimitReservationMapper cbLimitReservationMapper, @Qualifier("setupLogService") ILoggerService logger) {
		super(cbLimitReservationUVRepository, cbLimitReservationRepository, logger);
		this.tableID = EnmSysTable.CB_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.cbLimitReservationUVRepository = cbLimitReservationUVRepository;
		this.cbLimitReservationRepository = cbLimitReservationRepository;
		this.cbLimitReservationMapper = cbLimitReservationMapper;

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
		return cbLimitReservationMapper.cbLimitReservationUVModelToCBLimitReservationModel(unverifiedModel);
	}

	@Override
	public CBLimitReservationUVModel mapVerifiedModelToUnverifiedModel(CBLimitReservationModel verifiedModel) {
		return cbLimitReservationMapper.cbLimitReservationModelToCBLimitReservationUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitReservationUVModel update(long id, CBLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.MODIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(objModel.getCbLmtDetailSysSeq());
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		
		long SysSeq = cBLimitUVModel.get().getSysSeq();
		secondaryTaskID = EnmSysTask.MODIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		logger.add(SysSeq, EnmSysTable.CB_LIMIT, secondaryTaskID);
		
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitReservationUVModel add(CBLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(objModel.getCbLmtDetailSysSeq());
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		long SysSeq = cBLimitUVModel.get().getSysSeq();
		secondaryTaskID = EnmSysTask.ADD_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		System.out.println("<<cbLimitReservationUVRepository.save(objModel)" );
		objModel = cbLimitReservationUVRepository.save(objModel);
		System.out.println("cbLimitReservationUVRepository.save(objModel)>>" );
		//createSetupLog(SysSeq);
		logger.add(SysSeq, EnmSysTable.CB_LIMIT, secondaryTaskID);
		System.out.println("RESERVATION ADD-------------->>>>>>>>" );
		
		return (objModel);
		//return super.add(objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID = EnmSysTask.DELETE_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		CBLimitReservationUVModel cbLimitReservationUVModel = super.getDetail(pvlsysSeq);
		CBLimitReservationModel cbLimitReservationModel = cbLimitReservationRepository.findById(pvlsysSeq).get();

		cbLimitReservationUVModel.setResAmt(BigDecimal.ZERO);
		cbLimitReservationUVModel.setResAmtCV(BigDecimal.ZERO);
		super.update(pvlsysSeq, cbLimitReservationUVModel);

		cbLimitReservationModel.setResAmt(BigDecimal.ZERO);
		cbLimitReservationModel.setResAmtCV(BigDecimal.ZERO);
		cbLimitReservationRepository.save(cbLimitReservationModel);

		updateReservatoinEffectsOnCBLimitDetail(pvlsysSeq);

		Optional<CBLimitDetailUVModel> cBLimitDetailUVModel = cBLimitDetailUVRepository.findById(pvlsysSeq);
		Optional<CBLimitUVModel> cBLimitUVModel = cBLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		
		long SysSeq = cBLimitUVModel.get().getSysSeq();
		secondaryTaskID = EnmSysTask.DELETE_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		logger.add(SysSeq, EnmSysTable.CB_LIMIT, secondaryTaskID);

		super.delete(pvlsysSeq, pviversionNo + 1);
		cbLimitReservationRepository.delete(cbLimitReservationModel);
		
				
		
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_RESERVATION;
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
		secondaryTaskID = EnmSysTask.VERIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);

		updateReservatoinEffectsOnCBLimitDetail(sysSeq);

		//long SysSeq = cBLimitUVModel.get().getSysSeq();
		//secondaryTaskID = EnmSysTask.VERIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		//logger.add(SysSeq, EnmSysTable.CB_LIMIT, secondaryTaskID);
		
		return returnedSysSeq;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CBLimitReservationGridDto> getGrid(Long cbLimitSysSeq) {

		List<CBLimitReservationGridDto> modelObjects = cbLimitReservationUVRepository.getReservationGrid(cbLimitSysSeq);
		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CBLimitReservationDetailDto getDetail(Long sysSeq) {

		CBLimitReservationDetailDto modelObjects = cbLimitReservationUVRepository.getReservationDetail(sysSeq);
		return modelObjects;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void updateReservatoinEffectsOnCBLimitDetail(Long reservationSysSeq) {

		CBLimitSysSeqDto cbLimitSysSeqDto = cbLimitReservationUVRepository.getCBLimitSysSeq(reservationSysSeq);

		System.out.println("CodeValue---->>>>" + cbLimitSysSeqDto.getCodeValue());
		if (cbLimitSysSeqDto.getReservationType() != 2) {
			nonTempCummulationOfReservations(cbLimitSysSeqDto);
		} else {
			tempCummulationOfReservations(cbLimitSysSeqDto);
		}

	}

	private void nonTempCummulationOfReservations(CBLimitSysSeqDto cbLimitSysSeqDto) {

		List<ReservationSumDto> reservationSumDtos;

		reservationSumDtos = cbLimitReservationUVRepository
				.getReservationSumForEachCBLimitDetail(cbLimitSysSeqDto.getSysSeq());
		System.out.println("reservationSumDtos-------------->>>>>>>>" + reservationSumDtos);

		/////////////////////// TENOR LEVEL ACCUMULATION /////////////////////

		reservationSumDtos.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos--------------TENOR LEVEL V & UV>>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos.stream()
				.forEach(cblimitDetail -> cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetailUV(
						cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum()));

		/////////////////////// INTERMEDIATE LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos2;
		reservationSumDtos2 = cbLimitReservationUVRepository.getReservationForEachCBLimitGlobalHierarchyLevel(
				cbLimitSysSeqDto.getSysSeq(), cbLimitSysSeqDto.getCodeValue());

		reservationSumDtos2.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3--------------INTERMEDIATE LEVEL>>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos2.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3-------------INTERMEDIATE LEVEL UV->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetailUV(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		/////////////////////// GLOBAL LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos3;
		reservationSumDtos3 = cbLimitReservationUVRepository.getReservationForEachCBLimitGlobalHierarchyLevel2(
				cbLimitSysSeqDto.getSysSeq(), cbLimitSysSeqDto.getCodeValue());

		reservationSumDtos3.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3--------------GLOBAL LEVEL>>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos3.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3--------------GLOBAL LEVEL UV>>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateReservationSumForEachCBLimitDetailUV(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});
	}

	private void tempCummulationOfReservations(CBLimitSysSeqDto cbLimitSysSeqDto) {
		
		List<ReservationSumDto> reservationSumDtos;

		reservationSumDtos = cbLimitReservationUVRepository
				.getTEMPReservationSumForEachCBLimitDetail(cbLimitSysSeqDto.getSysSeq());
		System.out.println("reservationSumDtos-------------->>>>>>>>" + reservationSumDtos);

/////////////////////// TENOR LEVEL ACCUMULATION /////////////////////

		reservationSumDtos.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos-------------->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos.stream()
				.forEach(cblimitDetail -> cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetailUV(
						cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum()));

/////////////////////// INTERMEDIATE LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos2;
		reservationSumDtos2 = cbLimitReservationUVRepository.getTEMPReservationForEachCBLimitGlobalHierarchyLevel(
				cbLimitSysSeqDto.getSysSeq(), cbLimitSysSeqDto.getCodeValue());

		reservationSumDtos2.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos2.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetailUV(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

/////////////////////// GLOBAL LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos3;
		reservationSumDtos3 = cbLimitReservationUVRepository.getTEMPReservationForEachCBLimitGlobalHierarchyLevel2(
				cbLimitSysSeqDto.getSysSeq(), cbLimitSysSeqDto.getCodeValue());

		reservationSumDtos3.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetail(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

		reservationSumDtos3.stream().forEach(cblimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + cblimitDetail.getCbLimitDetailSysSeq()
					+ " ----> " + cblimitDetail.getReservationSum());
			cbLimitReservationUVRepository.updateTEMPReservationSumForEachCBLimitDetailUV(
					cblimitDetail.getCbLimitDetailSysSeq(), cblimitDetail.getReservationSum());
		});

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
