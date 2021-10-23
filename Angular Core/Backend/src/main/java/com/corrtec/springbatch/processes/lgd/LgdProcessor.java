package com.corrtec.springbatch.processes.lgd;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.springbatch.DealProcessDto;


public class LgdProcessor implements ItemProcessor<DealProcessDto, DealProcessDto> {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");

	@Autowired
	private TransactionRepository transRepository;

	@Autowired
	private PartBoughtRepository pbRepository;

	
	@Autowired
	private MessageSource messageSource;

	@Override
	public DealProcessDto process(DealProcessDto item) throws Exception {

		//JobParameters params =  stepExecution.getJobParameters();
		//Long prodSysSeq = params.getLong("prodSysSeq"); // should be read from JobParameters.

		
		Long prodSysSeq = item.getParams().getLong("prodSysSeq"); // should be read from JobParameters.
		Long lgdSysSeq = item.getParams().getLong("lgdSysSeq"); // should be read from JobParameters.
		Optional<TransactionModel> transModel;
		Optional<PartBoughtModel> partBoughtModel;

		if (item.getDealType().equals("T")) {
			transModel = transRepository.findById(item.getSysSeq());
			if(transModel.isPresent()) {
				processAppLogger.info("Updating LGD for Trans: " + item.getSysSeq());
				transModel.get().setLgdSysSeq(lgdSysSeq);
				transRepository.save(transModel.get());
			}

		} else if (item.getDealType().toUpperCase().equals("PB")) {
			partBoughtModel = pbRepository.findById(item.getSysSeq());
			if(partBoughtModel.isPresent()) {
				processAppLogger.info("Updating LGD for PartBought: " + item.getSysSeq());				
				partBoughtModel.get().setLgdSysSeq(lgdSysSeq);
				pbRepository.save(partBoughtModel.get());
			}

		}

		
		return null;
	}
}
