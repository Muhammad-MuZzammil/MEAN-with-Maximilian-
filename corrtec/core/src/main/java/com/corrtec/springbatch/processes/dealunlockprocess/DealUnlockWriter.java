package com.corrtec.springbatch.processes.dealunlockprocess;

import java.util.List;

import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import com.corrtec.corrrisk.transaction.TransactionModel;

@Component
public class DealUnlockWriter implements ItemWriter<Integer> {

	
	@Override
	public void write(List<? extends Integer> items) throws Exception {
		
		//System.out.println("Deal Unlock Writer Compeleted");
		
	}
}
