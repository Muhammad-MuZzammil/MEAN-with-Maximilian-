package com.corrtec.corrrisk.dealaction.transactionamendment;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailModel;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService;

import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.dealaction.DealCommon;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;
import com.corrtec.corrrisk.transactionamendment.blockexposure.BlockTransAmendExposure;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureRepository;

@Service
public class DealActionTransAmend {

	private List<wfDealActionDetailModel> lstwfDealActionDetailModel;

	private DealActionCtryTransAmend dealActionCtryTransAmend;
	private DealActionCustTransAmend dealActionCustTransAmend;
	private DealActionPFTransAmend dealActionPFTransAmend;
	private wfDealActionDetailService wfdealActionDetailService;

	private DistributionRepository distributionRepository;
	private TransactionAmendmentRepository transactionAmendmentRepository;
	private DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository;
	private DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository;
	private DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository;
	private BlockTransAmendExposure blockTransAmendExposure;
	private DealCommon dealCommon;
	private StatusModePolicyService statusModePolicyService;

	@Autowired
	public DealActionTransAmend(DealActionCtryTransAmend dealActionCtryTransAmend, DealActionCustTransAmend dealActionCustTransAmend,
			wfDealActionDetailService wfdealActionDetailService,
			DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository,
			DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository, BlockTransAmendExposure blockTransAmendExposure,
			DistributionRepository distributionRepository, TransactionAmendmentRepository transactionAmendmentRepository
			,DealActionPFTransAmend dealActionPFTransAmend,DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository, 
			DealCommon dealCommon,StatusModePolicyService statusModePolicyService) {
		
		this.dealActionCtryTransAmend = dealActionCtryTransAmend;
		this.dealActionCustTransAmend = dealActionCustTransAmend;
		this.wfdealActionDetailService = wfdealActionDetailService;
		this.distributionRepository = distributionRepository;
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository;
		this.daaTransAmendCtryExposureRepository = daaTransAmendCtryExposureRepository;
		this.blockTransAmendExposure = blockTransAmendExposure;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.dealActionPFTransAmend = dealActionPFTransAmend;
		this.daaTransAmendPfExposureRepository = daaTransAmendPfExposureRepository;
		this.dealCommon = dealCommon;
		this.statusModePolicyService = statusModePolicyService;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public boolean doDealAction(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		//System.out.println("INside do Action");
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}


	private void callParentAction(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			int pvlversion, long pvlStatusFrom, long pvlStatusto) {
		
		for (int i = 0; i < lstwfDealActionDetailModel.size(); i++) {

			if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.TA.getDealTypeSysSeq()) {
				EnumDealActionPerformed actionPrfm = EnumDealActionPerformed
						.fromValue(lstwfDealActionDetailModel.get(i).getActionPerfOnLmt());
				EnumSysDealAction actionCode = EnumSysDealAction
						.fromValue(lstwfDealActionDetailModel.get(i).getActionCode());

				dealActionCtryTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionCustTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				
				dealActionPFTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);

			} else {
				List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();

				for (; i < lstwfDealActionDetailModel.size(); i++) {
					if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.TA.getDealTypeSysSeq())
						break;
					lstTmpWfDealActionDetailModel.add(lstwfDealActionDetailModel.get(i));

				}
				i--;
				lstTmpWfDealActionDetailModel = null;
			}
		}

	}

	public void getActionList(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			long pvlStatusFrom, long pvlStatusTo) {
		//System.out.println("status from " + pvlStatusFrom + " status to " + pvlStatusTo + " dealsysseq " + pvlDealSysSeq  + " deal type " + pveDealType );
		this.lstwfDealActionDetailModel = dealCommon.GetDealActionDetailList(pvlStatusFrom,pvlStatusTo, pveDealType.getDealTypeSysSeq());
		//System.out.println("rows found " + lstwfDealActionDetailModel.size());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void executeChildAction(long pvlPrntTransDealSysSeq, EnumDealType pveDealType,long pvlChildDealSysSeq , EnumDealType pveChildDealType,long pvlLegalEntitySysSeq,
			List<wfDealActionDetailModel> lstWfDealActionDetailModel) {

		DistInfoDto distInfo = null;
		if(pveChildDealType.getDealTypeSysSeq() ==  EnumDealType.D.getDealTypeSysSeq())
		{
		  distInfo = distributionRepository.findDistInfoDtoById(pvlChildDealSysSeq);
		}
		//System.out.println("SHD_A: Inside ExecuteChildAction"); 
		
		if (distInfo.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() || distInfo.getParentDealType() == EnumDealType.TA.getDealTypeSysSeq()) 
		{
			
			List<Long> lstUnMergedAmend =   transactionAmendmentRepository.getUnMergedAmendlistByPrntSysSeq(pvlPrntTransDealSysSeq);
			//System.out.println("SHD_A: amendcount ");
			//System.out.println("SHD_A: count " + lstUnMergedAmend.size() );

			for (int i = 0; i < lstWfDealActionDetailModel.size(); i++) {
				//System.out.println("SHD_A: inside wfloop.LastActionCode " + lstWfDealActionDetailModel.get(i).getActionCode() + " ActopmPerformedon " +  lstWfDealActionDetailModel.get(i).getActionPerfOnLmt() + " actionsequence " + lstWfDealActionDetailModel.get(i).getActionSequence());
				for (int unMergDealCount = 0 ; lstUnMergedAmend.size() > unMergDealCount  ; unMergDealCount++) {
					
					//System.out.println("SHD_A: DealSYsSeq = " +  lstUnMergedAmend.get(unMergDealCount));
					Long pvlDealSysSeq = lstUnMergedAmend.get(unMergDealCount);
				
					//System.out.println("SHD_A: AmendsysSeq " + pvlDealSysSeq);
					
					distInfo.setParentDealType(EnumDealType.TA.getDealTypeSysSeq());
					distInfo.setParentDealSysSeq(pvlDealSysSeq);
				
				long lactionCode = lstWfDealActionDetailModel.get(i).getActionCode();
				long lactionPermOnLmt = lstWfDealActionDetailModel.get(i).getActionPerfOnLmt();
				
				System.out.println("TransAmend AUTO -> LACTN : " + lactionCode);
				if (lactionCode == EnumSysDealAction.BlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockLastActionWF.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.BlockLastActionWF.sysDealActionSysSeq()) {


					VersionCheckingDto LstStatus = transactionAmendmentRepository
							.fetchDealLstActnStatus(pvlDealSysSeq);
					
					List<DAATransAmendCustExposureModel> pvoExpCustModel = daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeq(pvlDealSysSeq);
					List<DAATransAmendCtryExposureModel> pvoExpCtryModel = daaTransAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pvlDealSysSeq);
					
					List<DAATransAmendPfExposureModel> pvoExpPfModel = daaTransAmendPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
					
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					
					switch (actionCode) {

						case BlockExposure:
							//System.out.println("SHD_A: Calling TransAmend BlockExposure");
							pvoExpCustModel = blockTransAmendExposure.WfBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
							pvoExpCtryModel = blockTransAmendExposure.WfBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
							pvoExpPfModel = blockTransAmendExposure.WfBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
							saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
							//System.out.println("SHD_A: Completed TransAmend BlockExposure");
							break;

						case UnBlockExposure:
							//System.out.println("SHD_A: Calling TransAmend UnBlockExposure");
							pvoExpCustModel = blockTransAmendExposure.WfUnBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
							pvoExpCtryModel = blockTransAmendExposure.WfUnBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
							pvoExpPfModel = blockTransAmendExposure.WfUnBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
							saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
							//System.out.println("SHD_A: Completed TransAmend UnBlockExposure");
							break;
	
						case UnBlockLastActionWF:
							System.out.println("SHD_A: Calling TransAmend UnBlockLastActionWF");
							// This Skips execution of workflow in childExecuteion of InActive amendments. However we need to update the exposures Done as above.
							if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(),(int) LstStatus.getStatus() ))
							{
								getActionList(LstStatus.getDealSysSeq(), EnumDealType.TA, pvlLegalEntitySysSeq,
									LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
							
								callParentAction(LstStatus.getDealSysSeq(), EnumDealType.TA, pvlLegalEntitySysSeq, LstStatus.getRepoVersionNo(),
									LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
							}		
							break;
						case BlockLastActionWF:
							if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), (int)LstStatus.getStatus()))
							{
								System.out.println("SHD_A: Calling TransAmend BlockLastActionWF");
								getActionList(LstStatus.getDealSysSeq(), EnumDealType.TA, pvlLegalEntitySysSeq,
									LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
							
								callParentAction(LstStatus.getDealSysSeq(), EnumDealType.TA, pvlLegalEntitySysSeq, LstStatus.getRepoVersionNo(),
									LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
							}
							break;
	
						default:
							break;
					}

				} else {

					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					
					dealActionCtryTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
					dealActionCustTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
					dealActionPFTransAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);

				}
			}
			}

		}
		

	}
	
	public void saveDaaExposures(List<DAATransAmendCustExposureModel> pvoExpCustModel,List<DAATransAmendCtryExposureModel> pvoExpCtryModel,List<DAATransAmendPfExposureModel> pvoExpPfModel) {
		
		if (pvoExpCustModel !=null && pvoExpCustModel.size() > 0)
		daaTransAmendCustExposureRepository.saveAll(pvoExpCustModel);
		if (pvoExpCtryModel !=null && pvoExpCtryModel.size() > 0)
		daaTransAmendCtryExposureRepository.saveAll(pvoExpCtryModel);
		if (pvoExpPfModel !=null && pvoExpPfModel.size() > 0)
		daaTransAmendPfExposureRepository.saveAll(pvoExpPfModel);
		
		
	}
	
}
