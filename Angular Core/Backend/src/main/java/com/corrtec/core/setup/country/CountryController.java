package com.corrtec.core.setup.country;

import java.util.ArrayList;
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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.cityplace.CityPlaceService;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.cu.CUService;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.currency.CurrencyService;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.core.setup.region.RegionService;

/**
 * @author SGD
 *
 */

@RestController
@RequestMapping("/country")
public class CountryController extends BaseController<CountryModel> {

	private CountryService countryService;
	private CurrencyService currencyService;
	private RegionService regionService;
	private CUService cuService;
	private CityPlaceService cityPlaceService;
	private CountryMapper countryMapper;
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public CountryController(CountryService countryService, CurrencyService currencyService,
			RegionService regionService, CUService cuService, CityPlaceService cityPlaceService,
			CountryMapper countryMapper) {
		super(countryService);
		this.countryService = countryService;
		this.currencyService = currencyService;
		this.regionService = regionService;
		this.cuService = cuService;
		this.cityPlaceService = cityPlaceService;
		this.countryMapper = countryMapper;
	}

	///////////////////////////////////////////////////////////////////////////////
	//////////////////////////////// Country End-Points ///////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CountryModel> ctry = countryService.getAll();
		List<CountryGridDto> dtoList;

		dtoList = countryMapper.countryModelToCountryGridDtos(ctry);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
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

		// To disable the paging
		pageable = Pageable.unpaged();

//		Page<CountryModel> ctry =  (Page<CountryModel>) countryService.getLookupExclude(Arrays.asList( 10,0), pageable);
		Page<CountryModel> ctry = (Page<CountryModel>) countryService.getLookupExclude(AppConstant.getLookupstatuses(),
				pageable);

		List<CountryLookupDto> dtoList = countryMapper.countryModelToCountryLookupDtos(ctry);
		Page<CountryLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, ctry.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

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

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<CountryModel> ctry = countryService.getGrid(pageable);
		List<CountryGridDto> dtoList = countryMapper.countryModelToCountryGridDtos(ctry);
		Page<CountryGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, ctry.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		CountryModel model = countryService.getDetail(id);
		CountryDetailDto countryDetailDto = convertToCountryDetailDto(model);
		CorrRiskResponse response = new CorrRiskResponse(countryDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	private CountryDetailDto convertToCountryDetailDto(CountryModel model) {

		CountryDetailDto countryDetailDto;
		countryDetailDto = countryMapper.countryModelToCountryDetailDto(model);

		Iterable<CUModel> allCUs = cuService.getAll();
		List<CUModel> selectedCUs = model.getCtrycus().stream().map(x -> x.getCu()).collect(Collectors.toList());
		List<CountryCUGridDto> listAllCUs = countryMapper.cuModelsToCountryCUGridDtos(allCUs);

		for (CountryCUGridDto obj : listAllCUs) {
			for (CUModel selectedCU : selectedCUs) {
				if (selectedCU.getSysSeq() == obj.getSysSeq()) {
					obj.setSelected(true);
				}
			}
		}

		countryDetailDto.setControllingUnitsList(listAllCUs);
		return countryDetailDto;
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CountryDetailDto countryDetailDto, UriComponentsBuilder ucb) {

		CountryModel countryModel;
		countryModel = countryMapper.countryDetailDtoToCountryModel(countryDetailDto);

		CountryCUModel countryCUModel;
		CUModel relCUModel;
		System.out.println("++++++++++++" + countryDetailDto.getControllingUnitsList());
		List<CountryCUModel> countryCUModelList = new ArrayList<>();

		for (CountryCUGridDto obj : countryDetailDto.getControllingUnitsList().stream().filter(o -> o.isSelected())
				.collect(Collectors.toList())) {

			relCUModel = new CUModel();
			relCUModel.setSysSeq(obj.getSysSeq());

			countryCUModel = new CountryCUModel();
			countryCUModel.setCtry(countryModel);
			countryCUModel.setCu(relCUModel);
			System.out.println("ffffffffffffffqqqqqqqqqqqqqqqqqqqq" + countryCUModel);
			countryCUModelList.add(countryCUModel);
		}
		System.out.println("qqqqqqqqqqqqqqqqqqqq" + countryCUModelList);
		countryModel.setCtrycus(countryCUModelList);
		CountryModel retModel = null;
		retModel = countryService.add(countryModel);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CountryDetailDto countryDetailDto, UriComponentsBuilder ucb) {

		CountryModel countryModelSaved;

		countryModelSaved = countryService.getDetail(countryDetailDto.getSysSeq());
		if (countryModelSaved == null) {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

		CountryModel countryModel;
		countryModel = countryMapper.countryDetailDtoToCountryModel(countryDetailDto);
		countryModel.setCcySysSeq(countryModelSaved.getCcySysSeq());
		countryModel.setRegionSysSeq(countryModelSaved.getRegionSysSeq());

		CountryCUModel countryCUModel;
		CountryModel relCountryModel;
		CUModel relCUModel;

		List<CountryCUModel> countryCUModelList = new ArrayList<>();

		for (CountryCUGridDto obj : countryDetailDto.getControllingUnitsList().stream().filter(o -> o.isSelected())
				.collect(Collectors.toList())) {
			System.out.println("jjj" + obj);
			countryCUModel = new CountryCUModel();
			relCountryModel = new CountryModel();
			relCUModel = new CUModel();

			relCountryModel.setSysSeq(countryDetailDto.getSysSeq());
			relCUModel.setSysSeq(obj.getSysSeq());

			countryCUModel.setCtry(relCountryModel);
			countryCUModel.setCu(relCUModel);
			System.out.println("uuuuuffffffffffffffqqqqqqqqqqqqqqqqqqqq" + countryCUModel);
			countryCUModelList.add(countryCUModel);
		}
		System.out.println("uuuqqqqqqqqqqqqqqqqqqqq" + countryCUModelList);
		countryModel.setCtrycus(countryCUModelList);

		countryService.dissociateAllCUs(countryModel.getSysSeq());

		CountryModel retModel = null;
		retModel = countryService.update(countryModel.getSysSeq(), countryModel);

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CountryModel retModel = countryService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CountryModel retModel = countryService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		CountryModel retModel = null;
		if (countryService.IsCureencyAssociated(pUpdateRequest.getSysSeq())) {
			retModel = countryService.updateStatus(pUpdateRequest.getSysSeq(),
					pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		}
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		countryService.delete(pvlsysSeq, pviversionNo);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@GetMapping(value = "/allcu")
	public ResponseEntity<CorrRiskResponse> getAllCUs() {

		List<CUModel> allCUs = (List<CUModel>) cuService.getAll();
		List<CountryCUGridDto> listAllCUs = allCUs.stream().map(x -> new CountryCUGridDto(x.getSysSeq(), x.getCuCode(),
				x.getCuName(), false, x.getLegalEntity().getLeCode(), x.getLegalEntity().getLeName()))
				.collect(Collectors.toList());

		CorrRiskResponse response = new CorrRiskResponse(listAllCUs, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	///////////////////////////////////////////////////////////////////////////////
	//////////////////////// Country-Regions End-Points ///////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	// To fetch all the regions associated with a country.
	@GetMapping(value = "/{id}/region")
	public ResponseEntity<CorrRiskResponse> getCtryRegionsList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<RegionModel> modelList = regionService.getAll(id);
		List<CountryRegionDto> dtoList;
		dtoList = countryMapper.regionModelsToCountryRegionDtos(modelList);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// Associates a region with a country.
	@PutMapping(value = "/{ctryId}/region/{regionId}/associate")
	public ResponseEntity<CorrRiskResponse> associateRegion(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryId, @PathVariable long regionId) {

		countryService.associateRegion(ctryId, regionId);
		Iterable<RegionModel> modelList = regionService.getAll(ctryId);

		List<CountryRegionDto> dtoList;
		dtoList = countryMapper.regionModelsToCountryRegionDtos(modelList);

		String message = messageSource.getMessage("Object.tskAssociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	// Dissociates a region with a country.
	@PutMapping(value = "/{ctryId}/region/{regionId}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateRegion(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryId, @PathVariable long regionId) {

		countryService.dissociateRegion(ctryId, regionId);
		Iterable<RegionModel> modelList = regionService.getAll(ctryId);
		List<CountryRegionDto> dtoList;

		dtoList = countryMapper.regionModelsToCountryRegionDtos(modelList);

		String message = messageSource.getMessage("Object.tskDissociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	///////////////////////////////////////////////////////////////////////////////
	///////////////////////// Country-Currency End-Points /////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	// To fetch all the currencies associated with a country.
	@GetMapping(value = "/{id}/currency")
	public ResponseEntity<CorrRiskResponse> getCtryCurrenciesList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<CurrencyModel> modelList = currencyService.getAll(id);
		List<CountryCurrencyDto> dtoList;

		dtoList = countryMapper.currencyModelsToCountryCurrencyDtos(modelList);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// Associates a currency with a country.
	@PutMapping(value = "/{ctryId}/currency/{ccyId}/associate")
	public ResponseEntity<CorrRiskResponse> associateCurrency(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryId, @PathVariable long ccyId) {
		countryService.associateCurrency(ctryId, ccyId);
		Iterable<CurrencyModel> modelList = currencyService.getAll(ctryId);
		List<CountryCurrencyDto> dtoList;

		dtoList = countryMapper.currencyModelsToCountryCurrencyDtos(modelList);

		String message = messageSource.getMessage("Object.tskAssociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	// Dissociates a currency with a country.
	@PutMapping(value = "/{ctryId}/currency/{ccyId}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateCurrency(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryId, @PathVariable long ccyId) {
		countryService.dissociateCurrency(ctryId, ccyId);
		Iterable<CurrencyModel> modelList = currencyService.getAll(ctryId);
		List<CountryCurrencyDto> dtoList;

		dtoList = countryMapper.currencyModelsToCountryCurrencyDtos(modelList);

		String message = messageSource.getMessage("Object.tskDissociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	///////////////////////////////////////////////////////////////////////////////
	///////////////////////// Country-CityPlace End-Points ////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	// To fetch all the city-places associated with a country.
	@GetMapping(value = "/{id}/cityplace")
	public ResponseEntity<CorrRiskResponse> getCtryCityPlacesList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<CityPlaceModel> cityPlaceModels = cityPlaceService.getAll(id);

		CorrRiskResponse response = new CorrRiskResponse(cityPlaceModels, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// Adds a city-place for this country
	@PutMapping(value = "/{id}/cityplace/add")
	public ResponseEntity<CorrRiskResponse> addCityPlace(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestBody CityPlaceModel cityPlaceModel) {

		cityPlaceModel.setCtrySysSeq(id);

		cityPlaceModel = cityPlaceService.add(cityPlaceModel);

//		CorrRiskResponse response = new CorrRiskResponse(cityPlaceModel, HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(cityPlaceModel, HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	// Deletes a city-place for a country.
	@PutMapping(value = "/{ctryid}/cityplace/{cityplaceid}/delete")
	public ResponseEntity<CorrRiskResponse> deleteCityPlace(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryid, @PathVariable long cityplaceid) {

		cityPlaceService.delete(cityplaceid, ctryid);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// Updates a city-place for a country.
	@PutMapping(value = "/{ctryid}/cityplace/update")
	public ResponseEntity<CorrRiskResponse> updateCityPlace(@RequestHeader("locale") Locale locale,
			@PathVariable long ctryid, @RequestBody CityPlaceModel cityPlaceModel) {

		CityPlaceModel retModel = cityPlaceService.update(cityPlaceModel.getSysSeq(), cityPlaceModel);
//		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);

	}

	public String getFieldByModelName(String fieldobj) {

		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

	///////////////////////////////////////////////////////////////////////////////
	///////////////////////////// Country-CU End-Points ///////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	// To fetch all the CUs associated with a country.
	@GetMapping(value = "/{id}/cu")
	public ResponseEntity<CorrRiskResponse> getCtryCUList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		return ResponseEntity.ok(new CorrRiskResponse());
	}

	@PostMapping(value = "/lookupFromCtryLimit")
	public ResponseEntity<CorrRiskResponse> getLookupFromCtryLimit(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();
		Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
		legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());

		/*
		 * List<CountryModel> countryModel =
		 * countryService.getLookupForCtryLimit(AppConstant.getStatustoshowatlookup(),
		 * legalEntitySysSeq, pageable); List<CountryLookupForCtryLimitDto> dtoList2 =
		 * countryModel.stream().map(node -> { CountryLookupForCtryLimitDto dto = new
		 * CountryLookupForCtryLimitDto(); dto.setSysSeq(node.getSysSeq());
		 * dto.setCtryCode(node.getCtryCode()); dto.setCtryName(node.getCtryName());
		 * dto.setStatus((long)node.getStatus());
		 * dto.setStatusDescr(node.getStatusModel().getStatusDescr());
		 * dto.setCuSysSeq(node.getCtrycus().stream().findFirst().get().getCu().
		 * getSysSeq());
		 * dto.setCuCode(node.getCtrycus().stream().findFirst().get().getCu().getCuCode(
		 * ));
		 * dto.setCuName(node.getCtrycus().stream().findFirst().get().getCu().getCuName(
		 * )); dto.setLeSysSeq(node.getCtrycus().stream().findFirst().get().getCu().
		 * getLegalEntity().getSysSeq());
		 * dto.setLeCode(node.getCtrycus().stream().findFirst().get().getCu().
		 * getLegalEntity().getLeCode()); return dto; }).collect(Collectors.toList());
		 * 
		 */

		List<CountryLookupForCtryLimitDto> countryLookupForCtryLimitDto = countryService
				.getLookupForCtryLimit(AppConstant.getStatustoshowatlookup(), legalEntitySysSeq, pageable);

		Page<CountryLookupForCtryLimitDto> pagedResponse = new PageImpl<>(countryLookupForCtryLimitDto, pageable,
				countryLookupForCtryLimitDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	
	
	@PostMapping(value = "/lookupctryle")
	public ResponseEntity<CorrRiskResponse> getCtryLookupLE(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();
		Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
		legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());

		List<CountryLookupForCtryLimitDto> countryLookupForCtryLimitDto = countryService
				.getCtryLookupLE(AppConstant.getStatustoshowatlookup(), legalEntitySysSeq, pageable);

		Page<CountryLookupForCtryLimitDto> pagedResponse = new PageImpl<>(countryLookupForCtryLimitDto, pageable,
				countryLookupForCtryLimitDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
}
