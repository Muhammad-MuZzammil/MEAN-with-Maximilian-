package com.corrtec.core.configuration.workflow.dealaction;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class wfDealActionDetailService {

	wfDealActionDetailRepository wfDealActionDetailRepository;

	@Autowired
	public wfDealActionDetailService(
			com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailRepository wfDealActionDetailRepository) {
		super();
		this.wfDealActionDetailRepository = wfDealActionDetailRepository;
	}

	@Cacheable(value = "wfCache", key = "'wfDealActionDetail'")
	public List<wfDealActionDetailModel> getDealAction() {
		System.out.println("wfDealActionDetailhhhhhh");
		return wfDealActionDetailRepository.findAll();
	}
	
	
}
