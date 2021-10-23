package com.corrtec.corrrisk.dealaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.common.enums.*;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleModel;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstLimitHead;

public abstract class BlockUnBlockLimit<LD, LR, DAA, DAAD, DAADE,DAADPE > {

	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;

	@Autowired
	public BlockUnBlockLimit(WorkflowLimitBlockRuleService workflowLimitBlockRuleService) {
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;

	}

	List<DAA> lstDealApplicable;

	private WorkflowLimitBlockRuleModel submitWFLmtBlkRuleGross;
	private WorkflowLimitBlockRuleModel submitWFLmtBlkRuleNet;
	private WorkflowLimitBlockRuleModel blockWFLmtBlkRuleGross;
	private WorkflowLimitBlockRuleModel blockWFLmtBlkRuleNet;
	private WorkflowLimitBlockRuleModel utilizeWFLmtBlkRuleGross;
	private WorkflowLimitBlockRuleModel utilizeWFLmtBlkRuleNet;
	private WorkflowLimitBlockRuleModel mitigationWFLmtBlkRuleGross;
	private WorkflowLimitBlockRuleModel mitigationWFLmtBlkRuleNet;

	public List<LD> blockUnBlockLimitDetail(List<LD> lmtDetail, List<LR> lmtReserve, List<DAA> dealApplicable,
			List<DAAD> dealApplicableDetail, List<DAADE> dealApplicableDetailExp, Long pvlDealSysSeq,
			EnumDealType pveDealType, long pvlLegalEntitySysSeq, EnumSysDealAction pvlActionCode,
			EnumDealActionPerformed pvlActionPrfmLmt) {
		Map<Long, LD> mapLimitDetailAll = new HashMap<>();
		Map<Long, LR> mapLimitDetailReservationAll = new HashMap<>();
		Map<Long, List<Long>> mapBlockLimitDetail = new HashMap<>();

		loadWorkFlowLimitBlockRule();
		indexLimitDetail(lmtDetail, mapLimitDetailAll);
		indexLimitDetailReservation(lmtReserve, mapLimitDetailReservationAll);
		mapBlockLimitDetail = indexBlockLimitDetail(lmtDetail,dealApplicable,dealApplicableDetail,dealApplicableDetailExp,mapBlockLimitDetail);
		// ---------Shahid Ali-------

//		dealApplicable.forEach(p -> {
//			System.out.println("filter Lt Rows");
//			List<DAAD> eachActorDAATransCustDetailModel = dealApplicableDetail.stream()
//					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) == getPrntActorLimitDetailSysSeqDAAD(q))
//							&& getPrntActorDAASysSeq(q) == getSysSeq(p))
//					.collect(Collectors.toList());
//			System.out.println("filter tenor Rows");
//			List<DAAD> tenorActorDAATransCustDetailModel = dealApplicableDetail.stream()
//					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) != getPrntActorLimitDetailSysSeqDAAD(
//							q)) /* && getPrntActorDAASysSeq(q) == getSysSeq(p) */)
//					.collect(Collectors.toList());
//
//
//			for (DAAD lTLoop : eachActorDAATransCustDetailModel) {
//				System.out.println("Loop start on Lt Rows Lt Count=" + getActorLimitDetailSysSeqDAAD(lTLoop));
//				Long globalLmtSysSeq = getActorLimitDetailSysSeqDAAD(lTLoop);
//				Long compareLmtSysSeq = globalLmtSysSeq;
//				mapBlockLimitDetail.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>())
//						.add(globalLmtSysSeq);
//
//				for (int i = 0; i < tenorActorDAATransCustDetailModel.size(); i++) {
//
//					if (getPrntActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == compareLmtSysSeq ) 
//					{
//						if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == 100l) 
//						{
//							getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i));
//
//							final Long locTempVariable = compareLmtSysSeq;
//
//							final int tempOfi = i;
//
//							List<LD> tempTnrList = lmtDetail.stream()
//									.filter(tnr -> ((getPrntDETSysSeqLD(tnr) == null ? Long.valueOf("-1")
//											: (getPrntDETSysSeqLD(tnr))).equals(locTempVariable))
//											&& (getLmtEntitySysSeqLD((tnr)).equals(Long.valueOf(100l)))) 
//																										
//									.collect(Collectors.toList());
//							tempTnrList.forEach(tnorIndex -> {
//								if (Long.parseLong(getLmtKeyLD(tnorIndex)) <= Long
//										.parseLong(getLmtKeyDAAD(tenorActorDAATransCustDetailModel.get(tempOfi)))) {
//									mapBlockLimitDetail
//											.computeIfAbsent(globalLmtSysSeq,
//													lstlmtDtlBlockingSysSeq -> new ArrayList<Long>())
//											.add(getSysSeqLD(tnorIndex));
//								}
//							});
//							tempTnrList = null;
//
//						} else if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 100l
//								&& getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 1l) {
//
//							compareLmtSysSeq = getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i));
//
//							mapBlockLimitDetail.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>())
//									.add(compareLmtSysSeq);
//							i = -1;
//
//						}
//					}
//
//				}
//			}
//		});
		
		

		switch (pvlActionCode) {
		case BlockLimit:
			blockLimit(mapLimitDetailAll, mapLimitDetailReservationAll, dealApplicableDetailExp, pvlActionPrfmLmt,
					mapBlockLimitDetail);

			return lmtDetail;
		case UnBlockLimit:
			unBlockLimit(mapLimitDetailAll, mapLimitDetailReservationAll, dealApplicableDetailExp, pvlActionPrfmLmt,
					mapBlockLimitDetail);
			return lmtDetail;
		default:
			return null;
		}

	}
	
	
	public Map<Long, List<Long>> indexBlockLimitDetail(List<LD> lmtDetail, List<DAA> dealApplicable,
			List<DAAD> dealApplicableDetail, List<DAADE> dealApplicableDetailExp,Map<Long, List<Long>> mapBlockLimitDetail) 
	{
		dealApplicable.forEach(p -> {
			//p = dealApplicableActor
			//q = dealApplicableActorDetail
			System.out.println("filter all Lt Rows for DAA each actor one by one. DAAD.LmtDtl_SysSeq == DAAD.Pnt_Lmt_SysSeq && DAA.DAA_SysSeq == DAAD.DAA_SysSeq");
			List<DAAD> eachActorDAATransCustDetailModel = dealApplicableDetail.stream()
					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) == getPrntActorLimitDetailSysSeqDAAD(q))
							&& getPrntActorDAASysSeq(q) == getSysSeq(p))
					.collect(Collectors.toList());
			
			System.out.println("filter Other rows tenor and intermediate Rows ");
			List<DAAD> tenorActorDAATransCustDetailModel = dealApplicableDetail.stream()
					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) != getPrntActorLimitDetailSysSeqDAAD(q)) 
							/* && getPrntActorDAASysSeq(q) == getSysSeq(p) */)
					.collect(Collectors.toList());

			//Start loop on LT Rows for LT-PD-TN cases
			for (DAAD lTLoop : eachActorDAATransCustDetailModel) {
				System.out.println("Loop start on Lt Rows Lt Count=" + getActorLimitDetailSysSeqDAAD(lTLoop));
				Long globalLmtSysSeq = getActorLimitDetailSysSeqDAAD(lTLoop);
				Long compareLmtSysSeq = globalLmtSysSeq;
				//add parent node list LT - arrary
				mapBlockLimitDetail.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>())
						.add(globalLmtSysSeq);

				for (int i = 0; i < tenorActorDAATransCustDetailModel.size(); i++) {

					//compare tenor's Prnt Limit detail sysseq with current LT node: if Yes then its tenor Limit
					if (getPrntActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == compareLmtSysSeq ) 
					{
						// if it is TN row
						if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == 100l) 
						{
							//getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i));
							//yes its tenor row
							final Long locTempVariable = compareLmtSysSeq;

							final int tempOfi = i;
							
							// get Tenor all tenors of current LT Row ( compareLmtSysSeq or locTempVariable)
							List<LD> tempTnrList = lmtDetail.stream()
									.filter(tnr -> ((getPrntDETSysSeqLD(tnr) == null ? Long.valueOf("-1"): (getPrntDETSysSeqLD(tnr))).equals(locTempVariable))
															&& (getLmtEntitySysSeqLD((tnr)).equals(Long.valueOf(100l)))) 
									.collect(Collectors.toList());

							
							// add all smallest tenors for blocking
							tempTnrList.forEach(tnorIndex -> {
								if (Long.parseLong(getLmtKeyLD(tnorIndex)) <= Long.parseLong(getLmtKeyDAAD(tenorActorDAATransCustDetailModel.get(tempOfi)))) 
								{
									mapBlockLimitDetail.computeIfAbsent(globalLmtSysSeq,lstlmtDtlBlockingSysSeq -> new ArrayList<Long>()).add(getSysSeqLD(tnorIndex));
								}
							});
							tempTnrList = null;

						} //else of tenor match mean it is PD  row
						else if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 100l
								&& getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 1l) {

							compareLmtSysSeq = getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i));

							mapBlockLimitDetail.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>()).add(compareLmtSysSeq);
							i = -1;

						}
					}

				}
			}
		});
		
		
		
//		mapBlockLimitDetail.forEach( t-> {
//			System.out.println(t);
//		});
		System.out.println("loop on BlockLimitDetail");
		for (Long key : mapBlockLimitDetail.keySet()) {
			System.out.println(key);
			System.out.println(mapBlockLimitDetail.get(key));
		}
		return mapBlockLimitDetail;
		
		
	}
	
	public Map<Long, List<Long>> indexDAALmtSysSeqForIsLimitChange(List<DAA> dealApplicable,
			List<DAAD> dealApplicableDetail, List<DAADE> dealApplicableDetailExp) 
	{
		Map<Long, List<Long>> mapLmtSysSeqList = new HashMap<>();
		
		dealApplicable.forEach(p -> {
			//p = dealApplicableActor
			//q = dealApplicableActorDetail
			System.out.println("filter all Lt Rows for DAA each actor one by one. DAAD.LmtDtl_SysSeq == DAAD.Pnt_Lmt_SysSeq && DAA.DAA_SysSeq == DAAD.DAA_SysSeq");
			List<DAAD> eachActorDAATransCustDetailModel = dealApplicableDetail.stream()
					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) == getPrntActorLimitDetailSysSeqDAAD(q))
							&& getPrntActorDAASysSeq(q) == getSysSeq(p))
					.collect(Collectors.toList());
			
			System.out.println("filter Other rows tenor and intermediate Rows ");
			List<DAAD> tenorActorDAATransCustDetailModel = dealApplicableDetail.stream()
					.filter(q -> (getActorLimitDetailSysSeqDAAD(q) != getPrntActorLimitDetailSysSeqDAAD(q)) 
							/* && getPrntActorDAASysSeq(q) == getSysSeq(p) */)
					.collect(Collectors.toList());

			//Start loop on LT Rows for LT-PD-TN cases
			for (DAAD lTLoop : eachActorDAATransCustDetailModel) {
				System.out.println("Loop start on Lt Rows Lt Count=" + getActorLimitDetailSysSeqDAAD(lTLoop));
				Long globalLmtSysSeq = getActorLimitDetailSysSeqDAAD(lTLoop);
				Long compareLmtSysSeq = globalLmtSysSeq;
				//add parent node list LT - arrary
				mapLmtSysSeqList.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>())
						.add(globalLmtSysSeq);

				for (int i = 0; i < tenorActorDAATransCustDetailModel.size(); i++) {

					//compare tenor's Prnt Limit detail sysseq with current LT node: if Yes then its tenor Limit
					if (getPrntActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == compareLmtSysSeq ) 
					{
						// if it is TN row
						if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) == 100l) 
						{
							//yes its tenor row
							mapLmtSysSeqList.computeIfAbsent(globalLmtSysSeq,lstlmtDtlBlockingSysSeq -> new ArrayList<Long>()).add(getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)));
							

						} //else of tenor match mean it is PD  row
						else if (getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 100l
								&& getLmtEntitySysSeqDAAD(tenorActorDAATransCustDetailModel.get(i)) != 1l) {

							compareLmtSysSeq = getActorLimitDetailSysSeqDAAD(tenorActorDAATransCustDetailModel.get(i));

							mapLmtSysSeqList.computeIfAbsent(globalLmtSysSeq, lstlmtDtlBlockingSysSeq -> new ArrayList<Long>()).add(compareLmtSysSeq);
							i = -1;

						}
					}

				}
			}
		});
		
//		System.out.println("loop on BlockLimitDetail");
//		for (Long key : mapBlockLimitDetail.keySet()) {
//			System.out.println(key);
//			System.out.println(mapBlockLimitDetail.get(key));
//		}
		return mapLmtSysSeqList;
		
		
	}

	
//	public List<DAADE>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAADE> amendExp,Map<Long, List<Long>> prntMapLst,List<DAADPE> prntExp )
//	{
//		
//		//SHD_A Do the net calculation for amend cases
//		
//		amendExp.forEach(amend->{
//			//compare two lists
//			if( amendMapLst.get(getActorLimitDetailSysSeqDAADE(amend)).equals(prntMapLst.get(getActorLimitDetailSysSeqDAADE(amend)))) {
//				
//				//id amenment's exposure is greater then trans exposure then block with (amend - trans) 
//				if( getGrossExpCVDAADE(amend).compareTo(getGrossExpCVDAADE(prntExp.get(0)) == 1 )
//				{
//					setGrossExpCVDAADE((amend,  (getGrossExpCVDAADE(amend)) ))
//					
//				}
//				
//				//setNetExpDAADE(amend,)	
//				
//			}
//			
//		});
//		
//		
//		
//		
//		
//		
//		return amendExp;
//	}
//	
	

	public void blockLimit(Map<Long, LD> mapLmtDetail, Map<Long, LR> mapLmtReservation,
			List<DAADE> daaLtTransCustExposureModel, EnumDealActionPerformed BlockToColumn,
			Map<Long, List<Long>> mapBlockLimitDetail) {

		daaLtTransCustExposureModel.forEach(daaExp -> {

			List<Long> lstLmtDetailSysSeq = mapBlockLimitDetail.get(getActorLimitDetailSysSeqDAADE(daaExp));
			System.out.println("daade net exp " + getNetExpCVDAADE(daaExp));	
			lstLmtDetailSysSeq.forEach(x -> {

				switch (BlockToColumn) {
				case Submitted: // ConstantLimitHead.Submitted:

					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) 
					{
						if (submitWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{

							setSubmitAmtCVLD(mapLmtDetail.get(x),getSubmitAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setSubmittedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));
						} 
						else 
						{
							setSubmitAmtCVLD(mapLmtDetail.get(x),getSubmitAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setSubmittedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));
						}
					} 
					else 
					{
						if (submitWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							setSubmitAmtCVLD(mapLmtDetail.get(x),getSubmitAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setSubmittedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));
						} 
						else 
						{
							setSubmitAmtCVLD(mapLmtDetail.get(x),getSubmitAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setSubmittedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));
						}
					}

					break;

				case Blocked: // ConstantLimitHead.Submitted:
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) {
						if (submitWFLmtBlkRuleGross.getHitByGrossExp() == 1) {

							setBlockAmtCVLD(mapLmtDetail.get(x),
									getBlockAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							// --Reservation Block

							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).add(getGrossExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setBlockedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));

						} else {
							System.out.println("Block limit (IS GROSS 1 EXP )" + getNetExpCVDAADE(daaExp));

							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).add(getNetExpCVDAADE(daaExp)));

							// --Reservation Block

							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).add(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}


							setBlockedAmtDAADE(daaExp, getNetExpDAADE(daaExp));
							setBlockedAmtCVDAADE(daaExp, getNetExpCVDAADE(daaExp));
						}
					} else {
						if (submitWFLmtBlkRuleGross.getHitByGrossExp() == 1) {
							setBlockAmtCVLD(mapLmtDetail.get(x),
									getBlockAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).add(getGrossExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setBlockedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));

						} else {
							System.out.println("Block limit (IS GROSS else EXP )" + getNetExpCVDAADE(daaExp));
							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).add(getNetExpCVDAADE(daaExp)));

							// --Reservation Block

							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).add(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, getNetExpDAADE(daaExp));
							setBlockedAmtCVDAADE(daaExp, getNetExpCVDAADE(daaExp));
						}
					}

					break;

				case Utilized: // ConstantLimitHead.Submitted:
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) {
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) {

							setUtilizeAmtCVLD(mapLmtDetail.get(x),
									getUtilizeAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							
							// --Reservation Block

							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setUtilizeAmtCVLDR(tempLR, getUtilizeAmtCVLDR(tempLR).add(getGrossExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}

							setUtilizedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setUtilizedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));

						} else {

							setUtilizeAmtCVLD(mapLmtDetail.get(x),getUtilizeAmtCVLD(mapLmtDetail.get(x)).add(getNetExpCVDAADE(daaExp)));

							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setUtilizeAmtCVLDR(tempLR, getUtilizeAmtCVLDR(tempLR).add(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}

							setUtilizedAmtDAADE(daaExp, getNetExpDAADE(daaExp));
							setUtilizedAmtCVDAADE(daaExp, getNetExpCVDAADE(daaExp));

						}
					} 
					else 
					{
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							setUtilizeAmtCVLD(mapLmtDetail.get(x),getUtilizeAmtCVLD(mapLmtDetail.get(x)).add(getGrossExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setUtilizeAmtCVLDR(tempLR, getUtilizeAmtCVLDR(tempLR).add(getGrossExpCVDAADE(daaExp)));

							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
							setUtilizedAmtDAADE(daaExp, getGrossExpDAADE(daaExp));
							setUtilizedAmtCVDAADE(daaExp, getGrossExpCVDAADE(daaExp));
						} 
						else 
						{
							setUtilizeAmtCVLD(mapLmtDetail.get(x),getUtilizeAmtCVLD(mapLmtDetail.get(x)).add(getNetExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setUtilizeAmtCVLDR(tempLR, getUtilizeAmtCVLDR(tempLR).add(getNetExpCVDAADE(daaExp)));
							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
							setUtilizedAmtDAADE(daaExp, getNetExpDAADE(daaExp));
							setUtilizedAmtCVDAADE(daaExp, getNetExpCVDAADE(daaExp));

						}
					}
					break;

				case Mitigation: // ConstantLimitHead.Submitted:

					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) 
					{
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
						} 
						else 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));

							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1)
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
						}
					} 
					else 
					{
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));

							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
						} 
						else 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).add(bdMtgAmt));
							}
						}
					}

					break;
				}
			});
		});
	}

	public void unBlockLimit(Map<Long, LD> mapLmtDetail, Map<Long, LR> mapLmtReservation,List<DAADE> daaLtTransCustExposureModel, 
			EnumDealActionPerformed unBlockFrom,Map<Long, List<Long>> mapBlockLimitDetail) {


		daaLtTransCustExposureModel.forEach(daaExp -> {
			
			List<Long> lstLmtDetailSysSeq = mapBlockLimitDetail.get(getActorLimitDetailSysSeqDAADE(daaExp));

			lstLmtDetailSysSeq.forEach(x -> {
				switch (unBlockFrom) {
				case Submitted: // ConstantLimitHead.Submitted:
			
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) {
						if (blockWFLmtBlkRuleGross.getHitByGrossExp() == 1) {

							setSubmitAmtCVLD(mapLmtDetail.get(x),
									getSubmitAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, BigDecimal.ZERO);
							setSubmittedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						} else {

							setSubmitAmtCVLD(mapLmtDetail.get(x),
									getSubmitAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, BigDecimal.ZERO);
							setSubmittedAmtCVDAADE(daaExp, BigDecimal.ZERO);
						}
					} else {
						if (blockWFLmtBlkRuleGross.getHitByGrossExp() == 1) {
							setSubmitAmtCVLD(mapLmtDetail.get(x),
									getSubmitAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));


							setSubmittedAmtCVDAADE(daaExp, BigDecimal.ZERO);
						} else {
							setSubmitAmtCVLD(mapLmtDetail.get(x),
									getSubmitAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));
							setSubmittedAmtDAADE(daaExp, BigDecimal.ZERO);
							setSubmittedAmtCVDAADE(daaExp, BigDecimal.ZERO);
						}
					}

					break;

				case Blocked: // ConstantLimitHead.Submitted:
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) 
					{
						if (blockWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{

							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).subtract(getNetExpCVDAADE(daaExp)));

							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).subtract(getNetExpCVDAADE(daaExp)));
							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) {
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, BigDecimal.ZERO);
							setBlockedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						} 
						else 
						{
							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).subtract(getNetExpCVDAADE(daaExp)));

							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).subtract(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, BigDecimal.ZERO);
							setBlockedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						}
					} 
					else 
					{
						if (blockWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));

							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).subtract(getGrossExpCVDAADE(daaExp)));
							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));

							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}
							setBlockedAmtDAADE(daaExp, BigDecimal.ZERO);
							setBlockedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						} 
						else 
						{
							setBlockAmtCVLD(mapLmtDetail.get(x),getBlockAmtCVLD(mapLmtDetail.get(x)).subtract(getNetExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setBlockAmtCVLDR(tempLR, getBlockAmtCVLDR(tempLR).subtract(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							setBlockedAmtDAADE(daaExp, BigDecimal.ZERO);
							setBlockedAmtCVDAADE(daaExp, BigDecimal.ZERO);
						}
					}

					break;

				case Utilized: // ConstantLimitHead.Submitted:
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) {
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{

							setUtilizeAmtCVLD(mapLmtDetail.get(x),getUtilizeAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setUtilizeAmtCVLDR(tempLR,getUtilizeAmtCVLDR(tempLR).subtract(getGrossExpCVDAADE(daaExp)));
							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));

							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							// -----SHD----
							setUtilizedAmtDAADE(daaExp, BigDecimal.ZERO);
							setUtilizedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						} else {

							setUtilizeAmtCVLD(mapLmtDetail.get(x),
									getUtilizeAmtCVLD(mapLmtDetail.get(x)).subtract(getNetExpCVDAADE(daaExp)));

							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) {
								setUtilizeAmtCVLDR(tempLR,getUtilizeAmtCVLDR(tempLR).subtract(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							// -----SHD----
							setUtilizedAmtDAADE(daaExp, BigDecimal.ZERO);
							setUtilizedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						}
					} else {
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							setUtilizeAmtCVLD(mapLmtDetail.get(x),
									getUtilizeAmtCVLD(mapLmtDetail.get(x)).subtract(getGrossExpCVDAADE(daaExp)));

							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setUtilizeAmtCVLDR(tempLR,getUtilizeAmtCVLDR(tempLR).subtract(getGrossExpCVDAADE(daaExp)));
							}
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							setUtilizedAmtDAADE(daaExp, BigDecimal.ZERO);
							setUtilizedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						} 
						else 
						{
							setUtilizeAmtCVLD(mapLmtDetail.get(x),getUtilizeAmtCVLD(mapLmtDetail.get(x)).subtract(getNetExpCVDAADE(daaExp)));
							// --Reservation Block
							LR tempLR = mapLmtReservation.get(getSysSeqLD(mapLmtDetail.get(x)));
							if (tempLR != null && getActorSysSeqLR(tempLR) != null) 
							{
								setUtilizeAmtCVLDR(tempLR,getUtilizeAmtCVLDR(tempLR).subtract(getNetExpCVDAADE(daaExp)));
							}

							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));

							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}

							setUtilizedAmtDAADE(daaExp, BigDecimal.ZERO);
							setUtilizedAmtCVDAADE(daaExp, BigDecimal.ZERO);

						}
					}
					break;

				case Mitigation: // ConstantLimitHead.Submitted:
					if (this.getIsGrossLmtLD(mapLmtDetail.get(x)) == 1) 
					{
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}
						} 
						else 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}
						}
					} 
					else 
					{
						if (utilizeWFLmtBlkRuleGross.getHitByGrossExp() == 1) 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}
						} 
						else 
						{
							BigDecimal bdMtgAmt = getMitigationAmtCVDAADE(daaExp).add(getAppDistEffectsCVDAADE(daaExp));
							if (bdMtgAmt.compareTo(BigDecimal.ZERO) == 1) 
							{
								setMitigationAmtCVLD(mapLmtDetail.get(x),getMitigationAmtCVLD(mapLmtDetail.get(x)).subtract(bdMtgAmt));
							}
						}
					}

					break;
				}
			});
		});

	}
	
	
	public void setZeroExposure(DAADE daade) {
		
		setGrossExpDAADE(daade, BigDecimal.ZERO);
		setGrossExpCVDAADE(daade, BigDecimal.ZERO);
		
		setNetExpDAADE(daade, BigDecimal.ZERO);
		setNetExpCVDAADE(daade, BigDecimal.ZERO);
		
		setCumExpDAADE(daade, BigDecimal.ZERO);
		setCumExpCVDAADE(daade, BigDecimal.ZERO);
		
		setUnAppDistEffectsDAADE(daade,BigDecimal.ZERO);
		setUnAppDistEffectsCVDAADE(daade,BigDecimal.ZERO);
		
		
		setAppDistEffectsDAADE(daade,BigDecimal.ZERO);
		setAppDistEffectsCVDAADE(daade,BigDecimal.ZERO);
	
		
	}

	private void indexLimitDetailReservation(List<LR> lmtReserve,Map<Long, LR> mapLimitDetailReservationAll) 
	{
		lmtReserve.stream().forEach(row -> {
			mapLimitDetailReservationAll.put(Long.valueOf(this.getActorSysSeqLR(row)), row);
		});
	}

	private void indexLimitDetail(List<LD> objlmtDetail, Map<Long, LD> mapLimitDetailAll) {
		objlmtDetail.stream().forEach(row -> {
			mapLimitDetailAll.put(Long.valueOf(this.getSysSeqLD(row)), row);
		});
	}

	// Get SysSeq of DAA model
	public abstract long getSysSeq(DAA obj);

	// Get is block limit flag from DAA model
	public abstract byte getIsBlockLimitDAA(DAA obj);

	// Get cust/Ctry SysSeq in DAA Model
	public abstract long getActorSysSeqDAA(DAA obj);

	// get CB/Ctry LimitSysSeq in DAAD
	public abstract long getActorLimitDetailSysSeqDAAD(DAAD obj);

	// get parent limit detail sysseq from DAAD
	public abstract long getPrntActorLimitDetailSysSeqDAAD(DAAD obj);

	// get parent model sysSeq (from DAAD get DAA's SysSeq)
	public abstract long getPrntActorDAASysSeq(DAAD obj);

	// get parent model Entity sysSeq (from DAAD get DAA's EntitySysSeq)
	public abstract long getLmtEntitySysSeqDAAD(DAAD obj);

	// get limitdetail sys seq from DAADE Model
	public abstract long getActorLimitDetailSysSeqDAADE(DAADE obj);

	// Get Ctry/Cust limitdetailsyssseq from limitdeatil
	public abstract long getSysSeqLD(LD obj);

	// get Entity SysSeq from LimitDetail
	public abstract Long getLmtEntitySysSeqLD(LD obj);

	// get parent limitdetail sys seq from DAADE Model
	public abstract Long getPrntDETSysSeqLD(LD obj);

	// get Limitkey(CSTradeFinance,ProductLimit, 100,20) sys seq from DAADE Model
	public abstract String getLmtKeyLD(LD obj);

	public abstract BigDecimal getSubmitAmtCVLD(LD obj);

	public abstract void setSubmitAmtCVLD(LD obj, BigDecimal Value);

	public abstract BigDecimal getBlockAmtCVLD(LD obj);

	public abstract void setBlockAmtCVLD(LD obj, BigDecimal Value);

	public abstract BigDecimal getUtilizeAmtCVLD(LD obj);

	public abstract void setUtilizeAmtCVLD(LD obj, BigDecimal Value);

	public abstract BigDecimal getMitigationAmtCVLD(LD obj);

	public abstract void setMitigationAmtCVLD(LD obj, BigDecimal Value);

	public abstract BigDecimal getBlockAmtCVLDR(LR obj);

	public abstract void setBlockAmtCVLDR(LR obj, BigDecimal Value);

	public abstract BigDecimal getUtilizeAmtCVLDR(LR obj);

	public abstract void setUtilizeAmtCVLDR(LR obj, BigDecimal Value);

	public abstract BigDecimal getAmtCVLDR(LR obj);

	public abstract void setAmtCVLDR(LR obj, BigDecimal Value);

	public abstract BigDecimal getAmtLDR(LR obj);

	public abstract void setAmtLDR(LR obj, BigDecimal Value);

	public abstract Long getSysSeqLR(LR obj);

	public abstract Long getActorSysSeqLR(LR obj);

	public abstract BigDecimal getGrossExpDAADE(DAADE obj);

	public abstract void setGrossExpDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getGrossExpCVDAADE(DAADE obj);

	public abstract void setGrossExpCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getNetExpDAADE(DAADE obj);

	public abstract void setNetExpDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getNetExpCVDAADE(DAADE obj);

	public abstract void setNetExpCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getCumExpDAADE(DAADE obj);

	public abstract void setCumExpDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getCumExpCVDAADE(DAADE obj);

	public abstract void setCumExpCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getSubmittedAmtCVDAADE(DAADE obj);

	public abstract void setSubmittedAmtCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getSubmittedAmtDAADE(DAADE obj);

	public abstract void setSubmittedAmtDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getBlockedAmtCVDAADE(DAADE obj);

	public abstract void setBlockedAmtCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getBlockedAmtDAADE(DAADE obj);

	public abstract void setBlockedAmtDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getUtilizedAmtCVDAADE(DAADE obj);

	public abstract void setUtilizedAmtCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getUtilizedAmtDAADE(DAADE obj);

	public abstract void setUtilizedAmtDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getMitigationAmtCVDAADE(DAADE obj);

	public abstract void setMitigationAmtCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getMitigationAmtDAADE(DAADE obj);

	public abstract void setMitigationAmtDAADE(DAADE obj, BigDecimal Value);

	public abstract String getLmtKeyDAAD(DAAD obj);

	public abstract int getIsGrossLmtLD(LD obj);

	public abstract BigDecimal getAppDistEffectsCVDAADE(DAADE obj);

	public abstract void setAppDistEffectsCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getAppDistEffectsDAADE(DAADE obj);

	public abstract void setAppDistEffectsDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getUnAppDistEffectsCVDAADE(DAADE obj);

	public abstract void setUnAppDistEffectsCVDAADE(DAADE obj, BigDecimal Value);

	public abstract BigDecimal getUnAppDistEffectsDAADE(DAADE obj);

	public abstract void setUnAppDistEffectsDAADE(DAADE obj, BigDecimal Value);

	private void loadWorkFlowLimitBlockRule() {
		List<WorkflowLimitBlockRuleModel> lstWorkflowLimitBlockRuleModel = (List<WorkflowLimitBlockRuleModel>) workflowLimitBlockRuleService
				.getAll();

		lstWorkflowLimitBlockRuleModel.forEach(t -> {

			switch (t.getLimitHeadCode()) {

			case ConstLimitHead.Submitted:

				if (t.getIsGross() == 1l) {
					submitWFLmtBlkRuleGross = t;
				} else {
					submitWFLmtBlkRuleNet = t;
				}

				break;

			case ConstLimitHead.Blocked:

				if (t.getIsGross() == 1l) {
					blockWFLmtBlkRuleGross = t;
				} else {
					blockWFLmtBlkRuleNet = t;
				}

				break;

			case ConstLimitHead.Utilized:

				if (t.getIsGross() == 1l) {
					utilizeWFLmtBlkRuleGross = t;
				} else {
					utilizeWFLmtBlkRuleNet = t;
				}

				break;

			case ConstLimitHead.Mitigation:

				if (t.getIsGross() == 1l) {
					mitigationWFLmtBlkRuleGross = t;
				} else {
					mitigationWFLmtBlkRuleNet = t;
				}

				break;
			}

			if (t.getLimitHeadCode() == (int) EnumDealActionPerformed.Submitted.getEnumLimitHead()) {
			}

		});
	}
}
