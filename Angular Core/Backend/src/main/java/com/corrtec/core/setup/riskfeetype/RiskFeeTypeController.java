package com.corrtec.core.setup.riskfeetype;

import java.util.ArrayList;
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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.product.ProductModel;




@RestController
@RequestMapping("/riskfeetype")
public class RiskFeeTypeController extends BaseController<RiskFeeTypeModel>{

	@Autowired
	private MessageSource messageSource;

private	RiskFeeTypeMapper riskFeeTypeMapper;
private RiskFeeTypeService riskFeeTypeService;
	
	@Autowired
	public RiskFeeTypeController(RiskFeeTypeService riskFeeTypeService,RiskFeeTypeMapper riskFeeTypeMapper) {
		super(riskFeeTypeService);
		this.riskFeeTypeService=riskFeeTypeService;
		this.riskFeeTypeMapper=riskFeeTypeMapper;
	}
	
	
//	@GetMapping(value = "")
//	public ResponseEntity<CorrRiskResponse> getAll() {
//		System.out.println("--------------------product is called-----------------");
//		Iterable<RiskFeeTypeModel> prod = riskFeeTypeService.getAll();
//		List<RiskFeeTypeGridDto> dtoList = new ArrayList<RiskFeeTypeGridDto>();
//		RiskFeeTypeGridDto dto; 
//		
//		for(RiskFeeTypeModel obj : prod) {
//			dto = new RiskFeeTypeGridDto(obj.getSysSeq(), obj.getRiskFeeTypeCode(), obj.getRiskFeeTypeName(),obj.getStatusModel().getStatusDescr(),obj.getIsInterestFee());
//			dtoList.add(dto);
//		}
//		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
//		
//		return ResponseEntity.ok(response);
//	}
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<RiskFeeTypeModel> riskFeeType =  (Page<RiskFeeTypeModel>) riskFeeTypeService.getLookupExclude(AppConstant.getLookupstatuses()	, pageable);
		
		List<RiskFeeTypeLookupDto> dtoList = riskFeeTypeMapper.riskFeeTypeModelToRiskFeeTypeLookupDtos(riskFeeType);
		Page<RiskFeeTypeLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, riskFeeType.getTotalElements());	
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
				
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());

		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<RiskFeeTypeModel> prod = riskFeeTypeService.getGrid(pageable);
		List<RiskFeeTypeGridDto> dtoList = riskFeeTypeMapper.riskFeeTypeModelToRiskFeeTypeGridDtos(prod);
		Page<RiskFeeTypeGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, prod.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		System.out.println("--------------------feetype detail is called-----------------");
		RiskFeeTypeModel model = riskFeeTypeService.getDetail(id);
		RiskFeeTypeDetailDto riskFeeTypeDetailDto = riskFeeTypeMapper.riskFeeTypeModelToRiskFeeTypeDetailDto(model);
		//riskFeeTypeDetailDto= new RiskFeeTypeDetailDto(model);
		CorrRiskResponse response = new CorrRiskResponse(riskFeeTypeDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

		
		
	}
	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid RiskFeeTypeDetailDto model, UriComponentsBuilder ucb) {

		System.out.println("--------------------RiskFeeTypeModel is called-----------------");
	
		RiskFeeTypeModel retModel = null;
		RiskFeeTypeModel modelobj = riskFeeTypeMapper.riskFeeTypeDetailDtoToRiskFeeTypeModel(model);
		retModel = (RiskFeeTypeModel) riskFeeTypeService.add(modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		}
		else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}
	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid RiskFeeTypeDetailDto model, UriComponentsBuilder ucb) {

		System.out.println("--------------------RiskFeeTypeModel update is called-----------------");
		RiskFeeTypeModel retModel = null;
		RiskFeeTypeModel modelobj = riskFeeTypeMapper.riskFeeTypeDetailDtoToRiskFeeTypeModel(model);
		retModel = (RiskFeeTypeModel) riskFeeTypeService.update(modelobj.getSysSeq(), modelobj);
		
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
	
	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
	
	
	

	/**new**/
	
	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		riskFeeTypeService.delete(pvlsysSeq, pviversionNo);
		System.out.println(pvlsysSeq+ "---------------------deleted");

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		RiskFeeTypeModel retModel = null;
		retModel = (RiskFeeTypeModel) riskFeeTypeService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

		RiskFeeTypeModel retModel = null;
		retModel = (RiskFeeTypeModel) riskFeeTypeService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		RiskFeeTypeModel retModel = null;
		retModel = (RiskFeeTypeModel) riskFeeTypeService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

	public  String getField(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}

}
