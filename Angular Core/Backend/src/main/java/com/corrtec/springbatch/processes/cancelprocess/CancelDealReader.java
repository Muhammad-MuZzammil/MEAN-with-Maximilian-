package com.corrtec.springbatch.processes.cancelprocess;
import java.util.Iterator;
import java.util.List;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.*;
import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;



public class CancelDealReader implements BaseItemReader<DealProcessDto> {
	
	
	
	@Autowired
	private TransactionRepository transRepository;
	@Autowired
	private PartBoughtRepository pbRepository;
	@Autowired
	private StatusModePolicyService statusModePolicyService;
	private Iterator<DealProcessDto> transDealIterator;
	private Iterator<DealProcessDto> pbDealIterator;
	private List<DealProcessDto> list;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		
		processAppLogger.info("FETCHING TRANSACTION STARTED:");
		
		list = (List<DealProcessDto>) transRepository.fetchAllTransactionProcessDto();
		transDealIterator = list.iterator();
		
		processAppLogger.info(list.size() +  " Trans found.");
		
		processAppLogger.info("FETCHING PARTBOUGHT STARTED:");
		
		list = (List<DealProcessDto>) pbRepository.fetchAllPartBoughtsProcessDto();
		pbDealIterator = list.iterator();
		
		processAppLogger.info(list.size() +  " Part Boughts found.");
		
    }
	
	@Override
    public DealProcessDto read() {
		
        if (transDealIterator != null && transDealIterator.hasNext()) {
            return transDealIterator.next();
        } 
        	else if (pbDealIterator != null && pbDealIterator.hasNext()) {
            return pbDealIterator.next();
        	} 
        		else {
        			return null;
        		}
    }

}
