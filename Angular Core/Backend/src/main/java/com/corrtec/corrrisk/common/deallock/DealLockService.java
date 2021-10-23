package com.corrtec.corrrisk.common.deallock;


import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestModel;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestRepository;
import com.corrtec.corrrisk.common.enums.EnumDealLock;
import com.corrtec.corrrisk.common.translog.TransLogService;

/**
 * @author Natesh Kumar
 *
 */
@Service
public class DealLockService {

	
	private DealLockRepository dealLockRepository;
	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;
	private TransLogService transLogger;
	private CommonRollBack commonRollBack;

	@Autowired
	private Environment env;
	

	@Autowired
	public DealLockService(DealLockRepository dealLockRepository,TransLogService transLogger,CommonRollBack commonRollBack) {
		
		this.dealLockRepository =  dealLockRepository;
		this.transLogger= transLogger;
		this.commonRollBack = commonRollBack;
		
	}
	
	
	/**
	 * This method adds trans log entries for operations records. (Transaction)
	 * 
	 * @param sysSeq   Transaction's numeric system sequence number.
	 * @param trxType  Always T here
	 * @param statusID Current status of the parent deal (Transaction)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long sysSeq, String trxType, EnmSysTask taskID,  EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.T); //This 'T' is questionable because this call can be made from any component

	}
	
	

	
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DealLockModel add(DealLockModel objModel,Long pvlDtSysSeq) {

		EnmSysStatus enmNextStatus;
		if (pvlDtSysSeq.equals(EnumDealType.T.getDealTypeSysSeq())) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvlDtSysSeq.equals(EnumDealType.PB.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION;
		}
		else if(pvlDtSysSeq.equals(EnumDealType.D.getDealTypeSysSeq())){
			tableID = EnmSysTable.DISTRIBUTION;
		}
	
		// TODO: Authorization to be added later (after SysTable and SysTask Entries
				// added into the Meta)
		
		DealLockModel modelObject = null;
		if (objModel.getLockId()==EnumDealLock.AUTO_LOCK.getDealLockId()) {
			if (pvlDtSysSeq.equals(EnumDealType.T.getDealTypeSysSeq())) 
			{
				if (!dealLockRepository.isLockExists(objModel.getTrxSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}	
			}
			else if (pvlDtSysSeq.equals(EnumDealType.PB.getDealTypeSysSeq())) {
				if (!dealLockRepository.isLockExists(objModel.getTrxPbSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}
			}
			else if (pvlDtSysSeq.equals(EnumDealType.D.getDealTypeSysSeq())) {
				if (!dealLockRepository.isLockExists(objModel.getTrxDistSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}
			}
			
		}
		//30 = Explicit Lock mechanism
		else if (objModel.getLockId()==EnumDealLock.EXPLICIT_LOCK.getDealLockId())
		{
			taskID = EnmSysTask.MANUAL_LOCK_DEAL;
			AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
			enmNextStatus = EnmSysStatus.Locked;
			if (pvlDtSysSeq.equals(EnumDealType.T.getDealTypeSysSeq())) 
			{   //CASE Remove all Types of locks from any user
				dealLockRepository.deleteByTrxOrPbOrDistSysSeq(objModel.getTrxSysSeq());
				createTransLog(objModel.getTrxSysSeq(),"T",taskID, EnmSysStatus.Locked);
			}
			else if (pvlDtSysSeq.equals(EnumDealType.PB.getDealTypeSysSeq())) {
				 //CASE Remove all Types of locks from any user
				dealLockRepository.deleteByTrxOrPbOrDistSysSeq(objModel.getTrxPbSysSeq());
				createTransLog(objModel.getTrxPbSysSeq(),"PB",taskID, EnmSysStatus.Locked);
			}
			else if (pvlDtSysSeq.equals(EnumDealType.D.getDealTypeSysSeq())) {
				 //CASE Remove all Types of locks from any user
				dealLockRepository.deleteByTrxOrPbOrDistSysSeq(objModel.getTrxDistSysSeq());
				createTransLog(objModel.getTrxDistSysSeq(),"D",taskID, EnmSysStatus.Locked);
			}
			modelObject= dealLockRepository.save(objModel);	
		
		}		
		else if (objModel.getLockId()==EnumDealLock.PARENT_LOCK.getDealLockId())
		
		{
			//boolean found = dealLockRepository.isLockExists(objModel.getTrxSysSeq());
			
				if (objModel.getTrxSysSeq()!=null && !dealLockRepository.isLockExists(objModel.getTrxSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}	
				else if (objModel.getTrxPbSysSeq()!=null && !dealLockRepository.isLockExists(objModel.getTrxPbSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}
				else if (objModel.getTrxDistSysSeq()!=null && !dealLockRepository.isLockExists(objModel.getTrxDistSysSeq())) {
					modelObject= dealLockRepository.save(objModel);	
				}
		}

		
		
		 return modelObject;
	}
	
	//For AutoLock
	// -->  Get grid of Deal in case of back
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void releaseAutoLock(Long sysSeq,Long userSysSeq) {
		
		dealLockRepository.deleteByTrxOrPbOrDistSysSeq(sysSeq, userSysSeq,EnumDealLock.AUTO_LOCK.getDealLockId());
		
	}
	//For AutoLock
	//call in deallock Controller 
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void releaseParentLock(Long sysSeq) {
			
			dealLockRepository.deleteByTrxOrPbOrDistSysSeq(sysSeq);
		
		}
	//For Manual Locking 
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel releaseLock(DAAdealRequestModel model, EnumDealType pvenumDealType) {
		//get previous status of deals 
		String tempDealTypeCode="";
		
		if (pvenumDealType.equals(EnumDealType.T)) {
			tableID = EnmSysTable.TRANSACTION;
			tempDealTypeCode="T";
		}
		else if(pvenumDealType.equals(EnumDealType.PB)){
			tableID = EnmSysTable.PARTICIPATION;
			tempDealTypeCode="PB";
		}
		else if(pvenumDealType.equals(EnumDealType.D)){
			tableID = EnmSysTable.DISTRIBUTION;
			tempDealTypeCode="D";
		}
		
		taskID = EnmSysTask.UNLOCK_MANUAL_LOCK_DEAL;
		EnmSysStatus enmNextStatus = EnmSysStatus.UnLocked;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		dealLockRepository.deleteByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"), model.getIntData().get("lockId"));
		
		createTransLog(model.getLongData().get("sysSeq"),tempDealTypeCode,taskID, EnmSysStatus.UnLocked);
		
		
		return model;
	}
	// return DeatilDto 
	//--> Deal Controller
	public DealLockDetailDto getDealLockDetailDto(Long sysSeq) {
		
		return dealLockRepository.getDealLockByTrxOrPbOrDistSysSeq(sysSeq, GetCurrentUserID());
		
	}
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void releaseAllLocks(Long dlSysSeq)
	{
		System.out.println(GetCurrentUserID());
		dealLockRepository.releaseAllLocks(GetCurrentUserID(), EnumDealLock.AUTO_LOCK.getDealLockId(),dlSysSeq);
	}
	// call from dealock controller
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void releaseAutoAndParentLocks()
	{
	//	AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		System.out.println(GetCurrentUserID());
		dealLockRepository.releaseAutoAndParentLocks(GetCurrentUserID());
	}
	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}
	private String GetCurrentUserID() {

		// For calls from postman a default currentUserID is set - sgd. This is for
		// development purpose only.
		String currentUserID = "TAB";
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		// Check to confirm, if the user principle is (actually) authenticated or not
		if (!(auth instanceof AnonymousAuthenticationToken)) {
			currentUserID = auth.getName();
		}
		return currentUserID;

	}
	private long getSysSeq(DealLockModel modelObject) {
		return modelObject.getSysSeq();
	}
	
	//Methods for Process
//	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	public Integer getDealLockCountForProcess() {

		
		return dealLockRepository.getDealLockCountForProcess();

	}
	
	@Transactional(propagation = Propagation.SUPPORTS , isolation = Isolation.READ_COMMITTED)
	public Integer deleteLockDealsByProcess()
	{
		return dealLockRepository.deleteLockDealsByProcess();
	}
	
	
	
	
	
}
