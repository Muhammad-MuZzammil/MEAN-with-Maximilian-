package com.corrtec.springbatch.processes.paymentreceive;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleModel;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleRepository;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.springbatch.DealProcessDto;

public class PaymentReceiveProcessor implements ItemProcessor<DealProcessDto, DealProcessDto>{

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private MaturityScheduleRepository msRepository;
	@Autowired
	private PaymentEffectService paymentEffectService;
	
	@Autowired
	private MessageSource messageSource;
	
	
	@Override
	public DealProcessDto process(DealProcessDto item) throws Exception {
		String dealType = "";
		if(item.getDealType() == "T")
			dealType = "Trans ";
		else if(item.getDealType() == "PB")
			dealType = "Part Bought ";
		
		try 
		{

			processAppLogger.info(" Fetch  Maturity Schedules :");
				
					DAAdealRequestModel objModel = new DAAdealRequestModel();
					List<MaturityScheduleModel> ms = null ;
					if(item.getDealType().equals("T")) 
					{
						
						processAppLogger.info(" Fetch  Maturity Schedules for TrxSysSeq : " + item.getSysSeq() +"  started." );		
						ms = msRepository.getMSListForPaymentReceiveByTrxSysSeq(item.getSysSeq());
						
						if(ms.size() > 0 ) 
						{
							processAppLogger.info( ms.size()  +" Schedules found for  TrxSysSeq: " + item.getSysSeq()  );
						}
						else
							{	
								processAppLogger.info(" No Schedule found." );
							}
					}
						else if(item.getDealType().toUpperCase() .equals("PB")) 
							{
							
								processAppLogger.info(" Fetch  Maturity Schedules for PBSysSeq : " + item.getSysSeq() +"  started." );
								ms = msRepository.getMSListForPaymentReceiveByprSysSeq(item.getSysSeq());
								if(ms.size() > 0 ) 
								{
									processAppLogger.info( ms.size()  +" Schedules found for  PBSysSeq: " + item.getSysSeq()  );
								}
								else
									{	
										processAppLogger.info(" No Schedule found." );
									}
							}
					
					for (MaturityScheduleModel maturityScheduleModel : ms) {
						try {

						EnmPrivType enmPrevMsg = paymentEffectService.recivePayment(maturityScheduleModel,true/*IsCallFromProcessBatch*/);
						
						if( enmPrevMsg ==  EnmPrivType.InProcessAU )
						{
							processAppLogger.info(" MS sysSeq" + maturityScheduleModel.getSysSeq() +" : Payment Received Successfully.");
						}
						else if(enmPrevMsg ==  EnmPrivType.APPROVE_AND_POST)
								{
									processAppLogger.info(" MS sysSeq" + maturityScheduleModel.getSysSeq() +" : Payment has been received and posted Successfully.");
								}
						else if(enmPrevMsg == EnmPrivType.INPROCESSDU )
							{
							
								processAppLogger.info(" MS sysSeq" + maturityScheduleModel.getSysSeq() +" : Payment is Verified and has been sent to the Distribution Unit for review and approval.");
							}
						}
						catch(CorrCustomException corrExp)
						{
								processAppLogger.warn("catched at MS received block MS SysSeq "+maturityScheduleModel.getSysSeq() +" msg: " + messageSource.getMessage(corrExp.getCode(),null ,Locale.ENGLISH) );
						}
						catch(Exception e)
						{
							processAppLogger.warn("catched at MS received block MS SysSeq "+maturityScheduleModel.getSysSeq() + " could not received  due to general exception " + e.toString() );
							
							for(StackTraceElement ext :   e.getStackTrace() )
							{
								processAppLogger.error(ext.toString());
							}
						}
						
					}
					
					ms = null;
				
		}
		catch(CorrCustomException corrExp)
		{
				processAppLogger.warn("catched at processing, business error occurred  " + messageSource.getMessage(corrExp.getCode(),null ,Locale.ENGLISH) );
		}
		catch(Exception e) {
				processAppLogger.warn("catched at processiong PaymentReceiveProcessor can not be done due to general exception " + e.toString() );
				
				for(StackTraceElement ext :   e.getStackTrace() )
				{
					processAppLogger.error(ext.toString());
				}
		}

		return item;
	}
}
