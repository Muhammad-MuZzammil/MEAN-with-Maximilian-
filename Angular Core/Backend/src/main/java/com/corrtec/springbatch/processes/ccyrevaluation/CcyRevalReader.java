package com.corrtec.springbatch.processes.ccyrevaluation;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.setup.country.CountryModel;

public class CcyRevalReader implements BaseItemReader<CurrencyModel> {

	
	
	@Autowired
	private CurrencyRepository currencyRepository;
	@Autowired
	private SysParamsService sysParamsService;
	
	Iterator<CurrencyModel> lstCcyModel;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		
		processAppLogger.info("FETCHING CURRENCY FOR CCY REVAL STARTED:");
		
		List<CurrencyModel> lstModel =  currencyRepository.fetchCurrencyForProcess((sysParamsService.getDetail(1L).getCcyRateTolerance()));
		
		if(lstModel == null)
			processAppLogger.info(" No records found."	);
		else
			processAppLogger.info(lstModel.size() +" records found"	);
		lstCcyModel= lstModel.iterator();

    }
	
	
	
	@Override
    public CurrencyModel read() {
		
        if (lstCcyModel != null && lstCcyModel.hasNext()) {
            return lstCcyModel.next();
        }
		return null; 
        
    }

}
