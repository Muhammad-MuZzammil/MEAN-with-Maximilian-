package com.corrtec.core.configuration.businessPolicy.dealtype;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActorGridDto;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;

@RestController
@RequestMapping("/dealtype")

public class SysDealtypeController extends BaseController<SysDealtypeModel> {
	SysDealtypeService sysDealtypeService;
	private SysDealtypeMapper sysDealtypeMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public SysDealtypeController(SysDealtypeService sysDealtypeService, SysDealtypeMapper sysDealtypeMapper) {
		super(sysDealtypeService);
		this.sysDealtypeService = sysDealtypeService;
		// this.sysDealtypeModel = sysDealtypeModel;
		this.sysDealtypeMapper = sysDealtypeMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysDealtypeModel> retModel = sysDealtypeService.getAll();
		List<SysDealtypeGridDto> dtoList;

		dtoList = sysDealtypeMapper.sysDealModelToSysDealGridDtos(retModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SysDealtypeModel retModel = (SysDealtypeModel) sysDealtypeService.getDetail(id);

		SysDealtypeDetailDto retDetailDto = sysDealtypeMapper.sysDealtypeModelToSysDealtypeDetailDto(retModel);

		CorrRiskResponse response = new CorrRiskResponse(retDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysDealtypeDetailDto pvoDto, UriComponentsBuilder ucb) {
		SysDealtypeModel sysDealtypeModel = sysDealtypeMapper.SysDealtypeDetailDtoToSysDealtypeModel(pvoDto);

		SysDealtypeModel retModel = (SysDealtypeModel) sysDealtypeService.add(sysDealtypeModel);
		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysDealtypeDetailDto pvoDto, UriComponentsBuilder ucb) {

		SysDealtypeModel retModel;
		CorrRiskResponse response;

		SysDealtypeModel sysDealtypeModel = sysDealtypeMapper.SysDealtypeDetailDtoToSysDealtypeModel(pvoDto);

		retModel = (SysDealtypeModel) sysDealtypeService.update(sysDealtypeModel.getSysSeq(), sysDealtypeModel);

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {
		sysDealtypeService.delete(pvlsysSeq);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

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

		Page<SysDealtypeModel> dealModel = sysDealtypeService.getGrid(pageable);

		List<SysDealtypeGridDto> dto = sysDealtypeMapper.sysDealModelToSysDealGridDtos(dealModel);

		Page<SysDealtypeGridDto> pagedResponse = new PageImpl<>(dto, pageable, dealModel.getTotalElements());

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

		Page<SysDealtypeModel> dealModel = sysDealtypeService.getGrid(pageable);

		List<SysDealtypeGridDto> dto = sysDealtypeMapper.sysDealModelToSysDealGridDtos(dealModel);

		Page<SysDealtypeGridDto> pagedResponse = new PageImpl<>(dto, pageable, dealModel.getTotalElements());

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
