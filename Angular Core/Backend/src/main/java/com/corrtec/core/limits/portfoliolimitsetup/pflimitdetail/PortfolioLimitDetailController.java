package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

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
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitService;

@RestController
@RequestMapping(value = "/portfoliolimitdetail")
public class PortfolioLimitDetailController extends BaseController<PortfolioLimitDetailUVModel> {
	@Autowired
	PortfolioLimitDetailUVService portfolioLimitDetailUVService;
	PortfolioLimitDetailService portfolioLimitDetailService;
	PortfolioLimitService portfolioLimitService;
	PortfolioLimitRepository portfolioLimitRepository;
	PortfolioLimitDetailMapper portfolioLimitDetailMapper;

	@Autowired
	private MessageSource messageSource;

	public PortfolioLimitDetailController(PortfolioLimitDetailUVService portfolioLimitDetailUVService,
			PortfolioLimitDetailService portfolioLimitDetailService, PortfolioLimitService portfolioLimitService,
			PortfolioLimitDetailMapper portfolioLimitDetailMapper,
			PortfolioLimitRepository portfolioLimitRepository) {
		super(portfolioLimitDetailUVService);
		this.portfolioLimitDetailService = portfolioLimitDetailService;
		this.portfolioLimitDetailUVService = portfolioLimitDetailUVService;
		this.portfolioLimitService = portfolioLimitService;
		this.portfolioLimitDetailMapper = portfolioLimitDetailMapper;
		this.portfolioLimitRepository =portfolioLimitRepository;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<PortfolioLimitDetailUVModel> portfolioLimitDetailModel = portfolioLimitDetailUVService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(portfolioLimitDetailMapper
				.PortfolioLimitDetailUVModelToPortfolioLimitDetailGridDtos(portfolioLimitDetailModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		// portfolioLimitDetailUVService.autocreateLimit(id);
		PortfolioLimitDetailUVModel retModel = portfolioLimitDetailUVService.getDetail(id);
		// retModel.setHierarchyList(
		// String.valueOf(retModel.getHierarchy().longValue()));
		CorrRiskResponse response = new CorrRiskResponse(
				portfolioLimitDetailMapper.PortfolioLimitDetailUVModelToPortfolioLimitDetailDto(retModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<PortfolioLimitDetailUVModel> retModel = portfolioLimitDetailUVService.getDetailGrid(id);
		CorrRiskResponse response = new CorrRiskResponse(
				portfolioLimitDetailMapper.PortfolioLimitDetailUVModelToPortfolioLimitDetailDtos(retModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	//
//		@GetMapping(value="reservelookup/{id}")
//		public ResponseEntity<CorrRiskResponse> getReservationLookup(@RequestHeader("locale") Locale locale, @PathVariable Long id)
//		{
//			List<PortfolioLimitDetailUVModel> retModel = portfolioLimitDetailUVService.getDetailGrid(id);
//			
//			System.out.println("before dto");
//			CorrRiskResponse response = new CorrRiskResponse(portfolioLimitDetailMapper.PortfolioLimitDetailUVModelToPortfolioLimitDetailDtos(retModel),
//							HttpStatus.OK);
//			System.out.println("after dto");
//			//System.out.println();
//			//CorrRiskResponse response = new CorrRiskResponse(retModel,HttpStatus.OK);
//			
//			return ResponseEntity.ok(response);
//		}

	//
//		@GetMapping(value="/{id}")
//		public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id)
//		{
//			PortfolioLimitDetailUVModel portfolioLimitDetailModel = portfolioLimitDetailUVService.getDetail(id);
//			
//			CorrRiskResponse response = new CorrRiskResponse(portfolioLimitDetailMapper.PortfolioLimitDetailUVModelToPortfolioLimitDetailDto(portfolioLimitDetailModel),
//							HttpStatus.OK);
//			
//			return ResponseEntity.ok(response);
//		}

	@PostMapping("/grid")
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

		Page<PortfolioLimitDetailUVModel> portfolioLimitDetailModel = portfolioLimitDetailUVService.getGrid(pageable);
		System.out.println("After data fetch from sql");
		List<PortfolioLimitDetailGridDto> toList = portfolioLimitDetailMapper
				.PortfolioLimitDetailUVModelToPortfolioLimitDetailGridDtos(portfolioLimitDetailModel);
		Page<PortfolioLimitDetailGridDto> pagedResponse = new PageImpl<>(toList, pageable,
				portfolioLimitDetailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("/lookupforreservation")
	public ResponseEntity<CorrRiskResponse> getLookupForReservation(@RequestHeader("locale") Locale locale,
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

		Page<PortfolioLimitDetailModel> portfolioLimitDetailModel = portfolioLimitDetailService.getGridForReservation(
				Long.parseLong(gridRequestObject.getLookupArgs().get("masterLmtSysSeq").toString()), pageable);

		List<PortfolioLimitDetailLookupDto> toList = portfolioLimitDetailMapper
				.PortfolioLimitDetailModelToPortfolioLimitDetailLookupDtos(portfolioLimitDetailModel);
		Page<PortfolioLimitDetailLookupDto> pagedResponse = new PageImpl<>(toList, pageable,
				portfolioLimitDetailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "{id}/reservationtenors")
	public ResponseEntity<CorrRiskResponse> getReservationTenors(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<PortfolioLimitDetailModel> retModel = portfolioLimitDetailService.getReservationTenors(id);

		System.out.println("before dto");
		CorrRiskResponse response = new CorrRiskResponse(
				portfolioLimitDetailMapper.PortfolioLimitDetailModelToPortfolioLimitDetailLookupDtos(retModel),
				HttpStatus.OK);
		System.out.println("after dto");
		// System.out.println();
		// CorrRiskResponse response = new CorrRiskResponse(retModel,HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioLimitDetailDto pvoModelDto, UriComponentsBuilder ucb) {

		// PortfolioLimitDetailUVModel model =new PortfolioLimitDetailUVModel();
		// //=portfolioLimitDetailUVService.prepareLimitDetailModel(pvoModel);
		PortfolioLimitDetailUVModel model = portfolioLimitDetailMapper
				.PortfolioLimitDetailDtoToPortfolioLimitDetailUVModel(pvoModelDto);
		// model = portfolioLimitDetailUVService.calculateTenor(model);
		// portfolioLimitDetailUVService.ValidateLimit(model);
		PortfolioLimitDetailUVModel retModel = portfolioLimitDetailUVService.prepareLimitDetailModel(model);
		
		if(portfolioLimitRepository.existsById(model.getMasterLmtSysSeq())) 
		{

		portfolioLimitService.updateParentStatus(retModel.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		
			}

		// portfolioLimitService.updateStatus(retModel.getMasterLmtSysSeq(),
		// pvoModelDto.getMasterLmtVersionNo(),EnmSysTask.MODIFY,EnmSysStatus.Modified);
//			CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

//		@PostMapping("")
//		public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid List<PortfolioLimitDetailDto> pvoModel, UriComponentsBuilder ucb) {
	//
//			
//			List<PortfolioLimitDetailUVModel> model = portfolioLimitDetailMapper.PortfolioLimitDetailDtoToPortfolioLimitDetailUVModels(pvoModel);
//			
//			List<PortfolioLimitDetailUVModel> retModel = (List<PortfolioLimitDetailUVModel>) portfolioLimitDetailUVService.addAll(model);
//			
//			CorrRiskResponse response = new CorrRiskResponse(retModel.get(0).getSysSeq(), HttpStatus.CREATED);
//			return ResponseEntity.ok(response);
//		}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioLimitDetailDto pvoModelDto, UriComponentsBuilder ucb) {

		PortfolioLimitDetailUVModel model = portfolioLimitDetailMapper
				.PortfolioLimitDetailDtoToPortfolioLimitDetailUVModel(pvoModelDto);
		// portfolioLimitDetailUVService.ValidateLimit(model);
		PortfolioLimitDetailUVModel retModel = portfolioLimitDetailUVService.prepareLimitDetailModel(model);
		
		if(portfolioLimitRepository.existsById(model.getMasterLmtSysSeq()))
		 {

		portfolioLimitService.updateParentStatus(retModel.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		
			} 
//			CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("prntLmtSysSeq") int pviprntLmtSysSeq,
			@RequestParam("prntLmtVersionNo") int pviprntLmtVersionNo) {
//			System.out.println("affffffffffffffffffffffffff");
//			System.out.println("?????????????"+pUpdateRequest);
		portfolioLimitDetailUVService.deleted(id);
		//start from here
		if(portfolioLimitRepository.existsById((long) pviprntLmtSysSeq))
		 {
		portfolioLimitService.updateParentStatus(pviprntLmtSysSeq, pviprntLmtVersionNo,
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		 }
		//
//			
//		portfolioLimitService.updateStatus(pviprntLmtSysSeq, pviprntLmtVersionNo, EnmSysTask.MODIFY,
//				EnmSysStatus.Modified);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		portfolioLimitDetailUVService.verify(pUpdateRequest.getSysSeq());
		// PortfolioLimitDetailUVModel retModel = null;
		// retModel = (PortfolioLimitDetailUVModel)
		// portfolioLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//				portfolioLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
//			response = new CorrRiskResponse(retval, HttpStatus.OK);

			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		portfolioLimitDetailUVService.revertChanges(pUpdateRequest.getSysSeq());

		// PortfolioLimitDetailUVModel retModel = null;
		// retModel = (PortfolioLimitDetailUVModel)
		// portfolioLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//				portfolioLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
//			response = new CorrRiskResponse(retval, HttpStatus.OK);

			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
