package com.corrtec.corrrisk.common.dealappstatus;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dealappstatus")
public class DealAppStatusController {

	DealAppStatusService appStatusService;
	
	@Autowired
	public DealAppStatusController(DealAppStatusService appStatusService) {
		this.appStatusService = appStatusService;
	}
	
	
	
	
}
