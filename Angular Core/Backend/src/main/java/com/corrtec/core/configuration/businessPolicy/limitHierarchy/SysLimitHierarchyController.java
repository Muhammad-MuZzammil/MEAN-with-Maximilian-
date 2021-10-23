package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryGridDto;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

@RestController
@RequestMapping("/limithierarchy")

public class SysLimitHierarchyController extends BaseController<SysLimitHierarchyModel> {
	SysLimitHierarchyService sysLimitHierarchyService;
	private SysLimitHierarchyMapper sysLimitHierarchyMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public SysLimitHierarchyController(SysLimitHierarchyService sysLimitHierarchyService,
			SysLimitHierarchyMapper sysLimitHierarchyMapper) {
		super(sysLimitHierarchyService);
		this.sysLimitHierarchyService = sysLimitHierarchyService;
		this.sysLimitHierarchyMapper = sysLimitHierarchyMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SysLimitHierarchyModel> retModel = sysLimitHierarchyService.getAll();
		List<SysLimitHierarchyGridDto> dtoList;

		dtoList = sysLimitHierarchyMapper.SysLimitHierarchyModeToSysLimitHierarchyGridDtos(retModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SysLimitHierarchyModel retModel = (SysLimitHierarchyModel) sysLimitHierarchyService.getDetail(id);

		SysLimitHierarchyDetailDto retDetailDto = sysLimitHierarchyMapper
				.SysLimitHierarchyModeToSysLimitHierarchyDetailDto(retModel);

		CorrRiskResponse response = new CorrRiskResponse(retDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}/getchild")
	public ResponseEntity<CorrRiskResponse> getDetailByLmTypeSysSeq(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {

		List<SysLimitHierarchyModel> retModel = sysLimitHierarchyService.getDetailByLmtTypeSysSeq(id);

		List<SysLimitHierarchyGridDto> retDetailDto = sysLimitHierarchyMapper
				.SysLimitHierarchyModeToSysLimitHierarchyGridDtos(retModel);

		CorrRiskResponse response = new CorrRiskResponse(retDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimitHierarchyDetailDto pvoModel, UriComponentsBuilder ucb) {
		SysLimitHierarchyModel sysLimitHierarchyModel = sysLimitHierarchyMapper
				.SysLimitHierarchyDetailDtoToSysLimitHierarchyModel(pvoModel);

		SysLimitHierarchyModel retModel = (SysLimitHierarchyModel) sysLimitHierarchyService.add(sysLimitHierarchyModel);
		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			SysLimitHierarchyDetailDto retDetailDto = sysLimitHierarchyMapper
					.SysLimitHierarchyModeToSysLimitHierarchyDetailDto(retModel);

			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retDetailDto, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid SysLimitHierarchyDetailDto pvoModel, UriComponentsBuilder ucb) {

		SysLimitHierarchyModel retModel;
		CorrRiskResponse response;

		retModel = sysLimitHierarchyMapper.SysLimitHierarchyDetailDtoToSysLimitHierarchyModel(pvoModel);

		retModel = (SysLimitHierarchyModel) sysLimitHierarchyService.update(retModel.getSysSeq(), retModel);

		if (retModel == null) {
			response = new CorrRiskResponse("API ERRPR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			SysLimitHierarchyDetailDto retDetailDto = sysLimitHierarchyMapper
					.SysLimitHierarchyModeToSysLimitHierarchyDetailDto(retModel);

//			response = new CorrRiskResponse(retDetailDto,HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retDetailDto, HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@DeleteMapping(value = "")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		sysLimitHierarchyService.delete(id);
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

		Page<SysLimitHierarchyModel> limitHierarchyModel = sysLimitHierarchyService.getGrid(pageable);

		List<SysLimitHierarchyGridDto> dto = sysLimitHierarchyMapper
				.SysLimitHierarchyModeToSysLimitHierarchyGridDtos(limitHierarchyModel);

		Page<SysLimitHierarchyGridDto> pagedResponse = new PageImpl<>(dto, pageable,
				limitHierarchyModel.getTotalElements());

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

		Page<SysLimitHierarchyModel> limitHierarchyModel = (Page<SysLimitHierarchyModel>) sysLimitHierarchyService
				.getGrid(pageable);

		List<SysLimitHierarchyGridDto> dto = sysLimitHierarchyMapper
				.SysLimitHierarchyModeToSysLimitHierarchyGridDtos(limitHierarchyModel);

		Page<SysLimitHierarchyGridDto> pagedResponse = new PageImpl<>(dto, pageable,
				limitHierarchyModel.getTotalElements());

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
