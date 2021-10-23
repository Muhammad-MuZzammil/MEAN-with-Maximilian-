package com.corrtec.corrrisk.dealaction.transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailModel;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailRepository;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.dealaction.DealCommon;
import com.corrtec.corrrisk.dealaction.distribution.DealActionTransDistribution;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;

@Service
public class DealActionTrans{

	private List<wfDealActionDetailModel> lstwfDealActionDetailModel;

	private DealActionCtryTrans dealActionCtryTrans;
	private DealActionCustTrans dealActionCustTrans;
	private DealActionPFTrans dealActionPFTrans;
	private wfDealActionDetailService wfdealActionDetailService;

	private DistributionRepository distributionRepository;
	private TransactionRepository transactionRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private BlockTransExposure blockTransExposure;
	private DealCommon dealCommon;

	@Autowired
	public DealActionTrans(DealActionCtryTrans dealActionCtryTrans, DealActionCustTrans dealActionCustTrans,
			wfDealActionDetailService wfdealActionDetailService,
			DAATransCustExposureRepository daaTransCustExposureRepository,
			DAATransCtryExposureRepository daaTransCtryExposureRepository, BlockTransExposure blockTransExposure,
			DistributionRepository distributionRepository, TransactionRepository transactionRepository
			,DealActionPFTrans dealActionPFTrans,DAATransPfExposureRepository daaTransPfExposureRepository, 
			DealCommon dealCommon) {
		this.dealActionCtryTrans = dealActionCtryTrans;
		this.dealActionCustTrans = dealActionCustTrans;
		this.wfdealActionDetailService = wfdealActionDetailService;
		this.distributionRepository = distributionRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.blockTransExposure = blockTransExposure;
		this.transactionRepository = transactionRepository;
		this.dealActionPFTrans = dealActionPFTrans;
		this.daaTransPfExposureRepository = daaTransPfExposureRepository;
		this.dealCommon = dealCommon;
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

			if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.T.getDealTypeSysSeq()) {
				EnumDealActionPerformed actionPrfm = EnumDealActionPerformed
						.fromValue(lstwfDealActionDetailModel.get(i).getActionPerfOnLmt());
				EnumSysDealAction actionCode = EnumSysDealAction
						.fromValue(lstwfDealActionDetailModel.get(i).getActionCode());

				dealActionCtryTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionCustTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				
				dealActionPFTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);

			} else {
				List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();

				for (; i < lstwfDealActionDetailModel.size(); i++) {
					if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.T.getDealTypeSysSeq())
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

	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void executeChildAction(long pvlDealSysSeq, EnumDealType pveDealType,long pvlChildDealSysSeq , EnumDealType pveChildDealType,long pvlLegalEntitySysSeq,
			List<wfDealActionDetailModel> lstWfDealActionDetailModel) {

		DistInfoDto distInfo = null;
		//System.out.println("SHD_A: Inside executeChildAction Trans dist syssrq " + pvlChildDealSysSeq +" transsysseq " + pvlDealSysSeq);
		if(pveChildDealType.getDealTypeSysSeq() ==  EnumDealType.D.getDealTypeSysSeq())
		{
		  distInfo = distributionRepository.findDistInfoDtoById(pvlChildDealSysSeq);
		  
		}
		
		//System.out.println("SHD_A: parentDealTypr " + distInfo.getParentDealType());
		if (distInfo.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() || distInfo.getParentDealType() == EnumDealType.TA.getDealTypeSysSeq()) {
			//SHD_A: Special check Missing DistAgainstRefNo and DistAgainstDealType (WF issues)
			distInfo.setParentDealType(EnumDealType.T.getDealTypeSysSeq());
			distInfo.setParentDealSysSeq(pvlDealSysSeq);

			for (int i = 0; i < lstWfDealActionDetailModel.size(); i++) {
				
				
				long lactionCode = lstWfDealActionDetailModel.get(i).getActionCode();
				long lactionPermOnLmt = lstWfDealActionDetailModel.get(i).getActionPerfOnLmt();
				
				//System.out.println("AUTO -> LACTN : " + lactionCode);
				if (lactionCode == EnumSysDealAction.BlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockLastActionWF.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.BlockLastActionWF.sysDealActionSysSeq()) {


					VersionCheckingDto LstStatus = transactionRepository
							.fetchPrntDealLstActnStatus(pvlDealSysSeq);
					
					List<DAATransCustExposureModel> pvoExpCustModel = daaTransCustExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
					List<DAATransCtryExposureModel> pvoExpCtryModel = daaTransCtryExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
					List<DAATransPfExposureModel> pvoExpPfModel = daaTransPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
					
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					
					switch (actionCode) {

						case BlockExposure:
							//System.out.println("BLOCK TRANS EXPOSURE START");
							pvoExpCustModel = blockTransExposure.WfBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
							//System.out.println("Block TransExp and save exp" + pvoExpCustModel.size());
							//if(pvoExpCustModel!= null && pvoExpCustModel.size() > 0)
								//daaTransCustExposureRepository.saveAll(pvoExpCustModel);
							pvoExpCtryModel = blockTransExposure.WfBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
							//System.out.println("Block TransExp Cty" + pvoExpCtryModel.size());
							//if(pvoExpCtryModel!= null && pvoExpCtryModel.size() > 0)
							//	daaTransCtryExposureRepository.saveAll(pvoExpCtryModel);
							pvoExpPfModel = blockTransExposure.WfBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
							//if(pvoExpPfModel!= null && pvoExpPfModel.size() > 0)
							
								//daaTransPfExposureRepository.saveAll(pvoExpPfModel);
							saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
								//System.out.println("BLOCK TRANS EXPOSURE COMPLETE");
							break;

						case UnBlockExposure:
							//System.out.println("UNBLOCK TRANS EXPOSURE START");
							pvoExpCustModel = blockTransExposure.WfUnBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
							//System.out.println("UNBlock TransExp Cust" + pvoExpCustModel.size());
							//if(pvoExpCustModel!= null && pvoExpCustModel.size() > 0)
								//daaTransCustExposureRepository.saveAll(pvoExpCustModel);
							pvoExpCtryModel = blockTransExposure.WfUnBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
							//System.out.println("UNBlock TransExp Ctry" + pvoExpCtryModel.size());
							//if(pvoExpCtryModel!= null && pvoExpCtryModel.size() > 0)
								//daaTransCtryExposureRepository.saveAll(pvoExpCtryModel);
							pvoExpPfModel = blockTransExposure.WfUnBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
							//if(pvoExpPfModel!= null && pvoExpPfModel.size() > 0)
								//daaTransPfExposureRepository.saveAll(pvoExpPfModel);
								//System.out.println("UNBLOCK TRANS EXPOSURE COMPLETE");
							saveDaaExposures(pvoExpCustModel,pvoExpCtryModel,pvoExpPfModel);
							break;
	
						case UnBlockLastActionWF:
							getActionList(LstStatus.getDealSysSeq(), EnumDealType.T, pvlLegalEntitySysSeq,
									LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
							
							callParentAction(LstStatus.getDealSysSeq(), EnumDealType.T, pvlLegalEntitySysSeq, 1,
									LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
							break;
						case BlockLastActionWF:
							getActionList(LstStatus.getDealSysSeq(), EnumDealType.T, pvlLegalEntitySysSeq,
									LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
							
							callParentAction(LstStatus.getDealSysSeq(), EnumDealType.T, pvlLegalEntitySysSeq, 1,
									LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
						break;
	
						default:
							break;
					}

				} else {

					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					
					dealActionCtryTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
					dealActionCustTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);
					dealActionPFTrans.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,actionPrfm);

				}
			}

		}

	}
	
	public void saveDaaExposures(List<DAATransCustExposureModel> pvoExpCustModel,List<DAATransCtryExposureModel> pvoExpCtryModel,List<DAATransPfExposureModel> pvoExpPfModel) {
		
		if (pvoExpCustModel !=null && pvoExpCustModel.size() > 0)
		daaTransCustExposureRepository.saveAll(pvoExpCustModel);
		if (pvoExpCtryModel !=null && pvoExpCtryModel.size() > 0)
		daaTransCtryExposureRepository.saveAll(pvoExpCtryModel);
		if (pvoExpPfModel !=null && pvoExpPfModel.size() > 0)
		daaTransPfExposureRepository.saveAll(pvoExpPfModel);
		
		
	}
	
}
