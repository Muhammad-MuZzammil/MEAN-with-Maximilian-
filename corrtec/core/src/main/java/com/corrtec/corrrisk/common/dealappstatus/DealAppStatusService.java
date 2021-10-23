package com.corrtec.corrrisk.common.dealappstatus;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;



@Service
public class DealAppStatusService {

	DealAppStatusRepository appStatusRepository;
	
	@Autowired
	public DealAppStatusService(DealAppStatusRepository appStatusRepository) {
		this.appStatusRepository = appStatusRepository;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DealAppStatusModel> findLogForTransByStatus(long status) {

		List<DealAppStatusModel> retObject = appStatusRepository.findAllByStatus(status);			
		return retObject;
	}
	
	
	
}
