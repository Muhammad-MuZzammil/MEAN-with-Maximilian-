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
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.partbought.DealActionCtryPartBought;
import com.corrtec.corrrisk.dealaction.partbought.DealActionCustPartBought;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;


@Service
public class DealActionCustPartBoughtAmend extends
		BlockUnBlockLimit<CBLimitDetailModel, CBLimitReservationModel, DAATransPartBoughtAmendCustModel, DAATransPartBoughtAmendCustDetailModel, DAATransPartBoughtAmendCustExposureModel,DAATransPartBoughtAmendCustExposureModel> {

	private CBLimitReservationService cbLimitReservationService;
	private CBLimitDetailService cbLimitDetailService;
	private DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository;
	private DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository;
	private DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	private PartBoughtAmmendmentRepository PartBoughtAmendRepository;
	
	
	private DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository;
	private DealActionCustPartBought  dealActionCustPartBought;


	private List<DAATransPartBoughtAmendCustModel> lstDAATransPartBoughtAmendCustModel;
	private List<DAATransPartBoughtAmendCustDetailModel> lstDAATransPartBoughtAmendCustDetailModel;
	private List<DAATransPartBoughtAmendCustExposureModel> lstDAATransPartBoughtAmendCustExposureModel;

	private List<CBLimitDetailModel> lstCBLimitDetailAllModel = new ArrayList<CBLimitDetailModel>();

	public DealActionCustPartBoughtAmend(WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			CBLimitDetailService cbLimitDetailService,
			DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository,
			DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository,
			DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository,
			CBLimitReservationService cbLimitReservationService,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService2, PartBoughtAmmendmentRepository PartBoughtAmendRepository,
			DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository,DealActionCustPartBought  dealActionCustPartBought) {
		super(workflowLimitBlockRuleService);
		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransPartBoughtAmendCustRepository = daaTransPartBoughtAmendCustRepository;
		this.daaTransPartBoughtAmendCustDetailRepository = daaTransPartBoughtAmendCustDetailRepository;
		this.daaTransPartBoughtAmendCustExposureRepository = daaTransPartBoughtAmendCustExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService2;
		this.PartBoughtAmendRepository = PartBoughtAmendRepository;
		this.cbLimitReservationService = cbLimitReservationService;
		this.daaTransPartBoughtCustExposureRepository = daaTransPartBoughtCustExposureRepository;
		this.dealActionCustPartBought = dealActionCustPartBought;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void executeWorkFlow(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		loadPartBoughtAmendData(pvlDealSysSeq);
		
		if(lstDAATransPartBoughtAmendCustModel == null || lstDAATransPartBoughtAmendCustModel.size() < 1)
			return;

		List<CBLimitDetailModel> lstCBLimitDetailModel = new ArrayList<CBLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap();
		lstDAATransPartBoughtAmendCustModel.forEach(p -> {
			if (!actorList.containsKey((p.getCbSysSeq()))) 
			{
				lstCBLimitDetailModel.addAll(cbLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getCbSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getCbSysSeq(), p.getCbSysSeq());
			}
		});
		actorList.clear();

		lstDAATransPartBoughtAmendCustDetailModel.forEach(p -> {
			System.out.println("before BlockUnBlock");
			if (p.getReservationSysSeq() != null) 
			{
				if (!actorList.containsKey((p.getReservationSysSeq()))) 
				{
					lstCBLimitReservationModel.addAll(cbLimitReservationService.getCBLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();
		
	//-----------Net Amount Calculation for Amentment cases-----------------
		
		
		System.out.println("inside execute workflow Country");
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAATransPartBoughtAmendCustModel); 
		
		List<DAATransPartBoughtCustExposureModel> daaTransPBCustExp = 	daaTransPartBoughtCustExposureRepository.getDAAPBCustExposureModel(prntDealSysSeq);
		System.out.println("daa transctry exp" + daaTransPBCustExp.size() );
		Map<Long, List<Long>>  transMapLmt  = dealActionCustPartBought.getlimitMapList(prntDealSysSeq);
		
		Map<Long, List<Long>>  transAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAATransPartBoughtAmendCustModel,lstDAATransPartBoughtAmendCustDetailModel,lstDAATransPartBoughtAmendCustExposureModel);
		
		List<DAATransPartBoughtAmendCustExposureModel> netAmendExposurModel = lstDAATransPartBoughtAmendCustExposureModel.get(0).copy(lstDAATransPartBoughtAmendCustExposureModel) ;
		System.out.println(" netAmendExposurModel is " + netAmendExposurModel  + " size " + netAmendExposurModel.size());
		//List<DAATransAmendCtryExposureModel> netAmendExposurModel = new ArrayList<DAATransAmendCtryExposureModel>(lstDAATransAmendCtryExposureModel) ;
		
		lstDAATransPartBoughtAmendCustExposureModel  = updateNetAmendExposureAmt(transAmendMapLmt, lstDAATransPartBoughtAmendCustExposureModel, transMapLmt,daaTransPBCustExp);
		
		
		
		//----------------------------		

		

		blockUnBlockLimitDetail(lstCBLimitDetailModel, lstCBLimitReservationModel, lstDAATransPartBoughtAmendCustModel,
				lstDAATransPartBoughtAmendCustDetailModel, lstDAATransPartBoughtAmendCustExposureModel, pvlDealSysSeq,
				pveDealType, pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);
		
		lstDAATransPartBoughtAmendCustExposureModel = restoreActualExposure(lstDAATransPartBoughtAmendCustExposureModel, netAmendExposurModel );
		
		

		cbLimitDetailService.saveList(lstCBLimitDetailModel);
		cbLimitReservationService.saveList(lstCBLimitReservationModel);
		daaTransPartBoughtAmendCustExposureRepository.saveAll(lstDAATransPartBoughtAmendCustExposureModel);

		lstDAATransPartBoughtAmendCustModel = null;
		lstDAATransPartBoughtAmendCustDetailModel = null;
		lstDAATransPartBoughtAmendCustExposureModel = null;

	}

	private void loadPartBoughtAmendData(Long pvlDealSysSeq) {

		lstDAATransPartBoughtAmendCustModel = daaTransPartBoughtAmendCustRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtAmendCustDetailModel = daaTransPartBoughtAmendCustDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtAmendCustExposureModel = daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeq(pvlDealSysSeq);

		lstDAATransPartBoughtAmendCustModel = lstDAATransPartBoughtAmendCustModel.stream()
																	   .filter(a -> getIsBlockLimitDAA(a) == 1)
																	   .collect(Collectors.toList());
	}

	Long getParentDealSysSeqFromDAA(List<DAATransPartBoughtAmendCustModel> lstDAATransPartBoughtAmendCustModel) {
		if(lstDAATransPartBoughtAmendCustModel != null && lstDAATransPartBoughtAmendCustModel.size() > 0)
			return lstDAATransPartBoughtAmendCustModel.get(0).getParentSysSeq();
		else
				return null;
		
	}
	
	public List<DAATransPartBoughtAmendCustExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAATransPartBoughtAmendCustExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAATransPartBoughtCustExposureModel> prntExp )
	{
		
		//SHD_A Do the net calculation for amend cases
		amendExp.forEach(amend->{
			if(prntMapLst.get(amend.getCbLimitDetailSysSeq()) != null) {
			//compare two lists
			List<DAATransPartBoughtCustExposureModel> trnExp =	prntExp.stream()
					.filter(prnt -> (amend.getDaaTransPartBoughtAmendCustModel().getCbSysSeq() == prnt.getDaaTransPartBoughtCustModel().getCbSysSeq() 
							&& amend.getDaaTransPartBoughtAmendCustModel().getActorTypeSysSeq() == prnt.getDaaTransPartBoughtCustModel().getActorTypeSysSeq()
							&& amend.getCbLimitDetailSysSeq() == (prnt.getCbLimitDetailSysSeq())
							//&& (amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(prnt.getGrossExposureAmt()) == 1 ) 
							) )
					.collect(Collectors.toList());

			//System.out.println("amendmentLst: "+  amendMapLst.get(amend.getCbLimitDetailSysSeq()) + " prntList: " + prntMapLst.get(amend.getCbLimitDetailSysSeq()));
			if( amendMapLst.get(amend.getCbLimitDetailSysSeq()).equals(prntMapLst.get(amend.getCbLimitDetailSysSeq()))) {
				System.out.println("inside Equal");

				if(trnExp != null && trnExp.size() > 0 ) {
					System.out.println("SHD_A: Daa Count " + trnExp.size());
					if ((amend.getCbLimitDetailSysSeq() == (trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1 )   )
					{
						calculateAndSetNetExp(amend,trnExp.get(0));
					}
					else if ((amend.getCbLimitDetailSysSeq() == (trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) <= 0 )   )
					{
						setZeroExposure(amend);
					}
				}
			}
			//if lists are not equal means tenor / intermediate is changes
			else if( (amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() == 2) // means LT->TN but tenor is changed
					|| (amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() > 2  // means LT->PD->TN (PD is same but tenor is changed
							&& amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(1).equals(prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(1)) )) 
				{
				System.out.println("inside Not Equal");
					int i = 1;
					if(amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() > 2 )
						i= 2;
//					System.out.println("prnt sysseq: " + prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(i) +" key = " + cbLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)));
//					System.out.println(" >= amend sysseq: " + amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(i) +" key = " + cbLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)));
					if(cbLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)) >=   cbLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)) )      
					{
//					System.out.println("inside amendment decrease of tenor");
						if(trnExp != null && trnExp.size() > 0 ) 
						{
//							System.out.println("tenor rows count" + trnExp.size());
							//tenor is decreased but amount is increased
							if (amend.getCbLimitDetailSysSeq() == (trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1    )
							{
//								System.out.println("updating exposures");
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
//					else
//					{
//						System.out.println("tenor is increased so no need to calculate instead block full");
//					}
				}
			}
		});
		
		return amendExp;
	}
	
	public void calculateAndSetNetExp(DAATransPartBoughtAmendCustExposureModel amend, DAATransPartBoughtCustExposureModel prntExp)
	{
		amend.setGrossExposureAmt(amend.getGrossExposureAmt().subtract(prntExp.getGrossExposureAmt()));
		amend.setGrossExposureAmtCV(amend.getGrossExposureAmtCV().subtract(prntExp.getGrossExposureAmtCV()));
			
		amend.setNetExposureAmt(amend.getNetExposureAmt().subtract(prntExp.getNetExposureAmt()));
		amend.setNetExposureAmtCV(amend.getNetExposureAmtCV().subtract(prntExp.getNetExposureAmtCV()));
				
		amend.setCummulativeExposureAmt(amend.getCummulativeExposureAmt().subtract(prntExp.getCummulativeExposureAmt()));
		amend.setCummulativeExposureAmtCV(amend.getCummulativeExposureAmtCV().subtract(prntExp.getCummulativeExposureAmtCV()));
	}
	
	public List<DAATransPartBoughtAmendCustExposureModel> restoreActualExposure(List<DAATransPartBoughtAmendCustExposureModel> lstDAATransPartBoughtAmendCustExposureModel, List<DAATransPartBoughtAmendCustExposureModel> netAmendExposurModel ){
		
		lstDAATransPartBoughtAmendCustExposureModel = lstDAATransPartBoughtAmendCustExposureModel.stream()
				.sorted(Comparator.comparingLong(DAATransPartBoughtAmendCustExposureModel::getSysSeq))
				.collect(Collectors.toList());
		netAmendExposurModel = netAmendExposurModel.stream()
				.sorted(Comparator.comparingLong(DAATransPartBoughtAmendCustExposureModel::getSysSeq))
				.collect(Collectors.toList());
		
		for( int  i=0 ;i<lstDAATransPartBoughtAmendCustExposureModel.size() ;i++)
		{
			if(lstDAATransPartBoughtAmendCustExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
				
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setGrossExposureAmt( netAmendExposurModel.get(i).getGrossExposureAmt());
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setGrossExposureAmtCV( netAmendExposurModel.get(i).getGrossExposureAmtCV());
				
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setNetExposureAmt( netAmendExposurModel.get(i).getNetExposureAmt());
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setNetExposureAmtCV( netAmendExposurModel.get(i).getNetExposureAmtCV());
				
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setCummulativeExposureAmt( netAmendExposurModel.get(i).getCummulativeExposureAmt());
				lstDAATransPartBoughtAmendCustExposureModel.get(i).setCummulativeExposureAmtCV( netAmendExposurModel.get(i).getCummulativeExposureAmtCV());
			}
		}
		
		return lstDAATransPartBoughtAmendCustExposureModel;
		
	
	}


	@Override
	public long getSysSeq(DAATransPartBoughtAmendCustModel obj) {

		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransPartBoughtAmendCustModel obj) {

		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransPartBoughtAmendCustModel obj) {

		return obj.getCbSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransPartBoughtAmendCustDetailModel obj) {

		return obj.getCbLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransPartBoughtAmendCustDetailModel obj) {

		return obj.getPrntCBLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransPartBoughtAmendCustDetailModel obj) {

		return obj.getDaaTransPartBoughtAmendCustModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransPartBoughtAmendCustDetailModel obj) {

		return obj.getCbLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransPartBoughtAmendCustExposureModel obj) {

		return obj.getCbLimitDetailSysSeq();
	}

	@Override
	public long getSysSeqLD(CBLimitDetailModel obj) {

		return obj.getSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeqLD(CBLimitDetailModel obj) {

		return obj.getLmtEntitySysSeq();
	}

	@Override
	public Long getPrntDETSysSeqLD(CBLimitDetailModel obj) {

		return obj.getPrntDETSysSeq();
	}

	@Override
	public String getLmtKeyLD(CBLimitDetailModel obj) {

		return obj.getLmtKey();
	}

	@Override
	public BigDecimal getSubmitAmtCVLD(CBLimitDetailModel obj) {

		return obj.getSubmitAmtCV();
	}

	@Override
	public int getIsGrossLmtLD(CBLimitDetailModel obj) {

		return obj.getCbLimitTypeInfoModel().getSysLimittypeModel().getIsGrossLmt();
	}

	@Override
	public BigDecimal getGrossExpDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getGrossExposureAmt();
	}

	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getNetExposureAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	@Override
	public void setCumExpCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}

	@Override
	public void setSubmitAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {

		obj.setSubmitAmtCV(value);

	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {

		return obj.getSubmittedAmtCV();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);

	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj) {

		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);

	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getBlockedAmtCV();

	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCV(value);

	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getBlockedAmt();

	}

	@Override
	public void setBlockedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);

	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV(value);

	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);

	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getMitigatedAmtCV();

	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);

	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getMitigationAmt();

	}

	@Override
	public void setMitigationAmtDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);

	}

	@Override
	public BigDecimal getBlockAmtCVLD(CBLimitDetailModel obj) {
		
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		
		obj.setBlkAmtCV(value);
	}

	@Override
	public BigDecimal getUtilizeAmtCVLD(CBLimitDetailModel obj) {
		
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		
		obj.setUtlzAmtCV(value);
	}

	@Override
	public BigDecimal getMitigationAmtCVLD(CBLimitDetailModel obj) {
		
		return obj.getMtgAmtCv();
	}

	@Override
	public void setMitigationAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		
		obj.setMtgAmtCv(value);
	}

	@Override
	public String getLmtKeyDAAD(DAATransPartBoughtAmendCustDetailModel obj) {
		
		return obj.getCbLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getApprovedDistEffectsAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setApprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getUnapprovedDistEffectsAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransPartBoughtAmendCustExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransPartBoughtAmendCustExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getBlockAmtCVLDR(CBLimitReservationModel obj) {
		
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		
		obj.setBlkAmtCV(Value);

	}

	@Override
	public BigDecimal getUtilizeAmtCVLDR(CBLimitReservationModel obj) {
		
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		
		obj.setUtlzAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtCVLDR(CBLimitReservationModel obj) {
		
		return obj.getResAmtCV();
	}

	@Override
	public void setAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		
		obj.setResAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtLDR(CBLimitReservationModel obj) {
		
		return obj.getResAmt();
	}

	@Override
	public void setAmtLDR(CBLimitReservationModel obj, BigDecimal Value) {
		
		obj.setResAmt(Value);
	}

	@Override
	public Long getSysSeqLR(CBLimitReservationModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public Long getActorSysSeqLR(CBLimitReservationModel obj) {
		
		return obj.getCbLmtDetailSysSeq();
	}

}
