package com.corrtec.springbatch.processes.maturingBidDeals;

import java.util.Iterator;
import java.util.List;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;

@Component("MaturingBidDealsReader")
public class MaturingBidDealsReader implements BaseItemReader<DealProcessDto>{

	
	@Autowired
	private TransactionRepository transRepository;
	@Autowired
	private PartBoughtRepository pbRepository;

	
	private Iterator<DealProcessDto> transDealIterator;
	private Iterator<DealProcessDto> pbDealIterator;
	private List<DealProcessDto> list;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		
		processAppLogger.info("FETCHING TRANSACTION STARTED FOR BID MATURE:");
		
		list = (List<DealProcessDto>) transRepository.fetchBidDealMaturityListProcessDto();
		transDealIterator = list.iterator();
		
		processAppLogger.info(list.size() +  " Trans found.");
		
		processAppLogger.info("FETCHING PARTBOUGHT STARTED FOR BID MATURE:");
		
		list = (List<DealProcessDto>) pbRepository.fetchBidDealMaturityListProcessDto();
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
