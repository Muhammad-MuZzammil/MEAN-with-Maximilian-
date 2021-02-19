package com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.setup.country.CountryLookupDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDService;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineModel;

@RestController
@RequestMapping("/routine")
public class WfLimitCheckRoutineController extends BaseController<WfLimitCheckRoutineModel> {

	@Autowired
	private WfLimitCheckRoutineService wfLimitCheckRoutineService;
	
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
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


		Page<WfLimitCheckRoutineModel> routine = (Page<WfLimitCheckRoutineModel>) wfLimitCheckRoutineService.getLookupExclude(AppConstant.getLookupstatuses(),
				pageable);

		//List<CountryLookupDto> dtoList = countryMapper.countryModelToCountryLookupDtos(routine);
//		Page<CountryLookupDto> pagedResponse = new PageImpl<>(routine, pageable, routine.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(routine, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	public String getFieldByModelName(String fieldobj) {

		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
