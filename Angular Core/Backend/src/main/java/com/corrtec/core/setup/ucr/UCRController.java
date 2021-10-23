/**
 * 
 */
package com.corrtec.core.setup.ucr;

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
import com.corrtec.core.setup.country.CountryCUGridDto;
import com.corrtec.core.setup.country.CountryCUModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDMapper;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.lgd.LGDService;
import com.corrtec.core.setup.product.ProductGridDto;
import com.corrtec.core.setup.product.ProductMapper;
import com.corrtec.core.setup.riskfeetype.RiskFeeTypeLookupDto;
import com.corrtec.core.setup.riskfeetype.RiskFeeTypeModel;
import com.corrtec.core.setup.sector.SectorModel;
import com.corrtec.core.setup.ucrappfor.UCRappForModel;
import com.corrtec.core.setup.ucrappfor.UCRappForService;

/**
 * @author shahid Siddique
 *
 */

@RestController
@RequestMapping("/ucr")
public class UCRController extends BaseController<UCRModel> {

	@Autowired
	private MessageSource messageSource;

	private UCRMapper UCRMapper;
	private UCRService UCRService;
	private UCRMapper ucrmapper;
	private UCRappForService UCRappForService;
	

	@Autowired
	public UCRController(UCRService UCRService, UCRMapper UCRMapper, UCRappForService UCRappForService) {
		super(UCRService);
		this.UCRService = UCRService;
		this.UCRMapper = UCRMapper;
		this.UCRappForService = UCRappForService;
	}
	


	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<UCRModel> rrt = UCRService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(rrt, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		System.out.println("1---------");

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());		
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		System.out.println("2---------");
		Page<UCRModel> rrt = UCRService.getGrid(pageable);
		System.out.println("3---------");
		//List<UCRModel> toList = rrt.getContent();
		List<UCRGridDto> dtoList = UCRMapper.ucrModelToUCRGridDtos(rrt);
		Page<UCRGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, rrt.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
//	@PostMapping(value = "/lookup")
//	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
//
//		Pageable pageable;
//		if (gridRequestObject.getSort() != null)
//			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
//		else
//			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());
//
//		// To disable the paging 
//		pageable = Pageable.unpaged();
//		
//		Page<UCRModel> ucr =  (Page<UCRModel>) UCRService.getLookupExclude(AppConstant.getLookupstatuses()	, pageable);
//		
//		List<UCRLookupDto> dtoList = ucrmapper.ucrModelToUCRLookupDtos(ucr);
//		Page<UCRLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, ucr.getTotalElements());	
//		
//
//		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//		
//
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
		
		Page<UCRModel> ucr =  (Page<UCRModel>) UCRService.getLookupExclude(AppConstant.getLookupstatuses()	, pageable);
		
		List<UCRLookupDto> dtoList = UCRMapper.ucrModelToUCRLookupDtos(ucr);
		Page<UCRLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, ucr.getTotalElements());	
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
//	@GetMapping(value = "/{id}")
//	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
//
//		UCRModel rrt = UCRService.getDetail(id);
//		
//		System.out.println("-------------getDetail"+rrt.getUCRappForModel());
//		CorrRiskResponse response = new CorrRiskResponse(rrt, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
	
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		UCRModel rrt = UCRService.getDetail(id);
		System.out.println("-------------getDetail"+rrt.getUCRappForModel());
		UcrDetailDto modelobj = convertToucrDetailDto(rrt);
	CorrRiskResponse response = new CorrRiskResponse(modelobj, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
		private UcrDetailDto convertToucrDetailDto(UCRModel rrt) {

			UcrDetailDto UcrDetailDto;
			UcrDetailDto = UCRMapper.ucrModelToUCRDetailDto(rrt);
        //	Iterable<UCRappForModel> UCRappForModelall = UCRappForService.getAll();
		
			List<UCRappForModel> UCRappForModelList = new ArrayList<>();
			
			
			for (UCRappForModel obj :
				rrt.getUCRappForModel().stream().collect(Collectors.toList())) {
					 UCRappForModelList.add(obj);
				
		}

			List<UCRappForDto> listAllCUs =  UCRMapper.ucrAppforModelToUCRappforDto(UCRappForModelList);
			UcrDetailDto.setUcrAppForModelList(listAllCUs);
			return UcrDetailDto;
		}
//	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid UcrDetailDto UCRDetailDto, UriComponentsBuilder ucb) {

		UCRModel retModel = null;
	
		UCRModel modelobj = UCRMapper.ucrDetailDtoToUCRModel(UCRDetailDto);

		List<UCRappForModel> UCRappForModelList = new ArrayList<>();
		
		 UCRappForModel listvariable ;
		 
		  for (UCRappForDto obj : UCRDetailDto.getUcrAppForModelList().stream().collect(Collectors.toList()))
		  {

		 listvariable  = new UCRappForModel();

	     listvariable.setUCRappForModel(modelobj);
		 listvariable.setIsChecked(obj.getIsChecked());
		 listvariable.setTblID(obj.getTblID());
		
		 
		 UCRappForModelList.add(listvariable); }
		  
		
		 
		modelobj.setUCRappForModel(UCRappForModelList);
		retModel = (UCRModel) UCRService.add(modelobj);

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
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid UcrDetailDto UCRDetailDto, UriComponentsBuilder ucb) {

		UCRModel retModel = null;
		UCRModel modelobj = UCRMapper.ucrDetailDtoToUCRModel(UCRDetailDto);
		UCRService.deleteappfor(modelobj.getSysSeq());
		List<UCRappForModel> UCRappForModelList = new ArrayList<>();
	
		 UCRappForModel listvariable ;
		 
		  for (UCRappForDto obj : UCRDetailDto.getUcrAppForModelList().stream().collect(Collectors.toList())) {
	
		 listvariable  = new UCRappForModel();

		 listvariable.setUCRappForModel(modelobj);
		 listvariable.setIsChecked(obj.getIsChecked());
		 listvariable.setTblID(obj.getTblID());
	
		 
		 UCRappForModelList.add(listvariable); }
 
		modelobj.setUCRappForModel(UCRappForModelList);

		retModel = (UCRModel) UCRService.update(modelobj.getSysSeq(), modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		UCRService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		UCRModel retModel = null;
		retModel = (UCRModel) UCRService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

		UCRModel retModel = null;
		retModel = (UCRModel) UCRService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

		UCRModel retModel = null;
		retModel = (UCRModel) UCRService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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
