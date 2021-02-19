package com.corrtec.core.configuration.ruleEngine.sysfield;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.setup.cu.CULookupDto;

/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/sysfield")
public class SysFieldController extends BaseController<SysFieldModel> {

	@Autowired
	SysFieldService sysFieldService;

	public SysFieldController(SysFieldService sysFieldService) {
		super(sysFieldService);
		this.sysFieldService = sysFieldService;

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestBody GridRequestObject gridRequestObject) {

		Long ruleModeAFSysSeq = getLookupParameter(gridRequestObject, "ruleModeAFSysSeq");
		Pageable pageable;
		pageable = Pageable.unpaged();
		
		List<SysFieldModel> sysFields = sysFieldService.getLookup(ruleModeAFSysSeq);
		Page<SysFieldModel> pagedResponse = new PageImpl<>(sysFields, pageable, sysFields.size());	
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
