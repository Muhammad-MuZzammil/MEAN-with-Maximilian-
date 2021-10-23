package com.corrtec.springbatch.processes.ccyrevaluation;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVRepository;
import com.corrtec.core.limits.cblimit.CBLimitRepository;
import com.corrtec.core.limits.cblimit.CBLimitUVRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailUVRepository;
import com.corrtec.core.limits.saflimit.SmallAmountFacilityLimitRepository;
import com.corrtec.core.limits.saflimit.SmallAmountFacilityLimitUVRepository;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.currency.CurrencyService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.distamend.DistributionAmendRepository;
import com.corrtec.corrrisk.distamend.DistributionAmendService;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgr;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgrExposureModel;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtry;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryExposureModel;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryExposureRepository;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCust;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustExposureModel;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustExposureRepository;
import com.corrtec.corrrisk.distamend.uw.prtcpnt.DistAmdUWPrtcpntService;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.distribution.DistributionService;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgr;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtry;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCust;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntService;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtry;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCust;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPf;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentService;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtry;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCust;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.payment.PaymentService;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.corrrisk.transaction.TransCollateralService;
import com.corrtec.corrrisk.transaction.TransGuarantorService;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtry;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCust;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPf;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralService;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGuarantorService;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentService;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtry;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCust;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.springbatch.DealProcessDto;



public class CcyRevalProcessor implements ItemProcessor<CurrencyModel,CurrencyModel>{

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private CurrencyService ccyService;
	@Autowired
	private PaymentService paymentService;
	@Autowired
	private MaturityScheduleService msService;
	@Autowired
	private PaymentEffectService paymentEffectService;

	
	
	@Autowired
	private CBLimitUVRepository cbLimitUVRepository;
	@Autowired
	private CBLimitRepository cbLimitRepository;
	@Autowired
	private CBLimitDetailUVRepository cbLimitDetailUVRepository;
	@Autowired
	private CBLimitDetailRepository cbLimitDetailRepository;
	
	@Autowired
	private CtryLimitUVRepository ctryLimitUVRepository;
	@Autowired
	private CtryLimitRepository ctryLimitRepository;
	@Autowired
	private CtryLimitDetailUVRepository ctryLimitDetailUVRepository;
	@Autowired
	private CtryLimitDetailRepository ctryLimitDetailRepository;
	
	
	
	@Autowired
	private PortfolioLimitUVRepository pfLimitUVRepository;
	@Autowired
	private PortfolioLimitRepository pfLimitRepository;
	@Autowired
	private PortfolioLimitDetailUVRepository pfLimitDetailUVRepository;
	@Autowired
	private PortfolioLimitDetailRepository pfLimitDetailRepository;
	
	@Autowired
	private AgreementLimitUVRepository agrLimitUVRepository;
	@Autowired
	private AgreementLimitRepository agrLimitRepository;
	
	@Autowired
	private ExternalLimitUVRepository extLimitUVRepository;
	@Autowired
	private ExternalLimitRepository extLimitRepository;
	@Autowired
	private InternalLimitUVRepository intLimitUVRepository;
	@Autowired
	private InternalLimitRepository intLimitRepository;
	
	@Autowired
	private SmallAmountFacilityLimitUVRepository safLimitUVRepository;
	@Autowired
	private SmallAmountFacilityLimitRepository safLimitRepository;
	
	
	
	@Autowired
	private TransactionRepository transRepository;
	@Autowired
	private TransactionService transService;
	@Autowired
	private TransGuarantorService guarService;
	@Autowired
	private TransCollateralService collService;
	@Autowired
	private	DAATransCust daaTransCust;
	@Autowired
	private	DAATransCtry daaTransCtry;
	@Autowired
	private	DAATransPf daaTransPf;
	
	@Autowired
	private PartBoughtRepository pbRepository;
	@Autowired
	private PartBoughtService pbService;
	@Autowired
	private	DAATransPartBoughtCustExposureRepository daaPbCustExposureRepository;
	@Autowired
	private	DAATransPartBoughtCtryExposureRepository daaPbCtryExposureRepository;
	@Autowired
	private	DAAPartBoughtPfExposureRepository daaPbPfExposureRepository;
	
	
	@Autowired
	private TransactionAmendmentRepository transAmendRepository;
	@Autowired
	private DAATransAmendCtry daaTransAmendCtry;
	@Autowired
	private DAATransAmendCust daaTransAmendCust;
	@Autowired
	private TransactionAmendmentGuarantorService taGuarService;
	@Autowired
	private TransactionAmendmentCollateralService taCollService;
	@Autowired
	private TransactionAmendmentService transAmendService;
	@Autowired
	private PartBoughtAmmendmentRepository pbAmendRepository;
	@Autowired
	private PartBoughtAmmendmentService pbAmendService;
	
	
	@Autowired
	private DAATransPartBoughtAmendCtry daaPBAmendCtry;
	@Autowired
	private DAATransPartBoughtAmendCust daaPBAmendCust;
	@Autowired
	private	DAATransPartBoughtCust daaPbCust;
	@Autowired
	private	DAATransPartBoughtCtry daaPbCtry;
	@Autowired
	private	DAAPartBoughtPf daaPbPf;
	
	
	@Autowired
	private DAATransDistributionCtry daaDistCtry;
	@Autowired
	private DAATransDistributionCust daaDistCust;
	@Autowired
	private DAATransDistributionAgr daaDistAgr;
	@Autowired
	private DistributionRepository distRepository;
	@Autowired
	private DistributionService distService;
	@Autowired
	private UWPrtcpntService uwPrtcService;
	

	@Autowired
	private DAATransDistributionAmendCtry daaDistAmendCtry;
	@Autowired
	private DAATransDistributionAmendCust daaDistAmendCust;
	@Autowired
	private DAATransDistributionAmendAgr daaDistAmendAgr;
	@Autowired
	private DistAmdUWPrtcpntService distAmendUWPrtcService;
	
	
	@Autowired
	private	DAATransDistributionAmendCustExposureRepository daaDistAmendCustExposureRepository;
	@Autowired
	private	DAATransDistributionAmendCtryExposureRepository daaDistAmendCtryExposureRepository;
	@Autowired
	private DistributionAmendRepository distAmendRepository;
	@Autowired
	private DistributionAmendService distAmendService;
//	@Autowired
//	private TransactionAmendmentRepository transAmendRepository;
//	@Autowired
//	private PartBoughtAmmendmentRepository pbAmendRepository;	
//	
	
	
	
	
	@Autowired
	private MessageSource messageSource;

	private List<DealProcessDto> transList;
	private List<DealProcessDto> pbList;
	private List<DealProcessDto> transAmendList;
	private List<DealProcessDto> pbAmendList;
	
	
	private List<DealProcessDto> trxDistList;
	//private List<DealProcessDto> pbDistList;
	private List<DealProcessDto> trxDistAmendList;
	//private List<DealProcessDto> pbDistAmendList;
	
	
	
	
	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
	public CurrencyModel process(CurrencyModel item) throws Exception {
		
		try 
		{
			
			processAppLogger.info(" Updating Meta Limit  for  Currency :" + item.getCcyName());
			updateLimitMeta(item.getSysSeq(),item.getCcyName(),item.getAvgRate());
			processAppLogger.info(" Meta Limit update completed for  currency :" + item.getCcyName());
			
			processAppLogger.info(" Updating Deal for  currency :" + item.getCcyName());
			updateDeals(item.getSysSeq(),item.getCcyName(),item.getAvgRate());
			processAppLogger.info(" Deal update completed for  currency :" + item.getCcyName());
			//updateDeals(item.getSysSeq(),item.getCcyName(),item.getAvgRate());
			
			processAppLogger.info(" Updating currency last processed rate:" + item.getCcyName());
			ccyService.updateLstProcessRate(item.getSysSeq(),item.getAvgRate());
		
		}
		catch(CorrCustomException corrExp)
		{
				processAppLogger.warn("catched at processing, business error occurred  " + messageSource.getMessage(corrExp.getCode(),null ,Locale.ENGLISH) );
				throw  corrExp;
		}
		catch(Exception e) {
				processAppLogger.warn("catched at processiong general exception occurred " + e.toString() );
				throw  e;
		}
		return null;
	}
	
	
	
	private void updateLimitMeta(Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		processAppLogger.info(" Updating CBLimits details for  Currency :" + ccyName);
		
		cbLimitDetailUVRepository.updateCbLimitDetailUvByCcyReval(ccySysSeq,avgRate);
		
		
		cbLimitDetailRepository.updateCbLimitDetailByCcyReval(ccySysSeq,avgRate);
		
		processAppLogger.info(" Updating CBLimits  for  Currency :" + ccyName);
		
		cbLimitUVRepository.updateCbLimitUVByCcyReval(ccySysSeq,avgRate);
		
		
		cbLimitRepository.updateCbLimitByCcyReval(ccySysSeq,avgRate);
		
		
		
		processAppLogger.info(" Updating CtryLimits details for  Currency :" + ccyName);
		
		ctryLimitDetailUVRepository.updateCtryLimitDetailUvByCcyReval(ccySysSeq,avgRate);
		
		
		ctryLimitDetailRepository.updateCtryLimitDetailByCcyReval(ccySysSeq,avgRate);
		
		processAppLogger.info(" Updating Ctry Limits details for  Currency :" + ccyName);
		
		ctryLimitUVRepository.updateCtryLimitUvByCcyReval(ccySysSeq,avgRate);
		
		
		ctryLimitRepository.updateCtryLimitByCcyReval(ccySysSeq,avgRate);
		
		
		processAppLogger.info(" Updating Portfolio Limits details for  Currency :" + ccyName);
		
		pfLimitDetailUVRepository.updatePortfolioLimitDetailUvByCcyReval(ccySysSeq,avgRate);
		
		
		pfLimitDetailRepository.updatePortfolioLimitDetailByCcyReval(ccySysSeq,avgRate);
		
		processAppLogger.info(" Updating Portfolio Limits details for  Currency :" + ccyName);
		
		pfLimitUVRepository.updatePortfolioLimitUvByCcyReval(ccySysSeq,avgRate);
		
		
		pfLimitRepository.updatePortfolioLimitByCcyReval(ccySysSeq,avgRate);
		
		
		
		
		
		
		
		processAppLogger.info(" Updating External Limits details for  Currency :" + ccyName);
		
		extLimitUVRepository.updateAgrExtLimitUvByCcyReval(ccySysSeq,avgRate);
		
		
		extLimitRepository.updateAgrExtLimitByCcyReval(ccySysSeq,avgRate.doubleValue());
		
		processAppLogger.info(" Updating Internal Limits details for  Currency :" + ccyName);
		
		intLimitUVRepository.updateAgrIntLimitUvByCcyReval(ccySysSeq,avgRate);
		
		
		intLimitRepository.updateAgrIntLimitByCcyReval(ccySysSeq,avgRate);
		
		
		processAppLogger.info(" Updating Agreement Limits details for  Currency :" + ccyName);
		
		agrLimitUVRepository.updateAgrLimitUvAmtByCcyReval(ccySysSeq,avgRate);
		
		
		agrLimitRepository.updateAgrLimitAmtByCcyReval(ccySysSeq,avgRate);
		
		processAppLogger.info(" Updating Agreement Limits Minimum Exposure for  Currency :" + ccyName);
		
		agrLimitUVRepository.updateAgrLimitUvMinExpAmtByCcyReval(ccySysSeq,avgRate);
		
		
		agrLimitRepository.updateAgrLimitMinExpAmtByCcyReval(ccySysSeq,avgRate);
		
		
		
		
		processAppLogger.info(" Updating SAF Limits Minimum Exposure for  Currency :" + ccyName);
		
		safLimitUVRepository.updateSAFLimitDetailUvByCcyReval(ccySysSeq,avgRate);
		
		
		safLimitRepository.updateSAFLimitDetailByCcyReval(ccySysSeq,avgRate);

		
		
	}
	
	private void updateDeals(Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		processAppLogger.info(" Fetching Trans for currency :" + ccyName);
	
		transList = transRepository.fetchTrxForCcyRevalProcessDto(ccySysSeq,avgRate);
		if(transList != null && transList.size() > 0) {
			
			processAppLogger.info(transList.size() + " Trans(s) found.");
			
			
			//if (transDealIterator != null && transDealIterator.hasNext()) {
			for(DealProcessDto trx : transList){
				
				trxDistAmendList = distAmendRepository.fetchDistAmendForProcessDtoByTrxSysSeq(trx.getSysSeq());
				
				trxDistList = distRepository.fetchDistForProcessDtoByTrxSysSeq(trx.getSysSeq());
				
				transAmendList = transAmendRepository.fetchTrxAmendForProcessDtoByTrxSysSeq(trx.getSysSeq());
				

				processAppLogger.info("Reval Started for Trans SysSeq : " + trx.getSysSeq());
				processAppLogger.info("UnBlock Trans SysSeq : " + trx.getSysSeq());
				if (trx.getStatus() != 180 & trx.getStatus() != 610 && trx.getStatus() != 600 &&  
						trx.getSecStatus()!= 180 & trx.getSecStatus() != 610 && trx.getSecStatus() != 600)
				{
					blockUnBlockTrans(trx,ccySysSeq,ccyName,avgRate,false/*unblock*/);
				}
				processAppLogger.info("Update Trans exposures SysSeq : " + trx.getSysSeq());
				updateTransExposures(trx,ccySysSeq,ccyName,avgRate);

				processAppLogger.info("Block Trans SysSeq : " + trx.getSysSeq());
				if (trx.getStatus() != 180 & trx.getStatus() != 610 && trx.getStatus() != 600 &&  
						trx.getSecStatus()!= 180 & trx.getSecStatus() != 610 && trx.getSecStatus() != 600)
				{
					blockUnBlockTrans(trx,ccySysSeq,ccyName,avgRate,true/*block*/);
				}
				processAppLogger.info("Reval completed for Trans SysSeq : " + trx.getSysSeq());
				trxDistAmendList = null;
				trxDistList= null;
				transAmendList = null;
			}
		}
		else
		{
			processAppLogger.info(" 0 Trans found.");
		}
		
		
		processAppLogger.info(" Fetching Part Bought for currency :" + ccyName);

		pbList = pbRepository.fetchPbForCcyRevalProcessDto(ccySysSeq,avgRate);
		if(pbList != null && pbList.size() > 0) {
			processAppLogger.info(pbList.size() + " PartBought(s) found.");
			
			for(DealProcessDto pb : pbList){

				processAppLogger.info("Reval Started for PartBought SysSeq : " + pb.getSysSeq());
				processAppLogger.info("UnBlock PartBought SysSeq : " + pb.getSysSeq());
				
				trxDistAmendList = distAmendRepository.fetchDistAmendForProcessDtoByPbSysSeq(pb.getSysSeq());
				
				trxDistList = distRepository.fetchDistForProcessDtoByPbSysSeq(pb.getSysSeq());
				
				pbAmendList = pbAmendRepository.fetchPbAmendForProcessDtoByPbSysSeq(pb.getSysSeq());
				
				if (pb.getStatus() != 180 & pb.getStatus() != 610 && pb.getStatus() != 600 &&  
						pb.getSecStatus()!= 180 & pb.getSecStatus() != 610 && pb.getSecStatus() != 600)
				{
				
					blockUnBlockPartBought(pb,ccySysSeq,ccyName,avgRate,false/*unblock*/);
				}
				processAppLogger.info("Update PartBought exposures SysSeq : " + pb.getSysSeq());
				updatePartBoughtExposures(pb,ccySysSeq,ccyName,avgRate);

				processAppLogger.info("Block PartBought SysSeq : " + pb.getSysSeq());
				if (pb.getStatus() != 180 & pb.getStatus() != 610 && pb.getStatus() != 600 &&  
						pb.getSecStatus()!= 180 & pb.getSecStatus() != 610 && pb.getSecStatus() != 600)
				{
					blockUnBlockPartBought(pb,ccySysSeq,ccyName,avgRate,true/*block*/);
				}
				processAppLogger.info("Reval completed for PartBought SysSeq : " + pb.getSysSeq());
				trxDistAmendList = null;
				trxDistList= null;
				pbAmendList = null;
			}
		}
		else{
			processAppLogger.info(" 0 PartBought found.");
		}
			
		
		
	}
	
	private void blockUnBlockTrans(DealProcessDto transProcessDto ,Long ccySysSeq,String ccyName ,BigDecimal avgRate,boolean isBlock) {

		processAppLogger.info(" Call Block WorkFlow For Trans :" + ccyName);
		
		for(DealProcessDto dstamd : trxDistAmendList) {
			System.out.println("Inside DistAmend");
			if (dstamd.getStatus() != 180 && dstamd.getStatus() != 610 && dstamd.getStatus() != 600 &&  
					dstamd.getSecStatus()!= 180 && dstamd.getSecStatus() != 610 && dstamd.getSecStatus() != 600)
			{
				distAmendService.blockUnBlockDeal(dstamd.getSysSeq(),EnumDealType.DA,dstamd.getPrntSysSeq(),
														dstamd.getLeSysSeq(),dstamd.getVersionNo(),dstamd.getLstActnStatus(),isBlock);
			}
		}
		
		for(DealProcessDto dst : trxDistList) {
			System.out.println("Inside Dist");
			if (dst.getStatus() != 180 && dst.getStatus() != 610 && dst.getStatus() != 600 &&  
					dst.getSecStatus()!= 180 && dst.getSecStatus() != 610 && dst.getSecStatus() != 600)
			{
				System.out.println("blockunblock for dist sysseq : " + dst.getSysSeq() + " pnrsysseq " + dst.getPrntSysSeq()+ " LE " + dst.getLeSysSeq()+ " verison "+ dst.getVersionNo() + " lst action " + dst.getLstActnStatus()+ " blockunblock " + isBlock);
				distService.blockUnBlockDeal(dst.getSysSeq(),EnumDealType.D,dst.getPrntSysSeq(),
						dst.getLeSysSeq(),dst.getVersionNo(),dst.getLstActnStatus(),isBlock);
			}
		}
		
		for(DealProcessDto trxamd : transAmendList) {
			System.out.println("Inside TransAmend");
			if (trxamd.getStatus() != 180 && trxamd.getStatus() != 610 && trxamd.getStatus() != 600 &&  
					trxamd.getSecStatus() != 180 && trxamd.getSecStatus() != 610 && trxamd.getSecStatus() != 600)
			{
			
				transAmendService.blockUnBlockDeal(trxamd.getSysSeq(),EnumDealType.TA,trxamd.getPrntSysSeq(),
						trxamd.getLeSysSeq(),trxamd.getVersionNo(),trxamd.getLstActnStatus(),isBlock);
			}
		}
		
		processAppLogger.info(" Call Block WorkFlow of Trans currency :" + ccyName);

		if (transProcessDto.getStatus() != 180 && transProcessDto.getStatus() != 610 && transProcessDto.getStatus() != 600 &&  
				transProcessDto.getSecStatus() != 180 && transProcessDto.getSecStatus() != 610 && transProcessDto.getSecStatus() != 600)
		{
			transService.blockUnBlockDeal(transProcessDto.getSysSeq(),EnumDealType.T,transProcessDto.getLeSysSeq(),
					transProcessDto.getVersionNo(),	transProcessDto.getLstActnStatus(),isBlock/*unblock*/);
		}
		
		
		
	}
	
	private void updateTransExposures(DealProcessDto transProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		for(DealProcessDto dstamd : trxDistAmendList) {
			
			updateDistAmendExposure(dstamd,ccySysSeq,ccyName,	avgRate);
			
		}
		
		for(DealProcessDto dst : trxDistList) {
				updateDistExposure(dst,ccySysSeq,ccyName,	avgRate);
		}
		
		//for(DealProcessDto trxamd : transAmendList) {
			updateTransAmendExposure(transProcessDto,ccySysSeq,ccyName,	avgRate);
		//}
		
		processAppLogger.info(" Fetch Trans Ctry Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
		List<DAATransCtryExposureModel> daaTransExpCtry = daaTransCtry.findAllByDealSysSeq(transProcessDto.getSysSeq());
		if(daaTransExpCtry != null && daaTransExpCtry.size() > 0)
		{
			processAppLogger.info(" Update Trans Ctry Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			daaTransExpCtry = daaTransCtry.updateTransCtryDAAExposureByCcy(daaTransExpCtry,avgRate);
			processAppLogger.info(" Save Trans Ctry Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaTransExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaTransExpCtry.get(0).getNetExpAmtCV());
			
			daaTransExpCtry = daaTransCtry.saveTransCtryExposures(daaTransExpCtry);
		}
		
		processAppLogger.info(" Fetch Trans Cust Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
		List<DAATransCustExposureModel> daaTransExpCust = daaTransCust.findAllByDealSysSeq(transProcessDto.getSysSeq());
		if(daaTransExpCust != null && daaTransExpCust.size() > 0)
		{
			processAppLogger.info(" Update Trans Cust Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			daaTransExpCust  = 	daaTransCust.updateDAATransCustExposureByCcy(daaTransExpCust,avgRate);
			processAppLogger.info(" Save Trans Cust Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaTransExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaTransExpCust.get(0).getNetExposureAmt());
			
			daaTransExpCust  = 	daaTransCust.saveTransCustExposures(daaTransExpCust);
		}
		
		processAppLogger.info(" Fetch Trans PF Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
		List<DAATransPfExposureModel> daaTransExpPf = daaTransPf.findAllByDealSysSeq(transProcessDto.getSysSeq());
		if(daaTransExpPf != null && daaTransExpPf.size() > 0)
		{
			processAppLogger.info(" Update Trans PF Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			daaTransExpPf = daaTransPf.updateDAAExposureByCcy(daaTransExpPf, avgRate);
			processAppLogger.info(" Save Trans PF Exposures for Trx SysSeq: "+ transProcessDto.getSysSeq());
			daaTransExpPf = daaTransPf.saveExposures(daaTransExpPf);
		}
		
		
		
		
		processAppLogger.info(" Update Trans Balance for Trx SysSeq: "+ transProcessDto.getSysSeq());
		transService.updateTransBalanceByCcyReval(transProcessDto.getSysSeq(),avgRate);
		
		processAppLogger.info(" Update Trans Payment for Trx SysSeq: "+ transProcessDto.getSysSeq());
		paymentService.updatePaymentAmtByTrxSysSeqCcyRevalProcess( transProcessDto.getSysSeq(),avgRate);
		
		processAppLogger.info(" Update Trans MaturitySchedule for Trx SysSeq: "+ transProcessDto.getSysSeq());
		msService.updateMaturityScheduleByTrxSysSeqCcyRevalProcess( transProcessDto.getSysSeq(),avgRate);
		
		processAppLogger.info(" Update Trans PaymentEffect for Trx SysSeq: "+ transProcessDto.getSysSeq());
		paymentEffectService.updatePaymentEffectByTrxSysSeqCcyRevalProcess( transProcessDto.getSysSeq(),avgRate);
		
		
		
		processAppLogger.info(" Update Trans Guarantor Balance for Trx SysSeq: "+ transProcessDto.getSysSeq());
		guarService.updateGuarByCcyReval(transProcessDto.getSysSeq(),avgRate);
		processAppLogger.info(" Update Trans Collateral for Trx SysSeq: "+ transProcessDto.getSysSeq());
		collService.updateCollateralByCcyReval(transProcessDto.getSysSeq(),avgRate);
	}
	
	private void updateDistAmendExposure(DealProcessDto distAmendProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		processAppLogger.info(" Fetch DistAmend Ctry Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
		List<DAATransDistributionAmendCtryExposureModel> daaDAExpCtry = daaDistAmendCtry.findAllByDealSysSeq(distAmendProcessDto.getSysSeq());
		if(daaDAExpCtry != null && daaDAExpCtry.size() > 0)
		{
			processAppLogger.info(" Update DistAmend Ctry Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
			daaDAExpCtry = daaDistAmendCtry.updateDAAExposureByCcy(daaDAExpCtry,avgRate);
			processAppLogger.info(" Save DistAmend Ctry Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaDAExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaDAExpCtry.get(0).getNetExpAmtCV());
			
			daaDAExpCtry = daaDistAmendCtry.saveExposures(daaDAExpCtry);
		}
		processAppLogger.info(" Fetch DistAmend Cust Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
		List<DAATransDistributionAmendCustExposureModel> daaDAExpCust = daaDistAmendCust.findAllByDealSysSeq(distAmendProcessDto.getSysSeq());
		if(daaDAExpCust != null && daaDAExpCust.size() > 0)
		{
			processAppLogger.info(" Update DistAmend Cust Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
			daaDAExpCust  = 	daaDistAmendCust.updateDAAExposureByCcy(daaDAExpCust,avgRate);
			processAppLogger.info(" Save DistAmend Cust Exposures for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaDAExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaDAExpCust.get(0).getNetExposureAmtCV());
			
			daaDAExpCust  = 	daaDistAmendCust.saveExposures(daaDAExpCust);
		}
		processAppLogger.info(" Fetch DistAmend Agr Exposures for Dist SysSeq: "+ distAmendProcessDto.getSysSeq());
		List<DAATransDistributionAmendAgrExposureModel> daaDAExpAgr = daaDistAmendAgr.findAllByDealSysSeq(distAmendProcessDto.getSysSeq());
		if( daaDAExpAgr != null && daaDAExpAgr.size() > 0 ) 
		{
			processAppLogger.info(" UpdateDistAmend Agr Exposures for Dist SysSeq: "+ distAmendProcessDto.getSysSeq());
			daaDAExpAgr = daaDistAmendAgr.updateDAAExposureByCcy(daaDAExpAgr, avgRate);
			processAppLogger.info(" Save DistAmend Agr Exposures for Dist SysSeq: "+ distAmendProcessDto.getSysSeq());
			daaDAExpAgr = daaDistAmendAgr.saveExposures(daaDAExpAgr);
			processAppLogger.info(" Update DistAmend UW participant for DistAmend SysSeq: "+ distAmendProcessDto.getSysSeq());
			distAmendUWPrtcService.updatePrtcExposureByCcyReval(distAmendProcessDto.getSysSeq());

		}					
		processAppLogger.info(" Update DistAmend Balance for DA SysSeq: "+ distAmendProcessDto.getSysSeq());
		distAmendService.updateDistAmendBalanceByCcyReval(distAmendProcessDto.getSysSeq(),avgRate);
	}
	
	private void updateTransAmendExposure(DealProcessDto transProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		processAppLogger.info(" Fetch TransAmend Ctry Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
		List<DAATransAmendCtryExposureModel> daaTAExpCtry = daaTransAmendCtry.findAllByCtryExpPrntDealSysSeq(transProcessDto.getSysSeq());
		if(daaTAExpCtry != null && daaTAExpCtry.size() >  0) 
		{
			processAppLogger.info(" Update TransAmend Ctry Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
			daaTAExpCtry = daaTransAmendCtry.updateDAAExposureByCcy(daaTAExpCtry,avgRate);
			processAppLogger.info(" Save TransAmend Ctry Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaTAExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaTAExpCtry.get(0).getNetExpAmtCV());
			
			daaTAExpCtry = daaTransAmendCtry.saveExposures(daaTAExpCtry);
		}
		processAppLogger.info(" Fetch TransAmend Cust Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
		List<DAATransAmendCustExposureModel> daaTAExpCust = daaTransAmendCust.findAllCustExpByPrntDealSysSeq(transProcessDto.getSysSeq());
		if(daaTAExpCust != null && daaTAExpCust.size() >  0)
		{
			processAppLogger.info(" Update TransAmend Cust Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
			daaTAExpCust  = 	daaTransAmendCust.updateDAAExposureByCcy(daaTAExpCust,avgRate);
			processAppLogger.info(" Save TransAmend Cust Exposures for Trans SysSeq: "+ transProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaTAExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaTAExpCust.get(0).getNetExposureAmtCV());
			
			daaTAExpCust  = 	daaTransAmendCust.saveExposures(daaTAExpCust);
		}				
		
		processAppLogger.info(" Update TransAmend Balance for Trans SysSeq: "+ transProcessDto.getSysSeq());
		transAmendService.updateTransAmendBalanceByTransSysSeqCcyReval(transProcessDto.getSysSeq(),avgRate);
		for(DealProcessDto trxamd : transAmendList) {
			processAppLogger.info(" Update TransAmend Guarantor Balance for Trx SysSeq: "+ transProcessDto.getSysSeq());
			taGuarService.updateTAGuarByCcyReval(trxamd.getSysSeq(),avgRate);
			processAppLogger.info(" Update TransAmend Collateral for Trx SysSeq: "+ transProcessDto.getSysSeq());
			taCollService.updateTACollateralByCcyReval(trxamd.getSysSeq(),avgRate);
		}
	}
	
	private void updateDistExposure(DealProcessDto distProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		processAppLogger.info(" Fetch Dist Ctry Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
		List<DAATransDistributionCtryExposureModel> daaDExpCtry = daaDistCtry.findAllByDealSysSeq(distProcessDto.getSysSeq());
		if(daaDExpCtry != null && daaDExpCtry.size() >  0) 
		{
			processAppLogger.info(" Update Dist Ctry Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			daaDExpCtry = daaDistCtry.updateDAAExposureByCcy(daaDExpCtry,avgRate);
			processAppLogger.info(" Save Dist Ctry Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaDExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaDExpCtry.get(0).getNetExpAmtCV());
		
			daaDExpCtry = daaDistCtry.saveExposures(daaDExpCtry);
		}
		processAppLogger.info(" Fetch Dist Cust Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
		List<DAATransDistributionCustExposureModel> daaDExpCust = daaDistCust.findAllByDealSysSeq(distProcessDto.getSysSeq());
		if(daaDExpCust != null && daaDExpCust.size() >  0) 
		{
			processAppLogger.info(" Update Dist Cust Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			daaDExpCust  = 	daaDistCust.updateDAAExposureByCcy(daaDExpCust,avgRate);
			processAppLogger.info(" Save Dist Cust Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaDExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaDExpCust.get(0).getNetExposureAmtCV());
		
			daaDExpCust  = 	daaDistCust.saveExposures(daaDExpCust);
		}
		processAppLogger.info(" Fetch Dist PF Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
		List<DAATransDistributionAgrExposureModel> daaDExpAgr = daaDistAgr.findAllByDealSysSeq(distProcessDto.getSysSeq());
		if(daaDExpAgr != null && daaDExpAgr.size() >  0) 
		{
			processAppLogger.info(" Update Dist PF Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			daaDExpAgr = daaDistAgr.updateDAAExposureByCcy(daaDExpAgr, avgRate);
			processAppLogger.info(" Save Dist PF Exposures for Dist SysSeq: "+ distProcessDto.getSysSeq());
			daaDExpAgr = daaDistAgr.saveExposures(daaDExpAgr);
			
			processAppLogger.info(" Update Dist UW participant for Dist SysSeq: "+ distProcessDto.getSysSeq());
			uwPrtcService.updatePrtcExposureByCcyReval(distProcessDto.getSysSeq(),avgRate);
		}		
							
		processAppLogger.info(" Update PartBought Balance for Dist SysSeq: "+ distProcessDto.getSysSeq());
		distService.updateDistBalanceByCcyReval(distProcessDto.getSysSeq(),avgRate);

	}
	
	private void updatePartBoughtExposures(DealProcessDto pbProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		for(DealProcessDto dstamd : trxDistAmendList) {
			
			updateDistAmendExposure(dstamd,ccySysSeq,ccyName,	avgRate);
			
		}
		
		for(DealProcessDto dst : trxDistList) {
				updateDistExposure(dst,ccySysSeq,ccyName,	avgRate);
		}
		
			updatePartBoughtAmendExposure(pbProcessDto,ccySysSeq,ccyName,avgRate);
		
		processAppLogger.info(" Fetch PartBought Ctry Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
		List<DAATransPartBoughtCtryExposureModel> daaPbExpCtry = daaPbCtry.findAllByDealSysSeq(pbProcessDto.getSysSeq());
		if ( daaPbExpCtry != null && daaPbExpCtry.size() > 0 )
		{
			processAppLogger.info(" Update PartBought Ctry Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
			daaPbExpCtry = daaPbCtry.updateDAAPBCtryExposureByCcy(daaPbExpCtry,avgRate);
			processAppLogger.info(" Save PartBought Ctry Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaPbExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaPbExpCtry.get(0).getNetExpAmtCV());
		
			daaPbExpCtry = daaPbCtry.savePBCtryExposures(daaPbExpCtry);
		}
		processAppLogger.info(" Fetch PartBought Cust Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
		List<DAATransPartBoughtCustExposureModel> daaPbExpCust = daaPbCust.findAllByDealSysSeq(pbProcessDto.getSysSeq());
		if ( daaPbExpCust != null && daaPbExpCust.size() > 0 )
		{
		
			processAppLogger.info(" Update PartBought Cust Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
			daaPbExpCust  = 	daaPbCust.updateDAAPBCtryExposureByCcy(daaPbExpCust,avgRate);
			processAppLogger.info(" Save PartBought Cust Exposures for Trx SysSeq: "+ pbProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaPbExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaPbExpCust.get(0).getNetExposureAmt());
			
			daaPbExpCust  = 	daaPbCust.savePBCtryExposures(daaPbExpCust);
		}
		
		processAppLogger.info(" Fetch PartBought PF Exposures for PB SysSeq: "+ pbProcessDto.getSysSeq());
		List<DAAPartBoughtPfExposureModel> daaPbExpPf = daaPbPf.findAllByDealSysSeq(pbProcessDto.getSysSeq());
		if ( daaPbExpPf != null && daaPbExpPf.size() > 0 )
		{
			processAppLogger.info(" Update PartBought PF Exposures for Trx SysSeq: "+ pbProcessDto.getSysSeq());
			daaPbExpPf = daaPbPf.updateDAAExposureByCcy(daaPbExpPf, avgRate);
			processAppLogger.info(" Save PartBought PF Exposures for Trx SysSeq: "+ pbProcessDto.getSysSeq());
			daaPbExpPf = daaPbPf.saveExposures(daaPbExpPf);
		}	
		processAppLogger.info(" Update PartBought Balance for PB SysSeq: "+ pbProcessDto.getSysSeq());
		pbService.updatePbBalanceByCcyReval(pbProcessDto.getSysSeq(),avgRate);
		processAppLogger.info(" Update PartBought Payment for PB SysSeq: "+ pbProcessDto.getSysSeq());
		paymentService.updatePaymentAmtByPbSysSeqCcyRevalProcess( pbProcessDto.getSysSeq(),avgRate);
		
		processAppLogger.info(" Update PartBought MaturitySchedule for PB SysSeq: "+ pbProcessDto.getSysSeq());
		msService.updateMaturityScheduleByPbSysSeqCcyRevalProcess( pbProcessDto.getSysSeq(),avgRate);
		
		processAppLogger.info(" Update PartBought PaymentEffect for PB SysSeq: "+ pbProcessDto.getSysSeq());
		paymentEffectService.updatePaymentEffectByPbSysSeqCcyRevalProcess( pbProcessDto.getSysSeq(),avgRate);
		

	}

	private void updatePartBoughtAmendExposure(DealProcessDto pbProcessDto,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
		
		
		processAppLogger.info(" Fetch PartBought Amend Ctry Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
		List<DAATransPartBoughtAmendCtryExposureModel> daaPBAmendExpCtry = daaPBAmendCtry.findAllByCtryExpPrntDealSysSeq(pbProcessDto.getSysSeq());
		if(daaPBAmendExpCtry != null && daaPBAmendExpCtry.size() > 0)
		{
			processAppLogger.info(" Update PartBought Amend Ctry Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
			daaPBAmendExpCtry = daaPBAmendCtry.updateDAAExposureByCcy(daaPBAmendExpCtry,avgRate);
			processAppLogger.info(" Save PartBought Amend Ctry Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaPBAmendExpCtry.get(0).getNetExpAmtCV() + " Net Exp : " + daaPBAmendExpCtry.get(0).getNetExpAmtCV());
			
			daaPBAmendExpCtry = daaPBAmendCtry.saveExposures(daaPBAmendExpCtry);
		}
		processAppLogger.info(" Fetch PartBought Amend Cust Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
		List<DAATransPartBoughtAmendCustExposureModel> daaPBAmendExpCust = daaPBAmendCust.findAllCustExpByPrntDealSysSeq(pbProcessDto.getSysSeq());
		if(daaPBAmendExpCust != null && daaPBAmendExpCust.size() > 0 )
		{
			processAppLogger.info(" Update PartBought Amend Cust Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
			daaPBAmendExpCust  = 	daaPBAmendCust.updateDAAExposureByCcy(daaPBAmendExpCust,avgRate);
			processAppLogger.info(" Save PartBought Amend Cust Exposures for Trans SysSeq: "+ pbProcessDto.getSysSeq());
			processAppLogger.info("net Exp CV: " + daaPBAmendExpCust.get(0).getNetExposureAmtCV() + " Net Exp : " + daaPBAmendExpCust.get(0).getNetExposureAmtCV());
			
			daaPBAmendExpCust  = 	daaPBAmendCust.saveExposures(daaPBAmendExpCust);
		}					
		processAppLogger.info(" Update PartBought Amend Balance for Trans SysSeq: "+ pbProcessDto.getSysSeq());
		pbAmendService.updatePBAmendBalanceByPBSysSeqCcyReval(pbProcessDto.getSysSeq(),avgRate);

	}
	
	
	private void blockUnBlockPartBought(DealProcessDto pbProcessDto ,Long ccySysSeq,String ccyName ,BigDecimal avgRate,boolean isBlock) {
		
		for(DealProcessDto dstamd : trxDistAmendList) {
			processAppLogger.info(" Calling BlockunBlock for DistAmend for PB SysSeq "+ pbProcessDto.getSysSeq());
			if (dstamd.getStatus() != 180 && dstamd.getStatus() != 610 && dstamd.getStatus() != 600 &&  
					dstamd.getSecStatus()!= 180 && dstamd.getSecStatus() != 610 && dstamd.getSecStatus() != 600)
			{
				distAmendService.blockUnBlockDeal(dstamd.getSysSeq(),EnumDealType.DA,dstamd.getPrntSysSeq(),
											dstamd.getLeSysSeq(),dstamd.getVersionNo(),dstamd.getLstActnStatus(),isBlock);
			}
		}
		
		for(DealProcessDto dst : trxDistList) {
			
			if (dst.getStatus() != 180 && dst.getStatus() != 610 && dst.getStatus() != 600 &&  
					dst.getSecStatus()!= 180 && dst.getSecStatus() != 610 && dst.getSecStatus() != 600)
			{
			
				processAppLogger.info(" Calling BlockunBlock for Dist for PB SysSeq "+ pbProcessDto.getSysSeq());
					distService.blockUnBlockDeal(dst.getSysSeq(),EnumDealType.D,dst.getPrntSysSeq(),
							dst.getLeSysSeq(),dst.getVersionNo(),dst.getLstActnStatus(),isBlock);
			}
		}
		
		for(DealProcessDto trxamd : pbAmendList) {
			if (trxamd.getStatus() != 180 && trxamd.getStatus() != 610 && trxamd.getStatus() != 600 &&  
					trxamd.getSecStatus()!= 180 && trxamd.getSecStatus() != 610 && trxamd.getSecStatus() != 600)
			{
				pbAmendService.blockUnBlockDeal(trxamd.getSysSeq(),EnumDealType.PBA,trxamd.getPrntSysSeq(),
						trxamd.getLeSysSeq(),trxamd.getVersionNo(),trxamd.getLstActnStatus(),isBlock);
			}
		}
		
		processAppLogger.info(" Calling BlockunBlock for for PB SysSeq "+ pbProcessDto.getSysSeq() + "isBlock = " + isBlock);
		if (pbProcessDto.getStatus() != 180 & pbProcessDto.getStatus() != 610 && pbProcessDto.getStatus() != 600 &&  
				pbProcessDto.getSecStatus()!= 180 & pbProcessDto.getSecStatus() != 610 && pbProcessDto.getSecStatus() != 600)
		{
			pbService.blockUnBlockDeal(pbProcessDto.getSysSeq(),EnumDealType.PB,pbProcessDto.getLeSysSeq(),
					pbProcessDto.getVersionNo(),	pbProcessDto.getLstActnStatus(),isBlock);
		}
	}
	
	
	
	
	
//	private void processPartBought(DealProcessDto pbProcessDto ,Long ccySysSeq,String ccyName ,BigDecimal avgRate) {
//		
//		transAmendList = pbAmendRepository.fetchPbAmendForProcessDtoByPbSysSeq(pbProcessDto.getSysSeq());
//		
//		trxDistList = distRepository.fetchDistForProcessDtoByPbSysSeq(pbProcessDto.getSysSeq());
//		
//		trxDistAmendList = distAmendRepository.fetchDistAmendForProcessDtoByPbSysSeq(pbProcessDto.getSysSeq());
//		
//	}
	
	
	
	

}
