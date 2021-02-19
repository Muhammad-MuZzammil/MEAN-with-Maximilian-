package com.corrtec.corrrisk.common.excessapprovalrequest;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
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
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestModel;
import com.corrtec.corrrisk.common.translog.TransLogService;

/**
 * @author Natesh Kumar
 *
 */
@Service
public class ExcessApprovalRequestService {


	private ExcessApprovalRequestRepository  excessApprovalReqRepository;
	
	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;
	private TransLogService transLogger;
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	private CommonRollBack commonRollBack;

	@Autowired
	private Environment env;
	
	
	@Autowired
	public ExcessApprovalRequestService(ExcessApprovalRequestRepository  excessApprovalReqRepository,TransLogService transLogger,CommonRollBack commonRollBack) {
		
		this.excessApprovalReqRepository = excessApprovalReqRepository;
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
	private void createTransLog(long sysSeq, String trxType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		
		int iDealType = -1; 
		
		if (trxType.equals("T")) {
			iDealType = ConstDealType.T; }
		else if (trxType.equals("PB")) {
			iDealType = ConstDealType.PB; }
		else if (trxType.equals("D")) {
			iDealType = ConstDealType.D; }
		//TODO: FOR AMENDMENT - ADD MORE DEAL TYPES HERE
		
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, iDealType);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public ExcessApprovalRequestDto getDetail(long id) {
		
		taskID = EnmSysTask.VIEW;
		
		ExcessApprovalRequestDto excessApprovalRequestDto;

		excessApprovalRequestDto= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(id);		
		
		return excessApprovalRequestDto;
	}
	

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public ExcessApprovalRequestModel add(ExcessApprovalRequestModel objModel) {
		
		ExcessApprovalRequestModel retModel= excessApprovalReqRepository.save(objModel);
		return retModel;
	}
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public ExcessApprovalRequestModel addExcessApproval(ExcessApprovalRequestModel objModel,String pvenumDealType) {

		ExcessApprovalRequestModel excessAppModel1 =null;
	
		
		
		EnmSysStatus enmNextStatus;
		if (pvenumDealType.equals("T")) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals("PB")){
			tableID = EnmSysTable.PARTICIPATION;
		}
		taskID = EnmSysTask.SUBMIT_EXCESS_APPROVAL_REQUEST;

		enmNextStatus= EnmSysStatus.Excess_Approval_Required;
		// TODO: Authorization to be added later (after SysTable and SysTask Entries
				// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
	
		ExcessApprovalRequestModel excessAppModel = null;
		objModel.setStatus(enmNextStatus.getStatusIdInt());
		//if excess request type either country or customer 
		
		System.out.println(">>>>>>>>>>>>>>>Add Value");
		System.out.println(objModel.getExcessRqstType());
		
		if (objModel.getExcessRqstType()==2 || objModel.getExcessRqstType()==3) {
			System.out.println(">>>>>>>>>>>>>>>In If");
			excessAppModel = excessApprovalReqRepository.save(objModel);
		}
		else {
			System.out.println(">>>>> In ELSE");
			objModel.setExcessFor(1020);
			excessAppModel1= clone (objModel);
			excessAppModel1.setStatus(enmNextStatus.getStatusIdInt());
			excessApprovalReqRepository.save(excessAppModel1);
			objModel.setExcessFor(1010);
			excessAppModel = excessApprovalReqRepository.save(objModel);
		}
		
		
		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(excessAppModel);
		
		//If deal Type is Transaction
		 if (pvenumDealType.equals("T")) {
		     System.out.println(">>> In Transaction Deal Dist");
		     
		 //    excessApprovalReqRepository.updateStatusOfTrx(excessAppModel.getTrxSysSeq(),(int)enmNextStatus.getStatusId());
		     excessApprovalReqRepository.updateSecStatusOfTrx(excessAppModel.getTrxSysSeq(), enmNextStatus.getStatusId());
		     createTransLog(excessAppModel.getTrxSysSeq(),pvenumDealType, EnmSysStatus.Excess_Approval_Required);
		 }
		 // If deal type is PartBought 
		 else if (pvenumDealType.equals("PB")) {
		    	
			/// excessApprovalReqRepository.updateStatusOfPb(excessAppModel.getTrxPbSysSeq(),(int)enmNextStatus.getStatusId());
			 excessApprovalReqRepository.updateSecStatusOfPb(excessAppModel.getTrxPbSysSeq(), enmNextStatus.getStatusId());  	
			 createTransLog(excessAppModel.getTrxPbSysSeq(),pvenumDealType, EnmSysStatus.Excess_Approval_Required);
		 }

		
		 appLogger.info("Excess Approval Request Record has been added successfully.");
		return excessAppModel;
	}
	

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public DAAdealRequestModel PullbackExcessApproval(DAAdealRequestModel model,EnumDealType pvenumDealType)
	{
		
	    Long[] values = commonRollBack.rollBackWork(model.getLongData().get("sysSeq"),model.getLongData().get("secStatus"));
	    Long rollbackto = values[0];
	    
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		if (pvenumDealType.equals(EnumDealType.T)) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB)){
			tableID = EnmSysTable.PARTICIPATION;
		}
		taskID = EnmSysTask.PULLBACK_EXCESS_APPROVAL_REQUEST;
					
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		//ExcessApprovalRequestDto excessApprovalRequest =null;
		
		if (pvenumDealType.equals(EnumDealType.T)) {
		     System.out.println(">>> In Transaction Deal Dist");
		     System.out.println(rollbackto);
		  //   excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
			
			  //update status and sec status of TRX 
		     excessApprovalReqRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),rollbackto);			
		    // excessApprovalReqRepository.updateStatusOfTrx(model.getLongData().get("sysSeq"), (int)rollbackto.intValue());
			    
		    }
		    else if (pvenumDealType.equals(EnumDealType.PB)) {
		    	 System.out.println(">>> In PartBought Deal Dist");
		    //	 excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
		    	excessApprovalReqRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),rollbackto);
		    	//excessApprovalReqRepository.updateStatusOfPb(model.getLongData().get("sysSeq"), (int)rollbackto.intValue());
		    }
			excessApprovalReqRepository.deleteByTrxSysSeqORPbSysSeq(model.getLongData().get("sysSeq"));
	
		    createTransLog(model.getLongData().get("sysSeq"),pvenumDealType.toString(), EnmSysStatus.Pulled_Back);
			taskID = null;
			
			appLogger.info("Pullback Excess Approval Required Successfully");
			return model;
		}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel DeclineExcessApproval(DAAdealRequestModel model, EnumDealType pvenumDealType) {
		
		if (pvenumDealType.equals(EnumDealType.T)) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB)){
			tableID = EnmSysTable.PARTICIPATION;
		}
		
		taskID = EnmSysTask.DECLINE_EXCESS_APPROVAL_REQUEST;
		EnmSysStatus enmNextStatus = EnmSysStatus.Excess_Decline;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
//		if (tableID != EnmSysTable.NONE) 
//		{
//			if (model.getLongData().get("secStatus") == EnmSysStatus.Excess_First_Decline.getStatusId())
//				enmNextStatus = EnmSysStatus.Excess_Decline;
//			else
//				enmNextStatus = EnmSysStatus.Excess_First_Decline;
//		}
		//ExcessApprovalRequestDto excessApprovalRequest =null;
		if (pvenumDealType.equals(EnumDealType.T)) {
		     System.out.println(">>> In Transaction Deal Dist");
		    
		   //  excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
			
			  //update status and sec status of TRX 
		     excessApprovalReqRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());			
		 //    excessApprovalReqRepository.updateStatusOfTrx(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
			    
		    }
		    else if (pvenumDealType.equals(EnumDealType.PB)) {
		    	 System.out.println(">>> In PartBought Deal Dist");
		    	// excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
		    	excessApprovalReqRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());
		    	//excessApprovalReqRepository.updateStatusOfPb(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
		    } 
			excessApprovalReqRepository.deleteByTrxSysSeqORPbSysSeq(model.getLongData().get("sysSeq"));
	
		    createTransLog(model.getLongData().get("sysSeq"),pvenumDealType.toString(), enmNextStatus);
			taskID = null;
			
			appLogger.info("Decline Excess Approval Required Successfully");
			return model;
		
		
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel ApproveExcessApproval(DAAdealRequestModel model, EnumDealType pvenumDealType) {
		
		if (pvenumDealType.equals(EnumDealType.T)) {
			tableID = EnmSysTable.TRANSACTION;
		}
		else if(pvenumDealType.equals(EnumDealType.PB)){
			tableID = EnmSysTable.PARTICIPATION;
		}
		
		taskID = EnmSysTask.APPROVE_EXCESS_APPROVAL_REQUEST;
		
		EnmSysStatus enmNextStatus = EnmSysStatus.Excess_Approved;
		//AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		System.out.println("in Service >>>>>>>>>>>>>>");
		///Status of Excess Approve Record
		ExcessApprovalRequestDto excessApprovalRequestDto =excessApprovalReqRepository.getExcessApprovalRequestByExcessFor(model.getLongData().get("sysSeq"),model.getIntData().get("excessFor"));
		ExcessApprovalRequestDto excessApprovalRequest =null;
		System.out.println(">>> In Fun");
	
		excessApprovalReqRepository.updateStatusOfExcessRequest(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt(), model.getIntData().get("excessFor"));
																																			
																																									
		if (excessApprovalRequestDto.getExcessRqstType()==2 ||excessApprovalRequestDto.getExcessRqstType()==3) {
		 //deleterecord
		 excessApprovalReqRepository.deleteByTrxSysSeqORPbSysSeq(model.getLongData().get("sysSeq"));
		 //Trans status change in every case
		 
			if (pvenumDealType.equals(EnumDealType.T)) {
			     System.out.println(">>> In Transaction Deal Dist");
			    System.out.println(model.getLongData().get("sysSeq"));
			    
			     excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
				
				  //update status and sec status of TRX 
			     excessApprovalReqRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());			
			//     excessApprovalReqRepository.updateStatusOfTrx(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
				    
			    }
			    else if (pvenumDealType.equals(EnumDealType.PB)) {
			    	 System.out.println(">>> In PartBought Deal Dist");
			    	 excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
			    	excessApprovalReqRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());
			//    excessApprovalReqRepository.updateStatusOfPb(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
			    }
				
			 
	   }
	 else {
		 // comprehensive
	 System.out.println(">>>>In else ");
		if(excessApprovalReqRepository.existsRecord(model.getLongData().get("sysSeq"),1020,enmNextStatus.getStatusIdInt())&& 
		excessApprovalReqRepository.existsRecord(model.getLongData().get("sysSeq"),1010,enmNextStatus.getStatusIdInt())
	   ){
		
			
			System.out.println(">>>>>> In exist If ");
			excessApprovalReqRepository.deleteByTrxSysSeqORPbSysSeq(model.getLongData().get("sysSeq"));
			
			//Trans status change
			if (pvenumDealType.equals(EnumDealType.T)) {
			     System.out.println(">>> In Transaction Deal Dist");
			    System.out.println(model.getLongData().get("sysSeq"));
			    
			     excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
				
				  //update status and sec status of TRX 
			     excessApprovalReqRepository.updateSecStatusOfTrx(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());			
			  //  excessApprovalReqRepository.updateStatusOfTrx(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
				    
			    }
			    else if (pvenumDealType.equals(EnumDealType.PB)) {
			    	 System.out.println(">>> In PartBought Deal Dist");
			    	 excessApprovalRequest= excessApprovalReqRepository.getExcessApprovalRequestByTrxOrPbOrDistSysSeq(model.getLongData().get("sysSeq"));
			    	excessApprovalReqRepository.updateSecStatusOfPb(model.getLongData().get("sysSeq"),enmNextStatus.getStatusId());
			    //	excessApprovalReqRepository.updateStatusOfPb(model.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
			    }
				
			
		}
	 }
		//		if (tableID != EnmSysTable.NONE) 
//		{
//			if (model.getLongData().get("secStatus") == EnmSysStatus.Excess_First_Approved.getStatusId())
//				enmNextStatus = EnmSysStatus.Excess_Approved;
//			else
//				enmNextStatus = EnmSysStatus.Excess_First_Approved;
//		}
		
		
		   createTransLog(model.getLongData().get("sysSeq"),pvenumDealType.toString(), enmNextStatus);
			taskID = null;
			
			appLogger.info("Approve Excess Approval Required Successfully");
			return model;
		
		
	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}
	
	private long getSysSeq(ExcessApprovalRequestModel modelObject) {
			return modelObject.getSysSeq();
		}
	
public ExcessApprovalRequestModel clone (ExcessApprovalRequestModel excessReqModel) {
	return excessReqModel.clone();
}
}
