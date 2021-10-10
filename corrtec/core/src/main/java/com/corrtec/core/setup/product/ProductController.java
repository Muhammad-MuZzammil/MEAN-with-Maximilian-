package com.corrtec.core.setup.product;

import java.util.ArrayList;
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
import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;
import com.corrtec.core.setup.applicablefee.ApplicableFeeService;
import com.corrtec.core.setup.beneficiary.BeneficiaryModel;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.currency.CurrencyLookupDto;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.feepriority.FeePriorityModel;
import com.corrtec.core.setup.feepriority.FeePriorityService;

@RestController
@RequestMapping("/product")
public class ProductController extends BaseController<ProductModel> {

	@Autowired
	private MessageSource messageSource;

	private ProductMapper productMapper;
	private ProductService productService;
	private ApplicableFeeService applicableFeeService;
	private FeePriorityService feePriorityService;

	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	public ProductController(ProductService productService, ApplicableFeeService applicableFeeService,
			FeePriorityService feePriorityService, ProductMapper productMapper) {
		super(productService);
		this.productService = productService;
		this.applicableFeeService = applicableFeeService;
		this.feePriorityService = feePriorityService;
		this.productMapper = productMapper;
	}

//****************---------------Product------------------*****************//

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		System.out.println("--------------------product is called-----------------");
		Iterable<ProductModel> prod = productService.getAll();
		List<ProductGridDto> dtoList = new ArrayList<ProductGridDto>();
		ProductGridDto dto;

		for (ProductModel obj : prod) {
			dto = new ProductGridDto(obj.getSysSeq(), obj.getProductCode(), obj.getProductName(),
					obj.getStatusModel().getStatusDescr());
			dtoList.add(dto);
		}
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

//---------------Product Grid------------------//	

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

		Page<ProductModel> prod = productService.getGrid(pageable);
		List<ProductGridDto> dtoList = productMapper.productModelToProductGridDtos(prod);
		Page<ProductGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, prod.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

//---------------Product Detail------------------//

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		ProductModel model = productService.getDetail(id);
		// System.out.println( model );
		ProductDetailDto productDetailDto;
		productDetailDto = productMapper.productModelToProductDetailDto(model);
		CorrRiskResponse response = new CorrRiskResponse(productDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	/**
	 * Lookup added for Product, requirement in Transaction.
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

		Page<ProductModel> product = (Page<ProductModel>) productService
				.getLookupExclude(AppConstant.getLookupstatuses(), pageable);

		List<ProductLookupDto> dtoList = productMapper.productModelToProductLookupDtos(product);
		Page<ProductLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, product.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}

//---------------Product Add------------------//

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ProductDetailDto model, UriComponentsBuilder ucb) {

		System.out.println("--------------------product add is called-----------------");

		ProductModel retModel = null;
		ProductModel modelobj = productMapper.ProductDetailDtoToProductModel(model);
		retModel = (ProductModel) productService.add(modelobj);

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

//---------------Product Update------------------//	

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ProductDetailDto model, UriComponentsBuilder ucb) {

		ProductModel retModel = null;
		ProductModel modelobj = productMapper.ProductDetailDtoToProductModel(model);

		retModel = (ProductModel) productService.update(modelobj.getSysSeq(), modelobj);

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

	/** new **/

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		productService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ProductModel retModel = null;
		retModel = (ProductModel) productService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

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

		ProductModel retModel = null;
		retModel = (ProductModel) productService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK,message);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ProductModel retModel = null;
		retModel = (ProductModel) productService.verify(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	public String getField(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

//*****************---------------Product ApplicableFee-------------------**********************//			

//---------------Product ApplicableFee Grid-------------------//		

	@GetMapping(value = "/{id}/applicablefee")
	public ResponseEntity<CorrRiskResponse> getPrdctApplFeeList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<ApplicableFeeModel> modelList = applicableFeeService.getAll(id);

		List<ProductApplFeeDto> dtoList = productMapper.applicableFeeModelToProductApplFeeDtos(modelList);
//		List<ProductApplFeeDto> dtoList = new ArrayList<ProductApplFeeDto>();
//		ProductApplFeeDto dto;
//
//		for (ApplicableFeeModel obj : modelList) {
//			dto = new ProductApplFeeDto(obj.getSysSeq(), obj.getRiskFeeTypeModel().getRiskFeeTypeName(), obj.getRiskFeeTypeModel().getRiskFeeTypeCode(), obj.getIsMandatory());
//			dtoList.add(dto);
//		}

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

//---------------Product ApplicableFee Add-------------------//	

	@PutMapping(value = "/{id}/applicablefee/add")
	public ResponseEntity<CorrRiskResponse> addPrdctApplFee(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @RequestBody ProductApplFeeDto productApplFeeDto) {

		ApplicableFeeModel retModel = null;
		ApplicableFeeModel modelobj = productMapper.productApplFeeDtoToApplicableFeeModel(productApplFeeDto);
		modelobj.setRecSysSeq(id);
		retModel = (ApplicableFeeModel) applicableFeeService.add(modelobj);
		Optional<ProductModel> productModel = productRepository.findById(id);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(id, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		CorrRiskResponse response;
		response = new CorrRiskResponse(retModel, HttpStatus.CREATED);

		return ResponseEntity.ok(response);
	}

//---------------Product ApplicableFee Delete-------------------//	

	@PutMapping(value = "/{prdctid}/applicablefee/{applicablefeeid}/delete")
	public ResponseEntity<CorrRiskResponse> deletePrdctApplFee(@RequestHeader("locale") Locale locale,
			@PathVariable long prdctid, @PathVariable long applicablefeeid) {

		applicableFeeService.delete(applicablefeeid);

		Optional<ProductModel> productModel = productRepository.findById(prdctid);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(prdctid, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
	}

//---------------Product ApplicableFee Update-------------------//	
	@PutMapping(value = "/{prdctid}/applicablefee/update")
	public ResponseEntity<CorrRiskResponse> updatePrdctApplFee(@RequestHeader("locale") Locale locale,
			@PathVariable long prdctid, @RequestBody ProductApplFeeDto productApplFeeDto) {

		System.out.println("*****************update prdt id" + prdctid);
		System.out.println("*****************update appprdct id" + productApplFeeDto.getSysSeq());
		System.out.println("*****************update appprdct risksys" + productApplFeeDto.getRiskFeeTypeSysSeq());

		ApplicableFeeModel retModel = null;

		ApplicableFeeModel modelobj = productMapper.productApplFeeDtoToApplicableFeeModel(productApplFeeDto);

		retModel = (ApplicableFeeModel) applicableFeeService.update(modelobj.getSysSeq(), modelobj);
		Optional<ProductModel> productModel = productRepository.findById(prdctid);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(prdctid, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		CorrRiskResponse response;
		response = new CorrRiskResponse(retModel, HttpStatus.OK);

		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

//********************---------------Product FeePriority-------------------******************//	

//---------------Product FeePriority Grid-------------------//		

	@GetMapping(value = "/{id}/feepriority")
	public ResponseEntity<CorrRiskResponse> getPrdctFeePriorityList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<FeePriorityModel> modelList = feePriorityService.getAll(id);

		List<ProductFeePriorityDto> dtoList = productMapper.feePriorityModelToProductFeePriorityDto(modelList);
//			List<ProductFeePriorityDto> dtoList = new ArrayList<ProductFeePriorityDto>();
//			ProductFeePriorityDto dto;
//
//			for (FeePriorityModel obj : modelList) {
//				dto = new ProductFeePriorityDto(obj.getSysSeq(), obj.getSetuppricingFor(), obj.getPriority());
//				dtoList.add(dto);
//			}

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

//---------------Product FeePriority Add-------------------//			
	@PutMapping(value = "/{id}/feepriority/add")
	public ResponseEntity<CorrRiskResponse> addPrdctFeePriority(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @RequestBody FeePriorityModel feePriorityModel) {

		feePriorityModel.setParentRowSysSeq(id);

		feePriorityModel = feePriorityService.add(feePriorityModel);
		Optional<ProductModel> productModel = productRepository.findById(id);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(id, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		CorrRiskResponse response;
		response = new CorrRiskResponse(feePriorityModel, HttpStatus.CREATED);

		return ResponseEntity.ok(response);
	}

//---------------Product FeePriority Delete-------------------//				
	@PutMapping(value = "/{prdctid}/feepriority/{feePriorityModelid}/delete")
	public ResponseEntity<CorrRiskResponse> deletePrdctFeePriority(@RequestHeader("locale") Locale locale,
			@PathVariable long prdctid, @PathVariable long feePriorityModelid) {

		feePriorityService.delete(feePriorityModelid);
		Optional<ProductModel> productModel = productRepository.findById(prdctid);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(prdctid, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
	}

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

	@PutMapping(value = "/{prdctid}/feepriority/update")
	public ResponseEntity<CorrRiskResponse> updatePrdctFeePriority(@RequestHeader("locale") Locale locale,
			@PathVariable long prdctid, @RequestBody FeePriorityModel feePriorityModel) {

		System.out.println("*****************update prd id" + prdctid);
		System.out.println("*****************update feepr id" + feePriorityModel.getSysSeq());

		FeePriorityModel retModel = null;

		feePriorityModel.setParentRowSysSeq(prdctid);

		retModel = (FeePriorityModel) feePriorityService.update(feePriorityModel.getSysSeq(), feePriorityModel);
		Optional<ProductModel> productModel = productRepository.findById(prdctid);
		if(productModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		productService.updateParentStatus(prdctid, productModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		CorrRiskResponse response;
		response = new CorrRiskResponse(retModel, HttpStatus.OK);

		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

}
