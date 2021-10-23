package com.corrtec.core.security.policy;


import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.security.usergroup.UserGroupGridDto;
import com.corrtec.core.setup.country.CountryDetailDto;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryMapper;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author TAB
 *
 */

@RestController
@RequestMapping("/policy")
public class PolicyController extends BaseController<PolicyModel> {

	private PolicyService policyService;
	private PolicyMapper policyMapper;
	
	@Autowired
	public PolicyController(PolicyService policyService, PolicyMapper policyMapper) {
		super(policyService);
		this.policyService = policyService;
		this.policyMapper = policyMapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		
		Iterable<PolicyModel> ugModel = policyService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(ugModel, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	


	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<PolicyModel> policy =  (Page<PolicyModel>) policyService.getLookupExclude(AppConstant.getLookupstatuses()	, pageable);
		
		List<PolicyLookupDto> dtoList = policyMapper.policyModelToPolicyLookupDtos(policy);
		Page<PolicyLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, policy.getTotalElements());	
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());

		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<PolicyModel> ugModel = policyService.getGrid(pageable);


		List<PolicyGridDto> dtoList = policyMapper.policyModelToPolicyGridDtos(ugModel);
		Page<PolicyGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, ugModel.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public  ResponseEntity<CorrRiskResponse> getDetail(@PathVariable long id) {
		
		PolicyModel policy = policyService.getDetail(id);
				
		CorrRiskResponse response = new CorrRiskResponse(policy, HttpStatus.OK );
				
		return ResponseEntity.ok(response);
		
		
	}

	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
}


