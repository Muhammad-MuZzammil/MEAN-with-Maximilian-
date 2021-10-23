package com.corrtec.springbatch.processes.lgd;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;

public class LgdReader implements BaseItemReader<DealProcessDto> {

	@Autowired
	private TransactionRepository transRepository;

	@Autowired
	private PartBoughtRepository pbRepository;

	private Iterator<DealProcessDto> transDealIterator;
	private Iterator<DealProcessDto> pbDealIterator;
	private List<DealProcessDto> list;
	private JobParameters params;

	@BeforeStep
	public void before(StepExecution stepExecution) {
		params =  stepExecution.getJobParameters();
		Long prodSysSeq = params.getLong("prodSysSeq"); // should be read from JobParameters.
		// prodSysSeq needs to be passed here from the caller of this process.
		
		// fetch all trans and partbought records having this lgd.

		processAppLogger.info("FETCHING TRANSACTIONS STARTED FOR LGD:");
		list = transRepository.fetchTransForLgdProcess(prodSysSeq);
		transDealIterator = (list.stream().distinct().collect(Collectors.toList())).iterator();
		processAppLogger.info(list.stream().distinct().count() + " Transactions found.");

		
		processAppLogger.info("FETCHING PARTBOUGHTS STARTED FOR LGD:");
		list = pbRepository.fetchPartBoughtForLgdProcess(prodSysSeq);
		pbDealIterator = (list.stream().distinct().collect(Collectors.toList())).iterator();
		processAppLogger.info(list.stream().distinct().count() + " PARTBOUGHTS found.");

	}

	@Override
	public DealProcessDto read() {

		DealProcessDto item;
		if (transDealIterator != null && transDealIterator.hasNext()) {
			item = transDealIterator.next();
			item.setParams(params);
			return item;
		} else if (pbDealIterator != null && pbDealIterator.hasNext()) {
			item = pbDealIterator.next();
			item.setParams(params);			
			return item;
		} else {
			return null;
		}
	}
}
