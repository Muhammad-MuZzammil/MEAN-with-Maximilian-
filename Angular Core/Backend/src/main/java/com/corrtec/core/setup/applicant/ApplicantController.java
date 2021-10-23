/**
Test issue connectivity with bug #2
githubuser/repository#xxx
root/corrtec-core#2
 * 
 */
package com.corrtec.core.setup.applicant;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * @author asad
 * <h1> This is the Controller object for Applicant entity</h1>
 */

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
import com.corrtec.core.configuration.businessPolicy.actortype.SysActorGridDto;
import com.corrtec.core.security.site.SiteDetailDto;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.counterparty.CounterPartyGridDto;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.goods.GoodsLookupDto;
import com.corrtec.core.setup.goods.GoodsModel;

/**
 * @author Asad Sheikh This is the REST controller for the business entity
 *         'Applicant'. <br>
 *         RequestMapping - <baseURL>/applicant It contains REST APIs for all
 *         the CRUD operations and (as well as) some other actions which can be
 *         performed on this entity.
 * @see com.corrtec.core.setup.applicant.ApplicantService
 */
@RestController
@RequestMapping("/applicant")
public class ApplicantController extends BaseController<ApplicantModel> {

//	private ApplicantService applService;
//	private ApplicantMapper applMapper;
//	private MessageSource messageSource;
//	@Autowired
//	public ApplicantController(ApplicantService applicantService, ApplicantMapper applicantMapper,
//			MessageSource messageSource) {
//		super(applicantService);
//		this.applService = applicantService;
//		this.applMapper = applicantMapper;
//		this.messageSource = messageSource;
//	}

	private ApplicantService applService;
	private ApplicantMapper applMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public ApplicantController(ApplicantService applicantService, ApplicantMapper applicantMapper) {
		super(applicantService);
		this.applService = applicantService;
		this.applMapper = applicantMapper;
	}

	/**
	 * This method returns the list of all records from a repository. No column or
	 * row filtering would be applied while fetching the records.
	 * 
	 * @return A response Entity, containing a customized response object
	 *         {@link com.corrtec.core.common.CorrRiskResponse CorrRiskResponse}.
	 *         The list of records are enclosed in the CorrRiskResponse object.
	 */
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<ApplicantModel> appl = applService.getAll();

		List<ApplicantGridDto> dtoList;

		dtoList = applMapper.ConvertApplModelToApplGridDtos(appl);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid1")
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

		Page<ApplicantModel> appl = applService.getGrid(pageable);

		List<ApplicantGridDto> applList = applMapper.ConvertApplModelToApplGridDtos(appl);
		Page<ApplicantGridDto> pagedResponse = new PageImpl<>(applList, pageable, appl.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	// For filter params, we need to secure data in PostMapping
		// ToDo: Need to change it to @PostMapping later
		@PostMapping(value = "/grid")
		public ResponseEntity<CorrRiskResponse> getAppGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
			Pageable pageable;
			if (gridRequestObject.getSort() != null)
				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
						Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
								getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
			else
				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

			// To disable the paging
			pageable = Pageable.unpaged();

			Page<ApplicantGridDto> appl = applService.getAppGrid(pageable);
			//List<CounterPartyGridDto> dtoList = counterPartyMapper.counterPartyModelToCounterPartyGridDtos(cp);
			//Page<CounterPartyGridDto> pagedResponse = new PageImpl<>(cp, pageable, cp.getTotalElements());

			
			CorrRiskResponse response = new CorrRiskResponse(appl, HttpStatus.OK);
			return ResponseEntity.ok(response);

		}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		ApplicantModel appl = applService.getDetail(id);
		ApplicantDetailDto applDetailDto = ConvertApplicantModelToDto(appl);
//		ApplicantDetailDto applDetailDto = applMapper.ConvertApplModelToApplDetailDto(appl);

		CorrRiskResponse response = new CorrRiskResponse(applDetailDto, HttpStatus.OK);
//		Long siteSysSeq = (long) 27669;
//		List<ApplicantLookupDto> applicants = (List<ApplicantLookupDto>) applService
//				.getlookupOperations(siteSysSeq);
		return ResponseEntity.ok(response);

	}

	private ApplicantDetailDto ConvertApplicantModelToDto(ApplicantModel ApplicantModel) {

		ApplicantDetailDto applDetailDto = applMapper.ConvertApplModelToApplDetailDto(ApplicantModel);

		if (ApplicantModel.getAppType() == 1) {

		} else {
			Optional<CUModel> siteCU = ApplicantModel.getSite().getCountry().getCtrycus().stream()
					.filter(x -> x.getCu().getLeSysSeq().equals(ApplicantModel.getSite().getLeSysSeq())).map(y -> y.getCu())
					.findFirst();

			if (siteCU.isPresent()) {
				applDetailDto.setCuCode(siteCU.get().getCuCode());
				applDetailDto.setCuName(siteCU.get().getCuName());
			}
		}
		return applDetailDto;
	}

	/**
	 * Lookup added for Applicant, requirement in Transaction.
	 */
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getlookup(@RequestHeader("locale") Locale locale,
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

		Page<ApplicantModel> applicants = (Page<ApplicantModel>) applService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<ApplicantLookupDto> dtoList = applMapper.applicantModelToApplicantLookupDtos(applicants);
		Page<ApplicantLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, applicants.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping(value = "/lookupoperations")
	public ResponseEntity<CorrRiskResponse> getlookupOperations(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable = Pageable.unpaged();
//Long siteSysSeq = (long) 27669;
		Long siteSysSeq = getLookupParameter(gridRequestObject, "siteSysSeq");
		siteSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("siteSysSeq").toString());
		
		List<ApplicantLookupDto> applicants = (List<ApplicantLookupDto>) applService.getlookupOperations(siteSysSeq);
		
		Page<ApplicantLookupDto> pagedResponse = new PageImpl<>(applicants, pageable,
				applicants.size());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ApplicantDetailDto model, UriComponentsBuilder ucb) {
		ApplicantModel retModel = null;
		ApplicantModel modelobj = applMapper.ConvertApplDetailDtoToApplModel(model);

		retModel = (ApplicantModel) applService.add(modelobj);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ApplicantDetailDto applDetailDto, UriComponentsBuilder ucb) {

		ApplicantModel retModel = null;
		ApplicantModel modelobj = applMapper.ConvertApplDetailDtoToApplModel(applDetailDto);

		retModel = (ApplicantModel) applService.update(modelobj.getSysSeq(), modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		applService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ApplicantModel retModel = null;
		retModel = (ApplicantModel) applService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ApplicantModel retModel = null;
		retModel = (ApplicantModel) applService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ApplicantModel retModel = null;
		retModel = (ApplicantModel) applService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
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
