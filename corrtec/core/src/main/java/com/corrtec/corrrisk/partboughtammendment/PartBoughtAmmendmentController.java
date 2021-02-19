package com.corrtec.corrrisk.partboughtammendment;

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
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.common.ValidityOfApprovalDataDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestService;
import com.corrtec.corrrisk.common.deallock.DealLockDetailDto;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.common.excessapprovalrequest.ExcessApprovalRequestService;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
//import com.corrtec.corrrisk.dealaction.PartBoughtAmmendment.DealActionPartBoughtAmmendment;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.partbought.EffectCompareDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionBidLookupDto;
import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionDistributionDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
//import com.corrtec.corrrisk.PartBoughtAmmendment.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentDetailGridDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;

/**
 * @author abdul hadi
 *
 */
@RestController
@RequestMapping("/partboughtammendment")
public class PartBoughtAmmendmentController {

	@Autowired
	private MessageSource messageSource;
	private PaymentEffectService paymentEffectService; //
	private PartBoughtAmmendmentService PartBoughtAmmendmentService; //
	private PartBoughtAmmendmentMapper partBoughtAmmendmentMapper; //
//	private DealActionPartBoughtAmmendment dealActionPartBoughtAmmendment; //
	private DlDistRequestService dlDistRequestService; //
	private ExcessApprovalRequestService excessAppReqService; //
	private DealLockService dealLockService; //
	
	private AutoApprovalRuleService autoApprovalService; //
	private SysParamsService sysParamsService;
	
	@Autowired
	public PartBoughtAmmendmentController(
			PartBoughtAmmendmentService PartBoughtAmmendmentService, 
			PartBoughtAmmendmentMapper partBoughtAmmendmentMapper,
			/*DealActionPartBoughtAmmendment dealActionPartBoughtAmmendment,*/
			DlDistRequestService dlDistRequestService,
			ExcessApprovalRequestService excessAppReqService, 
			AutoApprovalRuleService autoApprovalService, 
			PaymentEffectService paymentEffectService, 
			DealLockService dlLockService,SysParamsService sysParamsService) {

		this.partBoughtAmmendmentMapper = partBoughtAmmendmentMapper;
		this.PartBoughtAmmendmentService = PartBoughtAmmendmentService;
//		this.dealActionPartBoughtAmmendment = dealActionPartBoughtAmmendment;
		this.dlDistRequestService= dlDistRequestService;
		this.excessAppReqService = excessAppReqService;
		this.autoApprovalService = autoApprovalService;
		this.paymentEffectService = paymentEffectService;
		this.dealLockService = dlLockService;
		this.sysParamsService = sysParamsService;
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		dealLockService.releaseAllLocks(EnumDealType.PBA.getDealTypeSysSeq());

		PartBoughtAmmendmentModel model = PartBoughtAmmendmentService.getDetail(id);

		PartBoughtAmmendmentDetailDto Dto = partBoughtAmmendmentMapper.partBoughtAmmendmentModelToPartBoughtAmmendmentDetailDto(model);

		CorrRiskResponse response = new CorrRiskResponse(Dto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
//
// 	//This will fill Deal Locked Data into Dto
//	public PartBoughtAmmendmentDetailDto ConvertPartBoughtAmmendmentModelToPartBoughtAmmendmentDetailDto(PartBoughtAmmendmentModel trxPbModel) {
//	
//		PartBoughtAmmendmentDetailDto tempModel = PartBoughtAmmendmentMapper.PartBoughtAmmendmentModelToPartBoughtAmmendmentDetailDto(trxPbModel);
//		
//		
//		if (PartBoughtAmmendmentService.getIsLockExists(trxPbModel.getSysSeq())==1) {
//			
//			DealLockDetailDto tempDealLockDetailDto=  dealLockService.getDealLockDetailDto(trxPbModel.getSysSeq());
//			tempModel.setIsLock(PartBoughtAmmendmentService.getIsLockExists(trxPbModel.getSysSeq()));
//			tempModel.setLockBySysSeq( tempDealLockDetailDto.getLockBySysSeq());
//			tempModel.setLockByUsername(tempDealLockDetailDto.getLockByUserName());
//			tempModel.setLockId( tempDealLockDetailDto.getLockId());
//			tempModel.setLockOn( tempDealLockDetailDto.getLockOn());
//			tempModel.setIsExplicitLock(tempDealLockDetailDto.getIsExplicitLock());
//			tempModel.setIsLockByMe(tempDealLockDetailDto.getIsLockByMe());
//			tempModel.setIsLockByOtherUser(tempDealLockDetailDto.getIsLockByOtherUser());
//			tempModel.setName(tempDealLockDetailDto.getName());
//		}
//		tempModel.setDlDistReqCounts(PartBoughtAmmendmentService.getIsDlDistRequestExists(trxPbModel.getSysSeq()));
//		
//		
//		return tempModel;
//	}
//
//	@GetMapping(value = "/{id}/exposure")
//	public ResponseEntity<CorrRiskResponse> fetchDealExposures(@PathVariable long id) {
//
//		List<DAALimitExposureDto> dtoExposure = PartBoughtAmmendmentService.fetchDealExposureConslidated(id);
//		CorrRiskResponse response = new CorrRiskResponse(dtoExposure, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//	}
//
	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getPbAmendDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {

		List<TransactionAmendmentDetailGridDto> pbAmendDetailGrid = PartBoughtAmmendmentService.getPbAmendDetailGrid(id).stream().distinct()
				.collect(Collectors.toList());
		CorrRiskResponse response = new CorrRiskResponse(pbAmendDetailGrid, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
    ///////////////////AMEND COMPARE		
		@GetMapping(value = "/{id}/amendCompare")
		public ResponseEntity<CorrRiskResponse> getAmendCompare(@RequestHeader("locale") Locale locale, @PathVariable long id) {

			List<EffectCompareDto> effectCompareDtos = PartBoughtAmmendmentService.getAmendCompare(id);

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
// To disable the paging
		// TODO: ???? Do we need to disable paging in the Transaction (and Other
		// Operations Module)
		pageable = Pageable.unpaged();
		// TODO: Do we have to pass folder ID ??
		Page<PartBoghtAmmendmentGridDto> grid = null;  
		
		if(gridRequestObject.getMenuSysSeq() == null)
		{
//			grid = PartBoughtAmmendmentService.getGridLookup(pageable,gridRequestObject.getUserSysSeq(),gridRequestObject.getDealSysSeq());
		}else {
			grid = PartBoughtAmmendmentService.getGrid(pageable, gridRequestObject.getMenuSysSeq(),gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
			if(gridRequestObject.getTrxSysSeq() != null)
			{
//				if(PartBoughtAmmendmentService.getIsLockExists(gridRequestObject.getDealSysSeq()) == 1)
//				{
//					dealLockService.releaseAutoLock(gridRequestObject.getDealSysSeq(), gridRequestObject.getUserSysSeq());
//				}
			}
		}
		
		Page<PartBoghtAmmendmentGridDto> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
	@PostMapping(value = "/partboughts/grid")
	public ResponseEntity<CorrRiskResponse> getParentGrid(@RequestHeader("locale") Locale locale,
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
		Page<PartBoghtAmmendmentGridDto> grid = null;  
		
		if(gridRequestObject.getMenuSysSeq() == null)
		{
//			grid = PartBoughtAmmendmentService.getGridLookup(pageable,gridRequestObject.getUserSysSeq(),gridRequestObject.getDealSysSeq());
		}else {
			grid = PartBoughtAmmendmentService.getParentGrid(pageable, gridRequestObject.getMenuSysSeq(),gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
			if(gridRequestObject.getTrxSysSeq() != null)
			{
//				if(PartBoughtAmmendmentService.getIsLockExists(gridRequestObject.getDealSysSeq()) == 1)
//				{
//					dealLockService.releaseAutoLock(gridRequestObject.getDealSysSeq(), gridRequestObject.getUserSysSeq());
//				}
			}
		}
		
		Page<PartBoghtAmmendmentGridDto> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
//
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
		Page<DealLookupGrid> grid;  
		
		int isDetached = (int) gridRequestObject.getLookupArgs().get("isDetached");
		long parentSysSeq = ((Number) gridRequestObject.getLookupArgs().get("parentSysSeq")).longValue();
		grid = PartBoughtAmmendmentService.getParentLookupGrid(pageable,parentSysSeq,gridRequestObject.getDealSysSeq(),isDetached);
		
		
		Page<DealLookupGrid> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
//
//	@PostMapping(value = "/lookup")
//	public ResponseEntity<CorrRiskResponse> getlookup(@RequestHeader("locale") Locale locale,
//			@RequestBody GridRequestObject gridRequestObject) {
//		Pageable pageable;
//		if (gridRequestObject.getSort() != null)
//			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
//					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
//							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
//		else
//			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());
//
//		pageable = Pageable.unpaged();
//		Long leSysSeq;
//
//		if (((gridRequestObject.getLookupArgs().get("leSysSeq").toString()) == null)
//				| (gridRequestObject.getLookupArgs().get("leSysSeq").toString().length() == 0))
//			leSysSeq = null;
//		else
//			leSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("leSysSeq").toString());
//
//		Page<PartBoughtAmmendmentLookupDto> pagedResponse = PartBoughtAmmendmentService.fillPartBoughtAmmendmentLookupDto(leSysSeq, pageable);
//
//		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//
//	}
//
//	@GetMapping(value = "/distribution/{id}")
//	public ResponseEntity<CorrRiskResponse> getDetailPartBoughtAmmendmentDistribution(@RequestHeader("locale") Locale locale,
//			@PathVariable long id) {
//
//		PartBoughtAmmendmentDistributionDto PartBoughtAmmendmentDistributionDto = PartBoughtAmmendmentService.fillPartBoughtAmmendmentDistributionDto(id);
////		if(transactionDistributionDto.getIsFunded() == 1)
////		{
////			transactionDistributionDto.setProdCategory("Unfunded");
////		}
////		else if (transactionDistributionDto.getIsFunded() == 2)
////		{
////			transactionDistributionDto.setProdCategory("Funded");;
////		}
//		CorrRiskResponse response = new CorrRiskResponse(PartBoughtAmmendmentDistributionDto, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
//
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PartBoughtAmmendmentDetailDto model, UriComponentsBuilder ucb) {

		PartBoughtAmmendmentModel modelobj = null;
//		System.out.println("model value of pb sysseq : " + model.getParentPbSysSeq());
		modelobj = partBoughtAmmendmentMapper.partBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//		System.out.println("model value of pb sysseq : " + modelobj.getParentPbSysSeq());
		
		modelobj = PartBoughtAmmendmentService.add(modelobj);
		

		CorrRiskResponse response;
		if (modelobj == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(modelobj.getSysSeq(), HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);
	}
//
	@PutMapping("")

	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PartBoughtAmmendmentDetailDto model, UriComponentsBuilder ucb) {

		PartBoughtAmmendmentModel modelobj = null;
		modelobj = partBoughtAmmendmentMapper.partBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);

		modelobj = PartBoughtAmmendmentService.update(modelobj);

		CorrRiskResponse response;
		if (modelobj == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(modelobj.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}
	
	@GetMapping(value = "/{id}/childcountdetails")
	public ResponseEntity<CorrRiskResponse> getDetailScreenCountsTrxPb(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		DetailScreenCountsDto detailScreenCountsDto = PartBoughtAmmendmentService.getDetailScreenCountsTrxPbAmd(id);

		CorrRiskResponse response = new CorrRiskResponse(detailScreenCountsDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
//
//	@GetMapping(value = "/cpviewmore/{id}/{branchid}")
//	public ResponseEntity<CorrRiskResponse> getCPViewMoreDetail(@RequestHeader("locale") Locale locale,
//			@PathVariable long id, @PathVariable long branchid) {
//
//		CPViewMoreDetailDto trxCPViewMoreDetailDto = PartBoughtAmmendmentService.getCPViewMoreDetail(id, branchid);
//
//		CorrRiskResponse response = new CorrRiskResponse(trxCPViewMoreDetailDto, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//
//	}
//
	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int versionNo) {
		dealLockService.releaseAllLocks(EnumDealType.PBA.getDealTypeSysSeq());
		PartBoughtAmmendmentService.delete(id, versionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
//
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
//
//	@GetMapping(value = "/{id}/lac")
//	public ResponseEntity<CorrRiskResponse> getPartBoughtAmmendmentLAC(@PathVariable long id) {
//
//		List<TransLACDto> lacDtos = PartBoughtAmmendmentService.getTransLAC(id);
//
//		CorrRiskResponse response = new CorrRiskResponse(lacDtos, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	//@GetMapping(value = "/{id}/commitedrestrictions")
//	@GetMapping(value = "/{id}/commitedrestrictions/{leSysSeq}")
//	public ResponseEntity<CorrRiskResponse> getDealLimitCommentRestriction(@RequestHeader("locale") Locale locale, @PathVariable long id, @PathVariable long leSysSeq) {
//
//		List<DealAllCommentRestrictionDto> commentRestrictionDtos = PartBoughtAmmendmentService.getDealLimitCommentRestriction(id,leSysSeq);
//
//		CorrRiskResponse response = new CorrRiskResponse(commentRestrictionDtos, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
//	
//	@GetMapping(value = "/{id}/lacglobalposition")
//	public ResponseEntity<CorrRiskResponse> getLimitGlobalPosition(@RequestHeader("locale") Locale locale, @PathVariable long id) {
//
//		List<DealLimitGlobalPositionDto> dealLimitGlobalPositionDtos = PartBoughtAmmendmentService.getLimitGlobalPosition(id);
//
//		CorrRiskResponse response = new CorrRiskResponse(dealLimitGlobalPositionDtos, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}	
//
//	@GetMapping(value = "/{id}/limitcheck")
//	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale,
//			@PathVariable long id) {
//
//		LimitCheckWindowDto limitCheckWindowDto = PartBoughtAmmendmentService.getLimitCheck(id, null, false);
//
//		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
//	
//	@GetMapping(value = "/{id}/appviolations/{dealViolationSysSeq}")
//	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale,
//			@PathVariable long id, @PathVariable Long dealViolationSysSeq) {
//
//		LimitCheckWindowDto limitCheckWindowDto = PartBoughtAmmendmentService.getLimitCheck(id, dealViolationSysSeq, false);
//
//		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}
//
//
////	@PostMapping("/submit")
////	public ResponseEntity<CorrRiskResponse> submit(@RequestHeader("locale") Locale locale,
////			@RequestBody @Valid PartBoughtAmmendmentDetailDto model, UriComponentsBuilder ucb) {
////
////		PartBoughtAmmendmentModel retModel = null;
////		PartBoughtAmmendmentModel modelobj = PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
////
////		retModel = PartBoughtAmmendmentService.submit(modelobj);
////
////		CorrRiskResponse response;
////		if (retModel == null) {
////			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
////		} else {
////			String message = messageSource.getMessage("Object.tskSubmit", null, locale);
////			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
////		}
////
////		return ResponseEntity.ok(response);
////
////	}
//
//	@PostMapping("/submit")
//	public ResponseEntity<CorrRiskResponse> submit(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//	
//		boolean bSuccess = false;
//		boolean bAutoApprovalSuccess = false;
//		long recId;
//		int isBidDeal;
//		int dealTypeSysSeq = ConstDealType.PB; //always PB for Participation Bought
//		Long bidTrxSysSeq = null;
//		
//		CorrRiskResponse response;
//		DAAdealRequestModel model = null;
//		
//		recId = daaDealRequestModel.getLongData().get("sysSeq");
//		bidTrxSysSeq = daaDealRequestModel.getLongData().get("bidTrxSysSeq");
//		
//		isBidDeal = daaDealRequestModel.getIntData().get("isBidDeal");
//		
//		// Execute STP workflow for normal Transaction (which is NOT a bid deal) and a Credit deal as well
//		// For credit deals, almost all STP steps are skipped except the Status change and Detached workflow
//		if (isBidDeal == 0) 
//		{
//			PartBoughtAmmendmentModel pbTrxModel = PartBoughtAmmendmentService.getDetail2(recId);
//		
//			bAutoApprovalSuccess = autoApprovalService.executeAutoApprovalWorkflow(dealTypeSysSeq, 
//					daaDealRequestModel, pbTrxModel);
//		}
//		
//		//The Submit action should be called in either of the two scenarios
//		// 1) If it is a Bid deal (because STP / Auto Approval would never get executed on a bid deal)
//		// 2) If it is not a Bid deal and the Auto Approval / STP could not get through successfully.
//		if (isBidDeal == 1 || !bAutoApprovalSuccess ) {
//			model = PartBoughtAmmendmentService.submit(recId,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//		}		
//		
//	
//		String message = null; 
//		
//		if (!bAutoApprovalSuccess) {
//			message = messageSource.getMessage("Object.tskSubmit", null, locale);
//		}
//		else // if (bAutoApprovalSuccess)
//		{
//			message = messageSource.getMessage("Object.tskSubmitAndApprove", null, locale);
//		}
//				
//		response = new CorrRiskResponse(bSuccess, HttpStatus.CREATED, message, false);
//		return ResponseEntity.ok(response);	
//	
//	}
//
//	@PostMapping("/approve")
//	public ResponseEntity<CorrRiskResponse> approve(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		boolean retModel = true;
//		System.out.println("inside participation bought controller");
////		retModel = dealActionPartBoughtAmmendment.approve(model.getLongData().get("sysSeq"),
////				EnumDealType.PB , model.getLongData().get("leSysSeq"),
////				model.getIntData().get("versionNo"));
//		DAAdealRequestModel model = PartBoughtAmmendmentService.approve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//		System.out.println("after approve");
//		CorrRiskResponse response;
//
//		if (model.getLimitCheckWindowDto() != null) {
//			System.out.println("LV-APPROVE Controller");
//			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
//			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
//			return ResponseEntity.ok(response);
//		}
//
////		if (!model.getAppResrvDtos().isEmpty()) {
////			System.out.println("LV-APPROVE Controller");
////			String message = messageSource.getMessage("res.reservationFound", null, locale);
////			response = new CorrRiskResponse(model, HttpStatus.CREATED, message, false);
////			return ResponseEntity.ok(response);
////		}
//
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = "";
//			if (daaDealRequestModel.getLongData().get("secStatus") == (int) EnmSysStatus.First_Approve.getStatusId())
//				message = "Object.tskApproved";
//			else
//				message = "Object.tskFirstApproved";
//			message = messageSource.getMessage(message , null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//	}
//
//	@PostMapping("/book")
//	public ResponseEntity<CorrRiskResponse> book(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		boolean retModel = true;
//		System.out.println("inside participation bought controller");
////		retModel = dealActionPartBoughtAmmendment.book(model.getLongData().get("sysSeq"),
////				EnumDealType.PB , model.getLongData().get("leSysSeq"),
////				model.getIntData().get("versionNo"));
////		System.out.println("after book");
//		DAAdealRequestModel model = PartBoughtAmmendmentService.book(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
////		
////		SysParamsModel sysParam =  sysParamsService.getDetail(1);
////		
////		if(sysParam.getIsAllowAutoBookDist() != null && sysParam.getIsAllowAutoBookDist().equals(1))
////		{
////			PartBoughtAmmendmentService.bookActionOnChilds(PartBoughtAmmendmentModel);
////		}
//		
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskBooked", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//	}
//
//	@PostMapping("/resubmit")
//	public ResponseEntity<CorrRiskResponse> resubmit(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		boolean retModel = true;
//		boolean bSuccess = false;
//		boolean bAutoApprovalSuccess = false;
//		long recId;
//		int isBidDeal;
//		int dealTypeSysSeq = ConstDealType.PB; //always PB for Participation Bought
//		Long bidTrxSysSeq = null;
//		
////		CorrRiskResponse response;
//		DAAdealRequestModel model = null;
//		
//		recId = daaDealRequestModel.getLongData().get("sysSeq");
//		bidTrxSysSeq = daaDealRequestModel.getLongData().get("bidTrxSysSeq");
//		
//		isBidDeal = daaDealRequestModel.getIntData().get("isBidDeal");
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.submit(recId,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		// CorrRiskResponse response;
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskReSubmitted", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//	}
//
//	@PostMapping("/decline")
//	public ResponseEntity<CorrRiskResponse> decline(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.decline(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskDecline", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/decline/{violationSysSeq}")
//	public ResponseEntity<CorrRiskResponse> decline(@RequestHeader("locale") Locale locale,
//			@PathVariable long violationSysSeq, @RequestBody DAAdealRequestModel PartBoughtAmmendmentModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		PartBoughtAmmendmentModel = PartBoughtAmmendmentService.declineAndDeleteViolation(PartBoughtAmmendmentModel, violationSysSeq);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskDecline", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	
//	@PostMapping("/cancel")
//	public ResponseEntity<CorrRiskResponse> cancel(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.cancel(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel,false/* pvbIsCallFromBatch */);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskCancel", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/pullback")
//	public ResponseEntity<CorrRiskResponse> pullback(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.pullback(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskPulledBack", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/rebound")
//	public ResponseEntity<CorrRiskResponse> rebound(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.rebound(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskRebound", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//	
//	@PostMapping("/matured")
//	public ResponseEntity<CorrRiskResponse> paid(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel transModel, UriComponentsBuilder ucb) {
//
//		boolean retModel = true;
//		transModel.getIntData().put("CallFromMature", 1);// when call matured at FE
//		
//		PartBoughtAmmendmentOptimizedDetailDto objPartBoughtAmmendmentOptDto = PartBoughtAmmendmentService.getPartBoughtAmmendmentOptimizedDetail(transModel.getLongData().get("sysSeq"));
//		if(objPartBoughtAmmendmentOptDto == null || objPartBoughtAmmendmentOptDto.getVersionNo() != transModel.getIntData().get("versionNo"))
//		{
//			throw new CorrCustomException("generic.ConcurrencyException",null);
//		}
//
//		EnmPrivType enmPrivType = paymentEffectService.paid(objPartBoughtAmmendmentOptDto.getSysSeq(),EnumDealType.PB,objPartBoughtAmmendmentOptDto.getLeSysSeq(),objPartBoughtAmmendmentOptDto.getVersionNo());
//		
//		String message = messageSource.getMessage("Object.tskPaid", null, locale);
//		if(enmPrivType.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID())
//		{
//			message = messageSource.getMessage("payment.VerifyPayment", null, locale);
//		}
//		/// Release DlDistRequest //////////////
//		this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(transModel.getLongData().get("sysSeq"));
//				 
//		CorrRiskResponse response;
////		String message = messageSource.getMessage("Object.tskPaid", null, locale);
//		response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		return ResponseEntity.ok(response);
//	}
//
//	@PostMapping("/rollback")
//	public ResponseEntity<CorrRiskResponse> rollback(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.rollback(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskRollback", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/unbound")
//	public ResponseEntity<CorrRiskResponse> unbound(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.unbound(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskUnbounded", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/reboundwithreserve")
//	public ResponseEntity<CorrRiskResponse> reboundwithreserve(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.reboundWithReserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		
//		if(daaDealRequestModel == null)
//		{
//			retModel = false;
//		}
//		else if (daaDealRequestModel.getLimitCheckWindowDto() != null) {
//			System.out.println("LV-RESERVE Controller");
//			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
//			response = new CorrRiskResponse(daaDealRequestModel, HttpStatus.CREATED, message, false);
//			return ResponseEntity.ok(response);
//		}
//
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskReboundWithReserve", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/unboundwithunreserve")
//	public ResponseEntity<CorrRiskResponse> unboundWithUnReserve(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		boolean retModel = true;
//
//		DAAdealRequestModel distModel = PartBoughtAmmendmentService.unboundWithUnReserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskUnboundWithUnReserve", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/reserve")
//	public ResponseEntity<CorrRiskResponse> reserve(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.reserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if(daaDealRequestModel == null)
//		{
//			retModel = false;
//		}
//		else if (daaDealRequestModel.getLimitCheckWindowDto() != null) {
//			System.out.println("LV-RESERVE Controller");
//			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
//			response = new CorrRiskResponse(daaDealRequestModel, HttpStatus.CREATED, message, false);
//			return ResponseEntity.ok(response);
//		}
//
////		if (!PartBoughtAmmendmentModel.getAppResrvDtos().isEmpty()) {
////			String message = messageSource.getMessage("res.reservationFound", null, locale);
////			response = new CorrRiskResponse(PartBoughtAmmendmentModel, HttpStatus.CREATED, message, false);
////			return ResponseEntity.ok(response);
////		}
//
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskReservePartBoughtAmmendment", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//
//	@PostMapping("/unreserve")
//	public ResponseEntity<CorrRiskResponse> unreserve(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		Boolean retModel = true;
//		// PartBoughtAmmendmentModel modelobj =
//		// PartBoughtAmmendmentMapper.PartBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(model);
//
//		daaDealRequestModel = PartBoughtAmmendmentService.unreserve(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//
//		CorrRiskResponse response;
//		if (retModel == false) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
//		} else {
//			String message = messageSource.getMessage("Object.tskUnReservePartBoughtAmmendment", null, locale);
//			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
//		}
//		return ResponseEntity.ok(response);
//
//	}
//	
//	///////////////////Excess Approval Request///////////////////////////////////////
//	// Excess Approval Pullback Request 
//	@PostMapping("/pullbackexcessapproval")
//	public ResponseEntity<CorrRiskResponse> pullbackExcessApproval (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//
//		excessAppReqService.PullbackExcessApproval(daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskExcessApprPulledBack", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//	}
//	// Excess Approval Decline Request 
//	@PostMapping("/declineexcessapproval")
//	public ResponseEntity<CorrRiskResponse> declineExcessApproval (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//
//		excessAppReqService.DeclineExcessApproval (daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskExcessApprDecline", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//	}	
//	// Excess Approval Decline Request 
//	@PostMapping("/approveexcessrequest")
//	public ResponseEntity<CorrRiskResponse> ApproveExcessApproval (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//		//System.out.println(">>>>>>>>>>>>>>In controller");
//		excessAppReqService.ApproveExcessApproval (daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskExcessApprApprove", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//	}	
//	
//	
//	///////////////////DEAL DISTRIBUTION REQUEST/////////////////////////////////////
//	
//	// Distribution Pullback Deal Distribution Request
//	@PostMapping("/pullbackdealdistrequest")
//	public ResponseEntity<CorrRiskResponse> pullbackDealDistRequest (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//
//		dlDistRequestService.PullbackDealDistRequest(daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskDistRequestPulledBack", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//	}
//	// Distribution Release Deal Distribution Request
//	@PostMapping("/releasedealdistrequest")
//	public ResponseEntity<CorrRiskResponse> releaseDealDistRequest (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//
//		dlDistRequestService.ReleaseDealDistRequest(daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskDistRequestRelease", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//		
//	}
//	
//	// Distribution Reject Deal Distribution Request
//	@PostMapping("/rejectdealdistrequest")
//	public ResponseEntity<CorrRiskResponse> rejectDealDistRequest (@RequestHeader("locale") Locale locale, @RequestBody DAAdealRequestModel daaDealRequestModel)  {
//
//		dlDistRequestService.RejectDealDistRequest(daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskDistRequestReject", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//		
//	}
//	
//	@GetMapping("/bidsummary/{id}")
//	public ResponseEntity<CorrRiskResponse> getBidSummary(@RequestHeader("locale") Locale locale, @PathVariable long id) {
//	
//		
//		PartBoughtAmmendmentBidLookupDto PartBoughtAmmendmentBidLookupDto  = PartBoughtAmmendmentService.getPartBoughtAmmendmentBidLookupDto(id);
//
//		CorrRiskResponse response = new CorrRiskResponse(PartBoughtAmmendmentBidLookupDto, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//	}
//	/////deal Permit///////////////////////////////
//	@PostMapping("/permit")
//	public ResponseEntity<CorrRiskResponse> dealPermit(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		DAAdealRequestModel model = PartBoughtAmmendmentService.dealPermitted(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//		CorrRiskResponse response;
//		String message = messageSource.getMessage("Object.tskPermitted", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//
//
//	}
//	//deal Decline from awaiting permission
//	@PostMapping("/dealdecline")
//	public ResponseEntity<CorrRiskResponse> dealDecline(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//		DAAdealRequestModel model = PartBoughtAmmendmentService.dealDecline(daaDealRequestModel.getLongData().get("sysSeq") ,EnumDealType.PB,daaDealRequestModel.getIntData().get("versionNo"),daaDealRequestModel);
//		CorrRiskResponse response;
//		String message = messageSource.getMessage("Object.tskDeclined", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//
//
//	}
//
//	///////////////Locking Mechanism///////////////////////////
//	//unlock manual deal lock 
//	@PostMapping("/releaselock")
//	public ResponseEntity<CorrRiskResponse> releaseDealLock(@RequestHeader("locale") Locale locale,
//			@RequestBody DAAdealRequestModel daaDealRequestModel, UriComponentsBuilder ucb) {
//
//	    dealLockService.releaseLock(daaDealRequestModel,EnumDealType.PB);
//		String message = messageSource.getMessage("Object.tskUnlock", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
//
//
//	}
//	
//	@GetMapping(value = "/{id}/childcountdetails")
//	public ResponseEntity<CorrRiskResponse> getDetailScreenCountsTrxPb(@RequestHeader("locale") Locale locale, @PathVariable long id) {
//
//		DetailScreenCountsDto detailScreenCountsDto = PartBoughtAmmendmentService.getDetailScreenCountsTrxPb(id);
//
//		CorrRiskResponse response = new CorrRiskResponse(detailScreenCountsDto, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//
//	}
// 
//	@GetMapping(value = "/{dealSysSeq}/reservations/{leSysSeq}")
//	public ResponseEntity<CorrRiskResponse> getApplicableReservations(@RequestHeader("locale") Locale locale, @PathVariable long dealSysSeq, @PathVariable long leSysSeq) {
//		List<AppResrvDtoInterface> resrv = PartBoughtAmmendmentService.getApplicableReservations(dealSysSeq, leSysSeq);
//
//		CorrRiskResponse response = new CorrRiskResponse(resrv, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//
//	}
//	
//	@PutMapping(value = "/{sysSeq}/updatevaliditydate")
//	public ResponseEntity<CorrRiskResponse> updateValidityOfApproval(@RequestHeader("locale") Locale locale,
//			@PathVariable long sysSeq, @RequestBody @Valid ValidityOfApprovalDataDto approvalData,
//			UriComponentsBuilder ucb) {
//
//		PartBoughtAmmendmentService.updateValidityDate(sysSeq, approvalData);
//
//		String message = messageSource.getMessage("Object.tskValiditydate", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));
//
//	}
//
//	@PutMapping("/{pbId}/updateValueDate")
//	public ResponseEntity<CorrRiskResponse> updateValueDate(@RequestHeader("locale") Locale locale,
//			@PathVariable long pbId,  UriComponentsBuilder ucb,
//			@RequestParam("valueDate") Date valueDate)
//	{
//		PartBoughtAmmendmentService.updateValueDate(pbId, valueDate);
//
//		String message = messageSource.getMessage("Object.tskAddValueDate", null, locale);
//		return ResponseEntity.ok(new CorrRiskResponse(message, HttpStatus.OK, message, false));
//	}
}
