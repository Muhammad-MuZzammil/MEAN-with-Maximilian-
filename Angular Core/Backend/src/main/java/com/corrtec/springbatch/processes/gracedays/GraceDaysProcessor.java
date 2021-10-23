package com.corrtec.springbatch.processes.gracedays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.distribution.*;

public class GraceDaysProcessor implements ItemProcessor<DistributionModel, DistributionModel>  {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	DistributionService distService;
	
	@Override
	public DistributionModel process(DistributionModel item) throws Exception {
		// TODO Auto-generated method stub
		System.out.println("SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		processAppLogger.info("WORKING ON SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		if(item.getStatus() == EnmSysStatus.Approved.getStatusIdInt() && item.getCpSysSeq().longValue() == 88497l )
		{
			System.out.println("INSIDE --> SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
			processAppLogger.info("CANCEL STARTED FOR : SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
			DAAdealRequestModel objModel = new DAAdealRequestModel();
			distService.cancel(item.getSysSeq(), EnumDealType.T, item.getVersionNo(), objModel,true);
			processAppLogger.info("CANCEL FINISHED FOR : SYSSEQ : " + item.getSysSeq() + " STATUS : " + item.getStatus());
		}
		return item;
	}

	
}
