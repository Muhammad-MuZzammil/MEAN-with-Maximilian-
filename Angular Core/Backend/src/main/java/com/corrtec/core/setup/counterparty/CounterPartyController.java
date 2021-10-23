/**
 * 
 */
package com.corrtec.core.setup.counterparty;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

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
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.clienttype.ClientTypeModel;
import com.corrtec.core.setup.country.CountryCUGridDto;
import com.corrtec.core.setup.country.CountryLookupForCtryLimitDto;
import com.corrtec.core.setup.country.CountryMapper;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.cu.CURepository;
import com.corrtec.core.setup.cu.CUService;

/**
 * @author natesh kumar
 *
 */

@RestController
@RequestMapping("/counterparty")
public class CounterPartyController extends BaseController<CounterPartyModel> {

	@Autowired
	private MessageSource messageSource;

	@Autowired
	CounterPartyRepository counterPartyRepository;
	
	private CounterPartyService counterPartyService;
	private CounterPartyMapper counterPartyMapper;
	private CUService cuService;
	private CountryMapper countryMapper;

	@Autowired
	public CounterPartyController(CounterPartyService counterPartyService, CountryMapper countryMapper,
			CUService cuService, CounterPartyMapper counterPartyMapper) {
		super(counterPartyService);
		this.counterPartyService = counterPartyService;
		this.counterPartyMapper = counterPartyMapper;
		this.cuService = cuService;

		this.countryMapper = countryMapper;

	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CounterPartyModel> cp = counterPartyService.getAll();

		List<CounterPartyGridDto> dtoList;

		dtoList = counterPartyMapper.counterPartyModelToCounterPartyGridDtos(cp);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid1")
	public ResponseEntity<CorrRiskResponse> getGrid1(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CounterPartyModel> cp = counterPartyService.getGrid(pageable);
		List<CounterPartyGridDto> dtoList = counterPartyMapper.counterPartyModelToCounterPartyGridDtos(cp);
		Page<CounterPartyGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, cp.getTotalElements());

		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}

	
	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getCBGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CounterPartyGridDto> cp = counterPartyService.getCBGrid(pageable);
		//List<CounterPartyGridDto> dtoList = counterPartyMapper.counterPartyModelToCounterPartyGridDtos(cp);
		//Page<CounterPartyGridDto> pagedResponse = new PageImpl<>(cp, pageable, cp.getTotalElements());

		
		CorrRiskResponse response = new CorrRiskResponse(cp, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping(value = "/lookup2")
	public ResponseEntity<CorrRiskResponse> getLookup2(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CounterPartyModel> cp = (Page<CounterPartyModel>) counterPartyService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<CounterPartyLookupDto> dtoList = counterPartyMapper.counterPartyModelTocounterPartyLookupDtos(cp);
		Page<CounterPartyLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, cp.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CounterPartyLookupDto> cp = counterPartyService.findCBLookupExlcude(AppConstant.getLookupLstatuses(), pageable);
		
		List<CounterPartyLookupDto> toList = cp.getContent().stream().distinct().collect(Collectors.toList());
		Page<CounterPartyLookupDto> pagedResponse = new PageImpl<>(toList, pageable, cp.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	@PostMapping(value = "/lookupcpctryle1")
	public ResponseEntity<CorrRiskResponse> getCtryLookupLE1(@RequestHeader("locale") Locale locale,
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

		Page<CounterPartyModel> cp = (Page<CounterPartyModel>) counterPartyService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<CounterPartyLookupDto> dtoList = counterPartyMapper.counterPartyModelTocounterPartyLookupDtos(cp);
		
			Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
			legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());
//		Long ctryCuSysSeq = getLookupParameter(gridRequestObject, "ctryCuSysSeq");
//		ctryCuSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("ctryCuSysSeq").toString());
//		Long legalEntitySysSeq =  Long.parseLong("2");
//		Long ctryCuSysSeq =  Long.parseLong("1");
			List<CounterPartyLookupCtryLeDto> counterPartyLookupCtryLeDto;
			counterPartyLookupCtryLeDto = counterPartyRepository.getCounterPartyForCtryLeDto(legalEntitySysSeq);
			
			for (int i = 0; i < dtoList.size(); i++) {
				dtoList.get(i).setCuCode(counterPartyLookupCtryLeDto.get(0).getCuCode());
				dtoList.get(i).setCuName(counterPartyLookupCtryLeDto.get(0).getCuName());

			}
		
		Page<CounterPartyLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, cp.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);


	}
	
	@PostMapping(value = "/lookupcpctryle")
	public ResponseEntity<CorrRiskResponse> getCtryLookupLE(@RequestHeader("locale") Locale locale,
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

		Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
		legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());

		
		Page<CounterPartyLookupDto> cp = counterPartyService
				.findCBLookupExlcudeCtryLe (AppConstant.getLookupLstatuses(), legalEntitySysSeq, pageable);
		
		List<CounterPartyLookupDto> dtoList = cp.getContent().stream().distinct().collect(Collectors.toList());
		
		Page<CounterPartyLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, cp.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);


	}
	@PostMapping(value = "/lookupForDist")
	public ResponseEntity<CorrRiskResponse> getLookupForDist(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable = Pageable.unpaged();
		Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
		legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());
		
		Integer is_Insurer =  (getLookupParameter(gridRequestObject, "is_Insurer")==null)? 0 : getLookupParameter(gridRequestObject, "is_Insurer").intValue() ;
		Integer is_Gntr = (getLookupParameter(gridRequestObject, "is_Gntr")==null)? 0 : getLookupParameter(gridRequestObject, "is_Gntr").intValue() ;
		Integer is_Participation = (getLookupParameter(gridRequestObject, "is_Participation")==null)? 0 : getLookupParameter(gridRequestObject, "is_Participation").intValue() ;
		//Integer is_Other = getLookupParameter(gridRequestObject, "is_Other").intValue();

//		Integer is_Insurer =  (getLookupParameter(gridRequestObject, "is_Insurer")==null)? 0 : getLookupParameter(gridRequestObject, "is_Insurer").intValue() ;
//		Byte is_Gntr = (getLookupParameter(gridRequestObject, "is_Gntr")==null)? 0 : getLookupParameter(gridRequestObject, "is_Gntr").byteValue() ;
//		Byte is_Participation = (getLookupParameter(gridRequestObject, "is_Participation")==null)? 0 : getLookupParameter(gridRequestObject, "is_Participation").byteValue() ;
//		Integer is_Other = getLookupParameter(gridRequestObject, "is_Other").intValue();
		
//		
//		Integer is_Insurer = getLookupParameter(gridRequestObject, "is_Insurer").intValue() ;
//		Integer is_Gntr =  getLookupParameter(gridRequestObject, "is_Gntr").intValue() ;
//		Integer is_Participation = getLookupParameter(gridRequestObject, "is_Participation").intValue() ;
//		Integer is_Other = getLookupParameter(gridRequestObject, "is_Other").intValue();
		
		List<CounterPartyLookupDto> counterPartyLookupDto = counterPartyService.getLookupForDist(AppConstant.getStatustoshowatlookup(), legalEntitySysSeq, is_Insurer, is_Gntr, is_Participation,   pageable);
		
		Page<CounterPartyLookupDto> pagedResponse = new PageImpl<>(counterPartyLookupDto, pageable, counterPartyLookupDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}	
	@PostMapping(value = "/lookupFromCbLimit")
	public ResponseEntity<CorrRiskResponse> getLookupFromCBLimit(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		//Pageable pageable = getPageable(gridRequestObject);

		Pageable pageable = Pageable.unpaged();
		Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
		legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());
		 
		/*
		 * List<CounterPartyModel> cp =
		 * counterPartyService.getLookupForCBLimit(AppConstant.getStatustoshowatlookup()
		 * , legalEntitySysSeq, pageable); List<CounterPartyLookupForCBLimitDto>
		 * dtoList2 = cp.stream().map(node -> { CounterPartyLookupForCBLimitDto dto =
		 * new CounterPartyLookupForCBLimitDto(); dto.setSysSeq(node.getSysSeq());
		 * dto.setCbcode(node.getCbcode()); dto.setCbname(node.getCbname());
		 * dto.setCbPrntName(node.getCtrprtyModel() == null ? "" :
		 * node.getCtrprtyModel().getCbname()); dto.setStatus((long)node.getStatus());
		 * dto.setStatusDescr(node.getStatusModel().getStatusDescr());
		 * dto.setCtrySysSeq(node.getCtrySysSeq());
		 * dto.setCuSysSeq(node.getCtryModel().getCtrycus().stream().findFirst().get().
		 * getCu().getSysSeq());
		 * dto.setCuCode(node.getCtryModel().getCtrycus().stream().findFirst().get().
		 * getCu().getCuCode());
		 * dto.setCuName(node.getCtryModel().getCtrycus().stream().findFirst().get().
		 * getCu().getCuName());
		 * dto.setLeSysSeq(node.getCtryModel().getCtrycus().stream().findFirst().get().
		 * getCu().getLegalEntity().getSysSeq());
		 * dto.setLeCode(node.getCtryModel().getCtrycus().stream().findFirst().get().
		 * getCu().getLegalEntity().getLeCode()); return dto;
		 * }).collect(Collectors.toList());
		 * 
		 * 
		 */		
		
		List<CounterPartyLookupForCBLimitDto> counterPartyLookupForCBLimitDtos = counterPartyService.getLookupForCBLimit(AppConstant.getStatustoshowatlookup(), legalEntitySysSeq,  pageable);
		
		Page<CounterPartyLookupForCBLimitDto> pagedResponse = new PageImpl<>(counterPartyLookupForCBLimitDtos, pageable, counterPartyLookupForCBLimitDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/cbUnderwriterlookup")
	public ResponseEntity<CorrRiskResponse> getCBUnderwriterLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable = Pageable.unpaged();
		List<CounterPartyLookupForCBLimitDto> counterPartyLookupForCBLimitDtos = counterPartyService.getCBUnderwriterLookup(pageable);
		
		Page<CounterPartyLookupForCBLimitDto> pagedResponse = new PageImpl<>(counterPartyLookupForCBLimitDtos, pageable, counterPartyLookupForCBLimitDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	
	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CounterPartyModel counterPartyModel = counterPartyService.getDetail(id);

		// CounterPartyDetailDto cpDetailDto =
		// counterPartyMapper.counterPartyModelToCounterPartyDetailDto(counterPartyModel);
		CounterPartyDetailDto cpDetailDto = convertToCounterPartyDetailDto(counterPartyModel);
		CorrRiskResponse response = new CorrRiskResponse(cpDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	private CounterPartyDetailDto convertToCounterPartyDetailDto(CounterPartyModel model) {

		CounterPartyDetailDto counterPartyDetailDto;
		counterPartyDetailDto = counterPartyMapper.counterPartyModelToCounterPartyDetailDto(model);

		if (model.getCtryModel().getIsRiskCountry() == 1) {
			counterPartyDetailDto.setCtryRiskType("Risk");
		} else if (model.getCtryModel().getIsRiskCountry() == 0) {
			counterPartyDetailDto.setCtryRiskType("Non-Risk");
		}
		
		if (model.getCbtype().equals("HO")) {
			counterPartyDetailDto.setCpActAs(0);
		} else if (model.getCbtype().equals("BR")) {
			counterPartyDetailDto.setCpActAs(1);
		}

//		System.out.println("----------------------------------------");
//		System.out.println(model.getCtrprtyModel().getCbname());
//		System.out.println(model.getCbtype());
//		System.out.println(model.getPrntCbSysSeq());
//		System.out.println("----------------------------------------");
		
		if (model.getCbtype().equals("HO")) {
			
			if (model.getPrntCbSysSeq() != null) {
			counterPartyDetailDto.setSubsdryOf(model.getCtrprtyModel().getCbname());
			counterPartyDetailDto.setBranchCode("");
			counterPartyDetailDto.setBranchName("");
			}
			
			counterPartyDetailDto.setUcrDescr(model.getUcrModel().getUcrDescr());
			counterPartyDetailDto.setCustgrpName(model.getCustgrpModel().getCustomerGroupName());
			counterPartyDetailDto.setCptypeName(model.getCptModel().getCptypeName());
			counterPartyDetailDto.setCbtierName(model.getCbtierModel().getCptierName());
			counterPartyDetailDto.setCbtierCode(model.getCbtierModel().getCptierCode());
		
		}
		else if (model.getCbtype().equals("BR") && model.getPrntCbSysSeq() != null) {
			
			counterPartyDetailDto.setUcrDescr(model.getUcrModel().getUcrDescr());
			counterPartyDetailDto.setCustgrpName(model.getCustgrpModel().getCustomerGroupName());
			counterPartyDetailDto.setCptypeName(model.getCptModel().getCptypeName());
			counterPartyDetailDto.setCbtierName(model.getCbtierModel().getCptierName());
			counterPartyDetailDto.setCbtierCode(model.getCbtierModel().getCptierCode());
			counterPartyDetailDto.setSubsdryOf("");
			counterPartyDetailDto.setBranchCode(model.getCtrprtyModel().getCbcode());
			counterPartyDetailDto.setBranchName(model.getCtrprtyModel().getCbname());
			
		} 

		Iterable<CUModel> allCUs = cuService.getAll();
		List<CUModel> selectedCUs = model.getCtryModel().getCtrycus().stream().map(x -> x.getCu())
				.collect(Collectors.toList());

		List<CountryCUGridDto> listAllCUs = countryMapper.cuModelsToCountryCUGridDtos(allCUs);

		for (CountryCUGridDto obj : listAllCUs) {
			for (CUModel selectedCU : selectedCUs) {
				if (selectedCU.getSysSeq() == obj.getSysSeq()) {
					obj.setSelected(true);
				}
			}
		}

		counterPartyDetailDto.setControllingUnitsList(listAllCUs);

		return counterPartyDetailDto;
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid CounterPartyDetailDto pvoCpDetailDto,
			UriComponentsBuilder ucb) {

		CounterPartyModel retModel = null;
		// CounterPartyModel model =
		// counterPartyMapper.counterPartyDetailDtoCounterPartyModel(pvoCpDetailDto);
		CounterPartyModel model = ConvertDetailDtoToCounterPartyModel(pvoCpDetailDto);
		retModel = (CounterPartyModel) counterPartyService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}

		return ResponseEntity.ok(response);
	}

	CounterPartyModel ConvertDetailDtoToCounterPartyModel(CounterPartyDetailDto pvoCpDetailDto) {

		if (pvoCpDetailDto.getCpActAs() == 0) {
			pvoCpDetailDto.setCbtype("HO");
		} else {
			pvoCpDetailDto.setCbtype("BR");
		}
//		
//		if(pvoCpDetailDto.getCtryRiskType().equals("Risk"))
//		{
//			pvoCpDetailDto.setis
//		}
//		else
//		{
//			
//		}
		CounterPartyModel model = counterPartyMapper.counterPartyDetailDtoCounterPartyModel(pvoCpDetailDto);

		return model;
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid CounterPartyDetailDto pvoCpDetailDto, UriComponentsBuilder ucb) {

		CounterPartyModel retModel = null;
		CounterPartyModel model = ConvertDetailDtoToCounterPartyModel(pvoCpDetailDto);
		retModel = (CounterPartyModel) counterPartyService.update(model.getSysSeq(), model);
	    System.out.println("---->>>> In Controller>>>>----");
	//	counterPartyService.updateCpChildObjects(model);
		
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		counterPartyService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CounterPartyModel retModel = null;
		retModel = (CounterPartyModel) counterPartyService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CounterPartyModel retModel = null;
		retModel = (CounterPartyModel) counterPartyService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CounterPartyModel retModel = null;
		retModel = (CounterPartyModel) counterPartyService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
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
