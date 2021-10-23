package com.corrtec.core.configuration.businessPolicy.limittype;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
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
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryGridDto;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;

@RestController
@RequestMapping("/limittype")
public class SysLimittypeController extends BaseController<SysLimittypeModel> {

	@Autowired
	private MessageSource messageSource;

	SysLimittypeService sysLimittypeService;
	private SysLimittypeMapper sysLimittypeMapper;

	@Autowired
	public SysLimittypeController(SysLimittypeService sysLimittypeService, SysLimittypeMapper sysLimittypeMapper) {
		super(sysLimittypeService);
		this.sysLimittypeService = sysLimittypeService;
		this.sysLimittypeMapper = sysLimittypeMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysLimittypeModel> retModel = sysLimittypeService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

//		SysLimittypeModel retModel =(SysLimittypeModel)  sysLimittypeService.getDetail(id);
//		
//		SysLimittypeDetailDto retDetailDto= sysLimittypeMapper.SysLimittypeModelToSysLimitTypeDetailDto(retModel);

		List<SysLimittypeModel> retDetailDto = sysLimittypeService.getMandataryLimitsByCatagory(Long.parseLong("1010"));

		CorrRiskResponse response = new CorrRiskResponse(retDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimittypeDetailDto pvoModel, UriComponentsBuilder ucb) {
		SysLimittypeModel sysLimittypeModel = sysLimittypeMapper.SysLimittypeDetailDtoToSysLimitTypeModel(pvoModel);

		SysLimittypeModel retModel = (SysLimittypeModel) sysLimittypeService.add(sysLimittypeModel);
		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			SysLimittypeDetailDto retDetailDto = sysLimittypeMapper.SysLimittypeModelToSysLimitTypeDetailDto(retModel);
//			response = new CorrRiskResponse(retDetailDto,HttpStatus.OK); 
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retDetailDto, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimittypeModel pvoModel, UriComponentsBuilder ucb) {

		SysLimittypeModel retModel;
		CorrRiskResponse response;

		retModel = (SysLimittypeModel) sysLimittypeService.update(pvoModel.getSysSeq(), pvoModel);

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@DeleteMapping(value = "")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		sysLimittypeService.delete(id);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

//////////////////////////////////////LIST OF LIMIT TYPES CTRY/////////////////////////////////
	@GetMapping(value = "/listctry")
	public ResponseEntity<CorrRiskResponse> getListCtry(@RequestHeader("locale") Locale locale) {

		List<SysLimittypeLookupDto> sysList = sysLimittypeService.getListCtry();

		CorrRiskResponse response = new CorrRiskResponse(sysList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
//////////////////////////////////////LIST OF LIMIT TYPES CTRY/////////////////////////////////
	
//////////////////////////////////////LIST OF LIMIT TYPES CUST/////////////////////////////////
@GetMapping(value = "/listcust")
public ResponseEntity<CorrRiskResponse> getListCust(@RequestHeader("locale") Locale locale) {

List<SysLimittypeLookupDto> sysList = sysLimittypeService.getListCust();

CorrRiskResponse response = new CorrRiskResponse(sysList, HttpStatus.OK);
return ResponseEntity.ok(response);

}
//////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////LIST OF LIMIT TYPES/////////////////////////////////	
	
	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());
		pageable = Pageable.unpaged();
		Page<SysLimittypeModel> limitTypeModel = sysLimittypeService.getGrid(pageable);

		List<SysLimittypeGridDto> dto = sysLimittypeMapper.SysLimittypeModelToSysLimittypeGridDtos(limitTypeModel);

		Page<SysLimittypeGridDto> pagedResponse = new PageImpl<>(dto, pageable, limitTypeModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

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

		pageable = Pageable.unpaged();
		Page<SysLimittypeModel> limitTypeModel = sysLimittypeService.getGrid(pageable,
				Long.parseLong(gridRequestObject.getLookupArgs().get("lmtCatSysSeq").toString()));
		List<SysLimittypeGridDto> dto = sysLimittypeMapper.SysLimittypeModelToSysLimittypeGridDtos(limitTypeModel);
		
		Collections.sort(dto, Comparator.comparingInt(SysLimittypeGridDto::getSortOrder));
		Page<SysLimittypeGridDto> pagedResponse = new PageImpl<>(dto, pageable, limitTypeModel.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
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
