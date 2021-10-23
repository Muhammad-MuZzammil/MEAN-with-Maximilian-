/**
 * 
 */
package com.corrtec.core.setup.cityplace;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.validation.Valid;

import org.hibernate.Session;
import org.hibernate.Filter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.provider.HibernateUtils;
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
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryLookupDto;
import com.corrtec.core.setup.country.CountryMapper;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.currency.CurrencyModel;


/**
 * @author SGD
 *
 */

@RestController
@RequestMapping("/cityplace")
public class CityPlaceController extends BaseController<CityPlaceModel> {

	@Autowired
	private MessageSource messageSource;

	private CityPlaceService cityplaceService;
	private CityPlaceMapper cityplaceMapper;

	@Autowired
	public CityPlaceController(CityPlaceService cityplaceService, CityPlaceMapper cityplaceMapper) {
		super();
		this.cityplaceService = cityplaceService;
		this.cityplaceMapper = cityplaceMapper;
	}


	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		
		Iterable<CityPlaceModel> models = cityplaceService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(models, HttpStatus.OK );
				
		return ResponseEntity.ok(response);
		
	}
//	@PostMapping(value = "/lookup")
//	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
//		
//		Page<CityPlaceModel> models = cityplaceService.getGrid(PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize()));
//		CorrRiskResponse response = new CorrRiskResponse(models, HttpStatus.OK );
//				
//		return ResponseEntity.ok(response);			
//	}


	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable;
		
	//System.out.println(gridRequestObject.getLookupArgs().get("ctrySysSeq").toString());
		
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
//		Page<CityPlaceModel> models = cityplaceService.getGrid(pageable);
//		List<CityPlaceModel> toList = models.getContent();
//		Page<CityPlaceModel> pagedResponse = new PageImpl<>(toList, pageable, models.getTotalElements());
//		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
//		return ResponseEntity.ok(response);
		
		Long ctrySysSeq ;
			
		if (((gridRequestObject.getLookupArgs().get("ctrySysSeq").toString()) == null ) | (gridRequestObject.getLookupArgs().get("ctrySysSeq").toString().length() == 0) )
			ctrySysSeq = null;
		else
			 ctrySysSeq =  Long.parseLong(gridRequestObject.getLookupArgs().get("ctrySysSeq").toString());
		System.out.println("---------------------------------------------");
		System.out.println("CtrySysSeq:"+ ctrySysSeq);
		System.out.println("Status :"+AppConstant.getLookupstatuses());
		System.out.println("---------------------------------------------");
		Page<CityPlaceModel> models =  (Page<CityPlaceModel>) cityplaceService.getLookup(AppConstant.getLookupstatuses(),ctrySysSeq, pageable);
		List<CityPlaceLookupDto> dtoList = cityplaceMapper.cityPlaceModelToCityPlaceLookupDtos(models);
		Page<CityPlaceLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, models.getTotalElements());	
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
		
	}
	
	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
			
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());		
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<CityPlaceModel> models = cityplaceService.getGrid(pageable);
		List<CityPlaceModel> toList = models.getContent();
		Page<CityPlaceModel> pagedResponse = new PageImpl<>(toList, pageable, models.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
			
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public  ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		
		CityPlaceModel models = cityplaceService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(models, HttpStatus.OK );
				
		return ResponseEntity.ok(response);
		
		
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid CityPlaceModel model, UriComponentsBuilder ucb) {

		CityPlaceModel retModel = null;

		retModel = (CityPlaceModel) cityplaceService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid CityPlaceModel model, UriComponentsBuilder ucb) {

		CityPlaceModel retModel = null;

		retModel = (CityPlaceModel) cityplaceService.update(model.getSysSeq(), model);
		
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {
		
		cityplaceService.delete(pvlsysSeq,pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
	
	
	
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		CityPlaceModel retModel = null;
		retModel = (CityPlaceModel) cityplaceService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate,
				EnmSysStatus.Verified);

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

		CityPlaceModel retModel = null;
		retModel = (CityPlaceModel) cityplaceService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate,
				EnmSysStatus.Deactivated);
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

		CityPlaceModel retModel = null;
		retModel = (CityPlaceModel) cityplaceService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY,
				EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	
	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
	
	
}
