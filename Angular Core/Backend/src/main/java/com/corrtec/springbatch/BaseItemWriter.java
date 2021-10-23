package com.corrtec.springbatch;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;

public interface BaseItemWriter<T> extends ItemWriter<T> {

	public final Logger processAppLogger = LoggerFactory.getLogger("processlog");



}
