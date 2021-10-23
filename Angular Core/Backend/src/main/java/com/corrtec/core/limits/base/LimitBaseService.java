package com.corrtec.core.limits.base;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.core.limits.common.Revertable;

/**
 * This is the base class for most Limit operations to be performed in Limit
 * Setup module and in other modules as well.
 * 
 * 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.common.EnmSysTable
 * @see com.corrtec.core.common.EnmSysTask
 */

@SuppressWarnings("unused")

@Service
//public abstract class LimitBaseService<U, V, UDetail, VDetail> extends BaseService<U> implements Revertable<U, V> {
public abstract class LimitBaseService<U, V> extends BaseService<U> implements Revertable<U, V> {
		
	
	BaseRepository<U, Long> baseUVRepository;
	BaseRepository<V, Long> baseRepository;

	public LimitBaseService() {

	}

	public LimitBaseService(BaseRepository<U, Long> baseUVRepository, BaseRepository<V, Long> baseRepository, ILoggerService logger) {
		super(baseUVRepository, logger);
		this.baseRepository = baseRepository;
		this.baseUVRepository = baseUVRepository;
		}

	public abstract void incrementVersionOfVerifiedModel(V verifiedModel);

	public abstract void incrementVersionOfUnverifiedModel(U verifiedModel);

	public abstract void setStatusOfVerifiedModel(V verifiedModel, int status);

	public abstract Long getSysSeqOfVerifiedModel(V verifiedModel);

	public abstract V mapUnverifiedModelToVerifiedModel(U unverifiedModel);

	public abstract U mapVerifiedModelToUnverifiedModel(V verifiedModel);
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {

		taskID = EnmSysTask.REVERT_CHANGES;
		if(secondaryTaskID!=null) {
			taskID = secondaryTaskID;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		Optional<V> verifiedModel = baseRepository.findById(sysSeq);
		if (verifiedModel.isPresent()) {
			Long returnedSysSeq = replaceAndUpdateUnverifiedModelWithVerifiedModel(sysSeq, versionNo, verifiedModel.get());
			return returnedSysSeq;
		} else {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	} 

	
	private Long replaceAndUpdateUnverifiedModelWithVerifiedModel(long sysSeq, int versionNo, V verifiedModel) {
		Optional<U> unverifiedModel = baseUVRepository.findById(sysSeq);
		if (unverifiedModel.isPresent()) {

			if (this.getVersionNo(unverifiedModel.get()) != versionNo) {

				throw new CorrCustomException("generic.ConcurrencyException", null);

			} else {

				unverifiedModel = Optional.of(mapVerifiedModelToUnverifiedModel(verifiedModel));
				this.setVersionNo(unverifiedModel.get(), versionNo+1);
				unverifiedModel = Optional.of(baseUVRepository.save(unverifiedModel.get()));
				return this.getSysSeq(unverifiedModel.get());

			}

		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}
	}

	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {

		taskID = EnmSysTask.VERIFY;
		if(secondaryTaskID!=null) {
			taskID = secondaryTaskID;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		Optional<U> unverifiedModel = baseUVRepository.findById(sysSeq);
		if (unverifiedModel.isPresent()) {

			if (this.getVersionNo(unverifiedModel.get()) != versionNo) {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			

			unverifiedModel = Optional.of(verifyUnverifiedModel(unverifiedModel.get()));

			createSetupLog(sysSeq);

			V verifiedModelForUpdate = mapUnverifiedModelToVerifiedModel(unverifiedModel.get());
			Long returnedSysSeq = updateAndVerifyVerifiedModel(verifiedModelForUpdate);
			
			return returnedSysSeq;
		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	}

	private Long updateAndVerifyVerifiedModel(V verifiedModelForUpdate) {

		this.setStatusOfVerifiedModel(verifiedModelForUpdate, EnmSysStatus.Verified.getStatusIdInt());
		this.incrementVersionOfVerifiedModel(verifiedModelForUpdate);

		verifiedModelForUpdate = baseRepository.save(verifiedModelForUpdate);

		return this.getSysSeqOfVerifiedModel(verifiedModelForUpdate);
	}

	
	
	private U verifyUnverifiedModel(U unverifiedModel) {
		this.setStatus(unverifiedModel, EnmSysStatus.Verified.getStatusIdInt());
		this.incrementVersionOfUnverifiedModel(unverifiedModel);

		unverifiedModel = baseUVRepository.save(unverifiedModel);
		return unverifiedModel;
	}

}