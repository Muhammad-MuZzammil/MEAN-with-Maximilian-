package com.corrtec.corrrisk.distamend;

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
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.common.deallock.DealLockDetailDto;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.EffectCompareDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.distamend.DistributionAmendmentDetailGridDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;

@RestController
@RequestMapping("/distributionamend")
public class DistributionAmendController {

	@Autowired
	private MessageSource messageSource;

	private DistributionAmendService distAmendService;
	private DistributionAmendMapper distAmendMapper;
	private DealLockService dealLockService;

	@Autowired
	public DistributionAmendController(DistributionAmendService distAmendService,
			DistributionAmendMapper distAmendMapper, DealLockService dealLockService) {
		this.distAmendService = distAmendService;
		this.distAmendMapper = distAmendMapper;
		this.dealLockService = dealLockService;
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		dealLockService.releaseAllLocks(EnumDealType.DA.getDealTypeSysSeq());

		DistributionAmendModel distAmendModel = distAmendService.getDetail(id);

		DistributionAmendDetailDto distAmendDetailDto = ConvertDistributiontAmendModelToDistributionAmendDetailDto(
				distAmendModel);

		// setting the agreement name if exists based on uwCpSysSeq
		if (distAmendDetailDto.getUwSysSeq() != null) {
			// distAmendDetailDto.getUwPrtcpntDto().get(0).setAgreementCode(agreementCode);
		}

		CorrRiskResponse response = new CorrRiskResponse(distAmendDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// This will fill Deal Locked Data into Dto
	public DistributionAmendDetailDto ConvertDistributiontAmendModelToDistributionAmendDetailDto(
			DistributionAmendModel distAmendModel) {

		DistributionAmendDetailDto tempModel = distAmendMapper
				.DistributionAmendModelToDistributionAmendDetailDto(distAmendModel);
		DistributionAmendPaymentDto distPaymentDto = distAmendService.getDistAmendPaymentData(tempModel.getSysSeq());

		if (distAmendService.getIsLockExists(distAmendModel.getSysSeq()) == 1) {

			DealLockDetailDto tempDealLockDetailDto = dealLockService.getDealLockDetailDto(distAmendModel.getSysSeq());
			tempModel.setIsLock(distAmendService.getIsLockExists(distAmendModel.getSysSeq()));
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

		List<DAALimitExposureDto> dtoExposure = distAmendService.fetchDealExposureConslidated(id, uwid);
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
		Page<DistributionAmendGridDto> distGrid = distAmendService.getDistAmendLookupOnParent(
				gridRequestObject.getDealSysSeq(), gridRequestObject.getUserSysSeq(),
				gridRequestObject.getLookupArgs().get("dealType").toString(), pageable);
		Page<DistributionAmendGridDto> pagedResponse = new PageImpl<>(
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

		Page<DistributionAmendGridDto> distGrid = distAmendService.getGrid(pageable, gridRequestObject.getMenuSysSeq(),
				gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
		if(gridRequestObject.getTrxSysSeq() != null)
			{
				if(distAmendService.getIsLockExists(gridRequestObject.getDealSysSeq()) == 1)
				{
					dealLockService.releaseAutoLock(gridRequestObject.getDealSysSeq(), gridRequestObject.getUserSysSeq());
				}
			}
		Page<DistributionAmendGridDto> pagedResponse = new PageImpl<>(
				distGrid.stream().distinct().collect(Collectors.toList()), pageable, distGrid.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
	
	
		////////////////AMEND EFFECT LIST
		////This is Detail grid 
		@GetMapping("{id}/grid")
		public ResponseEntity<CorrRiskResponse> getDistAmendDetailGrid(@RequestHeader("locale") Locale locale,
				@PathVariable Long id) {

				List<DistributionAmendmentDetailGridDto> distAmendDetailGrid = distAmendService.getDistAmendDetailGrid(id).stream().distinct()
						.collect(Collectors.toList());
				CorrRiskResponse response = new CorrRiskResponse(distAmendDetailGrid, HttpStatus.OK);
				
				return ResponseEntity.ok(response);
		}

	
    ///////////////////AMEND COMPARE		
		@GetMapping(value = "/{id}/amendCompare")
		public ResponseEntity<CorrRiskResponse> getAmendCompare(@RequestHeader("locale") Locale locale, @PathVariable long id) {
			List<EffectCompareDto> effectCompareDtos = distAmendService.getAmendCompare(id);
			CorrRiskResponse response = new CorrRiskResponse(effectCompareDtos, HttpStatus.OK);
			return ResponseEntity.ok(response);

		}	
	
	@PostMapping(value = "/distributions/grid")
	public ResponseEntity<CorrRiskResponse> getLookupGrid(@RequestHeader("locale") Locale locale,
			@RequestBody OpGridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)

			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));

		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		pageable = Pageable.unpaged();
		
		Page<DistributionAmendGridDto> distGrid = distAmendService.getLookupGrid(pageable, gridRequestObject.getMenuSysSeq(),
				gridRequestObject.getUserSysSeq(), gridRequestObject.getDealSysSeq());
		
		Page<DistributionAmendGridDto> pagedResponse = new PageImpl<>(
				distGrid.stream().distinct().collect(Collectors.toList()), pageable, distGrid.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

////This is Detail grid 
//	@GetMapping("{id}/grid")
//	public ResponseEntity<CorrRiskResponse> getdistAmendDetailGrid(@RequestHeader("locale") Locale locale,
//			@PathVariable Long id) {
//
//		List<DistributionAmendDetailGridDto> distAmendDetailGrid = distAmendService.getdistAmendDetailGrid(id).stream()
//				.distinct().collect(Collectors.toList());
//		CorrRiskResponse response = new CorrRiskResponse(distAmendDetailGrid, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid DistributionAmendDetailDto model, UriComponentsBuilder ucb) {

		DistributionAmendModel retModel = null;
		DistributionAmendModel modelobj = distAmendMapper.DistributionAmendDetailDtoToDistributionAmendModel(model);

		retModel = distAmendService.add(modelobj);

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
			@RequestBody @Valid DistributionAmendDetailDto model, UriComponentsBuilder ucb) {

		DistributionAmendModel retModel = null;
		DistributionAmendModel modelobj = distAmendMapper.DistributionAmendDetailDtoToDistributionAmendModel(model);

		System.out.print("Inside Distribution Controller - Update");

		retModel = distAmendService.update(modelobj);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.submit(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.submit(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.decline(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.declineAndDeleteViolation(model, violationSysSeq);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.rebound(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.unbound(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.rollback(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.approve(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;
//		prntStatusErorApprove
		if (daaDealRequestModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-APPROVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel, HttpStatus.CREATED, message, false);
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

		DAAdealRequestModel daaDealRequestModel = distAmendService.pullback(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.book(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.cancel(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.paid(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.reserve(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;

		if (daaDealRequestModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-RESERVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel, HttpStatus.CREATED, message, false);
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

		DAAdealRequestModel daaDealRequestModel = distAmendService.unreserve(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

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

		DAAdealRequestModel daaDealRequestModel = distAmendService.reboundWithReserve(model.getLongData().get("sysSeq"),
				EnumDealType.DA, model.getIntData().get("versionNo"), model);

		CorrRiskResponse response;

		if (daaDealRequestModel.getLimitCheckWindowDto() != null) {
			System.out.println("LV-RESERVE Controller");
			String message = messageSource.getMessage("lc.limitsViolated", null, locale);
			response = new CorrRiskResponse(daaDealRequestModel, HttpStatus.CREATED, message, false);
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

		DAAdealRequestModel daaDealRequestModel = distAmendService.unboundWithUnReserve(
				model.getLongData().get("sysSeq"), EnumDealType.DA, model.getIntData().get("versionNo"), model);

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
		dealLockService.releaseAllLocks(EnumDealType.DA.getDealTypeSysSeq());
		distAmendService.delete(distID, versionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	////////////// LAC WORK ////////////////////////////////

	@GetMapping(value = "/{id}/lac/{uwSysSeq}")
	public ResponseEntity<CorrRiskResponse> getDistLAC(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@PathVariable long uwSysSeq) {

		List<TransLACDto> lacDtos = distAmendService.getDistLAC(id, uwSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(lacDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	//////////////// LAC WORK ////////////////////////////////////

//	//@GetMapping(value = "/{id}/commitedrestrictions")
//	@GetMapping(value = "/{id}/commitedrestrictions/{leSysSeq}")
//	public ResponseEntity<CorrRiskResponse> getDealLimitCommentRestriction(@RequestHeader("locale") Locale locale, @PathVariable long id, @PathVariable long leSysSeq) {
//
//		List<DealAllCommentRestrictionDto> commentRestrictionDtos = distAmendService.getDealLimitCommentRestriction(id, leSysSeq);
//
//		CorrRiskResponse response = new CorrRiskResponse(commentRestrictionDtos, HttpStatus.OK);
//
//		return ResponseEntity.ok(response);
//
//	}

	@GetMapping(value = "/{id}/lacglobalposition")
	public ResponseEntity<CorrRiskResponse> getLimitGlobalPosition(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		List<DealLimitGlobalPositionDto> dealLimitGlobalPositionDtos = distAmendService.getLimitGlobalPosition(id);

		CorrRiskResponse response = new CorrRiskResponse(dealLimitGlobalPositionDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/limitcheck")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		LimitCheckWindowDto limitCheckWindowDto = distAmendService.getLimitCheck(id, null, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/{id}/appviolations/{dealViolationSysSeq}")
	public ResponseEntity<CorrRiskResponse> getLimitCheck(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@PathVariable Long dealViolationSysSeq) {

		LimitCheckWindowDto limitCheckWindowDto = distAmendService.getLimitCheck(id, dealViolationSysSeq, false);

		CorrRiskResponse response = new CorrRiskResponse(limitCheckWindowDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	/////////////// Locking Mechanism///////////////////////////
	// unlock manual deal lock
	@PostMapping("/releaselock")
	public ResponseEntity<CorrRiskResponse> releaseDealLock(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {

		dealLockService.releaseLock(model, EnumDealType.DA);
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

		Page<DistributionAmendLookupDto> pagedResponse = distAmendService.fillDistributionAmendLookupDto(dealSysSeq,
				pageable);

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
}
