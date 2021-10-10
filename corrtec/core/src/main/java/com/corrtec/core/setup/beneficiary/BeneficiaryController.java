/**
 * 
 */
package com.corrtec.core.setup.beneficiary;

/**
 * @author asad
 * <h1> This is the Controller object for Beneficiary entity</h1>
 */

import java.util.List;
import java.util.Locale;
import java.util.Optional;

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
import com.corrtec.core.setup.applicant.ApplicantDetailDto;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantLookupDto;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.cu.CUModel;

/**
 * @author Asad Sheikh
 *
 */

@RestController
@RequestMapping("/beneficiary")
public class BeneficiaryController extends BaseController<BeneficiaryModel> {

	private BeneficiaryService beneService;
	private BeneficiaryMapper beneMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public BeneficiaryController(BeneficiaryService beneService, BeneficiaryMapper beneMapper) {
		super(beneService);
		this.beneService = beneService;
		this.beneMapper = beneMapper;
	}

	// getAll() - It will always a list of all s in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<BeneficiaryModel> bene = beneService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(bene, HttpStatus.OK);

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

		Page<BeneficiaryModel> bene = beneService.getGrid(pageable);

		List<BeneficiaryGridDto> beneList = beneMapper.ConvertBeneModelToBeneGridDto(bene);
		Page<BeneficiaryGridDto> pagedResponse = new PageImpl<>(beneList, pageable, bene.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	
	// For filter params, we need to secure data in PostMapping
			// ToDo: Need to change it to @PostMapping later
			@PostMapping(value = "/grid")
			public ResponseEntity<CorrRiskResponse> getBeneGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
				Pageable pageable;
				if (gridRequestObject.getSort() != null)
					pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
							Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
									getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
				else
					pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

				// To disable the paging
				pageable = Pageable.unpaged();

				Page<BeneficiaryGridDto> bene = beneService.getBeneGrid(pageable);
				//List<CounterPartyGridDto> dtoList = counterPartyMapper.counterPartyModelToCounterPartyGridDtos(cp);
				//Page<CounterPartyGridDto> pagedResponse = new PageImpl<>(cp, pageable, cp.getTotalElements());

				
				CorrRiskResponse response = new CorrRiskResponse(bene, HttpStatus.OK);
				return ResponseEntity.ok(response);

			}

	// getDetail() - It would be used to fetch the details of a single
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		BeneficiaryModel bene = beneService.getDetail(id);
		BeneficiaryDetailDto beneDetailDto = ConvertBeneModelToDto(bene);

		CorrRiskResponse response = new CorrRiskResponse(beneDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	private BeneficiaryDetailDto ConvertBeneModelToDto(BeneficiaryModel BeneficiaryModel) {

		BeneficiaryDetailDto beneDetailDto = beneMapper.ConvertBeneModelToBeneDetailDto(BeneficiaryModel);

		if (BeneficiaryModel.getBeneType() == 1) {

		} else {
			Optional<CUModel> siteCU = BeneficiaryModel.getSite().getCountry().getCtrycus().stream()
					.filter(x -> x.getCu().getLeSysSeq().equals(BeneficiaryModel.getSite().getLeSysSeq()))
					.map(y -> y.getCu()).findFirst();

			if (siteCU.isPresent()) {
				beneDetailDto.setCuCode(siteCU.get().getCuCode());
				beneDetailDto.setCuName(siteCU.get().getCuName());
			}
		}
		return beneDetailDto;
	}

	/**
	 * Lookup added for Beneficiary, requirement in Transaction.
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

		Page<BeneficiaryModel> beneficiaries = (Page<BeneficiaryModel>) beneService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<BeneficiaryLookupDto> dtoList = beneMapper.beneficiaryModelToBeneficiaryLookupDtos(beneficiaries);
		Page<BeneficiaryLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, beneficiaries.getTotalElements());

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

		List<BeneficiaryLookupDto> bene = (List<BeneficiaryLookupDto>) beneService.getlookupOperations(siteSysSeq);
		Page<BeneficiaryLookupDto> pagedResponse = new PageImpl<>(bene, pageable,
				bene.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid BeneficiaryDetailDto model, UriComponentsBuilder ucb) {

		BeneficiaryModel retModel = null;
		BeneficiaryModel modelobj = beneMapper.ConvertBeneDetailDtoToBeneModel(model);

		retModel = (BeneficiaryModel) beneService.add(modelobj);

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

//	@PostMapping("")
//	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid BeneficiaryModel model, UriComponentsBuilder ucb) {
//
//		BeneficiaryModel retModel = null;
//		//BeneficiaryModel modelobj = beneMapper.ConvertBeneDetailDtoToBeneModel(model);
//
//		retModel = (BeneficiaryModel) beneService.add(model);
//
//		CorrRiskResponse response;
//		if (retModel == null) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
//		}
//		// return new ResponseEntity<BaseModel>(retModel);
//		return ResponseEntity.ok(response);
//
//	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid BeneficiaryDetailDto model, UriComponentsBuilder ucb) {

		BeneficiaryModel retModel = null;
		BeneficiaryModel modelobj = beneMapper.ConvertBeneDetailDtoToBeneModel(model);

		retModel = (BeneficiaryModel) beneService.update(modelobj.getSysSeq(), modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		beneService.delete(pvlsysSeq, pviversionNo);

//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		BeneficiaryModel retModel = null;
		retModel = (BeneficiaryModel) beneService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		BeneficiaryModel retModel = null;
		retModel = (BeneficiaryModel) beneService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		BeneficiaryModel retModel = null;
		retModel = (BeneficiaryModel) beneService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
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
