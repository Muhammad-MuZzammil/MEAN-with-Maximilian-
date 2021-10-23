/**
 * 
 */
package com.corrtec.core.setup.riskratingtier;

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
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.setup.country.CountryCurrencyDto;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.core.setup.relucr.RelUCRModel;
import com.corrtec.core.setup.relucr.RelUCRService;
import com.corrtec.core.setup.relucr.RelUCRMapper;
import com.corrtec.core.setup.ucr.UCRLookupDto;
import com.corrtec.core.setup.ucr.UCRMapper;
import com.corrtec.core.setup.ucr.UCRModel;
import com.corrtec.core.setup.ucr.UCRService;
import com.corrtec.core.setup.ucr.UcrDetailDto;
import com.corrtec.core.setup.ucr.UCRappForDto;
import com.corrtec.core.setup.ucr.UcrDetailDto;

/**
 * @author shahid Siddique
 *
 */

@RestController
@RequestMapping("/riskratingtier")
public class RiskRatingTierController extends BaseController<RiskRatingTierModel> {

	@Autowired
	private MessageSource messageSource;

	private UCRMapper ucrMapper;
	private RiskRatingTierService riskratingtierService;
	private UCRService ucrService;
	private RelUCRService relucrService;
	private RelUCRMapper relUCRMapper;
	private Iterable<Long> sysSeq;

	@Autowired
	RiskRatingTierRepository ratingTierRepository;
	
	@Autowired
	public RiskRatingTierController(RiskRatingTierService riskratingtierService, RelUCRMapper relUCRMapper,
			UCRService ucrService, RelUCRService relucrService, UCRMapper ucrMapper) {
		super(riskratingtierService);
		this.riskratingtierService = riskratingtierService;
		this.relUCRMapper = relUCRMapper;
		this.ucrService = ucrService;
		this.ucrMapper = ucrMapper;
		this.relucrService = relucrService;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<RiskRatingTierModel> rrt = riskratingtierService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(rrt, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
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

		Page<RiskRatingTierModel> rrt = riskratingtierService.getGrid(pageable);
		List<RiskRatingTierModel> toList = rrt.getContent();
		Page<RiskRatingTierModel> pagedResponse = new PageImpl<>(toList, pageable, rrt.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		RiskRatingTierModel rrt = riskratingtierService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(rrt, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/ucr")
	public ResponseEntity<CorrRiskResponse> getSysSeq(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		System.out.println(id + "====================================>  ");
		List<RelUCRModel> rrt = relucrService.getByRiskRatingId(id);
//		 List<UCRModel> filtered = new ArrayList<UCRModel>();
		List<Long> UCRSysSeqs = rrt.stream().map(RelUCRModel::getUcrSysSeq).collect(Collectors.toList());
		Iterable<UCRModel> modelList = ucrService.getUcrList(UCRSysSeqs);
		List<UcrDetailDto> dtoList = ucrMapper.ucrModelToUcrDetailDto(modelList);
		System.out.println(dtoList.size());

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid RiskRatingTierModel model, UriComponentsBuilder ucb) {

		RiskRatingTierModel retModel = null;

		retModel = (RiskRatingTierModel) riskratingtierService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid RiskRatingTierModel model, UriComponentsBuilder ucb) {

		RiskRatingTierModel retModel = null;

		retModel = (RiskRatingTierModel) riskratingtierService.update(model.getSysSeq(), model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		riskratingtierService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		RiskRatingTierModel retModel = null;
		retModel = (RiskRatingTierModel) riskratingtierService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		RiskRatingTierModel retModel = null;
		retModel = (RiskRatingTierModel) riskratingtierService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		RiskRatingTierModel retModel = null;
		retModel = (RiskRatingTierModel) riskratingtierService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/{rrtSysSeq}/ucr/{recSeq}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateRiskRating(@RequestHeader("locale") Locale locale,
			@PathVariable long rrtSysSeq, @PathVariable long recSeq) {
		RiskRatingTierModel model = riskratingtierService.getDetail(rrtSysSeq);
		relucrService.delete(recSeq);
		if(model.getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		riskratingtierService.updateParentStatus(rrtSysSeq, ratingTierRepository.findById(rrtSysSeq).get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping(value = "/{id}/ucr/associate")
	public ResponseEntity<CorrRiskResponse> associateRiskRating(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @RequestBody List<Long> ids) {
		RiskRatingTierModel model = riskratingtierService.getDetail(id);
		for (long i : ids) {
			// accessing each element of array
			RelUCRModel objModel = new RelUCRModel();
			objModel.setUcrSysSeq(i);
			objModel.setTblID(710);
			objModel.setRecSeq(id);
			relucrService.add(objModel);
			if(model.getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
				
				riskratingtierService.updateParentStatus(id, ratingTierRepository.findById(id).get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
			}
		}
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
