package com.corrtec.corrrisk.transactionamendment;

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

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.deallock.DealLockDetailDto;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.distribution.DistributionDetailGridDto;
import com.corrtec.corrrisk.transaction.EffectCompareDto;
import com.corrtec.corrrisk.transaction.TransCollateralDetailDto;
import com.corrtec.corrrisk.transaction.TransCollateralMapper;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralService;
import com.corrtec.corrrisk.transaction.TransGuarantorDetailDto;
import com.corrtec.corrrisk.transaction.TransGuarantorMapper;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransGuarantorService;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.TransactionModel;

@RestController
@RequestMapping("/transactionamendment")
public class TransactionAmendmentController {

	private TransactionAmendmentMapper transactionAmendmentMapper;
	private TransactionAmendmentCollateralMapper transAmendCollateralMapper;
	private TransactionAmendmentGuarantorMapper transAmendGuarantorMapper;
	private TransactionAmendmentService transactionAmendmentService;
	private TransactionAmendmentCollateralService transAmendCollateralService;
	private TransactionAmendmentGuarantorService transAmendGuarantorService;
	private DealLockService dealLockService;
	private MessageSource messageSource;

	@Autowired
	public TransactionAmendmentController(TransactionAmendmentMapper transactionAmendmentMapper,
			TransactionAmendmentCollateralMapper transAmendCollateralMapper,
			TransactionAmendmentGuarantorMapper transAmendGuarantorMapper,
			TransactionAmendmentService transactionAmendmentService, DealLockService dealLockService,
			MessageSource messageSource, TransactionAmendmentCollateralService transAmendCollateralService,
			TransactionAmendmentGuarantorService transAmendGuarantorService) {
		this.transactionAmendmentMapper = transactionAmendmentMapper;
		this.transAmendCollateralMapper = transAmendCollateralMapper;
		this.transAmendGuarantorMapper = transAmendGuarantorMapper;
		this.transactionAmendmentService = transactionAmendmentService;
		this.transAmendCollateralService = transAmendCollateralService;
		this.transAmendGuarantorService = transAmendGuarantorService;
		this.dealLockService = dealLockService;
		this.messageSource = messageSource;
	}

	public TransactionAmendmentDetailDto ConvertTransactionAmendmentModelToTransactionAmendmentDetailDto(
			TransactionAmendmentModel trxAmdModel) {
		TransactionAmendmentDetailDto tempModel = transactionAmendmentMapper
				.TransactionAmendmentModelToTransactionAmendmentDetailDto(trxAmdModel);

		if (transactionAmendmentService.getIsLockExists(trxAmdModel.getSysSeq()) == 1) {

			DealLockDetailDto tempDealLockDetailDto = dealLockService.getDealLockDetailDto(trxAmdModel.getSysSeq());
			tempModel.setIsLock(transactionAmendmentService.getIsLockExists(trxAmdModel.getSysSeq()));
			tempModel.setLockBySysSeq(tempDealLockDetailDto.getLockBySysSeq());
			tempModel.setLockByUsername(tempDealLockDetailDto.getLockByUserName());
			tempModel.setLockId(tempDealLockDetailDto.getLockId());
			tempModel.setLockOn(tempDealLockDetailDto.getLockOn());
			tempModel.setIsLockByOtherUser(tempDealLockDetailDto.getIsLockByOtherUser());
			tempModel.setIsLockByMe(tempDealLockDetailDto.getIsLockByMe());
			tempModel.setIsExplicitLock(tempDealLockDetailDto.getIsExplicitLock());
			tempModel.setName(tempDealLockDetailDto.getName());

		}

		tempModel.setDlDistReqCounts(transactionAmendmentService.getIsDlDistRequestExists(trxAmdModel.getSysSeq()));

		return tempModel;
	}

	private String getFieldByModelName(String fieldobj) {

		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		dealLockService.releaseAllLocks(EnumDealType.TA.getDealTypeSysSeq());

		TransactionAmendmentModel trxAmdModel = transactionAmendmentService.getDetail(id);
		TransactionAmendmentDetailDto trxAmdDetailDto = ConvertTransactionAmendmentModelToTransactionAmendmentDetailDto(
				trxAmdModel);

		CorrRiskResponse response = new CorrRiskResponse(trxAmdDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	
	////////////////AMEND EFFECT LIST
	//This is Detail grid 
		@GetMapping("{id}/grid")
		public ResponseEntity<CorrRiskResponse> getTransAmendDetailGrid(@RequestHeader("locale") Locale locale,
				@PathVariable Long id) {

			List<TransactionAmendmentDetailGridDto> transAmendDetailGrid = transactionAmendmentService.getTransAmendDetailGrid(id).stream().distinct()
					.collect(Collectors.toList());
			CorrRiskResponse response = new CorrRiskResponse(transAmendDetailGrid, HttpStatus.OK);

			return ResponseEntity.ok(response);
		}
		
    ///////////////////AMEND COMPARE		
		@GetMapping(value = "/{id}/amendCompare")
		public ResponseEntity<CorrRiskResponse> getAmendCompare(@RequestHeader("locale") Locale locale, @PathVariable long id) {

			List<EffectCompareDto> effectCompareDtos = transactionAmendmentService.getAmendCompare(id);

			CorrRiskResponse response = new CorrRiskResponse(effectCompareDtos, HttpStatus.OK);

			return ResponseEntity.ok(response);

		}		

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody OpGridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)

			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();

		Page<TransactionAmendmentGridDto> transAmdGrid;

		if (gridRequestObject.getMenuSysSeq() == null) {
			transAmdGrid = transactionAmendmentService.getGridLookup(pageable, gridRequestObject.getUserSysSeq(),
					gridRequestObject.getTrxSysSeq());
		} else {
			transAmdGrid = transactionAmendmentService.getGrid(pageable, gridRequestObject.getMenuSysSeq(),
					gridRequestObject.getUserSysSeq(), gridRequestObject.getTrxSysSeq());
			if (gridRequestObject.getTrxSysSeq() != null) {
				if (transactionAmendmentService.getIsLockExists(gridRequestObject.getTrxSysSeq()) == 1) {
					dealLockService.releaseAutoLock(gridRequestObject.getTrxSysSeq(),
							gridRequestObject.getUserSysSeq());
				}
			}
		}

		Page<TransactionAmendmentGridDto> pagedResponse = new PageImpl<>(
				transAmdGrid.stream().distinct().collect(Collectors.toList()), pageable,
				transAmdGrid.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
	@PostMapping(value = "transactions/grid")
	public ResponseEntity<CorrRiskResponse> getParentGrid(@RequestHeader("locale") Locale locale,
			@RequestBody OpGridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)

			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();

		Page<TransactionAmendmentGridDto> transAmdGrid;

		
			transAmdGrid = transactionAmendmentService.getParentGrid(pageable, gridRequestObject.getMenuSysSeq(),
					gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
			if (gridRequestObject.getTrxSysSeq() != null) {
//				if (transactionAmendmentService.getIsLockExists(gridRequestObject.getTrxSysSeq()) == 1) {
//					dealLockService.releaseAutoLock(gridRequestObject.getTrxSysSeq(),
//							gridRequestObject.getUserSysSeq());
//				}
			}
			

		Page<TransactionAmendmentGridDto> pagedResponse = new PageImpl<>(
				transAmdGrid.stream().distinct().collect(Collectors.toList()), pageable,
				transAmdGrid.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid TransactionAmendmentDetailDto model, UriComponentsBuilder ucb) {

		TransactionAmendmentModel retModel = null;

		TransactionAmendmentModel modelobj = transactionAmendmentMapper
				.TransactionAmendmentDetailDtoToTransactionAmendmentModel(model);

		retModel = transactionAmendmentService.add(modelobj);
		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid TransactionAmendmentDetailDto model, UriComponentsBuilder ucb) {

		TransactionAmendmentModel retModel = null;
		TransactionAmendmentModel modelobj = transactionAmendmentMapper
				.TransactionAmendmentDetailDtoToTransactionAmendmentModel(model);

		retModel = transactionAmendmentService.update(modelobj);

		CorrRiskResponse response;

		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int versionNo) {

		dealLockService.releaseAllLocks(EnumDealType.TA.getDealTypeSysSeq());

		transactionAmendmentService.delete(id, versionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);

		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@GetMapping(value = "/cpviewmore/{id}/{branchid}")
	public ResponseEntity<CorrRiskResponse> getCPViewMoreDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @PathVariable long branchid) {

		CPViewMoreDetailDto trxCPViewMoreDetailDto = transactionAmendmentService.getCPViewMoreDetail(id, branchid);

		CorrRiskResponse response = new CorrRiskResponse(trxCPViewMoreDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	/**
	 * Collateral Methods Start
	 */
	@GetMapping(value = "/{transId}/collateral/{id}")
	public ResponseEntity<CorrRiskResponse> getCollateralDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id) {

		// TODO: make collateral service
		TransactionAmendmentCollateralModel transAmendCollateralModel = transAmendCollateralService.getDetail(transId,
				id);
		// TODO: make collateral mapper
		TransactionAmendmentCollateralDetailDto transAmendCollateralDto = transAmendCollateralMapper
				.TransAmendCltrlModelToTransAmendCltrlDetailDto(transAmendCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(transAmendCollateralDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> getCollateralList(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {

		List<TransactionAmendmentCollateralModel> transAmendCollateralModel = transAmendCollateralService
				.getGrid(transId);

		List<TransactionAmendmentCollateralDetailDto> dtoList = transAmendCollateralMapper
				.TransAmendCltrlModelsToTransAmendCltrlDetailDtos(transAmendCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{transId}/collateral/grid")
	public ResponseEntity<CorrRiskResponse> getCollateralGrid(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {

		List<TransactionAmendmentCollateralModel> transAmendCollateralModel = transAmendCollateralService
				.getGrid(transId);

		List<TransactionAmendmentCollateralDetailDto> dtoList = transAmendCollateralMapper
				.TransAmendCltrlModelsToTransAmendCltrlDetailDtos(transAmendCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> addTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransactionAmendmentCollateralDetailDto model,
			UriComponentsBuilder ucb, @RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransactionAmendmentCollateralModel modelobj = transAmendCollateralMapper
				.TransAmendCltrlDetailDtoToTransAmendCltrlModel(model);

		TransactionAmendmentCollateralModel retModel = transAmendCollateralService.add(transId, modelobj, versionNo,
				sysSeq, type);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);

		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
				HttpStatus.CREATED, message, false);

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> updateTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransactionAmendmentCollateralDetailDto model,
			UriComponentsBuilder ucb, @RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransactionAmendmentCollateralModel retModel = null;

		TransactionAmendmentCollateralModel modelobj = transAmendCollateralMapper
				.TransAmendCltrlDetailDtoToTransAmendCltrlModel(model);

		retModel = transAmendCollateralService.update(transId, modelobj.getTrxAmdCollSysSeq(), modelobj, versionNo,
				sysSeq, type);

		String message = messageSource.getMessage("Object.tskModify", null, locale);

		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
				HttpStatus.OK, message, false);

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{transId}/collateral/{id}/delete")
	public ResponseEntity<CorrRiskResponse> deleteTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id, @RequestParam("versionNo") int pviversionNo,
			@RequestParam("type") String type) {

		transAmendCollateralService.delete(transId, id, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);

		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));
	}

	@GetMapping(value = "/{transId}/guarantor/{id}")
	public ResponseEntity<CorrRiskResponse> getGuarantorDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id) {

		TransactionAmendmentGuarantorModel transAmendGuarantorModel = transAmendGuarantorService.getDetail(transId, id);

		TransactionAmendmentGuarantorDetailDto transGuarantorDto = transAmendGuarantorMapper
				.TransAmendGuarModelToTransAmendGuarDetailDto(transAmendGuarantorModel);

		CorrRiskResponse response = new CorrRiskResponse(transGuarantorDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("/{transId}/guarantor")
	public ResponseEntity<CorrRiskResponse> addTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransactionAmendmentGuarantorDetailDto model,
			UriComponentsBuilder ucb, @RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransactionAmendmentGuarantorModel modelobj = transAmendGuarantorMapper
				.TransAmendGuarDetailDtoToTransAmendGuarModel(model);
		if (modelobj.getGuarIcr().getSysSeq() == null)
			modelobj.setGuarIcr(null);
		if (modelobj.getGuarIcr2().getSysSeq() == null)
			modelobj.setGuarIcr2(null);
		if (modelobj.getGuarParentCounterParty().getSysSeq() == 0)
			modelobj.setGuarParentCounterParty(null);

		TransactionAmendmentGuarantorModel retModel = transAmendGuarantorService.add(transId, modelobj, versionNo,
				sysSeq, type);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);

		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxAmdGuarSysSeq(),
				HttpStatus.CREATED, message, false);

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{transId}/guarantor")
	public ResponseEntity<CorrRiskResponse> updateTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransactionAmendmentGuarantorDetailDto model,
			UriComponentsBuilder ucb, @RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransactionAmendmentGuarantorModel retModel = null;

		TransactionAmendmentGuarantorModel modelobj = transAmendGuarantorMapper
				.TransAmendGuarDetailDtoToTransAmendGuarModel(model);

		retModel = transAmendGuarantorService.update(transId, modelobj.getTrxAmdGuarSysSeq(), modelobj, versionNo,
				sysSeq, type);

		String message = messageSource.getMessage("Object.tskModify", null, locale);

		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxAmdGuarSysSeq(),
				HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{transId}/guarantor/{id}")
	public ResponseEntity<CorrRiskResponse> deleteTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id, @RequestParam("versionNo") int versionNo,
			@RequestParam("sysSeq") long sysSeq, @RequestParam("type") String type) {

		transAmendGuarantorService.delete(transId, versionNo, sysSeq, type);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@GetMapping(value = "/{transId}/fetchamountsforvalidations")
	public ResponseEntity<CorrRiskResponse> getCollateralandGuarantorAmountSum(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {
		return ResponseEntity.ok(
				new CorrRiskResponse(transactionAmendmentService.CollateralandGuarantorAmountSum(transId, null, null),
						HttpStatus.OK, "Amount Recieved Successfully"));
	}

	@GetMapping(value = "/{id}/childcountdetails")
	public ResponseEntity<CorrRiskResponse> getDetailScreenCountsTrxAmd(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		DetailScreenCountsDto detailScreenCountsDto = transactionAmendmentService.getDetailScreenCountsTrxAmd(id);

		CorrRiskResponse response = new CorrRiskResponse(detailScreenCountsDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	
	 
	 @PostMapping(value = "/parentlookupgrid/grid")
	public ResponseEntity<CorrRiskResponse> getLinkToBidDeals(@RequestHeader("locale") Locale locale,
			@RequestBody OpGridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();
	
		Page<DealLookupGrid> grid;  
		
		int isDetached = (int) gridRequestObject.getLookupArgs().get("isDetached");
		long parentSysSeq = ((Number) gridRequestObject.getLookupArgs().get("parentSysSeq")).longValue();
		grid = transactionAmendmentService.getParentLookupGrid(pageable,parentSysSeq,gridRequestObject.getDealSysSeq(),isDetached);
		
		Page<DealLookupGrid> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	 
	 
	 

}
