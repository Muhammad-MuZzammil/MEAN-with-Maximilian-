package com.corrtec.springbatch.processes.cancelprocess;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.transaction.*;
import com.corrtec.springbatch.DealProcessDto;

import java.util.Date;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class CancelDealProcessor implements ItemProcessor<DealProcessDto, DealProcessDto>  {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private MessageSource messageSource;
	
	@Autowired
	TransactionService transService;
	@Autowired
	PartBoughtService pbService;
	@Autowired
	private StatusModePolicyService statusModePolicyService;
	
	@Override
	public DealProcessDto process(DealProcessDto item) throws Exception {
		
		String dealType = "";
		if(item.getDealType() == "T")
			dealType = "Trans ";
		else if(item.getDealType() == "PB")
			dealType = "Part Bought ";
		
		
		try 
		{

				processAppLogger.info(" Cancelling " + dealType + ": TrxSysSeq : " + item.getSysSeq() + " started." );
				
					DAAdealRequestModel objModel = new DAAdealRequestModel();
					
					if(item.getDealType().equals("T")) {
						
						transService.cancel(item.getSysSeq(), EnumDealType.T, item.getVersionNo(), objModel,true /* pvbIsCallFromBatch */);
					}
						else if(item.getDealType().toUpperCase() .equals("PB")) {
								pbService.cancel(item.getSysSeq(), EnumDealType.PB, item.getVersionNo(), objModel, true/* pvbIsCallFromBatch */);
							}
				
					processAppLogger.info(" Cancelling " + dealType + ": TrxSysSeq : " + item.getSysSeq() + " completed." );
				
		}
		catch(CorrCustomException corrExp)
		{
				processAppLogger.warn("catched at processing, business error occurred  " + messageSource.getMessage(corrExp.getCode(),null ,Locale.ENGLISH) );
		}
		catch(Exception e) {
				processAppLogger.warn("catched at processiong geDeal can not be cancelled due to general exception " + e.getMessage() );
		}

		return item;
	}

	
}
