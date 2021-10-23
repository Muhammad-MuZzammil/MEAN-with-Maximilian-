//package com.corrtec.core.limits.base;
//
//import java.util.Optional;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Isolation;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.corrtec.core.base.BaseRepository;
//import com.corrtec.core.base.BaseService;
//import com.corrtec.core.common.AuthorizeUserAspect;
//import com.corrtec.core.common.EnmSysStatus;
//import com.corrtec.core.common.EnmSysTable;
//import com.corrtec.core.common.EnmSysTask;
//import com.corrtec.core.common.auditlog.ILoggerService;
//import com.corrtec.core.exception.CorrCustomException;
//import com.corrtec.core.limits.common.Revertable;
//
//@Service
//public class RevertService <U, V> extends BaseService<U> {
//	
//	
//	BaseRepository<U, Long> baseUVRepository;
//	BaseRepository<V, Long> baseRepository;
//	Revertable<U,V> revertableService;
//
//	public RevertService() {
//		
//	}
//
//	public RevertService(Revertable<U,V> revertableService, BaseRepository<U, Long> baseUVRepository, BaseRepository<V, Long> baseRepository, ILoggerService logger) {
//		super(baseUVRepository, logger);
//		this.baseRepository = baseRepository;
//		this.baseUVRepository = baseUVRepository;
//		this.revertableService = revertableService;
// 
//		}
//
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long revertChanges(long sysSeq, int versionNo) {
//
////		taskID = EnmSysTask.REVERT_CHANGES;
////		if(secondaryTaskID!=null) {
////			taskID = secondaryTaskID;
////		}
////
////		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//		
//		Optional<V> verifiedModel = baseRepository.findById(sysSeq);
//		if (verifiedModel.isPresent()) {
//			Long returnedSysSeq = replaceAndUpdateUnverifiedModelWithVerifiedModel(sysSeq, versionNo, verifiedModel.get());
//			return returnedSysSeq;
//		} else {
//			throw new CorrCustomException("generic.ResrNotFound", null);
//		}
//
//	} 
//
//	private Long replaceAndUpdateUnverifiedModelWithVerifiedModel(long sysSeq, int versionNo, V verifiedModel) {
//		Optional<U> unverifiedModel = baseUVRepository.findById(sysSeq);
//		if (unverifiedModel.isPresent()) {
//
//			if (this.getVersionNo(unverifiedModel.get()) != versionNo) {
//
//				throw new CorrCustomException("generic.ConcurrencyException", null);
//
//			} else {
//
//				unverifiedModel = Optional.of(revertableService.mapVerifiedModelToUnverifiedModel(verifiedModel));
//				this.setVersionNo(unverifiedModel.get(), versionNo+1);
//				unverifiedModel = Optional.of(baseUVRepository.save(unverifiedModel.get()));
//				return this.getSysSeq(unverifiedModel.get());
//
//			}
//
//		} else {
//
//			throw new CorrCustomException("generic.ResrNotFound", null);
//		}
//	}
//	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
//
////		taskID = EnmSysTask.VERIFY;
////		if(secondaryTaskID!=null) {
////			taskID = secondaryTaskID;
////		}
////
////		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//
//		
//		Optional<U> unverifiedModel = baseUVRepository.findById(sysSeq);
//		if (unverifiedModel.isPresent()) {
//
//			if (this.getVersionNo(unverifiedModel.get()) != versionNo) {
//				throw new CorrCustomException("generic.ConcurrencyException", null);
//			}
//			
//
//			unverifiedModel = Optional.of(verifyUnverifiedModel(unverifiedModel.get()));
//
////			createSetupLog(sysSeq);
//
//			V verifiedModelForUpdate = revertableService.mapUnverifiedModelToVerifiedModel(unverifiedModel.get());
//			Long returnedSysSeq = updateAndVerifyVerifiedModel(verifiedModelForUpdate);
//			
//			return returnedSysSeq;
//		} else {
//
//			throw new CorrCustomException("generic.ResrNotFound", null);
//		}
//
//	}
//
//	
//	private Long updateAndVerifyVerifiedModel(V verifiedModelForUpdate) {
//
//		revertableService.setStatusOfVerifiedModel(verifiedModelForUpdate, EnmSysStatus.Verified.getStatusId());
//		revertableService.incrementVersionOfVerifiedModel(verifiedModelForUpdate);
//
//		verifiedModelForUpdate = baseRepository.save(verifiedModelForUpdate);
//
//		return revertableService.getSysSeqOfVerifiedModel(verifiedModelForUpdate);
//	}
//
//	
//	
//	private U verifyUnverifiedModel(U unverifiedModel) {
//		this.setStatus(unverifiedModel, EnmSysStatus.Verified.getStatusId());
//		revertableService.incrementVersionOfUnverifiedModel(unverifiedModel);
//
//		unverifiedModel = baseUVRepository.save(unverifiedModel);
//		return unverifiedModel;
//	}
//	
//	@Override
//	public long getSysSeq(U objModel) {
//		return revertableService.getSysSeq(objModel);
//	}
//
//	@Override
//	public void setStatus(U objModel, int s) {
//		revertableService.setStatus(objModel, s);
//	}
//
//	@Override
//	public int getStatus(U objModel) {
//		return revertableService.getStatus(objModel);
//	}
//
//	@Override
//	public int getVersionNo(U objModel) {
//		return revertableService.getVersionNo(objModel);
//	}
//
//	@Override
//	public void setVersionNo(U objModel, int v) {
//		revertableService.setVersionNo(objModel, v);
//	}
//	
//	public void setTableId(EnmSysTable tableId) {
//		this.tableID = tableId;
//	}
//	
//}
