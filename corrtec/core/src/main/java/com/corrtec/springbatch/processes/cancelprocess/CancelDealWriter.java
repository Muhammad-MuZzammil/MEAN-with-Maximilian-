package com.corrtec.springbatch.processes.cancelprocess;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.springbatch.BaseItemWriter;
import com.corrtec.springbatch.DealProcessDto;

public class CancelDealWriter implements BaseItemWriter<DealProcessDto> {


	
	@Autowired
	TransactionService transService;
	
	@Override
	public void write(List<? extends DealProcessDto> items)  {
		try {
			
			//processAppLogger.info("completing CancelDealWriter  " );
		}
		catch(Exception e) {
			
			processAppLogger.error("catch at CancelDealWriter : " + e.getMessage() +"  " + e.getStackTrace());
			
		}
	}

}
