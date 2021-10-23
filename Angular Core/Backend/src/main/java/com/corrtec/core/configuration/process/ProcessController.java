package com.corrtec.core.configuration.process;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;

@RestController
@RequestMapping("/process")
public class ProcessController {

	ProcessService processService;
	@Autowired
	public ProcessController(ProcessService processService) {
		this.processService = processService;
	}
	
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAllProcess(){
		List<ProcessModel> processModelList = processService.findAll();
		CorrRiskResponse response = new CorrRiskResponse(processModelList,HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
}
