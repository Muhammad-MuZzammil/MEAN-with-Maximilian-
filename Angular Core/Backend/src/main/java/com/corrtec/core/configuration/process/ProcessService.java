package com.corrtec.core.configuration.process;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProcessService {

	ProcessRepository processRepository;
	
	
	@Autowired
	public ProcessService(ProcessRepository processRepository) {
		this.processRepository = processRepository;
	}
	
	public List<ProcessModel> findAll(){
		return (List<ProcessModel>) processRepository.findAll();
	}
	
}
