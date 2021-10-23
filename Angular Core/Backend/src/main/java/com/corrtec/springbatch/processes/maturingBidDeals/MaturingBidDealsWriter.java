package com.corrtec.springbatch.processes.maturingBidDeals;

import java.util.List;

import com.corrtec.springbatch.BaseItemWriter;
import com.corrtec.springbatch.DealProcessDto;

public class MaturingBidDealsWriter implements BaseItemWriter<DealProcessDto> {

	@Override
	public void write(List<? extends DealProcessDto> items)  {
		try {
			
			//processAppLogger.info("completing CancelDealWriter  " );
		}
		catch(Exception e) {
			
			processAppLogger.error("catch at mature Bid Deal Writer : " + e.getMessage() +"  " + e.getStackTrace());
			
		}
	}

}
