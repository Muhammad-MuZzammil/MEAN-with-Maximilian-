package com.corrtec.springbatch.processes.dealunlockprocess;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.corrrisk.common.deallock.DealLockService;

@Component
public class DealUnlockProcessor implements ItemProcessor<Integer,Integer>  {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private DealLockService dealLockService;
	
	@Override
	public Integer process(Integer item) throws Exception {
		// TODO Auto-generated method stub
		//System.out.println("SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		//appLogger.info("WORKING ON SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		//if(item.getStatus() == EnmSysStatus.Approved.getStatusIdInt() && item.getCpSysSeq().longValue() == 88497l )
		{
			processAppLogger.info("Unlocking deal(s).");
			dealLockService.deleteLockDealsByProcess();
			processAppLogger.info("Unlock deal(s) sucessfully. ");
			//deallock
			//System.out.println("INSIDE --> SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
			//appLogger.info("CANCEL STARTED FOR : SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
			//DAAdealRequestModel objModel = new DAAdealRequestModel();
			//transService.cancel(item.getSysSeq(), EnumDealType.T, item.getVersionNo(), objModel);
			//appLogger.info("CANCEL FINISHED FOR : SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		}
		return item;
	}

	
}
