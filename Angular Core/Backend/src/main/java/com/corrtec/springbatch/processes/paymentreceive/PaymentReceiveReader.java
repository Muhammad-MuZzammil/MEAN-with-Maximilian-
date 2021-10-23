package com.corrtec.springbatch.processes.paymentreceive;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.corrrisk.maturityschedule.MaturityScheduleRepository;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;

public class PaymentReceiveReader implements BaseItemReader<DealProcessDto>{

	@Autowired
	private TransactionRepository transRepository;
	@Autowired
	private PartBoughtRepository pbRepository;
	@Autowired 
	private MaturityScheduleRepository  msRepository; 

	
	private Iterator<DealProcessDto> transDealIterator;
	private Iterator<DealProcessDto> pbDealIterator;
	private List<DealProcessDto> list;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		
		processAppLogger.info("FETCHING MATURITY SCHEDULES STARTED:");
		
		processAppLogger.info("FETCHING TRANSACTION STARTED FOR MS:");
		
		list =  msRepository.fetchTransForPaymentRecvProcessDto();
		transDealIterator =  (list.stream().distinct().collect(Collectors.toList())).iterator();
		
		processAppLogger.info(list.stream().distinct().count() +  " Trans found.");
		
		processAppLogger.info("FETCHING PARTBOUGHT STARTED FOR MS:");
		
		list =  msRepository.fetchPBForPaymentRecvProcessDto();
		
		pbDealIterator =  (list.stream().distinct().collect(Collectors.toList())).iterator();
		
		processAppLogger.info(list.stream().distinct().count()  +  " Part Boughts found.");
		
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
