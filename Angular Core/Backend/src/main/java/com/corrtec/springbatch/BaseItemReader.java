package com.corrtec.springbatch;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemReader;

public interface BaseItemReader<T> extends ItemReader<T>{
	
	public final Logger processAppLogger = LoggerFactory.getLogger("processlog");

}
