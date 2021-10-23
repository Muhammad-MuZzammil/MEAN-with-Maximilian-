package com.corrtec.core.common.IncidentalDealIndicator;


import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;



@RestController
@RequestMapping("/IncidentalDealIndicator")
public class IncidentalDealIndicatorController extends BaseController<IncidentalDealIndicatorModel>{

	private IncidentalDealIndicatorService incidentalDealIndicatorService;
	
	@Autowired
	public IncidentalDealIndicatorController(IncidentalDealIndicatorService incidentalDealIndicatorService) {
		super(incidentalDealIndicatorService);
		this.incidentalDealIndicatorService = incidentalDealIndicatorService;
	}
	
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getIncidentalDealIndicatorlookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;

		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();
		
		Long tableid = getLookupParameter(gridRequestObject, "tblId");
		tableid = Long.parseLong(gridRequestObject.getLookupArgs().get("tblId").toString());
		
		Long fieldid = getLookupParameter(gridRequestObject, "feldId");
		fieldid = Long.parseLong(gridRequestObject.getLookupArgs().get("feldId").toString());
		//long tableid = gridRequestObject.getLookupArgs().get("tblId");
	// 	long fieldid;
		// Page<IncidentalDealIndicatorModel> IncidentalDealIndicator = (Page<IncidentalDealIndicatorModel>) incidentalDealIndicatorService.getIncidentalDealIndicatorLookup(pageable);
		
		Page<IncidentalDealIndicatorModel> IncidentalDealIndicator = (Page<IncidentalDealIndicatorModel>) incidentalDealIndicatorService.getidiLookup(pageable, tableid, fieldid);
		CorrRiskResponse response = new CorrRiskResponse(IncidentalDealIndicator, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);
	
	
	}
	
	
	
	
	public  String getFieldByModelName(String fieldobj) {
		return null;

		}

}



