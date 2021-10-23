package com.corrtec.springbatch.processes.todomessages;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;

import com.corrtec.springbatch.BaseItemReader;
import com.corrtec.springbatch.DealProcessDto;

public class TodoMessagesReader implements BaseItemReader<DealProcessDto> {

	private Iterator<DealProcessDto> itemIterator;
	private List<DealProcessDto> list;

	@BeforeStep
	public void before(StepExecution stepExecution) {

		list = new ArrayList<>();
		list.add(new DealProcessDto());
		list.add(null);

		itemIterator = (list.stream().distinct().collect(Collectors.toList())).iterator();
	}

	@Override
	public DealProcessDto read() {
			DealProcessDto item;
		if (itemIterator != null && itemIterator.hasNext()) {
			item = itemIterator.next();
			return item;
		} else {
			return null;
		}
	}
}
