package com.corrtec.corrrisk.distribution;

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
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.common.deallock.DealLockDetailDto;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.distribution.DealActionTransDistribution;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.distribution.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.partbought.PartBoughtDetailDto;
import com.corrtec.corrrisk.partbought.PartBoughtLookupDto;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionBidLookupDto;
import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.TransactionLookupDto;
import com.corrtec.corrrisk.transaction.TransactionLookupValChecksDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;

@RestController
@RequestMapping("/distribution")
public class DistributionController {

	@Autowired
	private MessageSource messageSource;

	private DistributionService distService;
	private DistributionMapper distMapper;
	DealActionTransDistribution dealActionTransDistribution;
	private DealLockService dealLockService;

	@Autowired
	public DistributionController(DistributionService distService, DistributionMapper distMapper,
			DealActionTransDistribution dealActionTransDistribution, DealLockService dealLockService) {
		this.distService = distService;
		this.distMapper = distMapper;
		this.dealActionTransDistribution = dealActionTransDistribution;
		this.dealLockService = dealLockService;
	}

	// getDetail() - It would be used to fetch the details of a single transction
	// record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		dealLockService.releaseAllLocks(EnumDealType.D.getDealTypeSysSeq());

		DistributionModel distModel = distService.getDetail(id);

		DistributionDetailDto trxDetailDto = ConvertDistributiontModelToDistributionDetailDto(distModel);

		// setting the agreement name if exists based on uwCpSysSeq
		if (trxDetailDto.getUwSysSeq() != null) {
			// trxDetailDto.getUwPrtcpntDto().get(0).setAgreementCode(agreementCode);
		}

		CorrRiskResponse response = new CorrRiskResponse(trxDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// This will fill Deal Locked Data into Dto
	public DistributionDetailDto ConvertDistributiontModelToDistributionDetailDto(DistributionModel distModel) {

		DistributionDetailDto tempModel = distMapper.DistributionModelToDistributionDetailDto(distModel);
		DistributionPaymentDto distPaymentDto = distService.getDistPaymentData(tempModel.getSysSeq());

		if (distService.getIsLockExists(distModel.getSysSeq()) == 1) {

			DealLockDetailDto tempDealLockDetailDto = dealLockService.getDealLockDetailDto(distModel.getSysSeq());
			tempModel.setIsLock(distService.getIsLockExists(distModel.getSysSeq()));
			tempModel.setLockBySysSeq(tempDealLockDetailDto.getLockBySysSeq());
			tempModel.setLockByUsername(tempDealLockDetailDto.getLockByUserName());
			tempModel.setLockId(tempDealLockDetailDto.getLockId());
			tempModel.setLockOn(tempDealLockDetailDto.getLockOn());
			tempModel.setIsExplicitLock(tempDealLockDetailDto.getIsExplicitLock());
			tempModel.setIsLockByMe(tempDealLockDetailDto.getIsLockByMe());
			tempModel.setIsLockByOtherUser(tempDealLockDetailDto.getIsLockByOtherUser());
			tempModel.setName(tempDealLockDetailDto.getName());

		}
		if (distPaymentDto != null) {
			tempModel.setPostedPaymentAmount(distPaymentDto.getPostedPaymentAmount());
			tempModel.setPostedPaymentAmountCv(distPaymentDto.getPostedPaymentAmountCv());
			tempModel.setInProcessPaymentCount(distPaymentDto.getInProcessPaymentCount());
		}

		return tempModel;
	}

	@GetMapping(value = "/{id}/{uwid}/exposure")
	public ResponseEntity<CorrRiskResponse> fetchDealExposures(@PathVariable long id, @PathVariable long uwid) {

		List<DAALimitExposureDto> dtoExposure = distService.fetchDealExposureConslidated(id, uwid);
		CorrRiskResponse response = new CorrRiskResponse(dtoExposure, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/distlookuponparent/grid")
	public ResponseEntity<CorrRiskResponse> getDistGridOnParent(@RequestHeader("locale") Locale locale,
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
//		EnumDealType dealType = gridRequestObject.getLookupArgs().get("dealType").toString() == "T" ? EnumDealType.T : EnumDealType.PB;
		Page<DistributionGridDto> distGrid = null;
		
		if(gridRequestObject.getLookupArgs().containsKey("prntSysSeq")) {
			Long prntSysSeq = ((Number)gridRequestObject.getLookupArgs().get("prntSysSeq")).longValue();
			distGrid = distService.getDistLookupOnParent(gridRequestObject.getDealSysSeq(),prntSysSeq,
					gridRequestObject.getUserSysSeq(), gridRequestObject.getLookupArgs().get("dealType").toString(),
					pageable);
		} else { 
				distGrid = distService.getDistLookupOnParent(gridRequestObject.getDealSysSeq(),
				gridRequestObject.getUserSysSeq(), gridRequestObject.getLookupArgs().get("dealType").toString(),
				pageable);
		}
		Page<DistributionGridDto> pagedResponse = new PageImpl<>(
				distGrid.stream().distinct().collect(Collectors.toList()), pageable, distGrid.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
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

		Page<DistributionGridDto> distGrid = distService.getGrid(pageable, gridRequestObject.getMenuSysSeq(),
				gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
		if (gridRequestObject.getTrxSysSeq() != null) {
			if (distService.getIsLockExists(gridRequestObject.getDealSysSeq()) == 1) {
				dealLockService.releaseAutoLock(gridRequestObject.getDealSysSeq(), gridRequestObject.getUserSysSeq());
			}
		}
		Page<DistributionGridDto> pagedResponse = new PageImpl<>(
				distGrid.stream().distinct().collect(Collectors.toList()), pageable, distGrid.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

//This is Detail grid 
	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDistDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {

		List<DistributionDetailGridDto> distDetailGrid = distService.getDistDetailGrid(id).stream().distinct()
				.collect(Collectors.toList());
		CorrRiskResponse response = new CorrRiskResponse(distDetailGrid, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid DistributionDetailDto model, UriComponentsBuilder ucb) {

		DistributionModel retModel = null;
		DistributionModel modelobj = distMapper.DistributionDetailDtoToDistributionModel(model);

		retModel = distService.add(modelobj);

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
			@RequestBody @Valid DistributionDetailDto model, UriComponentsBuilder ucb) {

		DistributionModel retModel = null;
		DistributionModel modelobj = distMapper.DistributionDetailDtoToDistributionModel(model);

		System.out.print("Inside Distribution Controller - Update");

		retModel = distService.update(modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/submit")
	public ResponseEntity<CorrRiskResponse> submit(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.submit(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskSubmit", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/resubmit")
	public ResponseEntity<CorrRiskResponse> resubmit(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.submit(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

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
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.decline(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model,false/*pvbIsCallFromBatch*/);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDecline", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/decline/{violationSysSeq}")
	public ResponseEntity<CorrRiskResponse> declineAndDeleteViolation(@RequestHeader("locale") Locale locale,
			@PathVariable long violationSysSeq, @RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.declineAndDeleteViolation(model, violationSysSeq);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDecline", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/rebound")
	public ResponseEntity<CorrRiskResponse> rebound(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.rebound(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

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
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.unbound(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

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
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.rollback(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskRollback", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/approve")
	public ResponseEntity<CorrRiskResponse> approve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.approve(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
//		prntStatusErorApprove
		if (distModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-APPROVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(distModel, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message;
			if (model.getLongData().get("secStatus") == EnmSysStatus.First_Approve.getStatusId())
				message = messageSource.getMessage("Object.tskApproved", null, locale);
			else
				message = messageSource.getMessage("Object.tskFirstApproved", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/pullback")
	public ResponseEntity<CorrRiskResponse> pullback(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.pullback(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskPulledBack", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/book")
	public ResponseEntity<CorrRiskResponse> book(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.book(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response = null;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message = messageSource.getMessage("Object.tskBooked", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);

		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/cancel")
	public ResponseEntity<CorrRiskResponse> cancel(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.cancel(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model,false/*pvbIsCallFromBatch*/);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskCancel", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/matured")
	public ResponseEntity<CorrRiskResponse> paid(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.paid(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model,false/*pvbIsCallFromBatch*/);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskPaid", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/reserve")
	public ResponseEntity<CorrRiskResponse> reserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		System.out.println(" distrefno = "+ model.getLongData().get("sysSeq") + " versionno " + model.getIntData().get("versionNo"));
		DAAdealRequestModel distModel = distService.reserve(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;

		if (distModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-RESERVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(distModel, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskReserveDistribution", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/unreserve")
	public ResponseEntity<CorrRiskResponse> unreserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.unreserve(model.getLongData().get("sysSeq"), EnumDealType.D,
				model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskUnReserveDistribution", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/reboundwithreserve")
	public ResponseEntity<CorrRiskResponse> reboundWithReserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.reboundWithReserve(model.getLongData().get("sysSeq"),
				EnumDealType.D, model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;

		if (distModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-RESERVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(distModel, HttpStatus.CREATED, message, false);
			return ResponseEntity.ok(response);
		}

		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskReboundWithReserve", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@PostMapping("/unboundwithunreserve")
	public ResponseEntity<CorrRiskResponse> unboundWithUnReserve(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		boolean retModel = true;

		DAAdealRequestModel distModel = distService.unboundWithUnReserve(model.getLongData().get("sysSeq"),
				EnumDealType.D, model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
		if (retModel == false) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskUnboundWithUnReserve", null, locale);
			response = new CorrRiskResponse(retModel, HttpStatus.CREATED, message, false);
		}

		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{distID}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long distID,
			@RequestParam("versionNo") int versionNo) {
		dealLockService.releaseAllLocks(EnumDealType.D.getDealTypeSysSeq());
		distService.delete(distID, versionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	////////////// LAC WORK ////////////////////////////////

	@GetMapping(value = "/{id}/lac/{uwSysSeq}")
	public ResponseEntity<CorrRiskResponse> getDistLAC(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@PathVariable long uwSysSeq) {

		List<TransLACDto> lacDtos = distService.getDistLAC(id, uwSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(lacDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	//////////////// LAC WORK ////////////////////////////////////

	// @GetMapping(value = "/{id}/commitedrestrictions")
	@GetMapping(value = "/{id}/commitedrestrictions/{leSysSeq}")
	public ResponseEntity<CorrRiskResponse> getDealLimitCommentRestriction(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @PathVariable long leSysSeq) {

		List<DealAllCommentRestrictionDto> commentRestrictionDtos = distService.getDealLimitCommentRestriction(id,
				leSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(commentRestrictionDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/lacglobalposition")
	public ResponseEntity<CorrRiskResponse> getLimitGlobalPosition(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		List<DealLimitGlobalPositionDto> dealLimitGlobalPositionDtos = distService.getLimitGlobalPosition(id);

		CorrRiskResponse response = new CorrRiskResponse(dealLimitGlobalPositionDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/limitcheck")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		LimitCheckWindowDto limitCheckWindowDto = distService.getLimitCheck(id, null, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/appviolations/{dealViolationSysSeq}")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@PathVariable Long dealViolationSysSeq) {

		LimitCheckWindowDto limitCheckWindowDto = distService.getLimitCheck(id, dealViolationSysSeq, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	/////////////// Locking Mechanism///////////////////////////
	// unlock manual deal lock
	@PostMapping("/releaselock")
	public ResponseEntity<CorrRiskResponse> releaseDealLock(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		dealLockService.releaseLock(model, EnumDealType.D);
		String message = messageSource.getMessage("Object.tskUnlock", null, locale);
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
		Long dealSysSeq;

		if (((gridRequestObject.getLookupArgs().get("dealSysSeq").toString()) == null)
				| (gridRequestObject.getLookupArgs().get("dealSysSeq").toString().length() == 0))
			dealSysSeq = null;
		else
			dealSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("dealSysSeq").toString());

		Page<DistributionLookupDto> pagedResponse = distService.fillDistributionLookupDto(dealSysSeq, pageable);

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

		List<DistributionLookupValChecksDto> pagedResponse = distService.lookupvalidationchecks(leSysSeq,
				EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode());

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

		Page<DistributionLookupDto> pagedResponse = distService.fillDistributionGridLookupDto(leSysSeq, pageable);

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
		Page<DistributionGridDto> grid;  
		
		int isDetached = (int) gridRequestObject.getLookupArgs().get("isDetached");
		grid = distService.getParentLookupGrid(pageable, gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq(), isDetached);
		
		
		Page<DistributionGridDto> pagedResponse = new PageImpl<>(grid.stream().distinct().collect(Collectors.toList()), pageable, grid.getTotalElements());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	 

	@GetMapping("/bidsummary/{id}")
	public ResponseEntity<CorrRiskResponse> getBidSummary(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		DistributionBidLookupDto distributionBidLookupDto = distService.getDistBidLookupDto(id);

		CorrRiskResponse response = new CorrRiskResponse(distributionBidLookupDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}/childcountdetails")
	public ResponseEntity<CorrRiskResponse> getDetailScreenCountsTrxDist(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		DetailScreenCountsDto detailScreenCountsDto = distService.getDetailScreenCountsTrxDist(id);

		CorrRiskResponse response = new CorrRiskResponse(detailScreenCountsDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
}
