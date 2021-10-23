package com.corrtec.corrrisk.dealaction.partboughtamendment;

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
import com.corrtec.corrrisk.dealaction.partbought.DealActionCtryPartBought;
import com.corrtec.corrrisk.dealaction.partbought.DealActionCustPartBought;
import com.corrtec.corrrisk.dealaction.partbought.DealActionPFPartBought;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.blockexposure.BlockPartBoughtExposure;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.partboughtammendment.blockexposure.BlockPartBoughtAmendExposure;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;

@Service
public class DealActionPartBoughtAmend{
	private List<wfDealActionDetailModel> lstwfDealActionDetailModel;

	private DealActionCtryPartBoughtAmend dealActionCtryPartBoughtAmend;
	private DealActionCustPartBoughtAmend dealActionCustPartBoughtAmend;
	private BlockPartBoughtAmendExposure blockTransPartBoughtAmendExposure;
	private DealActionPfPartBoughtAmend dealActionPFPartBoughtAmend;
	private DistributionRepository distributionRepository;
	private PartBoughtAmmendmentRepository PartBoughtAmendRepository;
	private DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository;
	private DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository;
	private DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository;
	private DealCommon dealCommon;
	private wfDealActionDetailService wfdealActionDetailService;
	private StatusModePolicyService statusModePolicyService;

	@Autowired
	public DealActionPartBoughtAmend(DealActionCtryPartBoughtAmend dealActionCtryPartBoughtAmend,
			DealActionCustPartBoughtAmend dealActionCustPartBoughtAmend,
			wfDealActionDetailService wfdealActionDetailService,
			BlockPartBoughtAmendExposure blockTransPartBoughtAmendExposure, DistributionRepository distributionRepository,
			PartBoughtAmmendmentRepository PartBoughtAmendRepository,
			DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository,
			DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtCustExposureRepository,
			DealActionPfPartBoughtAmend dealActionPFPartBoughtAmend,
			DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository, 
			DealCommon dealCommon,StatusModePolicyService statusModePolicyService) {

		this.dealActionCtryPartBoughtAmend = dealActionCtryPartBoughtAmend;
		this.dealActionCustPartBoughtAmend = dealActionCustPartBoughtAmend;
		this.wfdealActionDetailService = wfdealActionDetailService;
		this.blockTransPartBoughtAmendExposure = blockTransPartBoughtAmendExposure;
		this.distributionRepository = distributionRepository;
		this.PartBoughtAmendRepository = PartBoughtAmendRepository;
		this.daaTransPartBoughtAmendCtryExposureRepository = daaTransPartBoughtAmendCtryExposureRepository;
		this.daaTransPartBoughtAmendCustExposureRepository = daaTransPartBoughtAmendCustExposureRepository;
		this.dealActionPFPartBoughtAmend = dealActionPFPartBoughtAmend;
		this.daaPartBoughtAmendPfExposureRepository = daaPartBoughtAmendPfExposureRepository;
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
		//System.out.println("rebound action called " + lstwfDealActionDetailModel.size());
		for (int i = 0; i < lstwfDealActionDetailModel.size(); i++) {

			if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.PBA.getDealTypeSysSeq()) {
				EnumDealActionPerformed actionPrfm = EnumDealActionPerformed
						.fromValue(lstwfDealActionDetailModel.get(i).getActionPerfOnLmt());
				EnumSysDealAction actionCode = EnumSysDealAction
						.fromValue(lstwfDealActionDetailModel.get(i).getActionCode());

				dealActionCtryPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionCustPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionPFPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);

			} else {
				List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();

				for (; i < lstwfDealActionDetailModel.size(); i++) {
					if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.PBA.getDealTypeSysSeq())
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

		this.lstwfDealActionDetailModel = dealCommon.GetDealActionDetailList(pvlStatusFrom,pvlStatusTo, pveDealType.getDealTypeSysSeq());
		//System.out.println("no of rows count  "+ lstwfDealActionDetailModel.size());  
	}

	public boolean submit(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		//System.out.println("inside dealaction submit pvlDealSysSeq " + pvlDealSysSeq + " pveDealType " + pveDealType + " pvlStatusFrom " + pvlStatusFrom + " pvlStatusto " + pvlStatusto );
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean decline(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		//System.out.println("inside dealaction submit pvlDealSysSeq " + pvlDealSysSeq + " pveDealType " + pveDealType + " pvlStatusFrom " + pvlStatusFrom + " pvlStatusto " + pvlStatusto );
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean resubmit(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean approve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean book(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean cancel(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean pullback(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean rebound(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean unbound(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean rollback(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);
		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean reboundWithReserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			int pvlversion, long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean reserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean unreserve(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	

	public boolean blockUnBlockDeal(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			int pvlversion, long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);
		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	public boolean delete(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	


	public void executeChildAction(long pvlPrntTransDealSysSeq, EnumDealType pveDealType, long pvlChildDealSysSeq , EnumDealType pveChildDealType,long pvlLegalEntitySysSeq,
			List<wfDealActionDetailModel> lstWfDealActionDetailModel) {
		DistInfoDto distInfo = null;
		if(pveChildDealType.getDealTypeSysSeq() ==  EnumDealType.D.getDealTypeSysSeq())
		{
		  distInfo = distributionRepository.findDistInfoDtoById(pvlChildDealSysSeq);
		}
		if (distInfo.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() || distInfo.getParentDealType() == EnumDealType.PB.getDealTypeSysSeq()) {
			
			List<Long> lstUnMergedAmend =   PartBoughtAmendRepository.getUnMergedAmendlistByPrntSysSeq(pvlPrntTransDealSysSeq);

			for (int i = 0; i < lstWfDealActionDetailModel.size(); i++) {
				for (int unMergDealCount = 0 ; lstUnMergedAmend.size() > unMergDealCount  ; unMergDealCount++) {
					
					Long pvlDealSysSeq = lstUnMergedAmend.get(unMergDealCount);
				
					distInfo.setParentDealType(EnumDealType.PBA.getDealTypeSysSeq());
					distInfo.setParentDealSysSeq(pvlDealSysSeq);
				
				long lactionCode = lstWfDealActionDetailModel.get(i).getActionCode();
				long lactionPermOnLmt = lstWfDealActionDetailModel.get(i).getActionPerfOnLmt();
				if (lactionCode == EnumSysDealAction.BlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockLastActionWF.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.BlockLastActionWF.sysDealActionSysSeq()) {

					VersionCheckingDto LstStatus = PartBoughtAmendRepository.fetchDealLstActnStatus(pvlDealSysSeq);
					List<DAATransPartBoughtAmendCustExposureModel> pvoExpCustModel = daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeq(pvlDealSysSeq);
					List<DAATransPartBoughtAmendCtryExposureModel> pvoExpCtryModel = daaTransPartBoughtAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pvlDealSysSeq);
					
					List<DAAPartBoughtAmendPfExposureModel> pvoExpPfModel = daaPartBoughtAmendPfExposureRepository
							.findAllByDealSysSeq(pvlDealSysSeq);
					
					
					
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);

					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					switch (actionCode) {

					case BlockExposure:
						System.out.println("BlockExposure called");
						
						pvoExpCustModel = blockTransPartBoughtAmendExposure.WfBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
						pvoExpCtryModel = blockTransPartBoughtAmendExposure.WfBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
						pvoExpPfModel = blockTransPartBoughtAmendExposure.WfBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
						saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
						
						break;
					case UnBlockExposure:
						System.out.println("UNBlockExposure called");
						pvoExpCustModel = blockTransPartBoughtAmendExposure.WfUnBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
						pvoExpCtryModel = blockTransPartBoughtAmendExposure.WfUnBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
						pvoExpPfModel = blockTransPartBoughtAmendExposure.WfUnBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
						saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
						break;

					case UnBlockLastActionWF:
						// This Skips execution of workflow in childExecuteion of InActive amendments. However we need to update the exposures Done as above.
						if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(),(int) LstStatus.getStatus() ))
						{
							getActionList(LstStatus.getDealSysSeq(), EnumDealType.PBA, pvlLegalEntitySysSeq,
								LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
							callParentAction(LstStatus.getDealSysSeq(), EnumDealType.PBA, pvlLegalEntitySysSeq, 1,
								LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
						}
						break;
					case BlockLastActionWF:
						// This Skips execution of workflow in childExecuteion of InActive amendments. However we need to update the exposures Done as above.
						if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(),(int) LstStatus.getStatus() ))
						{
							getActionList(LstStatus.getDealSysSeq(), EnumDealType.PBA, pvlLegalEntitySysSeq,
								LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
							callParentAction(LstStatus.getDealSysSeq(), EnumDealType.PBA, pvlLegalEntitySysSeq, 1,
								LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
						}
					default:
						break;
					}

				} else {
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);	
					dealActionCtryPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq,
							actionCode, actionPrfm);
					dealActionCustPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq,
							actionCode, actionPrfm);
					
					dealActionPFPartBoughtAmend.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
							actionPrfm);
				}
			}
		}

		}

	}
	public void saveDaaExposures(List<DAATransPartBoughtAmendCustExposureModel> pvoExpCustModel,List<DAATransPartBoughtAmendCtryExposureModel> pvoExpCtryModel,List<DAAPartBoughtAmendPfExposureModel> pvoExpPfModel) {
		
		if (pvoExpCustModel !=null && pvoExpCustModel.size() > 0)
			daaTransPartBoughtAmendCustExposureRepository.saveAll(pvoExpCustModel);
		if (pvoExpCtryModel !=null && pvoExpCtryModel.size() > 0)
			daaTransPartBoughtAmendCtryExposureRepository.saveAll(pvoExpCtryModel);
		if (pvoExpPfModel !=null && pvoExpPfModel.size() > 0)
			daaPartBoughtAmendPfExposureRepository.saveAll(pvoExpPfModel);
		
		
	}

}
