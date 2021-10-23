package com.corrtec.corrrisk.common.dealdistributionrequest;


import java.util.Arrays;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto;

/**
 * @author Natesh Kumar
 *
 */
@Service
public class DlDistRequestService  {

	private DlDistRequestRepository dlDistRequestRepository;
	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;
	private TransLogService transLogger;
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	private CommonRollBack commonRollBack;

	@Autowired
	private Environment env;
	
	@Autowired
	public DlDistRequestService(DlDistRequestRepository dlDistRequestRepository,TransLogService transLogger,CommonRollBack commonRollBack) {
		
		this.dlDistRequestRepository = dlDistRequestRepository;
		this.transLogger= transLogger;
		this.commonRollBack = commonRollBack;
		
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DlDistRequestDetailDto getDetail(long id) {

		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		DlDistRequestDetailDto dldistReqDetailDto = dlDistRequestRepository.getDlDistRequestByDealSysSeq(id);
		//dldistReqModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return dldistReqDetailDto;
	}
	/**
	 * This method adds trans log entries for operations records. (Transaction)
	 * 
	 * @param sysSeq   Transaction's numeric system sequence number.
	 * @param trxType  Always T here
	 * @param statusID Current status of the parent deal (Transaction)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long sysSeq, Long pvenumDealType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		int iDealType = -1; 
		
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())){
			iDealType = ConstDealType.T; }
		else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			iDealType = ConstDealType.PB; }
		else if (pvenumDealType.equals(EnumDealType.D.getDealTypeSysSeq())){
			iDealType = ConstDealType.D; }
		else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())){
			iDealType = ConstDealType.TA; }
		else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())){
			iDealType = ConstDealType.PBA; }
		
		//TODO: FOR AMENDMENT - ADD MORE DEAL TYPES HERE
		
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, iDealType);

	}
	
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DlDistRequestModel add(DlDistRequestModel objModel, Long pvenumDealType) {

		System.out.println(">>>Deal Type :"+pvenumDealType);
		EnmSysStatus enmNextStatus = EnmSysStatus.Distribution_Recommended;
		
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())){
			tableID = EnmSysTable.TRANSACTION;
		}
		else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION;
		}
		else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())){
			tableID = EnmSysTable.TRANSACTION_AMEND;
		}
		else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION_AMEND;
		}
		taskID = EnmSysTask.SUBMIT_DIST_REQUEST;
		
		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		DlDistRequestModel modelObject = dlDistRequestRepository.save(objModel);
	
		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(modelObject);
			
		if (modelObject.getRqstType()==1){
			enmNextStatus= EnmSysStatus.Distribution_Required;
		}
		else  if (modelObject.getRqstType()==0){   
			enmNextStatus= EnmSysStatus.Distribution_Recommended;
		}
		    
		//If deal Type is Transaction
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())){
			dlDistRequestRepository.updateSecStatusOfTrx(modelObject.getTrxSysSeq(),enmNextStatus.getStatusId());
			createTransLog(modelObject.getTrxSysSeq(),pvenumDealType, EnmSysStatus.Entered);
		}
		else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			dlDistRequestRepository.updateSecStatusOfPb(modelObject.getTrxPbSysSeq(),enmNextStatus.getStatusId());
			createTransLog(modelObject.getTrxPbSysSeq(),pvenumDealType, EnmSysStatus.Entered);
		}	
		else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())){
			dlDistRequestRepository.updateSecStatusOfPbAmd(modelObject.getTrxPbAmdSysSeq(),enmNextStatus.getStatusId());
			createTransLog(modelObject.getTrxPbAmdSysSeq(),pvenumDealType, EnmSysStatus.Entered);
		}
		else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())){
			dlDistRequestRepository.updateSecStatusOfTA(modelObject.getTrxAmdSysSeq(),enmNextStatus.getStatusId());
			createTransLog(modelObject.getTrxAmdSysSeq(),pvenumDealType, EnmSysStatus.Entered);
		}
		
		
		appLogger.info("Deal Distribution Request  Record has been added successfully.");
		return modelObject;
	}
	

	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public DAAdealRequestModel PullbackDealDistRequest(DAAdealRequestModel model,Long pvenumDealType)
	{
		
		Long[] values = commonRollBack.rollBackWork(model.getLongData().get("sysSeq"),model.getLongData().get("secStatus"));
	    Long rollbackto = values[0];
	    
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())){
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION;
		}
		else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())){
			tableID = EnmSysTable.TRANSACTION_AMEND;
		}
		else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION_AMEND;
		}
		taskID = EnmSysTask.PULLBACK_DIST_REQUEST;
					
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
	    DlDistRequestDetailDto dlDistRequestDto=null;
	    
	    dlDistRequestDto= dlDistRequestRepository.getDlDistRequestByDealSysSeq(model.getLongData().get("sysSeq"));

	    if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
		  //update status and sec status of TRX 
		   dlDistRequestRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),rollbackto);			
	    }
	    else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())) {
	    	dlDistRequestRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())) {
	    	//update status and sec status of TRX 
	    	dlDistRequestRepository.updateSecStatusOfTA(model.getLongData().get("sysSeq"),rollbackto);			
		}
	    else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())) {
	    	dlDistRequestRepository.updateSecStatusOfPbAmd(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    dlDistRequestRepository.deleteById(dlDistRequestDto.getSysSeq());
	
	    createTransLog(model.getLongData().get("sysSeq"),pvenumDealType, EnmSysStatus.Pulled_Back);
		taskID = null;
		
		appLogger.info("Pullback Deal distribution required successfully");
		return model;
	 }
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public DAAdealRequestModel RejectDealDistRequest(DAAdealRequestModel model,Long pvenumDealType)
	{
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		Long[] values = commonRollBack.rollBackWork(model.getLongData().get("sysSeq"),model.getLongData().get("secStatus"));
	    Long rollbackto = values[0];
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION;
		}
		taskID = EnmSysTask.REJECT_DIST_REQUEST;
					
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
	    DlDistRequestDetailDto dlDistRequestDto=null;
	    
	    dlDistRequestDto= dlDistRequestRepository.getDlDistRequestByDealSysSeq(model.getLongData().get("sysSeq"));
	    if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
	      //update status and sec status of TRX 
		   dlDistRequestRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),rollbackto);			
	    }
	    else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())) {
	    	//update Status and Sec Status of Partbought
	    	dlDistRequestRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())) {
	      //update status and sec status of TRX 
		   dlDistRequestRepository.updateSecStatusOfTA(model.getLongData().get("sysSeq"),rollbackto);			
		}
	    else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())) {
	    	//update Status and Sec Status of Partbought
	    	dlDistRequestRepository.updateSecStatusOfPbAmd(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    
	    dlDistRequestRepository.deleteById(dlDistRequestDto.getSysSeq());
	    createTransLog(model.getLongData().get("sysSeq"),pvenumDealType, EnmSysStatus.Pulled_Back);
		taskID = null;
		
		appLogger.info("Rejected deal  dist Required successfully");
	 return model;
	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public DAAdealRequestModel ReleaseDealDistRequest(DAAdealRequestModel model,Long pvenumDealType)
	{
		Long[] values = commonRollBack.rollBackWork(model.getLongData().get("sysSeq"),model.getLongData().get("secStatus"));
	    Long rollbackto = values[0];
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())){
			tableID = EnmSysTable.PARTICIPATION;
		}
		taskID = EnmSysTask.RELEASE_DIST_REQUEST;
					
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
	    DlDistRequestDetailDto dlDistRequestDto=null;
	    
	    dlDistRequestDto= dlDistRequestRepository.getDlDistRequestByDealSysSeq(model.getLongData().get("sysSeq"));
	      
	    if (pvenumDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
	      if(dlDistRequestDto.getIsCmptd() == 0 && dlDistRequestDto.getRqstType() != 0)
	      {
	    	  throw new CorrCustomException("transaction.vldReleaseDistRequest", null);
	      }
	    //update status and sec status of TRX 
		   dlDistRequestRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),rollbackto);			
	    }
	    else if (pvenumDealType.equals(EnumDealType.PB.getDealTypeSysSeq())) {
	    	 if(dlDistRequestDto.getIsCmptd() == 0 && dlDistRequestDto.getRqstType() != 0)
		      {
	    		 throw new CorrCustomException("partBought.vldReleaseDistRequest", null);
		      }
	    	//update Status and Sec Status of Partbought
		    dlDistRequestRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    else if (pvenumDealType.equals(EnumDealType.TA.getDealTypeSysSeq())) {
		      if(dlDistRequestDto.getIsCmptd() == 0 && dlDistRequestDto.getRqstType() != 0)
		      {
		    	  throw new CorrCustomException("transaction.vldReleaseDistRequest", null);
		      }
		    //update status and sec status of TRX 
			   dlDistRequestRepository.updateSecStatusOfTA(model.getLongData().get("sysSeq"),rollbackto);			
	    }
	    else if (pvenumDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())) {
	    	 if(dlDistRequestDto.getIsCmptd() == 0 && dlDistRequestDto.getRqstType() != 0)
		      {
	    		 throw new CorrCustomException("partBought.vldReleaseDistRequest", null);
		      }
	    	//update Status and Sec Status of Partbought
		    dlDistRequestRepository.updateSecStatusOfPbAmd(model.getLongData().get("sysSeq"),rollbackto);
	    }
	    
	    dlDistRequestRepository.deleteById(dlDistRequestDto.getSysSeq());
	    createTransLog(model.getLongData().get("sysSeq"),pvenumDealType, EnmSysStatus.Pulled_Back);
		taskID = null;

		appLogger.info("Release Deal Distribution Request successfully");
		return model;
	 }
	// This function is used in case of cancel,matured deal 
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void releaseDlDistReqstWithoutChangeStatusOfDeal(Long pvlSysSeq) {
	 
		DlDistRequestDetailDto dlDistRequestDto= dlDistRequestRepository.getDlDistRequestByDealSysSeq(pvlSysSeq);
		if (dlDistRequestDto!=null) {
			dlDistRequestRepository.deleteById(dlDistRequestDto.getSysSeq());	
		}
	}
	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	private long getSysSeq(DlDistRequestModel modelObject) {
			return modelObject.getSysSeq();
		}
	
}
