package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitSysSeqDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto;

/**
 * @author m. ali
 *
 */
@Service
public class CtryLimitReservationUVService extends  LimitBaseService<CtryLimitReservationUVModel, CtryLimitReservationModel> {

	@Autowired
	CtryLimitReservationUVRepository ctryLimitReservationUVRepository;
	CtryLimitReservationRepository ctryLimitReservationRepository;
	CtryLimitReservationMapper ctryLimitReservationMapper;
	
	@Autowired
	CtryLimitUVRepository ctryLimitUVRepository;
	@Autowired
	CtryLimitDetailUVRepository ctryLimitDetailUVRepository;
	@Autowired
	public CtryLimitReservationUVService(CtryLimitReservationUVRepository ctryLimitReservationUVRepository, CtryLimitReservationRepository ctryLimitReservationRepository,
			CtryLimitReservationMapper ctryLimitReservationMapper, @Qualifier("limitLogService") ILoggerService logger) {
		super(ctryLimitReservationUVRepository, ctryLimitReservationRepository, logger);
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

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CtryLimitReservationUVModel update(long id, CtryLimitReservationUVModel objModel) {
		secondaryTaskID = EnmSysTask.MODIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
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
		secondaryTaskID = EnmSysTask.ADD_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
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
		secondaryTaskID = EnmSysTask.DELETE_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		CtryLimitReservationUVModel ctryLimitReservationUVModel = super.getDetail(pvlsysSeq);
		CtryLimitReservationModel ctryLimitReservationModel = ctryLimitReservationRepository.findById(pvlsysSeq).get();

		ctryLimitReservationUVModel.setResAmt(BigDecimal.ZERO);
		ctryLimitReservationUVModel.setResAmtCV(BigDecimal.ZERO);
		super.update(pvlsysSeq, ctryLimitReservationUVModel);
		
		ctryLimitReservationModel.setResAmt(BigDecimal.ZERO);
		ctryLimitReservationModel.setResAmtCV(BigDecimal.ZERO);
		ctryLimitReservationRepository.save(ctryLimitReservationModel);
		
		updateReservatoinEffectsOnCtryLimitDetail(pvlsysSeq);		
		Optional<CtryLimitDetailUVModel> cBLimitDetailUVModel = ctryLimitDetailUVRepository.findById(pvlsysSeq);
		Optional<CtryLimitUVModel> cBLimitUVModel = ctryLimitUVRepository.findById(cBLimitDetailUVModel.get().getMasterLmtSysSeq());
		if(cBLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(cBLimitUVModel.get().getSysSeq(), cBLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		super.delete(pvlsysSeq, pviversionNo+1);
		ctryLimitReservationRepository.delete(ctryLimitReservationModel);
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_RESERVATION;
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
		secondaryTaskID = EnmSysTask.VERIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION;
		Long returnedSysSeq =  super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		
		updateReservatoinEffectsOnCtryLimitDetail(sysSeq);
		
		return returnedSysSeq;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CtryLimitReservationGridDto> getGrid(Long ctryLimitSysSeq) {

		List<CtryLimitReservationGridDto> modelObjects = ctryLimitReservationUVRepository.getReservationGrid(ctryLimitSysSeq);
		return modelObjects;

	}


	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CtryLimitReservationDetailDto getDetail(Long sysSeq) {

		CtryLimitReservationDetailDto modelObjects = ctryLimitReservationUVRepository.getReservationDetail(sysSeq);
		return modelObjects;

	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void updateReservatoinEffectsOnCtryLimitDetail(Long reservationSysSeq) {
		
	
		CtryLimitSysSeqDto ctryLimitSysSeqDto = ctryLimitReservationUVRepository.getCtryLimitSysSeq(reservationSysSeq);

		System.out.println("CodeValue---->>>>" + ctryLimitSysSeqDto.getCodeValue());
		System.out.println("Reservation Type ---->>>>> " + ctryLimitSysSeqDto.getReservationType());
		if (ctryLimitSysSeqDto.getReservationType() != 2) {
			nonTempCummulationOfReservations(ctryLimitSysSeqDto);
		} else {
			tempCummulationOfReservations(ctryLimitSysSeqDto);
		}
		
//		List<ReservationSumDto> reservationSumDtos = ctryLimitReservationUVRepository
//				.getReservationSumForEachCtryLimitDetail(ctryLimitSysSeqDto.getSysSeq());
//		System.out.println("reservationSumDtos-------------->>>>>>>>" + reservationSumDtos);
//
//		/////////////////////// TENOR LEVEL ACCUMULATION /////////////////////
//
//		reservationSumDtos.stream().forEach(ctrylimitDetail -> {
//			System.out.println("reservationSumDtos-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
//					+ " ----> " + ctrylimitDetail.getReservationSum());
//			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
//					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
//		});
//
//		reservationSumDtos.stream()
//				.forEach(cblimitDetail -> ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
//						cblimitDetail.getCtryLimitDetailSysSeq(), cblimitDetail.getReservationSum()));
//
//		/////////////////////// INTERMEDIATE LEVEL ACCUMULATION /////////////////////
//
//		List<ReservationSumDto> reservationSumDtos2 = ctryLimitReservationUVRepository
//				.getReservationForEachCtryLimitGlobalHierarchyLevel(ctryLimitSysSeqDto.getSysSeq(), 
//						ctryLimitSysSeqDto.getCodeValue());
//
//
//		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
//			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
//					+ " ----> " + ctrylimitDetail.getReservationSum());
//			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
//					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
//		});
//		
//		
//		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
//			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
//					+ " ----> " + ctrylimitDetail.getReservationSum());
//			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
//					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
//		});
//		
//		/////////////////////// GLOBAL LEVEL ACCUMULATION /////////////////////
//
//		List<ReservationSumDto> reservationSumDtos3 = ctryLimitReservationUVRepository
//				.getReservationForEachCtryLimitGlobalHierarchyLevel2(ctryLimitSysSeqDto.getSysSeq(),
//						ctryLimitSysSeqDto.getCodeValue());
//
//		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
//			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
//					+ " ----> " + ctrylimitDetail.getReservationSum());
//			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
//					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
//		});
//		
//		
//		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
//			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
//					+ " ----> " + ctrylimitDetail.getReservationSum());
//			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
//					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
//		});

		
	}
	
	private void nonTempCummulationOfReservations(CtryLimitSysSeqDto ctryLimitSysSeqDto) {

		List<ReservationSumDto> reservationSumDtos;

		reservationSumDtos = ctryLimitReservationUVRepository
				.getReservationSumForEachCtryLimitDetail(ctryLimitSysSeqDto.getSysSeq());
		System.out.println("reservationSumDtos-------------->>>>>>>>" + reservationSumDtos);

		/////////////////////// TENOR LEVEL ACCUMULATION /////////////////////
		System.out.println("non temp allocation ");
		reservationSumDtos.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos.stream()
				.forEach(ctrylimitDetail -> ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
						ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum()));

		/////////////////////// INTERMEDIATE LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos2;
		reservationSumDtos2 = ctryLimitReservationUVRepository.getReservationForEachCtryLimitGlobalHierarchyLevel(
				ctryLimitSysSeqDto.getSysSeq(), ctryLimitSysSeqDto.getCodeValue());

		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		/////////////////////// GLOBAL LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos3;
		reservationSumDtos3 = ctryLimitReservationUVRepository.getReservationForEachCtryLimitGlobalHierarchyLevel2(
				ctryLimitSysSeqDto.getSysSeq(), ctryLimitSysSeqDto.getCodeValue());

		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateReservationSumForEachCtryLimitDetailUV(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});
	}

	private void tempCummulationOfReservations(CtryLimitSysSeqDto ctryLimitSysSeqDto) {	
		List<ReservationSumDto> reservationSumDtos;

		reservationSumDtos = ctryLimitReservationUVRepository
				.getTEMPReservationSumForEachCtryLimitDetail(ctryLimitSysSeqDto.getSysSeq());
		System.out.println("reservationSumDtos-------------->>>>>>>>" + reservationSumDtos);
		System.out.println("temp allocation ");
/////////////////////// TENOR LEVEL ACCUMULATION /////////////////////

		reservationSumDtos.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos.stream()
				.forEach(ctrylimitDetail -> ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetailUV(
						ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum()));

/////////////////////// INTERMEDIATE LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos2;
		reservationSumDtos2 = ctryLimitReservationUVRepository.getTEMPReservationForEachCtryLimitGlobalHierarchyLevel(
				ctryLimitSysSeqDto.getSysSeq(), ctryLimitSysSeqDto.getCodeValue());

		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos2.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetailUV(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

/////////////////////// GLOBAL LEVEL ACCUMULATION /////////////////////
		List<ReservationSumDto> reservationSumDtos3;
		reservationSumDtos3 = ctryLimitReservationUVRepository.getTEMPReservationForEachCtryLimitGlobalHierarchyLevel2(
				ctryLimitSysSeqDto.getSysSeq(), ctryLimitSysSeqDto.getCodeValue());

		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetail(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

		reservationSumDtos3.stream().forEach(ctrylimitDetail -> {
			System.out.println("reservationSumDtos3-------------->>>>>>>>" + ctrylimitDetail.getCtryLimitDetailSysSeq()
					+ " ----> " + ctrylimitDetail.getReservationSum());
			ctryLimitReservationUVRepository.updateTEMPReservationSumForEachCtryLimitDetailUV(
					ctrylimitDetail.getCtryLimitDetailSysSeq(), ctrylimitDetail.getReservationSum());
		});

			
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
