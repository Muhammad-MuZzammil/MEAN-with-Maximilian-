/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.util.Date;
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
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;
import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.ApprovalDetailDto;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.common.ValidityOfApprovalDataDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestService;
import com.corrtec.corrrisk.common.deallock.DealLockDetailDto;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.excessapprovalrequest.ExcessApprovalRequestService;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.distribution.DistributionGridDto;
import com.corrtec.corrrisk.distribution.DistributionLookupDto;
import com.corrtec.corrrisk.partbought.PartBoghtGridDto;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;

/**
 * This is the single controller which would be used to perform all operations
 * on Transaction and ALL it;s child entities (Collateral, Income, and
 * Guaranteer)
 * 
 * @author Asad Sheikh
 */

@RestController
@RequestMapping("/transaction")
public class TransactionController {

	@Autowired
	private MessageSource messageSource;
	private PaymentEffectService paymentEffectService;
	private TransactionService transService;
	private TransactionMapper transMapper;
	private TransCollateralService transCollateralService;
	private TransGuarantorService transGuarantorService;
	private TransCollateralMapper transCollateralMapper;
	private TransGuarantorMapper transGuarantorMapper;
	private DlDistRequestService dlDistRequestService;
	private ExcessApprovalRequestService excessAppReqService;
	private DealLockService dealLockService;

	private DealActionTrans dealActionTrans;
	private AutoApprovalRuleService autoApprovalService;
	private SysParamsService sysParamsService;

	@Autowired
	public TransactionController(TransactionService trxService, TransGuarantorMapper transGuarantorMapper,
			TransactionMapper trxMapper, TransCollateralService transCollateralService,
			TransCollateralMapper transCollateralMapper, TransGuarantorService transGuarantorService,
			DealActionTrans dealActionTrans, DlDistRequestService dlDistRequestService,
			ExcessApprovalRequestService excessAppReqService, DealLockService dealLockService,
			AutoApprovalRuleService autoApprovalRuleService, PaymentEffectService paymentEffectService,
			SysParamsService sysParamsService) {

		this.transService = trxService;
		this.transMapper = trxMapper;
		this.transCollateralMapper = transCollateralMapper;
		this.transCollateralService = transCollateralService;
		this.transGuarantorService = transGuarantorService;
		this.transGuarantorMapper = transGuarantorMapper;
		this.dealActionTrans = dealActionTrans;
		this.dlDistRequestService = dlDistRequestService;
		this.excessAppReqService = excessAppReqService;
		this.dealLockService = dealLockService;
		this.autoApprovalService = autoApprovalRuleService;
		this.paymentEffectService = paymentEffectService;
		this.sysParamsService = sysParamsService;
	}

	// getDetail() - It would be used to fetch the details of a single transction
	// record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		dealLockService.releaseAllLocks(EnumDealType.T.getDealTypeSysSeq());
		TransactionModel trxModel = transService.getDetail(id);

		TransactionDetailDto trxDetailDto = ConvertTransactionModelToTransactionDetailDto(trxModel);
		CorrRiskResponse response = new CorrRiskResponse(trxDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	public TransactionDetailDto ConvertTransactionModelToTransactionDetailDto(TransactionModel trxModel) {
		TransactionDetailDto tempModel = transMapper.TransactionModelToTransactionDetailDto(trxModel);

		if (transService.getIsLockExists(trxModel.getSysSeq()) == 1) {

			DealLockDetailDto tempDealLockDetailDto = dealLockService.getDealLockDetailDto(trxModel.getSysSeq());
			tempModel.setIsLock(transService.getIsLockExists(trxModel.getSysSeq()));
			tempModel.setLockBySysSeq(tempDealLockDetailDto.getLockBySysSeq());
			tempModel.setLockByUsername(tempDealLockDetailDto.getLockByUserName());
			tempModel.setLockId(tempDealLockDetailDto.getLockId());
			tempModel.setLockOn(tempDealLockDetailDto.getLockOn());
			tempModel.setIsLockByOtherUser(tempDealLockDetailDto.getIsLockByOtherUser());
			tempModel.setIsLockByMe(tempDealLockDetailDto.getIsLockByMe());
			tempModel.setIsExplicitLock(tempDealLockDetailDto.getIsExplicitLock());
			tempModel.setName(tempDealLockDetailDto.getName());
		}

		tempModel.setDlDistReqCounts(transService.getIsDlDistRequestExists(trxModel.getSysSeq()));

		return tempModel;
	}

	@GetMapping(value = "/{id}/exposure")
	public ResponseEntity<CorrRiskResponse> fetchDealExposures(@PathVariable long id) {

		List<DAALimitExposureDto> dtoExposure = transService.fetchDealExposureConslidated(id);
		CorrRiskResponse response = new CorrRiskResponse(dtoExposure, HttpStatus.OK);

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

		// To disable the paging
		// TODO: ???? Do we need to disable paging in the Transaction (and Other
		// Operations Module)
		pageable = Pageable.unpaged();

		Page<TransactionGridDto> transGrid;
		if (gridRequestObject.getMenuSysSeq() == null) {
			transGrid = transService.getGridLookup(pageable, gridRequestObject.getUserSysSeq(),
					gridRequestObject.getTrxSysSeq());
		} else {
			transGrid = transService.getGrid(pageable, gridRequestObject.getMenuSysSeq(),
					gridRequestObject.getUserSysSeq(), gridRequestObject.getTrxSysSeq());
			if(gridRequestObject.getTrxSysSeq() != null)
			{
				if(transService.getIsLockExists(gridRequestObject.getTrxSysSeq()) == 1)
				{
					dealLockService.releaseAutoLock(gridRequestObject.getTrxSysSeq(), gridRequestObject.getUserSysSeq());
				}
			}
		}

		Page<TransactionGridDto> pagedResponse = new PageImpl<>(
				transGrid.stream().distinct().collect(Collectors.toList()), pageable, transGrid.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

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
// To disable the paging
		// TODO: ???? Do we need to disable paging in the Transaction (and Other
		// Operations Module)
		pageable = Pageable.unpaged();
		// TODO: Do we have to pass folder ID ??
		Page<TransactionGridDto> grid;  
		
		int isDetached = (int) gridRequestObject.getLookupArgs().get("isDetached");
		grid = transService.getParentLookupGrid(pageable,gridRequestObject.getUserSysSeq(),gridRequestObject.getDealSysSeq(),isDetached);
		
		
		Page<TransactionGridDto> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	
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

		pageable = Pageable.unpaged();
		Long leSysSeq;

		if (((gridRequestObject.getLookupArgs().get("leSysSeq").toString()) == null)
				| (gridRequestObject.getLookupArgs().get("leSysSeq").toString().length() == 0))
			leSysSeq = null;
		else
			leSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("leSysSeq").toString());

		Page<TransactionLookupDto> pagedResponse = transService.fillTransactionLookupDto(leSysSeq, pageable);

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	////////////////////////////TRANS LOOKUP BASED ON NATIVE SQL //////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////
	@PostMapping(value = "/validation/lookup")
	public ResponseEntity<CorrRiskResponse> lookupvalidationchecks(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();
		Long leSysSeq;

		if (((gridRequestObject.getLookupArgs().get("leSysSeq").toString()) == null)
				| (gridRequestObject.getLookupArgs().get("leSysSeq").toString().length() == 0))
			leSysSeq = null;
		else
			leSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("leSysSeq").toString());

		List<TransactionLookupValChecksDto> pagedResponse = transService.lookupvalidationchecks(leSysSeq,EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	/////////////////////// end of trans lookup based on native sql ////////////////////////

	
	////////////////////////////TRANS LOOKUP BASED ON NATIVE SQL //////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////
	@PostMapping(value = "/bidlookupvalidationchecks")
	public ResponseEntity<CorrRiskResponse> bidlookupvalidationchecks(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();
		Long leSysSeq;

		if (((gridRequestObject.getLookupArgs().get("leSysSeq").toString()) == null)
				| (gridRequestObject.getLookupArgs().get("leSysSeq").toString().length() == 0))
			leSysSeq = null;
		else
			leSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("leSysSeq").toString());

		List<TransactionBidLookupValChecksDto> pagedResponse = transService.bidlookupvalidationchecks(leSysSeq,EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	/////////////////////// end of trans lookup based on native sql ////////////////////////	
	
	
	@PostMapping(value = "/lookupoperations")
	public ResponseEntity<CorrRiskResponse> getlookupgrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();
		Long leSysSeq;

		if (((gridRequestObject.getLookupArgs().get("leSysSeq").toString()) == null)
				| (gridRequestObject.getLookupArgs().get("leSysSeq").toString().length() == 0))
			leSysSeq = null;
		else
			leSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("leSysSeq").toString());

		Page<TransactionLookupDto> pagedResponse = transService.fillTransactionLookupDto(leSysSeq, pageable);

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/distribution/{id}")
	public ResponseEntity<CorrRiskResponse> getDetailTransactionDistribution(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		TransactionDistributionDto transactionDistributionDto = transService.fillTransactionDistributionDto(id);
		if (transactionDistributionDto.getIsFunded() == 1) {
			transactionDistributionDto.setProdCategory("Unfunded");
		} else if (transactionDistributionDto.getIsFunded() == 2) {
			transactionDistributionDto.setProdCategory("Funded");
			;
		}
		CorrRiskResponse response = new CorrRiskResponse(transactionDistributionDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid TransactionDetailDto model, UriComponentsBuilder ucb) {

		TransactionModel retModel = null;
		TransactionModel modelobj = transMapper.TransactionDetailDtoToTransactionModel(model);

		retModel = transService.add(modelobj);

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
			@RequestBody @Valid TransactionDetailDto model, UriComponentsBuilder ucb) {

		TransactionModel retModel = null;
		TransactionModel modelobj = transMapper.TransactionDetailDtoToTransactionModel(model);

		System.out.print("Inside Transaction Controller - Update");

		retModel = transService.update(modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single transaction
	// record
	@GetMapping(value = "/cpviewmore/{id}/{branchid}")
	public ResponseEntity<CorrRiskResponse> getCPViewMoreDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @PathVariable long branchid) {

		CPViewMoreDetailDto trxCPViewMoreDetailDto = transService.getCPViewMoreDetail(id, branchid);

		CorrRiskResponse response = new CorrRiskResponse(trxCPViewMoreDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int versionNo) {
		dealLockService.releaseAllLocks(EnumDealType.T.getDealTypeSysSeq());
		transService.delete(id, versionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	private String getFieldByModelName(String fieldobj) {

		String FieldCheck = fieldobj;

		// TODO: More to be added because Transaction's Grid has other <Name> fields
		// from
		// other parent objects
		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

	/*
	 * Trans Collateral Work
	 */

	/*
	 * In practice, there shouldn't be any GetAllCollateral API because collaterals
	 * are always fetched on a per Transaction basis.
	 * 
	 * 
	 * @GetMapping(value = "/collateral") public ResponseEntity<CorrRiskResponse>
	 * getAllCollateral() {
	 * 
	 * Iterable<TransCollateralModel> TransCollateralModel =
	 * transCollateralService.getAll(); List<TransCollateralDetailDto> dtoList =
	 * transCollateralMapper
	 * .transCollateralModelsToTransCollateralDtos(TransCollateralModel);
	 * 
	 * CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
	 * 
	 * return ResponseEntity.ok(response); }
	 */

	@GetMapping(value = "/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> getCollateralList(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {

		List<TransCollateralModel> TransCollateralModel = transCollateralService.getGrid(transId);
		List<TransCollateralDetailDto> dtoList = transCollateralMapper
				.TransCltrlModelsToTransCltrlDetailDtos(TransCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{transId}/collateral/grid")
	public ResponseEntity<CorrRiskResponse> getCollateralGrid(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {

		List<TransCollateralModel> TransCollateralModel = transCollateralService.getGrid(transId);
		List<TransCollateralDetailDto> dtoList = transCollateralMapper
				.TransCltrlModelsToTransCltrlDetailDtos(TransCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{transId}/collateral/{id}")
	public ResponseEntity<CorrRiskResponse> getCollateralDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id) {

		TransCollateralModel transCollateralModel = transCollateralService.getDetail(transId, id);
		TransCollateralDetailDto transCollateralDto = transCollateralMapper
				.TransCltrlModelToTransCltrlDetailDto(transCollateralModel);

		CorrRiskResponse response = new CorrRiskResponse(transCollateralDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> addTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransCollateralDetailDto model, UriComponentsBuilder ucb,
			@RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {
		System.out.println(sysSeq + "yuuuuuuuuu");
		TransCollateralModel modelobj = transCollateralMapper.TransCltrlDetailDtoToTransCltrlModel(model);
		TransCollateralModel retModel = transCollateralService.add(transId, modelobj, versionNo, sysSeq, type);

//		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
//				HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
				HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{transId}/collateral")
	public ResponseEntity<CorrRiskResponse> updateTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransCollateralDetailDto model, UriComponentsBuilder ucb,
			@RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransCollateralModel retModel = null;
		TransCollateralModel modelobj = transCollateralMapper.TransCltrlDetailDtoToTransCltrlModel(model);

		retModel = transCollateralService.update(transId, modelobj.getTrxCollSysSeq(), modelobj, versionNo, sysSeq,
				type);

//		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
//				HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getCltrlSysSeq(),
				HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/{sysSeq}/updatevaliditydate")
	public ResponseEntity<CorrRiskResponse> updateValidityOfApproval(@RequestHeader("locale") Locale locale,
			@PathVariable long sysSeq, @RequestBody @Valid ValidityOfApprovalDataDto approvalData,
			UriComponentsBuilder ucb) {

		transService.updateValidityDate(sysSeq, approvalData);

		String message = messageSource.getMessage("Object.tskValiditydate", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));

	}

	@PutMapping("/{transId}/updateValueDate")
	public ResponseEntity<CorrRiskResponse> updateValueDate(@RequestHeader("locale") Locale locale,
			@PathVariable long transId,  UriComponentsBuilder ucb,
			@RequestParam("valueDate") Date valueDate)
	{
		transService.updateValueDate(transId, valueDate);

		String message = messageSource.getMessage("Object.tskAddValueDate", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));
	}
	
	
	@DeleteMapping("/{transId}/collateral/{id}/delete")
	public ResponseEntity<CorrRiskResponse> deleteTransCollateral(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id, @RequestParam("versionNo") int pviversionNo,
			@RequestParam("type") String type) {

		transCollateralService.delete(transId, id, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));
	}

	/*
	 * TODO: NO NEED FOR THE REVERT CHANGES METHODS HERE. These would be removed in
	 * the near future
	 * 
	 * @PutMapping("/{transId}/collateral/{id}/verify") public
	 * ResponseEntity<CorrRiskResponse>
	 * verifyTransCollateral(@RequestHeader("locale") Locale locale, @PathVariable
	 * long transId,@RequestBody @Valid UpdateRequest pUpdateRequest,
	 * UriComponentsBuilder ucb) {
	 * 
	 * Long sysSeq =
	 * transCollateralService.verifyWithRevertChangesConsideration(transId,
	 * pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());
	 * 
	 * CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK);
	 * return ResponseEntity.ok(response); }
	 * 
	 * 
	 * @PutMapping("/{transId}/collateral/{id}/revert") public
	 * ResponseEntity<CorrRiskResponse>
	 * revertChangesTransCollateral(@RequestHeader("locale") Locale
	 * locale, @PathVariable long transId,@RequestBody @Valid UpdateRequest
	 * pUpdateRequest, UriComponentsBuilder ucb) {
	 * 
	 * Long sysSeq =
	 * transCollateralService.revertChanges(transId,pUpdateRequest.getSysSeq(),
	 * pUpdateRequest.getVersionNo());
	 * 
	 * CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK);
	 * return ResponseEntity.ok(response); }
	 * 
	 */

	/* ========================================= */

	/*
	 * Trans Guarantor
	 */

	@GetMapping(value = "/{transId}/guarantor/{id}")
	public ResponseEntity<CorrRiskResponse> getGuarantorDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id) {

		TransGuarantorModel transGuarantorModel = transGuarantorService.getDetail(transId, id);
		TransGuarantorDetailDto transGuarantorDto = transGuarantorMapper
				.TransGuarModelToTransGuarDetailDto(transGuarantorModel);

		CorrRiskResponse response = new CorrRiskResponse(transGuarantorDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("/{transId}/guarantor")
	public ResponseEntity<CorrRiskResponse> addTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransGuarantorDetailDto model, UriComponentsBuilder ucb,
			@RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransGuarantorModel modelobj = transGuarantorMapper.TransGuarDetailDtoToTransGuarModel(model);
		if (modelobj.getGuarIcr().getSysSeq() == null)
			modelobj.setGuarIcr(null);
		if (modelobj.getGuarIcr2().getSysSeq() == null)
			modelobj.setGuarIcr2(null);
		if (modelobj.getGuarParentCounterParty().getSysSeq() == 0)
			modelobj.setGuarParentCounterParty(null);

		TransGuarantorModel retModel = transGuarantorService.add(transId, modelobj, versionNo, sysSeq, type);

//		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxGuarSysSeq(),
//				HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxGuarSysSeq(),
				HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{transId}/guarantor")
	public ResponseEntity<CorrRiskResponse> updateTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @RequestBody @Valid TransGuarantorDetailDto model, UriComponentsBuilder ucb,
			@RequestParam("versionNo") int versionNo, @RequestParam("sysSeq") long sysSeq,
			@RequestParam("type") String type) {

		TransGuarantorModel retModel = null;

		TransGuarantorModel modelobj = transGuarantorMapper.TransGuarDetailDtoToTransGuarModel(model);
		System.out.println(
				modelobj.getCounterPartyCustGroup().getSysSeq() + "Testtttttttttttt" + modelobj.getCpCustGrpSysSeq());
		retModel = transGuarantorService.update(transId, modelobj.getTrxGuarSysSeq(), modelobj, versionNo, sysSeq,
				type);

//		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxGuarSysSeq(),
//				HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getTrxGuarSysSeq(),
				HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{transId}/guarantor/{id}")
	public ResponseEntity<CorrRiskResponse> deleteTransGuarantor(@RequestHeader("locale") Locale locale,
			@PathVariable long transId, @PathVariable long id, @RequestParam("versionNo") int versionNo,
			@RequestParam("sysSeq") long sysSeq, @RequestParam("type") String type) {
		System.out.println(transId + "======>>>>>");
		transGuarantorService.delete(transId, versionNo, sysSeq, type);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// =======================================================

	@GetMapping(value = "/{transId}/fetchamountsforvalidations")
	public ResponseEntity<CorrRiskResponse> getCollateralandGuarantorAmountSum(@RequestHeader("locale") Locale locale,
			@PathVariable long transId) {
		return ResponseEntity.ok(new CorrRiskResponse(transService.CollateralandGuarantorAmountSum(transId, null, null),
				HttpStatus.OK, "Amount Recieved Successfully"));
	}

	// ----------------- test---------------------------------

	@GetMapping(value = "/{id}/lac")
	public ResponseEntity<CorrRiskResponse> getTransLAC(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		List<TransLACDto> lacDtos = transService.getTransLAC(id);

		CorrRiskResponse response = new CorrRiskResponse(lacDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/commitedrestrictions/{leSysSeq}")
	public ResponseEntity<CorrRiskResponse> getDealLimitCommentRestriction(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @PathVariable long leSysSeq) {

		List<DealAllCommentRestrictionDto> commentRestrictionDtos = transService.getDealLimitCommentRestriction(id,
				leSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(commentRestrictionDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/lacglobalposition")
	public ResponseEntity<CorrRiskResponse> getLimitGlobalPosition(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		List<DealLimitGlobalPositionDto> dealLimitGlobalPositionDtos = transService.getLimitGlobalPosition(id);

		CorrRiskResponse response = new CorrRiskResponse(dealLimitGlobalPositionDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/limitcheck")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		LimitCheckWindowDto limitCheckWindowDto = transService.getLimitCheck(id, null, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/appviolations/{dealViolationSysSeq}")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@PathVariable Long dealViolationSysSeq) {

		LimitCheckWindowDto limitCheckWindowDto = transService.getLimitCheck(id, dealViolationSysSeq, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

//	@PostMapping("/submit")
//	public ResponseEntity<CorrRiskResponse> submit(@RequestHeader("locale") Locale locale,
//			@RequestBody @Valid TransactionDetailDto model, UriComponentsBuilder ucb) {
//
//		TransactionModel retModel = null;
//		TransactionModel modelobj = transMapper.TransactionDetailDtoToTransactionModel(model);
//
//		retModel = transService.submit(modelobj);
//
//		CorrRiskResponse response;
//		if (retModel == null) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskSubmit", null, locale);
//			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}

	@PostMapping("/submit")
	public ResponseEntity<CorrRiskResponse> submit(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean bSuccess = false;
		boolean bAutoApprovalSuccess = false;
		long recId;
		int isBidDeal;
		int dealTypeSysSeq = ConstDealType.T; // always T for Transaction

		CorrRiskResponse response;
		DAAdealRequestModel model = null;

		recId = daaDealRequestModel.getLongData().get("sysSeq");
		isBidDeal = daaDealRequestModel.getIntData().get("isBidDeal");

		// Never execute STP / Auto Approval for a Bid deal.
		if (isBidDeal == 0) {
			TransactionModel trxModel = transService.getDetail2(recId);

			bAutoApprovalSuccess = autoApprovalService.executeAutoApprovalWorkflow(dealTypeSysSeq, daaDealRequestModel,
					trxModel);
		}

		// The Submit action should be called in either of the two scenarios
		// 1) If it is a Bid deal (because STP / Auto Approval would never get executed
		// on a bid deal)
		// 2) If it is not a Bid deal and the Auto Approval / STP could not get through.
		if (isBidDeal == 1 || !bAutoApprovalSuccess) {
			model = transService.submit(recId,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		}

		String message = null;

		if (!bAutoApprovalSuccess) {
			message = messageSource.getMessage("Object.tskSubmit", null, locale);
		} else // if (bAutoApprovalSuccess)
		{
			message = messageSource.getMessage("Object.tskSubmitAndApprove", null, locale);
		}

		response = new CorrRiskResponse(bSuccess, HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);

	}

	@PostMapping("/resubmit")
	public ResponseEntity<CorrRiskResponse> resubmit(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		// TransactionModel modelobj =
		// transMapper.TransactionDetailDtoToTransactionModel(model);
		System.out.println("inside transaction controller");
//		retModel = dealActionTrans.submit(transModel.getLongData().get("sysSeq"), EnumDealType.T,
//				transModel.getLongData().get("leSysSeq"), transModel.getIntData().get("versionNo"),
//				transModel.getLongData().get("secStatus"), EnmSysStatus.Resubmitted.getStatusId());
//		System.out.println("after submit");
		DAAdealRequestModel model = transService.submit(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskReSubmitted", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/decline")
	public ResponseEntity<CorrRiskResponse> decline(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.decline(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message;
			if (daaDealRequestModel.getLongData().get("secStatus") == EnmSysStatus.First_Decline.getStatusId())
				message = messageSource.getMessage("Object.tskDecline", null, locale);
			else
				message = messageSource.getMessage("Object.tskfrstDecline", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/decline/{violationSysSeq}")
	public ResponseEntity<CorrRiskResponse> decline(@RequestHeader("locale") Locale locale,
			@PathVariable long violationSysSeq,@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.declineAndDeleteViolation(daaDealRequestModel, violationSysSeq);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message;
			if (daaDealRequestModel.getLongData().get("secStatus") == EnmSysStatus.First_Decline.getStatusId())
				message = messageSource.getMessage("Object.tskDecline", null, locale);
			else
				message = messageSource.getMessage("Object.tskfrstDecline", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}
	
	
	@PostMapping("/rebound")
	public ResponseEntity<CorrRiskResponse> rebound(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;
		
		DAAdealRequestModel model = transService.rebound(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRebound", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/unbound")
	public ResponseEntity<CorrRiskResponse> unbound(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;
		DAAdealRequestModel model = transService.unbound(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskUnbounded", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/rollback")
	public ResponseEntity<CorrRiskResponse> rollback(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		System.out.println("inside transaction controller");

		DAAdealRequestModel model = transService.rollback(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRollback", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}
	
	@PostMapping("/unboundwithunreserve")
	public ResponseEntity<CorrRiskResponse> unboundwithunreserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.unboundWithUnReserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskUnboundWithUnReserve", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/approve")
	public ResponseEntity<CorrRiskResponse> approve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;
		if (daaDealRequestModel.getOverrideInfoDto() != null) {
			System.out.println("TRANSMODEL " + daaDealRequestModel.getOverrideInfoDto().getOverride());
		}
		DAAdealRequestModel model = transService.approve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response = null;

		if (model.getLimitCheckWindowDto() != null) {
			System.out.println("LV-APPROVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (!model.getAppResrvDtos().isEmpty()) {
			System.out.println("LV-APPROVE Controller");
			String message = messageSource.getMessage("res.reservationFound", null, locale);
			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
				String message;
				if (daaDealRequestModel.getLongData().get("secStatus") == EnmSysStatus.First_Approve.getStatusId())
					message = messageSource.getMessage("Object.tskApproved", null, locale);
				else				
					message = messageSource.getMessage("Object.tskFirstApproved", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel.getLongData().get("sysSeq"), HttpStatus.CREATED, message, false);
				
		}
		return ResponseEntity.ok(response);
	
	}

	@PostMapping("/pullback")
	public ResponseEntity<CorrRiskResponse> pullback(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.pullback(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskPulledBack", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel.getLongData().get("sysSeq"), HttpStatus.CREATED, message, false);
		}
		return ResponseEntity.ok(response);

	}

	@PostMapping("/book")
	public ResponseEntity<CorrRiskResponse> book(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.book(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskBooked", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel.getLongData().get("sysSeq"), HttpStatus.CREATED, message, false);
		}
		return ResponseEntity.ok(response);

	}

	@PostMapping("/cancel")
	public ResponseEntity<CorrRiskResponse> cancel(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.cancel(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel,false/* pvbIsCallFromBatch */); 
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskCancel", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/reserve")
	public ResponseEntity<CorrRiskResponse> reserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		// TransactionModel modelobj =
		// transMapper.TransactionDetailDtoToTransactionModel(model);
		System.out.println("inside transaction controller");
//		retModel = dealActionTrans.submit(transModel.getLongData().get("sysSeq"),
//				EnumDealType.T , transModel.getLongData().get("leSysSeq"),
//				transModel.getIntData().get("versionNo"),transModel.getLongData().get("secStatus"),EnmSysStatus.Cancelled.getStatusId());
//		System.out.println("after submit");
		DAAdealRequestModel model = transService.reserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;

		if (model == null) {
			retModel = false;
		} else if (model.getLimitCheckWindowDto() != null) {
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

//		if (!model.getAppResrvDtos().isEmpty()) {
//			String message = messageSource.getMessage("res.reservationFound", null, locale);
//			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
//			return ResponseEntity.ok(response);
//		}

		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskReserveTransaction", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/unreserve")
	public ResponseEntity<CorrRiskResponse> unReserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.unReserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskUnReserveTransaction", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/matured")
	public ResponseEntity<CorrRiskResponse> paid(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel, UriComponentsBuilder ucb) {

		boolean retModel = true;
		transService.paid(transModel);
		
		TransactionOptimizedDetailDto objTransDto = transService.getTransOptimizedDetail(transModel.getLongData().get("sysSeq"));
		if(objTransDto == null || objTransDto.getVersionNo() != transModel.getIntData().get("versionNo"))
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		
		transModel.getIntData().put("CallFromMature", 1);// when call matured at FE
		
		
		EnmPrivType enmPrivType =    paymentEffectService.paid(objTransDto.getSysSeq(),EnumDealType.T,objTransDto.getLeSysSeq(),objTransDto.getVersionNo(),false/*pvbIsCallFromBatch*/);
		
		String message = messageSource.getMessage("Object.tskPaid", null, locale);
		if(enmPrivType.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID())
		{
			message = messageSource.getMessage("payment.VerifyPayment", null, locale);
		}
			
		/// Release DlDistRequest //////////////
		this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(transModel.getLongData().get("sysSeq"));

		CorrRiskResponse response;
		
		response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/reboundwithreserve")
	public ResponseEntity<CorrRiskResponse> reboundWithReserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel model = transService.reboundWithReserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;

		if (model == null) {
			retModel = false;
		} else if (model.getLimitCheckWindowDto() != null) {
			System.out.println("LV-RESERVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
			throw new CorrCustomException("limitsarealreadyReserved", null);

		} else {
			String message = messageSource.getMessage("Object.tskReboundWithReserve", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	/////////////////// Excess Approval
	/////////////////// Request///////////////////////////////////////
	// Excess Approval Pullback Request
	@PostMapping("/pullbackexcessapproval")
	public ResponseEntity<CorrRiskResponse> pullbackExcessApproval(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {

		excessAppReqService.PullbackExcessApproval(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskExcessApprPulledBack", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// Excess Approval Decline Request
	@PostMapping("/declineexcessapproval")
	public ResponseEntity<CorrRiskResponse> declineExcessApproval(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {

		excessAppReqService.DeclineExcessApproval(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskExcessApprDecline", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// Excess Approval Decline Request
	@PostMapping("/approveexcessrequest")
	public ResponseEntity<CorrRiskResponse> ApproveExcessApproval(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {
		System.out.println(">>>>>>>>>>>>>>In controller");
		excessAppReqService.ApproveExcessApproval(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskExcessApprApprove", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
	/////////////////// DEAL DISTRIBUTION
	/////////////////// REQUEST/////////////////////////////////////

	// Distribution Pullback Deal Distribution Request
	@PostMapping("/pullbackdealdistrequest")
	public ResponseEntity<CorrRiskResponse> pullbackDealDistRequest(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {

		dlDistRequestService.PullbackDealDistRequest(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskDistRequestPulledBack", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// Distribution Release Deal Distribution Request
	@PostMapping("/releasedealdistrequest")
	public ResponseEntity<CorrRiskResponse> releaseDealDistRequest(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {

		dlDistRequestService.ReleaseDealDistRequest(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskDistRequestRelease", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	// Distribution Reject Deal Distribution Request
	@PostMapping("/rejectdealdistrequest")
	public ResponseEntity<CorrRiskResponse> rejectDealDistRequest(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel) {

		dlDistRequestService.RejectDealDistRequest(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskDistRequestReject", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	@GetMapping("/bidsummary/{id}")
	public ResponseEntity<CorrRiskResponse> getBidSummary(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		TransactionBidLookupDto transactionBidLookupDto = transService.getTransBidLookupDto(id);

		CorrRiskResponse response = new CorrRiskResponse(transactionBidLookupDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	///// deal Permit///////////////////////////////
	@PostMapping("/permit")
	public ResponseEntity<CorrRiskResponse> dealPermit(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		DAAdealRequestModel model = transService.dealPermitted(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		String message = messageSource.getMessage("Object.tskPermitted", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	// deal Decline from awaiting permission
	@PostMapping("/dealdecline")
	public ResponseEntity<CorrRiskResponse> dealDecline(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {

		DAAdealRequestModel model = transService.dealDecline(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.T,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
		CorrRiskResponse response;
		String message = messageSource.getMessage("Object.tskDeclined", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	/////////////// Locking Mechanism///////////////////////////
	// unlock manual deal lock
	@PostMapping("/releaselock")
	public ResponseEntity<CorrRiskResponse> releaseDealLock(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel transModel, UriComponentsBuilder ucb) {

		dealLockService.releaseLock(transModel, EnumDealType.T);
		String message = messageSource.getMessage("Object.tskUnlock", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));

	}

	@GetMapping("/approvaldetail")
	ResponseEntity<CorrRiskResponse> approvalDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		ApprovalDetailDto approvalDetailDto = transService.getApprovalDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(approvalDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/childcountdetails")
	public ResponseEntity<CorrRiskResponse> getDetailScreenCountsTrx(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		DetailScreenCountsDto detailScreenCountsDto = transService.getDetailScreenCountsTrx(id);

		CorrRiskResponse response = new CorrRiskResponse(detailScreenCountsDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{dealSysSeq}/reservations/{leSysSeq}")
	public ResponseEntity<CorrRiskResponse> getApplicableReservations(@RequestHeader("locale") Locale locale,
			@PathVariable long dealSysSeq, @PathVariable long leSysSeq) {
		List<AppResrvDtoInterface> resrv = transService.getApplicableReservations(dealSysSeq, leSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(resrv, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
}
