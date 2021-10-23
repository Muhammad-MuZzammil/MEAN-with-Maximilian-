package com.corrtec.corrrisk.dealaction.transactionamendment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.transaction.DealActionCtryTrans;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;

@Service
public class DealActionCtryTransAmend extends
	BlockUnBlockLimit<CtryLimitDetailModel, CtryLimitReservationModel, DAATransAmendCtryModel, DAATransAmendCtryDetailModel, DAATransAmendCtryExposureModel, DAATransCtryExposureModel> {

private CtryLimitReservationService ctryLimitReservationService;
private CtryLimitDetailService ctryLimitDetailService;
 
private DAATransAmendCtryRepository daaTransAmendCtryRepository;
private DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository;
private DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository;
private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;

//private DAATransCtryRepository daaTransCtryRepository;
//private DAATransCtryDetailRepository daaTransCtryDetailRepository;
private DAATransCtryExposureRepository daaTransCtryExposureRepository;

private DealActionCtryTrans dealActionCtryTrans;

private List<DAATransAmendCtryModel> lstDAATransAmendCtryModel;
private List<DAATransAmendCtryDetailModel> lstDAATransAmendCtryDetailModel;
private List<DAATransAmendCtryExposureModel> lstDAATransAmendCtryExposureModel;

	@Autowired
	public DealActionCtryTransAmend(CtryLimitDetailService ctryLimitDetailService,
		DAATransAmendCtryRepository daaTransAmendCtryRepository, DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository,
		DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
		CtryLimitReservationService ctryLimitReservationService,DealActionCtryTrans dealActionCtryTrans
		,DAATransCtryExposureRepository daaTransCtryExposureRepository
		//,	DAATransCtryRepository daaTransCtryRepository,DAATransCtryDetailRepository daaTransCtryDetailRepository
		) 
	{
		super(workflowLimitBlockRuleService);
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.daaTransAmendCtryRepository = daaTransAmendCtryRepository;
		this.daaTransAmendCtryDetailRepository = daaTransAmendCtryDetailRepository;
		this.daaTransAmendCtryExposureRepository = daaTransAmendCtryExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.ctryLimitReservationService = ctryLimitReservationService;
		this.dealActionCtryTrans = dealActionCtryTrans;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
//		this.daaTransCtryRepository = daaTransCtryRepository;
//		this.daaTransCtryDetailRepository = daaTransCtryDetailRepository;
	}

	public void executeWorkFlow(Long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
		EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {
	
		loadTransAmendData(pvlDealSysSeq);
		
		if(lstDAATransAmendCtryModel == null || lstDAATransAmendCtryModel.size() < 1)
			return;
		
		List<CtryLimitDetailModel> lstCtryLimitDetailModel = new ArrayList<CtryLimitDetailModel>();
		List<CtryLimitReservationModel> lstCtryLimitReservationModel = new ArrayList<CtryLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap<Long, Long>();
		lstDAATransAmendCtryModel.forEach(p -> {
			if (!actorList.containsKey((p.getCtrySysSeq()))) {
				lstCtryLimitDetailModel.addAll(ctryLimitDetailService
						.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(p.getCtrySysSeq(), pvlLegalEntitySysSeq));
			}
		});
		actorList.clear();
		lstDAATransAmendCtryDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) {
				if (!actorList.containsKey((p.getReservationSysSeq()))) {
					lstCtryLimitReservationModel.addAll(
							ctryLimitReservationService.getCtryLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();
		
		//-----------Net Amount Calculation for Amentment cases-----------------
		
		
		
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAATransAmendCtryModel); 
		
		
		List<DAATransCtryExposureModel> daaTransCtryExp = 	daaTransCtryExposureRepository.getDAATransCtryExposureModel(prntDealSysSeq);
//		System.out.println(" TransAmend Ctry ActionCode " + pvlActionCode + " performedonlevel " + pvlActionPrfmLmt);
//		for(int i=0 ; i < daaTransCtryExp.size() ;i++ ) {
//		
//			System.out.println("SHD_A: TransExposure  netEXP CV "+  daaTransCtryExp.get(i).getNetExpAmtCV() + " app effect  "   + daaTransCtryExp .get(i).getAppDistEffectAmtCV() );
//
//		}
		
		
		//System.out.println("daa transctry exp" + daaTransCtryExp.size() );
		Map<Long, List<Long>>  transMapLmt  = dealActionCtryTrans.getlimitMapList(prntDealSysSeq);
		
		Map<Long, List<Long>>  transAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAATransAmendCtryModel,lstDAATransAmendCtryDetailModel,lstDAATransAmendCtryExposureModel);
		
		List<DAATransAmendCtryExposureModel> netAmendExposurModel = lstDAATransAmendCtryExposureModel.get(0).copy(lstDAATransAmendCtryExposureModel) ;
		//System.out.println(" netAmendExposurModel is " + netAmendExposurModel  + " size " + netAmendExposurModel.size());
		//List<DAATransAmendCtryExposureModel> netAmendExposurModel = new ArrayList<DAATransAmendCtryExposureModel>(lstDAATransAmendCtryExposureModel) ;
		
		lstDAATransAmendCtryExposureModel  = updateNetAmendExposureAmt(transAmendMapLmt, lstDAATransAmendCtryExposureModel, transMapLmt,daaTransCtryExp);
		
		
		
		//----------------------------		

//		for(int i=0 ; i < lstDAATransAmendCtryExposureModel.size() ;i++ ) {
//			//System.out.println("SHD_A: After Expsore LSTDAA " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt()  + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() +  " app effect  " + lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV() + " unappeff " +  lstDAATransAmendCtryExposureModel.get(i).getUnAppDistEffectAmt()   + " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt()+ " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());	
//			System.out.println("SHD_A: Before blockunvblock Expsore LSTDAA Blocked amt " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt() + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() + " app effect  " +  lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV()+ " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt() + " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());
//
//		}
//		System.out.println("executeing workflow Country");
		blockUnBlockLimitDetail(lstCtryLimitDetailModel, lstCtryLimitReservationModel, lstDAATransAmendCtryModel,
				lstDAATransAmendCtryDetailModel, lstDAATransAmendCtryExposureModel, pvlDealSysSeq, pveDealType,
				pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);
		
		//System.out.println("Worlflow action  " + pvlActionCode + " pvlActionPrfmLmt "+ pvlActionPrfmLmt);
//		for(int i=0 ; i < lstDAATransAmendCtryExposureModel.size() ;i++ ) {
//			//System.out.println("SHD_A: Before Expsore LSTDAA Blocked amt " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt() + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() + " app effect  " + lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV() + " unappeff " +  lstDAATransAmendCtryExposureModel.get(i).getUnAppDistEffectAmt()   + " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt() + " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());	
//			System.out.println("SHD_A: After blockunblock LSTDAA Blocked amt " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt() + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() + " app effect  " + lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV()+ " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt() + " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());
//		}
		
		lstDAATransAmendCtryExposureModel = restoreActualExposure(lstDAATransAmendCtryExposureModel, netAmendExposurModel );
		
//		for(int i=0 ; i < lstDAATransAmendCtryExposureModel.size() ;i++ ) {
//			//System.out.println("SHD_A: After Expsore LSTDAA " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt()  + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() +  " app effect  " + lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV() + " unappeff " +  lstDAATransAmendCtryExposureModel.get(i).getUnAppDistEffectAmt()   + " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt()+ " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());	
//			System.out.println("SHD_A: After restoreActualExposure LSTDAA Blocked amt " +lstDAATransAmendCtryExposureModel.get(i).getBlockedAmt() + " netEXP CV "+  lstDAATransAmendCtryExposureModel.get(i).getNetExpAmtCV() + " app effect  " + lstDAATransAmendCtryExposureModel.get(i).getAppDistEffectAmtCV()  + " netamend esxp "  + netAmendExposurModel .get(i).getBlockedAmt() + " netEXP CV "+  netAmendExposurModel.get(i).getNetExpAmtCV());
//
//		}
		
		ctryLimitDetailService.saveList(lstCtryLimitDetailModel);
		ctryLimitReservationService.saveList(lstCtryLimitReservationModel);
		daaTransAmendCtryExposureRepository.saveAll(lstDAATransAmendCtryExposureModel);
		
		//System.out.println("Completed  workflow Country");
		
		lstDAATransAmendCtryModel = null;
		lstDAATransAmendCtryDetailModel = null;
		lstDAATransAmendCtryExposureModel = null;
		daaTransCtryExp = null;
	
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public void loadTransAmendData(Long pvlDealSysSeq) {
		//System.out.println("inside load data for "+ pvlDealSysSeq);
		lstDAATransAmendCtryModel = daaTransAmendCtryRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransAmendCtryDetailModel = daaTransAmendCtryDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransAmendCtryExposureModel = daaTransAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pvlDealSysSeq);
		//System.out.println(" Blockun Block net Exp CV: " + lstDAATransAmendCtryExposureModel.get(0).getNetExpAmtCV() + " Net Exp : " + lstDAATransAmendCtryExposureModel.get(0).getNetExpAmtCV());
		
		lstDAATransAmendCtryModel = lstDAATransAmendCtryModel.stream().filter(a -> getIsBlockLimitDAA(a) == 1)
				.collect(Collectors.toList());
	
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {
		List<DAATransAmendCtryExposureModel> daaTansAmendCtryExposureModel = daaTransAmendCtryExposureRepository
				.findAllCtryExpByDealSysSeq(transSysSeq);
		
		daaTansAmendCtryExposureModel.forEach(t -> {
			t.setGrossExpAmt(t.getGrossExpAmt().subtract(reduceByAmt));
			t.setGrossExpAmtCV(t.getGrossExpAmtCV().subtract(reduceByAmtCV));
			
			t.setNetExpAmt(t.getNetExpAmt().subtract(reduceByAmt));
			t.setNetExpAmtCV(t.getNetExpAmtCV().subtract(reduceByAmtCV));
			
			t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(reduceByAmt));
			t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(reduceByAmtCV));
		
			t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
			t.setUtilizedAmtCv(t.getUtilizedAmtCv().subtract(reduceByAmtCV));
		
		});
		
		daaTransAmendCtryExposureRepository.saveAll(daaTansAmendCtryExposureModel);
		daaTansAmendCtryExposureModel = null;
	
	}


	
	Long getParentDealSysSeqFromDAA(List<DAATransAmendCtryModel> lstDAATransAmendCtryModel) {
		
		if(lstDAATransAmendCtryModel != null && lstDAATransAmendCtryModel.size() > 0)
			return lstDAATransAmendCtryModel.get(0).getParentDealSysSeq();
		else
				return null;
		
	}
	
	
	public List<DAATransAmendCtryExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAATransAmendCtryExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAATransCtryExposureModel> prntExp )
	{
		
		//SHD_A Do the net calculation for amend cases
		amendExp.forEach(amend->{
			
		if(prntMapLst.get(amend.getCtryLimitDetailSysSeq()) != null) {

			List<DAATransCtryExposureModel> trnExp =	prntExp.stream()
					.filter(prnt -> (amend.getDaaTransAmendCtryModel().getCtrySysSeq() == prnt.getDaaTransCtryModel().getCtrySysSeq() 
							&& amend.getDaaTransAmendCtryModel().getActorTypeSysSeq() == prnt.getDaaTransCtryModel().getActorTypeSysSeq()
							&& amend.getCtryLimitDetailSysSeq().equals(prnt.getCtryLimitDetailSysSeq())
							//&& (amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(prnt.getGrossExposureAmt()) == 1 ) 
							) )
					.collect(Collectors.toList());
			//compare two lists
			if( amendMapLst.get(amend.getCtryLimitDetailSysSeq()).equals(prntMapLst.get(amend.getCtryLimitDetailSysSeq()))) {
				if(trnExp != null && trnExp.size() > 0 ) {
					//System.out.println("SHD_A: Daa Count " + trnExp.size());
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
				//System.out.println("inside Not Equal");
					int i = 1;
					if(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).size() > 2 )
						i= 2;
					
					//System.out.println("size of amend list: " + amend.getCtryLimitDetailSysSeq() + " size " + amendMapLst.get(amend.getCtryLimitDetailSysSeq()).size() + " value of i " + i);
					//System.out.println("prnt sysseq: " + prntMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i) );
					//System.out.println( " key = " + ctryLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)));
					//System.out.println(" >= amend sysseq: " + amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i) +" key = " + ctryLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)));
					//System.out.println(" key = " + ctryLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)));
					if( ctryLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)) >=   ctryLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCtryLimitDetailSysSeq()).get(i)) )      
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
		
//		System.out.println("SHD_A NET CUM");
//		amendExp.forEach(t->{
//			System.out.println( t.getSysSeq() +  " Grss " + t.getGrossExpAmtCV() + " net " +t.getNetExpAmtCV() + " cum " + t.getCumulativeExpAmtCV() + " appdis " + t.getAppDistEffectAmtCV() );
//		});
//		
		
		return amendExp;
	}
	
	
	public void calculateAndSetNetExp(DAATransAmendCtryExposureModel amend,DAATransCtryExposureModel prntExp)
	{
		//System.out.println("SHD_A:Before Calculate NET EXP TA net = " + amend.getNetExpAmt() + " T Net " + prntExp.getNetExpAmt());
		amend.setGrossExpAmt(amend.getGrossExpAmt().subtract(prntExp.getGrossExpAmt()).compareTo(BigDecimal.ZERO) < 0  ? BigDecimal.ZERO : amend.getGrossExpAmt().subtract(prntExp.getGrossExpAmt()) );
		amend.setGrossExpAmtCV(amend.getGrossExpAmtCV().subtract(prntExp.getGrossExpAmtCV()));
			
		amend.setNetExpAmt(amend.getNetExpAmt().subtract(prntExp.getNetExpAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getNetExpAmt().subtract(prntExp.getNetExpAmt()));
		amend.setNetExpAmtCV(amend.getNetExpAmtCV().subtract(prntExp.getNetExpAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getNetExpAmtCV().subtract(prntExp.getNetExpAmtCV()));
				
		amend.setCumulativeExpAmt(amend.getCumulativeExpAmt().subtract(prntExp.getCumulativeExpAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getCumulativeExpAmt().subtract(prntExp.getCumulativeExpAmt()));
		amend.setCumulativeExpAmtCV(amend.getCumulativeExpAmtCV().subtract(prntExp.getCumulativeExpAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getCumulativeExpAmtCV().subtract(prntExp.getCumulativeExpAmtCV()));
		
		
		amend.setAppDistEffectAmt(amend.getAppDistEffectAmt().subtract(prntExp.getAppDistEffectAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getAppDistEffectAmt().subtract(prntExp.getAppDistEffectAmt()));
		amend.setAppDistEffectAmtCV(amend.getAppDistEffectAmtCV().subtract(prntExp.getAppDistEffectAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getAppDistEffectAmtCV().subtract(prntExp.getAppDistEffectAmtCV()));
		//System.out.println("SHD_A: " + amend.getSysSeq() +  " After Subtaction  Calculate NET EXP TA net = " + amend.getNetExpAmt() + " T Net " + prntExp.getNetExpAmt() + " prnt sysseq " + prntExp.getSysSeq() ) ;
	}
	
	public List<DAATransAmendCtryExposureModel> restoreActualExposure(List<DAATransAmendCtryExposureModel> lstDAATransAmendCtryExposureModel, List<DAATransAmendCtryExposureModel> netAmendExposurModel ){
		
		lstDAATransAmendCtryExposureModel = lstDAATransAmendCtryExposureModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendCtryExposureModel::getSysSeq))
				.collect(Collectors.toList());
		netAmendExposurModel = netAmendExposurModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendCtryExposureModel::getSysSeq))
				.collect(Collectors.toList());
		
		for( int  i=0 ;i<lstDAATransAmendCtryExposureModel.size() ;i++)
		{
			if(lstDAATransAmendCtryExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
				
				lstDAATransAmendCtryExposureModel.get(i).setGrossExpAmt( netAmendExposurModel.get(i).getGrossExpAmt());
				lstDAATransAmendCtryExposureModel.get(i).setGrossExpAmtCV( netAmendExposurModel.get(i).getGrossExpAmtCV());
				
				lstDAATransAmendCtryExposureModel.get(i).setNetExpAmt( netAmendExposurModel.get(i).getNetExpAmt());
				lstDAATransAmendCtryExposureModel.get(i).setNetExpAmtCV( netAmendExposurModel.get(i).getNetExpAmtCV());
				
				lstDAATransAmendCtryExposureModel.get(i).setCumulativeExpAmt( netAmendExposurModel.get(i).getCumulativeExpAmt());
				lstDAATransAmendCtryExposureModel.get(i).setCumulativeExpAmtCV( netAmendExposurModel.get(i).getCumulativeExpAmtCV());
				
				lstDAATransAmendCtryExposureModel.get(i).setAppDistEffectAmt( netAmendExposurModel.get(i).getAppDistEffectAmt());
				lstDAATransAmendCtryExposureModel.get(i).setAppDistEffectAmtCV( netAmendExposurModel.get(i).getAppDistEffectAmtCV());
				
				
			}
		}
		
		return lstDAATransAmendCtryExposureModel;
		
	
	}
	
	

		
//		amendExp.forEach(amend->{
//			//compare two lists
//			if( amendMapLst.get(amend.getCtryLimitDetailSysSeq()).equals(prntMapLst.get(amend.getCtryLimitDetailSysSeq()))) {
//				
//				//id amenment's exposure is greater then trans exposure then block with (amend - trans) 
//				if( amend.getGrossExpAmt().compareTo(prntExp.get(0).getGrossExpAmt()) == 1 )
//				{
//					for(int i = 0 ;i< prntExp.size();i++) {
//						if(amend.getCtryLimitDetailSysSeq().equals(prntExp.get(i).getCtryLimitDetailSysSeq())) 
//						{
//							amend.setGrossExpAmt(amend.getGrossExpAmt().subtract(prntExp.get(i).getGrossExpAmt()));
//							amend.setGrossExpAmtCV(amend.getGrossExpAmtCV().subtract(prntExp.get(i).getGrossExpAmtCV()));
//							
//							amend.setNetExpAmt(amend.getNetExpAmt().subtract(prntExp.get(i) .getNetExpAmt()));
//							amend.setNetExpAmtCV(amend.getNetExpAmtCV().subtract(prntExp.get(i) .getNetExpAmtCV()));
//							
//							amend.setCumulativeExpAmt(amend.getCumulativeExpAmt().subtract(prntExp.get(i) .getCumulativeExpAmt()));
//							amend.setCumulativeExpAmtCV(amend.getCumulativeExpAmtCV().subtract(prntExp.get(i) .getCumulativeExpAmtCV()));
//							prntExp.remove(i);
//						}
//					}
//				}
//			}
//		});
//		
//		return amendExp;
//	}
	
	
	
	


	@Override
	public long getSysSeq(DAATransAmendCtryModel obj) {
		return obj.getSysSeq();
	}
	
	@Override
	public byte getIsBlockLimitDAA(DAATransAmendCtryModel obj) {
		return obj.getIsBlockLimit();
	}
	
	@Override
	public long getActorSysSeqDAA(DAATransAmendCtryModel obj) {
		return obj.getCtrySysSeq();
	}
	
	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransAmendCtryDetailModel obj) {
		return obj.getCtryLimitDetailSysSeq();
	}
	
	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransAmendCtryDetailModel obj) {
		return obj.getParentLimitDetailSysSeq();
	}
	
	@Override
	public long getPrntActorDAASysSeq(DAATransAmendCtryDetailModel obj) {
		return obj.getDaaTransAmendCtryModel().getSysSeq();
	}
	
	@Override
	public long getLmtEntitySysSeqDAAD(DAATransAmendCtryDetailModel obj) {
		return obj.getCtryLimitDetailModel().getLmtEntitySysSeq();
	}
	
	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransAmendCtryExposureModel obj) {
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
	public BigDecimal getGrossExpDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}
	
	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}
	
	@Override
	public BigDecimal getNetExpDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getNetExpAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getNetExpAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}
	
	@Override
	public void setGrossExpDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmtCV(value);
	}
	
	@Override
	public void setCumExpDAADE(DAATransAmendCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmt(Value);
	}
	
	@Override
	public void setCumExpCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmtCV(Value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getSubmittedAmtCv();
	}
	
	@Override
	public void setSubmittedAmtCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCv(value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public void setSubmittedAmtDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getBlockedAmtCv();
	}
	
	@Override
	public void setBlockedAmtCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCv(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getBlockedAmt();
	}
	
	@Override
	public void setBlockedAmtDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}
	
	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getUtilizedAmtCv();
	}
	
	@Override
	public void setUtilizedAmtCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCv(value);
	}
	
	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public void setUtilizedAmtDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getMitigationAmtCv();
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmtCv(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getMitigationAmt();
	}
	
	@Override
	public void setMitigationAmtDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);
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
	public String getLmtKeyDAAD(DAATransAmendCtryDetailModel obj) {
		return obj.getCtryLimitDetailModel().getLmtKey();
	}
	
	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getAppDistEffectAmtCV();
	}
	
	@Override
	public void setAppDistEffectsCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmtCV(value);
	}
	
	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public void setAppDistEffectsDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmtCV(value);
	}
	
	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransAmendCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAATransAmendCtryExposureModel obj, BigDecimal value) {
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
