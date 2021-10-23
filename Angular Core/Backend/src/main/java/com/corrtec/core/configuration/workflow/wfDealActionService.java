package com.corrtec.core.configuration.workflow;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

@Service
public class wfDealActionService {

	wfDealActionRepository wfDealActionRepository;

	@Autowired
	public wfDealActionService(com.corrtec.core.configuration.workflow.wfDealActionRepository wfDealActionRepository) {
		super();
		this.wfDealActionRepository = wfDealActionRepository;
	}

	@Cacheable(value = "wfCache", key = "'wfDealAction'")
	public List<wfDealActionModel> getDealActionList() {
		System.out.println("wfDealActionhhhhhh");
		return wfDealActionRepository.findAll();
	}
	@CacheEvict(value = "wfCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}
}
