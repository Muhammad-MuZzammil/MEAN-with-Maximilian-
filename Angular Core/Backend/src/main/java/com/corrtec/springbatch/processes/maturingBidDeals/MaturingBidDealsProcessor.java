package com.corrtec.springbatch.processes.maturingBidDeals;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.springbatch.DealProcessDto;

public class MaturingBidDealsProcessor implements ItemProcessor<DealProcessDto, DealProcessDto>{
private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private MessageSource messageSource;
	
	@Autowired
	PaymentEffectService paymentEffectService;

	
	@Override
	public DealProcessDto process(DealProcessDto item) throws Exception {
		
		String dealType = "";
		if(item.getDealType() == "T")
			dealType = "Trans ";
		else if(item.getDealType() == "PB")
			dealType = "Part Bought ";
		EnmPrivType enmMsgReceive = null;
		
		try 
		{

				processAppLogger.info(" Maturing Bid Deal " + dealType + ": TrxSysSeq : " + item.getSysSeq() + " started." );
				
					DAAdealRequestModel objModel = new DAAdealRequestModel();
					
					if(item.getDealType().equals("T")) {
						System.out.println("calling for "+ item.getSysSeq() + " dealtype T" );
						enmMsgReceive = 	paymentEffectService.paid(item.getSysSeq(), EnumDealType.T,item.getLeSysSeq() ,item.getVersionNo(),true/*pvbIsCallFromBatch*/);
					
					}
						else if(item.getDealType().toUpperCase() .equals("PB")) {
								
								System.out.println("calling for "+ item.getSysSeq() + " dealtype PB" );
								enmMsgReceive =	paymentEffectService.paid(item.getSysSeq(), EnumDealType.PB,item.getLeSysSeq() ,item.getVersionNo(),true/*pvbIsCallFromBatch*/);
							}
					
					
					if(enmMsgReceive.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID())
					{
						
						processAppLogger.info(" Maturing Bid Deal:  " + dealType + ": TrxSysSeq : " + item.getSysSeq() +" Payment is Verified and has been sent to the Distribution Unit for review and approval." );
						//message = messageSource.getMessage("payment.VerifyPayment", null, Locale.getDefault());
					}
					else if( enmMsgReceive.getTaskID() ==  EnmPrivType.APPROVE_AND_POST.getTaskID()) {
						
						processAppLogger.info(" Maturing Bid Deal:  " + dealType + ": TrxSysSeq : " + item.getSysSeq() +" Payment is Posted" );
					}
					else if ( enmMsgReceive.getTaskID() ==  EnmPrivType.MatureAndPaid.getTaskID()) {
						
						processAppLogger.info(" Maturing Bid Deal:  " + dealType + ": TrxSysSeq : " + item.getSysSeq() +" paid sucessfully" );
					}
						
				
					//processAppLogger.info(" Maturing Bid Deal " + dealType + ": TrxSysSeq : " + item.getSysSeq() + " completed." );
				
		}
		catch(CorrCustomException corrExp)
		{
				processAppLogger.warn("catched at processing, business error occurred  " + messageSource.getMessage(corrExp.getCode(),null ,Locale.ENGLISH) );
		}
		catch(Exception e) {
				processAppLogger.warn("catched at processiong geDeal can not be processed due to general exception " + e.toString() );
				
				for(StackTraceElement ext :   e.getStackTrace() )
				{
					processAppLogger.error(ext.toString());
				}
		}

		return item;
	}

	
}
