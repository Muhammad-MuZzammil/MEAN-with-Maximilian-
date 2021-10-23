package com.corrtec.core.setup.compliance.dsr;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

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
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryMapper;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryService;

// DSR = Deal Shielding Restrictions
@RestController
@RequestMapping("/dsr")
public class DSRController extends BaseController<DSRModel> {

	@Autowired
	private MessageSource messageSource;

    // ------------------ Private Property ------------------ //
    
    private DSRService dsrService;
    private DSRMapper dsrMapper;
    private DSRCtryService dsrCtryService;
    private CountryService countryService;
    private CountryMapper countryMapper;
    
    // ------------------ Constructor ------------------ // 
    @Autowired
    public DSRController(DSRService dsrService, DSRMapper dsrMapper, CountryService countryService, CountryMapper countryMapper, DSRCtryService dsrCtryService
	    ) {
	
	super(dsrService);
	
	this.dsrService = dsrService;

	this.dsrMapper = dsrMapper;
	
	this.countryService = countryService;
	
	this.countryMapper = countryMapper;
	
	this.dsrCtryService = dsrCtryService;
	
    }
    
    // ------------------ getAll() ------------------ //
    @GetMapping(value = "")
    public ResponseEntity<CorrRiskResponse> getAll() {
		
	Iterable<DSRModel> ccy = dsrService.getAll();
	
	// creating the list of dto
	List<DSRGridDto> dtoList;
	
	// dto mapping is being done here
	dtoList = dsrMapper.dsrModelToDsrGridDtos(ccy);
	
	// creating the response to send to the client
	CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK );
	return ResponseEntity.ok(response);
		
    }
    
    // ------------------ getGrid() ------------------ //
    @PostMapping(value = "/grid")
    public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody @Valid GridRequestObject gridRequestObject) {    
	
	Pageable pageable;
	if (gridRequestObject.getSort() != null)
	    	pageable = PageRequest.of(
	    			gridRequestObject.getPage(),  
	    			gridRequestObject.getSize(), 
	    				Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , 
	    					getFieldByModelName(
	    						gridRequestObject
	    						.getSort()
	    						.getSelector()
	    						.toString())));
	else 
		pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
	
	
	// To disable the paging 
	pageable = Pageable.unpaged();
	
	Page<DSRModel> dealShieldingRestrictions = dsrService.getGrid(pageable);
	List<DSRGridDto> dtoList = dsrMapper.dsrModelToDsrGridDtos(dealShieldingRestrictions);
	Page<DSRGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, dealShieldingRestrictions.getTotalElements());
	CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
	return ResponseEntity.ok(response);
    }
    
    public  String getFieldByModelName(String fieldobj) {
 	String FieldCheck = fieldobj;
 			
	if(FieldCheck.equals("statusDescr"))			
	    return "statusModel.statusDescr";
 	else 
 	    return FieldCheck;
    }
   
    
    // ------------------ getDetail() ------------------ //
    @GetMapping(value = "/{id}")
    public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable @NotNull @Valid long id) {
	
	DSRModel dsrModel = dsrService.getDetail(id);
	
	DSRDetailDto dsrDetailDto = dsrMapper.ConvertDsrModelToDsrDetailDto(dsrModel);
	
	CorrRiskResponse response = new CorrRiskResponse(dsrDetailDto, HttpStatus.OK);
	
	return ResponseEntity.ok(response);
	
    }
    
    // ------------------ verify() ------------------ //
    @PutMapping("/{id}/verify")
    public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
	
	DSRModel retModel = null;
	
	retModel = (DSRModel) dsrService.updateStatus(pUpdateRequest.getSysSeq(), 
						      pUpdateRequest.getVersionNo(),
						      EnmSysTask.VERIFY,
						      EnmSysStatus.Verified);
	
	CorrRiskResponse response;
	
	if (retModel == null) {
		
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
		
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);	
	}
	
	return ResponseEntity.ok(response);
	
    }
    
    // ------------------ activate ------------------ //
    @PutMapping("/{id}/activate")
    public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
	
	DSRModel retModel = null;
	
	retModel = (DSRModel) dsrService.updateStatus(pUpdateRequest.getSysSeq(), 
						      pUpdateRequest.getVersionNo(), 
						      EnmSysTask.Activate,
						      EnmSysStatus.Verified);

	CorrRiskResponse response;
	
	if (retModel == null) {
		
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
		
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);	
	}
	
	return ResponseEntity.ok(response);
	
	
    }
    
    // ------------------ deactivate ------------------ //
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

	DSRModel retModel = null;
	
	retModel = (DSRModel) dsrService.updateStatus(pUpdateRequest.getSysSeq(), 
						      pUpdateRequest.getVersionNo(),
						      EnmSysTask.Deactivate,
						      EnmSysStatus.Deactivated);
		
	CorrRiskResponse response;
		
	if (retModel == null) {
		
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
		
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);	
	}
	
	return ResponseEntity.ok(response);
    
    }
    
    // ------------------ add ------------------ //
    @PostMapping("")
    public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid DSRDetailDto model, UriComponentsBuilder ucb) {

	DSRModel retModel = null;
	
	DSRModel modelobj = dsrMapper.dsrDetailDtoToDsrModel(model);

	retModel = (DSRModel) dsrService.add(modelobj);

	CorrRiskResponse response;
	
	if (retModel == null) {
		
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
		
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);	
	}
	
	return ResponseEntity.ok(response);

    }
    
    // ------------------ delete ------------------ //
    @DeleteMapping("/{id}")
    public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable @NotNull @Valid long id, @RequestParam("versionNo") @Valid @NotNull int pviversionNo) {
		
	dsrService.delete(id, pviversionNo);

	String message = messageSource.getMessage("Object.tskDelete", null, locale);
	return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));    
    }
    
    // ------------------ update ------------------ //
    @PutMapping("")
    public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid @NotNull DSRDetailDto dsrDetailDto, UriComponentsBuilder ucb) {

	DSRModel dsrModel = null;
	
	DSRModel modelObj = dsrMapper.dsrDetailDtoToDsrModel(dsrDetailDto);

	dsrModel = (DSRModel) dsrService.update(dsrDetailDto.getSysSeq(), modelObj);
		
	CorrRiskResponse response; 
	
	if (dsrModel == null) {
	    
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
	    
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		response = new CorrRiskResponse(dsrModel.getSysSeq(), HttpStatus.OK, message, false);
	
	}
	
	return ResponseEntity.ok(response);
	
    }
    
    // To fetch all the countries associated with a DSR
    @GetMapping(value = "/{dsrSysSeq}/country")
    public ResponseEntity<CorrRiskResponse> dsrCountryList(@RequestHeader("locale") Locale locale, @PathVariable @Valid @NotNull long dsrSysSeq) {

	Iterable<CountryModel> modelList = (Iterable<CountryModel>) countryService.getAllCountriesByDSRSysSeq(dsrSysSeq);
 	
 	List<CountryGridDto> dtoList;
	
 	dtoList = countryMapper.countryModelToCountryGridDtos(modelList);

	CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
 	
	return ResponseEntity.ok(response);

    }
    
    // Associate country with DSR
    @PutMapping(value = "/{dsrSysSeq}/country/{countryId}/associate")
    public ResponseEntity<CorrRiskResponse> associateCountry(@RequestHeader("locale") Locale locale, @PathVariable @Valid @NotNull long dsrSysSeq, @PathVariable @Valid @NotNull long countryId) {
	
	DSRCtryModel retModel;
	
	retModel = dsrCtryService.associateCtry(countryId,dsrSysSeq);
	
	CorrRiskResponse response;

	if (retModel == null) {
		
	    response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
	
	} else {
		
		String message = messageSource.getMessage("Object.tskAssociate", null, locale);
		response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);	
	}
	
	return ResponseEntity.ok(response);
    
    }
    
    
    
    // Dissociate country with DSR
    @PutMapping(value = "/{dsrSysSeq}/country/{countryid}/dissociate")
    public ResponseEntity<CorrRiskResponse> dissociateCtry(@RequestHeader("locale") Locale locale, @PathVariable @Valid @NotNull long dsrSysSeq, @PathVariable @Valid @NotNull long countryid) {

	dsrCtryService.dissociateCtry(countryid, dsrSysSeq);
	
	String message = messageSource.getMessage("Object.tskDissociate", null, locale);
	return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));    
    }

 

}




















































