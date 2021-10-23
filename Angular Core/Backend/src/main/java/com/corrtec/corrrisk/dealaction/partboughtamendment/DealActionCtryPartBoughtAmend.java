package com.corrtec.corrrisk.dealaction.partboughtamendment;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.partbought.DealActionCtryPartBought;
import com.corrtec.corrrisk.dealaction.transaction.DealActionCtryTrans;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;

@Service
public class DealActionCtryPartBoughtAmend extends
		BlockUnBlockLimit<CtryLimitDetailModel, CtryLimitReservationModel, DAATransPartBoughtAmendCtryModel, DAATransPartBoughtAmendCtryDetailModel, DAATransPartBoughtAmendCtryExposureModel,DAATransPartBoughtAmendCtryExposureModel> {

	private CtryLimitReservationService ctryLimitReservationService;
	private CtryLimitDetailService ctryLimitDetailService;
	private DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository;
	private DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository;
	private DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private DealActionCtryPartBought  dealActionCtryPartBought;

	private List<DAATransPartBoughtAmendCtryModel> lstDAATransPartBoughtAmendCtryModel;
	private List<DAATransPartBoughtAmendCtryDetailModel> lstDAATransPartBoughtAmendCtryDetailModel;
	private List<DAATransPartBoughtAmendCtryExposureModel> lstDAATransPartBoughtAmendCtryExposureModel;

	private List<CtryLimitDetailModel> lstCtryLimitDetailAllModel = new ArrayList<CtryLimitDetailModel>();

	public DealActionCtryPartBoughtAmend(CtryLimitDetailService ctryLimitDetailService,
			DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository,
			DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository,
			DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository,
			CtryLimitReservationService ctryLimitReservationService,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,
			DealActionCtryPartBought  dealActionCtryPartBought) {
		super(workflowLimitBlockRuleService);
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.daaTransPartBoughtAmendCtryRepository = daaTransPartBoughtAmendCtryRepository;
		this.daaTransPartBoughtAmendCtryDetailRepository = daaTransPartBoughtAmendCtryDetailRepository;
		this.daaTransPartBoughtAmendCtryExposureRepository = daaTransPartBoughtAmendCtryExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.ctryLimitReservationService = ctryLimitReservationService;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.dealActionCtryPartBought = dealActionCtryPartBought;
	}

	public void executeWorkFlow(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		LoadPartBoughtAmendData(pvlDealSysSeq);
		
		if(lstDAATransPartBoughtAmendCtryModel == null || lstDAATransPartBoughtAmendCtryModel.size() < 1)
			return;

		List<CtryLimitReservationModel> lstCtryLimitReservationModel = new ArrayList<CtryLimitReservationModel>();
		List<CtryLimitDetailModel> lstCtryLimitDetailModel = new ArrayList<CtryLimitDetailModel>();
		Map<Long, Long> actorList = new HashMap<Long, Long>();
		
		lstDAATransPartBoughtAmendCtryModel.forEach(p -> {
			if (!actorList.containsKey((p.getCtrySysSeq()))) 
			{
				lstCtryLimitDetailModel.addAll(ctryLimitDetailService.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(p.getCtrySysSeq(), pvlLegalEntitySysSeq));
			}
		});
		actorList.clear();
		
		lstDAATransPartBoughtAmendCtryDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) 
			{
				if (!actorList.containsKey((p.getReservationSysSeq()))) 
				{
					lstCtryLimitReservationModel.addAll(ctryLimitReservationService.getCtryLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();
		
	//-----------Net Amount Calculation for Amentment cases-----------------
		
		
		System.out.println("inside execute workflow Country");
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAATransPartBoughtAmendCtryModel); 
		System.out.println("prnt sys seq " + prntDealSysSeq);
		
		
		List<DAATransPartBoughtCtryExposureModel> daaTransPBCtryExp = 	daaTransPartBoughtCtryExposureRepository.getDAAPBCtryExposureModel(prntDealSysSeq);
		System.out.println("daa transctry exp" + daaTransPBCtryExp.size() );
		Map<Long, List<Long>>  transMapLmt  = dealActionCtryPartBought.getlimitMapList(prntDealSysSeq);
		
		Map<Long, List<Long>>  transAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAATransPartBoughtAmendCtryModel,lstDAATransPartBoughtAmendCtryDetailModel,lstDAATransPartBoughtAmendCtryExposureModel);
		
		List<DAATransPartBoughtAmendCtryExposureModel> netAmendExposurModel = lstDAATransPartBoughtAmendCtryExposureModel.get(0).copy(lstDAATransPartBoughtAmendCtryExposureModel) ;
		System.out.println(" netAmendExposurModel is " + netAmendExposurModel  + " size " + netAmendExposurModel.size());
		//List<DAATransAmendCtryExposureModel> netAmendExposurModel = new ArrayList<DAATransAmendCtryExposureModel>(lstDAATransAmendCtryExposureModel) ;
		
		lstDAATransPartBoughtAmendCtryExposureModel  = updateNetAmendExposureAmt(transAmendMapLmt, lstDAATransPartBoughtAmendCtryExposureModel, transMapLmt,daaTransPBCtryExp);
		
		
		
		//----------------------------		

		
		System.out.println("calling pba Ctry block un block  Net Exp: " + lstDAATransPartBoughtAmendCtryExposureModel.get(0).getNetExpAmtCV());
		blockUnBlockLimitDetail(lstCtryLimitDetailModel, lstCtryLimitReservationModel, lstDAATransPartBoughtAmendCtryModel,
				lstDAATransPartBoughtAmendCtryDetailModel, lstDAATransPartBoughtAmendCtryExposureModel, pvlDealSysSeq,
				pveDealType, pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);
		
		
		lstDAATransPartBoughtAmendCtryExposureModel = restoreActualExposure(lstDAATransPartBoughtAmendCtryExposureModel, netAmendExposurModel );
		

		ctryLimitDetailService.saveList(lstCtryLimitDetailModel);
		ctryLimitReservationService.saveList(lstCtryLimitReservationModel);
		daaTransPartBoughtAmendCtryExposureRepository.saveAll(lstDAATransPartBoughtAmendCtryExposureModel);

		lstDAATransPartBoughtAmendCtryModel = null;
		lstDAATransPartBoughtAmendCtryDetailModel = null;
		lstDAATransPartBoughtAmendCtryExposureModel = null;
	}

	public void LoadPartBoughtAmendData(Long pvlDealSysSeq) {
		
		System.out.println("Inside Load PBA Data");
		
		lstDAATransPartBoughtAmendCtryModel = daaTransPartBoughtAmendCtryRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtAmendCtryDetailModel = daaTransPartBoughtAmendCtryDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtAmendCtryExposureModel = daaTransPartBoughtAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pvlDealSysSeq);

		lstDAATransPartBoughtAmendCtryModel = lstDAATransPartBoughtAmendCtryModel.stream()
																	   .filter(a -> getIsBlockLimitDAA(a) == 1)
																	   .collect(Collectors.toList());
	}
	
	Long getParentDealSysSeqFromDAA(List<DAATransPartBoughtAmendCtryModel> lstDAATransPartBoughtAmendCtryModel) {
		if(lstDAATransPartBoughtAmendCtryModel != null && lstDAATransPartBoughtAmendCtryModel.size() > 0)
			return lstDAATransPartBoughtAmendCtryModel.get(0).getParentSysSeq();
		else
				return null;
		
	}
	public List<DAATransPartBoughtAmendCtryExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAATransPartBoughtAmendCtryExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAATransPartBoughtCtryExposureModel> prntExp )
	{
		
		//SHD_A Do the net calculation for amend cases
		amendExp.forEach(amend->{
			if(prntMapLst.get(amend.getCtryLimitDetailSysSeq()) != null) {
			//compare two lists : If both are equal
			List<DAATransPartBoughtCtryExposureModel> trnExp =	prntExp.stream()
					.filter(prnt -> (amend.getDaaTransPartBoughtAmendCtryModel().getCtrySysSeq() == prnt.getDaaTransPartBoughtCtryModel().getCtrySysSeq() 
							&& amend.getDaaTransPartBoughtAmendCtryModel().getActorTypeSysSeq() == prnt.getDaaTransPartBoughtCtryModel().getActorTypeSysSeq()
							&& amend.getCtryLimitDetailSysSeq().equals(prnt.getCtryLimitDetailSysSeq())	) )
					.collect(Collectors.toList());

			if( amendMapLst.get(amend.getCtryLimitDetailSysSeq()).equals(prntMapLst.get(amend.getCtryLimitDetailSysSeq()))) {
				
				if(trnExp != null && trnExp.size() > 0 ) {
					System.out.println("SHD_A: Daa Count " + trnExp.size());
					if ((amend.getCtryLimitDetailSysSeq().equals(trnExp.get(0).getCtryLimitDetailSysSeq()) && amend.getGrossExpAmt().compareTo(trnExp.get(0).getGrossExpAmt()) == 1 )   )
					{
						calculateAndSetNetExp(amend,trnExp.get(0));
					}
					else if ((amend.getCtryLimitDetailSysSeq().equals(trnExp.get(0).getCtryLimitDetailSysSeq()) && amend.getGrossExpAmt().compareTo(trnExp.get(0).getGrossExpAmt()) <= 0 )   )
					{
						setZeroExposure(amend);
					}
				}
			}
			//if lists are not equal means tenor / intermediate is changes
			else if( (amendMapLst.get(amend.getCtryLimitDetailSysSeq()).size() == 2) // means LT->TN but tenor is changed
					|| (amendMapLst.get(amend.getCtryLimitDetailSysSeq()).size() > 2  // means LT->PD->TN (PD is same but tenor is changed
							&& amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(1).equals(prntMapLst.get(amend.getCtryLimitDetailSysSeq()).get(1)) )) 
			{
				System.out.println("inside Not Equal");
					int i = 1;
					if(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).size() > 2 )
						i= 2;
					if(ctryLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)) >=   ctryLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)) )      
					{
						if(trnExp != null && trnExp.size() > 0 ) 
						{
							//tenor is decreased but amount is increased
							if (amend.getCtryLimitDetailSysSeq().equals(trnExp.get(0).getCtryLimitDetailSysSeq()) && amend.getGrossExpAmt().compareTo(trnExp.get(0).getGrossExpAmt()) == 1    )
							{
								calculateAndSetNetExp(amend,trnExp.get(0));
							}
							else //tenor is decreased but amount is same or decreased
							{
								setZeroExposure(amend);
							}
						}
						else 
						{
							setZeroExposure(amend);
						}
					}
				}
			}
		});
		
		return amendExp;
	}
	
	
	public void calculateAndSetNetExp(DAATransPartBoughtAmendCtryExposureModel amend,DAATransPartBoughtCtryExposureModel prntExp)
	{
		amend.setGrossExpAmt(amend.getGrossExpAmt().subtract(prntExp.getGrossExpAmt()));
		amend.setGrossExpAmtCV(amend.getGrossExpAmtCV().subtract(prntExp.getGrossExpAmtCV()));
			
		amend.setNetExpAmt(amend.getNetExpAmt().subtract(prntExp.getNetExpAmt()));
		amend.setNetExpAmtCV(amend.getNetExpAmtCV().subtract(prntExp.getNetExpAmtCV()));
				
		amend.setCumulativeExpAmt(amend.getCumulativeExpAmt().subtract(prntExp.getCumulativeExpAmt()));
		amend.setCumulativeExpAmtCV(amend.getCumulativeExpAmtCV().subtract(prntExp.getCumulativeExpAmtCV()));

	}
	
public List<DAATransPartBoughtAmendCtryExposureModel> restoreActualExposure(List<DAATransPartBoughtAmendCtryExposureModel> lstDAATransPartBoughtAmendCtryExposureModel, List<DAATransPartBoughtAmendCtryExposureModel> netAmendExposurModel ){
		
		lstDAATransPartBoughtAmendCtryExposureModel = lstDAATransPartBoughtAmendCtryExposureModel.stream()
				.sorted(Comparator.comparingLong(DAATransPartBoughtAmendCtryExposureModel::getSysSeq))
				.collect(Collectors.toList());
		netAmendExposurModel = netAmendExposurModel.stream()
				.sorted(Comparator.comparingLong(DAATransPartBoughtAmendCtryExposureModel::getSysSeq))
				.collect(Collectors.toList());
		
		for( int  i=0 ;i<lstDAATransPartBoughtAmendCtryExposureModel.size() ;i++)
		{
			if(lstDAATransPartBoughtAmendCtryExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
				
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setGrossExpAmt( netAmendExposurModel.get(i).getGrossExpAmt());
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setGrossExpAmtCV( netAmendExposurModel.get(i).getGrossExpAmtCV());
				
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setNetExpAmt( netAmendExposurModel.get(i).getNetExpAmt());
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setNetExpAmtCV( netAmendExposurModel.get(i).getNetExpAmtCV());
				
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setCumulativeExpAmt( netAmendExposurModel.get(i).getCumulativeExpAmt());
				lstDAATransPartBoughtAmendCtryExposureModel.get(i).setCumulativeExpAmtCV( netAmendExposurModel.get(i).getCumulativeExpAmtCV());
			}
		}
		
		return lstDAATransPartBoughtAmendCtryExposureModel;
		
	
	}
	

	@Override
	public long getSysSeq(DAATransPartBoughtAmendCtryModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransPartBoughtAmendCtryModel obj) {
		
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransPartBoughtAmendCtryModel obj) {
		
		return obj.getCtrySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransPartBoughtAmendCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransPartBoughtAmendCtryDetailModel obj) {
		
		return obj.getParentLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransPartBoughtAmendCtryDetailModel obj) {
		
		return obj.getDaaTransPartBoughtAmendCtryModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransPartBoughtAmendCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		
		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getSysSeqLD(CtryLimitDetailModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeqLD(CtryLimitDetailModel obj) {
		
		return obj.getLmtEntitySysSeq();
	}

	@Override
	public Long getPrntDETSysSeqLD(CtryLimitDetailModel obj) {
		
		return obj.getPrntDETSysSeq();
	}

	@Override
	public String getLmtKeyLD(CtryLimitDetailModel obj) {
		
		return obj.getLmtKey();
	}

	@Override
	public BigDecimal getSubmitAmtCVLD(CtryLimitDetailModel obj) {
		
		return obj.getSubmitAmtCV();
	}

	@Override
	public int getIsGrossLmtLD(CtryLimitDetailModel obj) {
		
		return obj.getCtryLimitTypeInfoModel().getSysLimittypeModel().getIsGrossLmt();
	}

	@Override
	public void setSubmitAmtCVLD(CtryLimitDetailModel obj, BigDecimal Value) {
		
		obj.setSubmitAmtCV(Value);

	}

	@Override
	public BigDecimal getGrossExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getNetExpAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getNetExpAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmt(Value);
	}

	@Override
	public void setCumExpCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmtCV(Value);
	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		
		return obj.getSubmittedAmtCv();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCv(value);
	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		
		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getBlockedAmt();
	}

	@Override
	public void setBlockedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getBlockedAmtCv();
	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCv(value);
	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getUtilizedAmtCv();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCv(value);
	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getMitigationAmt();
	}

	@Override
	public void setMitigationAmtDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);

	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getMitigationAmtCv();
	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmtCv(value);

	}

	@Override
	public BigDecimal getBlockAmtCVLD(CtryLimitDetailModel obj) {
		
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		
		obj.setBlkAmtCV(value);
	}

	@Override
	public BigDecimal getUtilizeAmtCVLD(CtryLimitDetailModel obj) {
		
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		
		obj.setUtlzAmtCV(value);
	}

	@Override
	public BigDecimal getMitigationAmtCVLD(CtryLimitDetailModel obj) {
		
		return obj.getMtgAmtCv();
	}

	@Override
	public void setMitigationAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		
		obj.setMtgAmtCv(value);
	}

	@Override
	public String getLmtKeyDAAD(DAATransPartBoughtAmendCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getAppDistEffectAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransPartBoughtAmendCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransPartBoughtAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getBlockAmtCVLDR(CtryLimitReservationModel obj) {
		
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		
		obj.setBlkAmtCV(Value);

	}

	@Override
	public BigDecimal getUtilizeAmtCVLDR(CtryLimitReservationModel obj) {
		
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		
		obj.setUtlzAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtCVLDR(CtryLimitReservationModel obj) {
		
		return obj.getResAmtCV();
	}

	@Override
	public void setAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		
		obj.setResAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtLDR(CtryLimitReservationModel obj) {
		
		return obj.getResAmt();
	}

	@Override
	public void setAmtLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		
		obj.setResAmt(Value);
	}

	@Override
	public Long getSysSeqLR(CtryLimitReservationModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public Long getActorSysSeqLR(CtryLimitReservationModel obj) {
		
		return obj.getCtryLmtDetailSysSeq();
	}

}
