package com.corrtec.corrrisk.dealaction.distribution;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailModel;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailRepository;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.dealaction.DealCommon;
import com.corrtec.corrrisk.dealaction.partbought.DealActionPartBought;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.dealaction.transactionamendment.DealActionTransAmend;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionRepository;


@Service
public class DealActionTransDistribution{
	private List<wfDealActionDetailModel> lstwfDealActionDetailModel;
	
	private DealActionCtryTransDistribution dealActionCtryTransDistribution;
	private DealActionCustTransDistribution dealActionCustTransDistribution;
	private DealActionAgrTransDistribution dealActionAgrTransDistribution;
	private DealActionTrans dealActionTrans;
	private DealActionTransAmend dealActionTransAmend;
	private DealActionPartBought dealActionPartBought;
	private wfDealActionDetailService wfdealActionDetailService;
	private DistributionRepository distRepository;
	private DealCommon dealCommon;
	 
	
	
	@Autowired
	public DealActionTransDistribution(DealActionCtryTransDistribution dealActionCtryTransDistribution,
									DealActionCustTransDistribution dealActionCustTransDistribution,
									DealActionAgrTransDistribution dealActionAgrTransDistribution,
									DealActionTrans dealActionTrans,
									DealActionPartBought dealActionPartBought,
									wfDealActionDetailService wfdealActionDetailService,
									DistributionRepository distRepository, 
									DealCommon dealCommon,
									DealActionTransAmend dealActionTransAmend)
	{
		this.dealActionCtryTransDistribution = dealActionCtryTransDistribution;
		this.dealActionCustTransDistribution = dealActionCustTransDistribution;
		this.dealActionAgrTransDistribution = dealActionAgrTransDistribution;
		this.wfdealActionDetailService = wfdealActionDetailService;
		this.dealActionTrans = dealActionTrans;
		this.dealActionPartBought = dealActionPartBought;
		this.distRepository = distRepository;
		this.dealCommon = dealCommon;
		this.dealActionTransAmend = dealActionTransAmend;
	}
	

	public boolean submit(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		//System.out.println("Inside transaction dealaction");
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean resubmit(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean decline(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean rebound(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean unbound(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean rollback(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean approve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);
		
		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean pullback(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean book(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean cancel(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean paid(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean reserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean unreserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean reboundWithReserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean unboundWithUnReserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean blockUnBlockDeal(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);
		
		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean delete(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,long pvlPrntDealSysSeq , int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq,pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	private void callParentAction(long pvlDealSysSeq, EnumDealType pveDealType,long pvlLegalEntitySysSeq  ,long pvlPrntDealSysSeq,
			int pvlversion, long pvlStatusFrom, long pvlStatusto) {
		//System.out.println("inside dist callParentAction Step 1");
		for (int i = 0; i < lstwfDealActionDetailModel.size(); i++) {
			if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.D.getDealTypeSysSeq()) 
			{
				//System.out.println("inside dist Execute WorkFlow LAST Step");
				EnumDealActionPerformed actionPrfm = EnumDealActionPerformed
						.fromValue(lstwfDealActionDetailModel.get(i).getActionPerfOnLmt());
				EnumSysDealAction actionCode = EnumSysDealAction
						.fromValue(lstwfDealActionDetailModel.get(i).getActionCode());
				
				//System.out.println("Before execute workflow Ctry");
				dealActionCtryTransDistribution.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
				//System.out.println("Before execute workflow Cust");
				dealActionCustTransDistribution.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
				//System.out.println("Before execute workflow AGR");
				dealActionAgrTransDistribution.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);

			} 
			else 
			{
				List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();
				
				for (; i < lstwfDealActionDetailModel.size(); i++) {

					if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.D.getDealTypeSysSeq())
						break;

					lstTmpWfDealActionDetailModel.add(lstwfDealActionDetailModel.get(i));
				}
				//System.out.println("Calling child Action From DIST");
				callChildAction(pvlDealSysSeq, pveDealType,pvlPrntDealSysSeq, pvlLegalEntitySysSeq, lstTmpWfDealActionDetailModel);
				i--;
				lstTmpWfDealActionDetailModel = null;
			}
		}

	}


	public void  callChildAction(long pvlDealSysSeq,EnumDealType pveDealType,long pvlPrntDealSysSeq,long pvlLegalEntitySysSeq,List<wfDealActionDetailModel> lstwfDealActionDetailModel)
	{
		//System.out.println("Inside CallChidAction Dist");
		 for (int i =0 ; i <  lstwfDealActionDetailModel.size(); i++) {
			
		 	wfDealActionDetailModel wfdealActionDetailModel = lstwfDealActionDetailModel.get(i);
			
		 	switch((int)lstwfDealActionDetailModel.get(i).getDlType())
		 	{
		 		case ConstDealType.T:
		 			//System.out.println("Inside CallChidAction Dist. Calling Trans ExecuteChildAction loop ID " + i);
		 			List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();
		 			for(;i < lstwfDealActionDetailModel.size() ;i++ )
		 			{
		 				if(lstwfDealActionDetailModel.get(i).getDlType() != EnumDealType.T.getDealTypeSysSeq())
		 					break;
		 				lstTmpWfDealActionDetailModel.add(lstwfDealActionDetailModel.get(i));
		 			}
		 			//System.out.println("SHD_A: Inside DistCallChildAction pvlPrntDealSysSeq = " + pvlPrntDealSysSeq);
		 			dealActionTrans.executeChildAction(pvlPrntDealSysSeq,EnumDealType.T,  pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq, lstTmpWfDealActionDetailModel);
		 			i--;
		 			lstTmpWfDealActionDetailModel = null;
		 			break;
					
		 		case ConstDealType.PB:

		 			List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel1 = new ArrayList<wfDealActionDetailModel>();
		 			for(; i < lstwfDealActionDetailModel.size() ;i++ )
		 			{
		 				if(lstwfDealActionDetailModel.get(i).getDlType() != EnumDealType.PB.getDealTypeSysSeq())
		 					break;
		 				lstTmpWfDealActionDetailModel1.add(lstwfDealActionDetailModel.get(i));
		 			}
		 			dealActionPartBought.executeChildAction(pvlPrntDealSysSeq,EnumDealType.PB,pvlDealSysSeq,pveDealType, pvlLegalEntitySysSeq, lstTmpWfDealActionDetailModel1);
		 			i--;
		 			lstTmpWfDealActionDetailModel1 = null;
		 			break;
		 			
		 			
		 		case ConstDealType.TA:
		 			//System.out.println("Inside CallChidAction Dist. Calling TransAmend ExecuteChildAction loop ID " + i);
		 			List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel2 = new ArrayList<wfDealActionDetailModel>();
		 			for(; i < lstwfDealActionDetailModel.size() ;i++ )
		 			{
		 				if(lstwfDealActionDetailModel.get(i).getDlType() != EnumDealType.TA.getDealTypeSysSeq())
		 					break;
		 				lstTmpWfDealActionDetailModel2.add(lstwfDealActionDetailModel.get(i));
		 			}
		 			
		 			//0System.out.println("SHD_A: dealAction Count for TA " + lstTmpWfDealActionDetailModel2.size());
		 			dealActionTransAmend.executeChildAction(pvlPrntDealSysSeq,EnumDealType.TA,pvlDealSysSeq,pveDealType, pvlLegalEntitySysSeq, lstTmpWfDealActionDetailModel2);
		 			i--;
		 			lstTmpWfDealActionDetailModel2 = null;
		 			
		 			
		 			
		 			break;
		 			
		 			
		 			
		 	}
		 }
	
	}


	public void getActionList(long pvlDealSysSeq,EnumDealType pveDealType,long pvlLegalEntitySysSeq, long pvlStatusFrom,long pvlStatusto)
	{

		this.lstwfDealActionDetailModel = dealCommon.GetDealActionDetailList(pvlStatusFrom , pvlStatusto,pveDealType.getDealTypeSysSeq());
//		lstwfDealActionDetailModel.forEach(t->{ 
//		System.out.println("DealActionSysSeq " +t.getSysSeq() + " dealactionsysseq " +t.getDealActionSysSeq() + " dealtype" + t.getDlType() + " action code  " + t.getActionCode()  + " performed on " + t.getActionPerfOnLmt() + " action sequence "+ t.getActionSequence() );
//		});
	}
	
	
	public void  executeChildAction(long pvlDealSysSeq,EnumDealType pveDealType,long pvlLegalEntitySysSeq,List<wfDealActionDetailModel> lstWfDealActionDetailModel)
	{
		
		//get details of dist and execute workflow;
		
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long distSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV)
	{
		Optional<DistributionModel> distModel =  distRepository.findById(distSysSeq);
		
		distModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));
		
		dealActionCtryTransDistribution.updatePaymentExposures( distSysSeq,  reduceByAmt,reduceByAmtCV,distModel.get().getDistType() );
		
		dealActionCustTransDistribution.updatePaymentExposures( distSysSeq,  reduceByAmt,reduceByAmtCV,distModel.get().getDistType() );
	}
	
	
}
