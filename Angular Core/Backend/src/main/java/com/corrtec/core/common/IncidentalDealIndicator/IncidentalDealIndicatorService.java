package com.corrtec.core.common.IncidentalDealIndicator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;


@Service
public class IncidentalDealIndicatorService extends BaseService<IncidentalDealIndicatorModel> {

	IncidentalDealIndicatorRepository incidentalDealIndicatorRepository;

	@Autowired
	public IncidentalDealIndicatorService(IncidentalDealIndicatorRepository incidentalDealIndicatorRepository) {
		super(incidentalDealIndicatorRepository);
		this.incidentalDealIndicatorRepository = incidentalDealIndicatorRepository;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<IncidentalDealIndicatorModel> getIncidentalDealIndicatorLookup(Pageable pageable) {

		return incidentalDealIndicatorRepository.findAll(pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<IncidentalDealIndicatorModel> getidiLookup(Pageable pageable,Long tableid,Long fieldid) {

		return incidentalDealIndicatorRepository.getidiLookup(pageable, tableid, fieldid);
	}
	
	    @Override
		public long getSysSeq(IncidentalDealIndicatorModel objModel) {	return -1;}
		@Override
		public int getVersionNo(IncidentalDealIndicatorModel objModel) {return -1;}
		@Override
		public void setVersionNo(IncidentalDealIndicatorModel objModel, int version) {}
		@Override
		public void setStatus(IncidentalDealIndicatorModel objModel, int status) {}	
		@Override
		public  int getStatus(IncidentalDealIndicatorModel objModel) {return -1;};
		
}
