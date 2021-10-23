package com.corrtec.corrrisk.dealaction.partbought;

import java.math.BigDecimal;
import java.util.ArrayList;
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
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.dealaction.DealCommon;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.blockexposure.BlockPartBoughtExposure;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;

@Service
public class DealActionPartBought{
	private List<wfDealActionDetailModel> lstwfDealActionDetailModel;

	private DealActionCtryPartBought dealActionCtryPartBought;
	private DealActionCustPartBought dealActionCustPartBought;
	private BlockPartBoughtExposure blockTransPartBoughtExposure;
	private DealActionPFPartBought dealActionPFPartBought;
	private DistributionRepository distributionRepository;
	private PartBoughtRepository partBoughtRepository;
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository;
	private DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository;
	private DealCommon dealCommon;
	private wfDealActionDetailService wfdealActionDetailService;

	@Autowired
	public DealActionPartBought(DealActionCtryPartBought dealActionCtryPartBought,
			DealActionCustPartBought dealActionCustPartBought,
			wfDealActionDetailService wfdealActionDetailService,
			BlockPartBoughtExposure blockTransPartBoughtExposure, DistributionRepository distributionRepository,
			PartBoughtRepository partBoughtRepository,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,
			DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository,
			DealActionPFPartBought dealActionPFPartBought,
			DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository, 
			DealCommon dealCommon) {

		this.dealActionCtryPartBought = dealActionCtryPartBought;
		this.dealActionCustPartBought = dealActionCustPartBought;
		this.wfdealActionDetailService = wfdealActionDetailService;
		this.blockTransPartBoughtExposure = blockTransPartBoughtExposure;
		this.distributionRepository = distributionRepository;
		this.partBoughtRepository = partBoughtRepository;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.daaTransPartBoughtCustExposureRepository = daaTransPartBoughtCustExposureRepository;
		this.dealActionPFPartBought = dealActionPFPartBought;
		this.daaPartBoughtPfExposureRepository = daaPartBoughtPfExposureRepository;
		this.dealCommon = dealCommon;
	}

	private void callParentAction(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			int pvlversion, long pvlStatusFrom, long pvlStatusto) {
		for (int i = 0; i < lstwfDealActionDetailModel.size(); i++) {

			if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.PB.getDealTypeSysSeq()) {
				EnumDealActionPerformed actionPrfm = EnumDealActionPerformed
						.fromValue(lstwfDealActionDetailModel.get(i).getActionPerfOnLmt());
				EnumSysDealAction actionCode = EnumSysDealAction
						.fromValue(lstwfDealActionDetailModel.get(i).getActionCode());

				dealActionCtryPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionCustPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);
				dealActionPFPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
						actionPrfm);

			} else {
				List<wfDealActionDetailModel> lstTmpWfDealActionDetailModel = new ArrayList<wfDealActionDetailModel>();

				for (; i < lstwfDealActionDetailModel.size(); i++) {
					if (lstwfDealActionDetailModel.get(i).getDlType() == EnumDealType.PB.getDealTypeSysSeq())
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
	public boolean doDealAction(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {
		//System.out.println("INside do Action");
		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}
	
	
	

	public boolean submit(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

		getActionList(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlStatusFrom, pvlStatusto);

		callParentAction(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, pvlversion, pvlStatusFrom, pvlStatusto);

		return true;
	}

	public boolean decline(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq, int pvlversion,
			long pvlStatusFrom, long pvlStatusto) {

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
	


	public void executeChildAction(long pvlDealSysSeq, EnumDealType pveDealType, long pvlChildDealSysSeq , EnumDealType pveChildDealType,long pvlLegalEntitySysSeq,
			List<wfDealActionDetailModel> lstWfDealActionDetailModel) {
		DistInfoDto distInfo = null;
		if(pveChildDealType.getDealTypeSysSeq() ==  EnumDealType.D.getDealTypeSysSeq())
		{
		  distInfo = distributionRepository.findDistInfoDtoById(pvlChildDealSysSeq);
		}
		if (distInfo.getParentDealType() == EnumDealType.PB.getDealTypeSysSeq() || distInfo.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq()) {
			
			//SHD_A: Special check Missing DistAgainstRefNo and DistAgainstDealType (WF issues)
			distInfo.setParentDealType(EnumDealType.PB.getDealTypeSysSeq());
			distInfo.setParentDealSysSeq(pvlDealSysSeq);

			for (int i = 0; i < lstWfDealActionDetailModel.size(); i++) {
				long lactionCode = lstWfDealActionDetailModel.get(i).getActionCode();
				long lactionPermOnLmt = lstWfDealActionDetailModel.get(i).getActionPerfOnLmt();
				if (lactionCode == EnumSysDealAction.BlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockExposure.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.UnBlockLastActionWF.sysDealActionSysSeq()
						|| lactionCode == EnumSysDealAction.BlockLastActionWF.sysDealActionSysSeq()) {

					VersionCheckingDto LstStatus = partBoughtRepository
							.fetchPrntDealLstActnStatus(pvlDealSysSeq);
					List<DAATransPartBoughtCustExposureModel> pvoExpCustModel = daaTransPartBoughtCustExposureRepository
							.findAllByDealSysSeq(pvlDealSysSeq);
					List<DAATransPartBoughtCtryExposureModel> pvoExpCtryModel = daaTransPartBoughtCtryExposureRepository
							.findAllByDealSysSeq(pvlDealSysSeq);
					
					List<DAAPartBoughtPfExposureModel> pvoExpPfModel = daaPartBoughtPfExposureRepository
							.findAllByDealSysSeq(pvlDealSysSeq);
					
					
					
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);

					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);
					switch (actionCode) {

					case BlockExposure:
						System.out.println("BlockExposure called");
						blockTransPartBoughtExposure.WfBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
						blockTransPartBoughtExposure.WfBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
						blockTransPartBoughtExposure.WfBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
						
						
						break;
					case UnBlockExposure:
						System.out.println("UNBlockExposure called");
						blockTransPartBoughtExposure.WfUnBlokDistEffectOnCust(pvoExpCustModel, distInfo, actionPrfm);
						blockTransPartBoughtExposure.WfUnBlokDistEffectOnCtry(pvoExpCtryModel, distInfo, actionPrfm);
						blockTransPartBoughtExposure.WfUnBlokDistEffectOnPf(pvoExpPfModel, distInfo, actionPrfm);
						break;

					case UnBlockLastActionWF:
						getActionList(LstStatus.getDealSysSeq(), EnumDealType.PB, pvlLegalEntitySysSeq,
								LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
						callParentAction(LstStatus.getDealSysSeq(), EnumDealType.PB, pvlLegalEntitySysSeq, 1,
								LstStatus.getStatus(), EnmSysStatus.UnBlockWF.getStatusId());
						break;
					case BlockLastActionWF:
						getActionList(LstStatus.getDealSysSeq(), EnumDealType.PB, pvlLegalEntitySysSeq,
								LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());
						callParentAction(LstStatus.getDealSysSeq(), EnumDealType.PB, pvlLegalEntitySysSeq, 1,
								LstStatus.getStatus(), EnmSysStatus.BlockWF.getStatusId());

					default:
						break;
					}

				} else {
					EnumDealActionPerformed actionPrfm = EnumDealActionPerformed.fromValue(lactionPermOnLmt);
					
					EnumSysDealAction actionCode = EnumSysDealAction.fromValue(lactionCode);	
					dealActionCtryPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq,
							actionCode, actionPrfm);
					dealActionCustPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq,
							actionCode, actionPrfm);
					
					dealActionPFPartBought.executeWorkFlow(pvlDealSysSeq, pveDealType, pvlLegalEntitySysSeq, actionCode,
							actionPrfm);
				}
			}

		}

	}

}
