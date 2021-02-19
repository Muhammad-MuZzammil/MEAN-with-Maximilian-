//package com.corrtec.core.limits.base;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Isolation;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.corrtec.core.base.BaseRepository;
//import com.corrtec.core.base.BaseService;
//import com.corrtec.core.common.AuthorizeUserAspect;
//import com.corrtec.core.common.EnmSysTask;
//import com.corrtec.core.common.auditlog.ILoggerService;
//import com.corrtec.core.limits.common.Revertable2;
//
///**
// * This is the base class for most Limit operations to be performed in Limit
// * Setup module and in other modules as well.
// * 
// * 
// * @author Syed Ghulam Dastagir
// * @see com.corrtec.core.common.EnmSysTable
// * @see com.corrtec.core.common.EnmSysTask
// */
//
//@SuppressWarnings("unused")
//
//@Service
////public abstract class LimitBaseService<U, V, UDetail, VDetail> extends BaseService<U> implements Revertable<U, V> {
//public abstract class LimitBaseService2<U, V> extends BaseService<U> implements Revertable2<U, V> {
//		
//	
//	BaseRepository<U, Long> baseUVRepository;
//	BaseRepository<V, Long> baseRepository;
//	RevertService<U,V> revertService;
//
//	public LimitBaseService2() {
//		revertService.setTableId(this.tableID);
//	}
//
//	public LimitBaseService2(RevertService<U,V> revertService, BaseRepository<U, Long> baseUVRepository, BaseRepository<V, Long> baseRepository, ILoggerService logger) {
//		super(baseUVRepository, logger);
//		//revertService.setTableId(this.tableID);
//		this.revertService=revertService;
//		this.baseRepository = baseRepository;
//		this.baseUVRepository = baseUVRepository;
//		}
//
//
//	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long revertChanges(long sysSeq, int versionNo) {
//
//		taskID = EnmSysTask.REVERT_CHANGES;
//		if(secondaryTaskID!=null) {
//			taskID = secondaryTaskID;
//		}
//
//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//		
//		return revertService.revertChanges(sysSeq, versionNo);
//	} 
//	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
//
//		taskID = EnmSysTask.VERIFY;
//		if(secondaryTaskID!=null) {
//			taskID = secondaryTaskID;
//		}
//
//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//
//		
//		Long sysSeqReturned = revertService.verifyWithRevertChangesConsideration(sysSeq, versionNo);
//		createSetupLog(sysSeq);
//		return sysSeqReturned;
//	}
//	
////	public EnmSysTable getTableId() {
////		return this.tableID;
////	}
//	
////	public abstract void incrementVersionOfVerifiedModel(V verifiedModel);
////
////	public abstract void incrementVersionOfUnverifiedModel(U verifiedModel);
////
////	public abstract void setStatusOfVerifiedModel(V verifiedModel, int status);
////
////	public abstract Long getSysSeqOfVerifiedModel(V verifiedModel);
////
////	public abstract V mapUnverifiedModelToVerifiedModel(U unverifiedModel);
////
////	public abstract U mapVerifiedModelToUnverifiedModel(V verifiedModel);
//
//
//}