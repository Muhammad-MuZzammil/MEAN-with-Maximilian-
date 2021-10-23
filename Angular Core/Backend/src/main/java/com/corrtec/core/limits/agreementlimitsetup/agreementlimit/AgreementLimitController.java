package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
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
import com.corrtec.corrrisk.distribution.DistributionGridDto;


/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/agreementlimit")
public class AgreementLimitController extends BaseController<AgreementLimitUVModel> {

	@Autowired
	AgreementLimitService agreementLimitService;
	AgreementLimitMapper agreementLimitMapper;
	
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public AgreementLimitController(AgreementLimitService agreementLimitService,
			AgreementLimitMapper agreementLimitMapper) {
		super(agreementLimitService);
		this.agreementLimitService = agreementLimitService;
		this.agreementLimitMapper = agreementLimitMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<AgreementLimitUVModel> agreementLimitModel = agreementLimitService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(agreementLimitMapper
				.AgreementLimitUVModelToAgreementLimitDtos(agreementLimitModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(id);
		AgreementLimitDto agreementLimitDtos = agreementLimitMapper
				.AgreementLimitModelToAgreementLimitDto(agreementLimitUVModels);

		CorrRiskResponse response = new CorrRiskResponse(agreementLimitDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}


	//////////////
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getCBLimitGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable = Pageable.unpaged();
		Page<AgreementLimitGridDTONative> agreementLimitGridDtosNative = agreementLimitService.getAgreementLimitGrid(pageable);
		CorrRiskResponse response = new CorrRiskResponse(agreementLimitGridDtosNative, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	/////////////

	

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AgreementLimitDto pvoModel, UriComponentsBuilder ucb) {

		AgreementLimitUVModel model = agreementLimitMapper
				.AgreementLimitDtoToAgreementLimitUVModel(pvoModel);

		AgreementLimitUVModel retModel = agreementLimitService.add(model);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AgreementLimitDto pvoModel, UriComponentsBuilder ucb) {

		AgreementLimitUVModel model = agreementLimitMapper
				.AgreementLimitDtoToAgreementLimitUVModel(pvoModel);

		AgreementLimitUVModel retModel = agreementLimitService.update(model.getSysSeq(), model);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		agreementLimitService.delete(id, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		agreementLimitService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		agreementLimitService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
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

	
	@PostMapping("/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());
			
			//pageable = PageRequest.of((int)gridRequestObject.getLookupArgs().get("page"), (int)gridRequestObject.getLookupArgs().get("size"));
		
		// To disable the paging
		pageable = Pageable.unpaged();

		//Temporary Agreement lookup for distribution (getAgreementForDistributionLookup will be call for agreement)

		//Page<AgreementLimitGridDto> agreementLimitGridDtos = agreementLimitService.getAgreementLimitLookUp( pageable);
		//Page<AgreementLimitGridDto> pagedResponse = new PageImpl<>(agreementLimitGridDtos.stream().distinct().collect(Collectors.toList()), pageable, agreementLimitGridDtos.getTotalElements());
		
		// New Agreement lookup task which need to uncommented
		long dealSysSeq  = (Long.valueOf(gridRequestObject.getLookupArgs().get("dealSysSeq").toString())) ;
		int dealTypeSysSeq = (int) gridRequestObject.getLookupArgs().get("dealTypeSysSeq");
				
		Iterable<AgreementLimitModel> agreementLimitModel = agreementLimitService.getAgreementLimitLookUp( dealSysSeq, dealTypeSysSeq );
		//Iterable<AgreementLimitModel> agreementLimitModel = agreementLimitService.getAgreementLimitLookUp( 154138, 1 );
		List<AgreementLimitGridDto>agreementLimitGridDtos = agreementLimitMapper.AgreementLimitModelToAgreementLimitGridDtos(agreementLimitModel);
		
		Page<AgreementLimitGridDto> pagedResponse = new PageImpl<>(agreementLimitGridDtos, pageable, agreementLimitGridDtos.size());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	
	@PostMapping(value = "/Agrlookup")
	public ResponseEntity<CorrRiskResponse> getAgrLookup(@RequestHeader("locale") Locale locale,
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
	
		Page<AgreementLimitLookupDto> agreementLimitLookupDtos = agreementLimitService.getAgreementLimitLookUp( pageable);
		Page<AgreementLimitLookupDto> pagedResponse = new PageImpl<>(agreementLimitLookupDtos.stream().distinct().collect(Collectors.toList()), pageable, agreementLimitLookupDtos.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);


		
		
	}
	
}
