package com.corrtec.corrrisk.maturityschedule;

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
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.setup.applicant.ApplicantDetailDto;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantLookupDto;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;
import com.corrtec.corrrisk.distribution.DistributionService;
import com.corrtec.corrrisk.payment.PaymentDto;
import com.corrtec.corrrisk.payment.PaymentModel;
import com.corrtec.corrrisk.payment.PaymentService;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectModel;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;

@RestController
@RequestMapping("/maturityschedule")
public class MaturityScheduleController extends BaseController<MaturityScheduleModel> {

	MaturityScheduleService maturityScheduleService;
	MaturitySchduleMapper maturitySchduleMapper;
	PaymentService paymentService;
	PaymentEffectService paymentEffectService;
	DistributionService distributionService;
	SysParamsService sysParamsService; //getDaysPrior
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public MaturityScheduleController(MaturityScheduleService maturityScheduleService,
			MaturitySchduleMapper maturitySchduleMapper, PaymentService paymentService,
			PaymentEffectService paymentEffectService,
			DistributionService distributionService,
			SysParamsService sysParamsService
			) {
		this.maturityScheduleService = maturityScheduleService;
		this.maturitySchduleMapper = maturitySchduleMapper;
		this.paymentService = paymentService;
		this.paymentEffectService = paymentEffectService;
		this.distributionService = distributionService;
		this.sysParamsService = sysParamsService;
	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<MaturityScheduleModel> mschedule = maturityScheduleService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(mschedule, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		List<MaturityScheduleModel> models = maturityScheduleService.getGrid(id);

		List<MaturityScheduleDto> dto = maturitySchduleMapper.MaturityScheduleModelToMaturityScheduleDtos(models);

//		Page<MaturityScheduleModel> mSchedule = (Page<MaturityScheduleModel>) maturityScheduleService.getGrid(pageable);
		
		long dueOverDuePrPymnt = sysParamsService.getDaysPrior(); //TODO: Call From Request Params
		List<MaturityScheduleDto> mScheduleTemp = maturityScheduleService.setStatusandDaysOForMaturityGrid(dto, dueOverDuePrPymnt,false);
//		int start = (int)pageable.getOffset();
//		int end = (start + pageable.getPageSize()) > mScheduleTemp.size() ? mScheduleTemp.size() : (start + pageable.getPageSize());
//		mSchedule = new PageImpl<MaturityScheduleModel>(mScheduleTemp.subList(start, end), pageable, mScheduleTemp.size());
		
		CorrRiskResponse response = new CorrRiskResponse(mScheduleTemp, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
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

		Page<MaturityScheduleModel> mschedule = maturityScheduleService.getGrid(pageable);
		CorrRiskResponse response = new CorrRiskResponse(mschedule, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		MaturityScheduleModel mschedule = maturityScheduleService.getDetail(id);

		MaturityScheduleDto dto = maturitySchduleMapper.MaturityScheduleModelToMaturityScheduleDto(mschedule);

		List<MaturityScheduleDto> dtoTemp = new ArrayList<MaturityScheduleDto>();
		
		dtoTemp.add(dto);
		long dueOverDuePrPymnt = sysParamsService.getDaysPrior(); //TODO: Call From Request Params
		List<MaturityScheduleDto> mScheduleTemp = maturityScheduleService.setStatusandDaysOForMaturityGrid(dtoTemp, dueOverDuePrPymnt,false);
		
		CorrRiskResponse response = new CorrRiskResponse(mScheduleTemp.get(0), HttpStatus.OK);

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

		Page<MaturityScheduleModel> mSchedule = (Page<MaturityScheduleModel>) maturityScheduleService.getGrid(pageable);
		
		CorrRiskResponse response = new CorrRiskResponse(mSchedule, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid MaturityScheduleModel model, UriComponentsBuilder ucb) {
		MaturityScheduleModel retModel = null;

		retModel = (MaturityScheduleModel) maturityScheduleService.add(model);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/getpaymentdueoverdue/{dealTypeSysSeq}")
	public ResponseEntity<CorrRiskResponse> getPaymentDueOverDueGrid(@RequestHeader("locale") Locale locale,
			@PathVariable int dealTypeSysSeq, @RequestParam("dueOverDuePrPymnt") int dueOverDuePrPymnt) {
		long[] status = { 260,200,960 };
		System.out.println("REQUEST PARAM -> ABDUL HADI " + dueOverDuePrPymnt);
		List<PendingNotification> dto;
		if (EnumDealType.T.getIntDealTypeSysSeq() == dealTypeSysSeq) {
			dto = maturityScheduleService.getDueOverDueiForTrans(status);
		} else {
			dto = maturityScheduleService.getDueOverDueForPartBought(status);
		}
		dto = maturityScheduleService.setStatusandDaysOverDue(dto, dueOverDuePrPymnt,true);
		CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("/paymentrecieved")
	public ResponseEntity<CorrRiskResponse> paymentrecieved(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid MaturityScheduleModel model, UriComponentsBuilder ucb) {
		
		PaymentModel retModel = new PaymentModel();
		// if(model.getStatus() == 0) y isliye lgaya tha k extra call na jaye maturity component sy payment recieve krty wy
		{
			model = maturityScheduleService.getDetail(model.getSysSeq());
		}
		//retModel = createPayment(model);

		CorrRiskResponse response;
		String message = null;
		EnmPrivType enmPrevMsg = paymentEffectService.recivePayment(model,false/*CallFromProcessBatch*/);
		
		if( enmPrevMsg ==  EnmPrivType.InProcessAU || enmPrevMsg ==  EnmPrivType.APPROVE_AND_POST)
		{
			message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
		}
		else if(enmPrevMsg == EnmPrivType.INPROCESSDU )
			{
				message = messageSource.getMessage("maturity.paymentRecieveMaturity", null,locale);
			}
		
		if (model == null) 
		{
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else 
			{
				response = new CorrRiskResponse(model.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
			}
		return ResponseEntity.ok(response);
	}
	
//	private String recivePayment(Locale locale, MaturityScheduleModel model, PaymentModel retModel,
//			String message) {
//		
//		List<PaymentEffectModel> paymentEffectDtos = paymentEffectService
//				.getPaymentEffectDtos(retModel.getSysSeq());
//		
//		EnmPrivType prv = null;
//		
//		prv = distributionService.checkDistExists(model.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() 
//												? model.getTrxSysSeq() : model.getPartBoughtSysSeq() , model.getDealTypeSysSeq());
//		
//		if(prv == null)
//		prv = paymentEffectService.checkPrivilleges(retModel, paymentEffectDtos,true);
//		
//		
//		
//		if(prv.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID())
//		{
//			maturityScheduleService.updateStatus(model.getSysSeq(), model.getVersionNo(), EnmSysTask.ADD, EnmSysStatus.InProcessDU);
//			paymentService.updateStatus(retModel.getSysSeq(), retModel.getVersionNo(), EnmSysTask.RECIEVE_PAYMENT, EnmSysStatus.Verified);
//			message = messageSource.getMessage("maturity.paymentRecieveMaturity", null, locale);
//		}
//		else if (prv.getTaskID() != EnmPrivType.NONE.getTaskID()) {
//
//			
//
//			prv = paymentEffectService.approveAndPost(retModel.getSysSeq(), paymentEffectDtos,retModel,model);
//			
//			if (prv.getTaskID() == EnmPrivType.APPROVE_AND_POST.getTaskID()) {
//				maturityScheduleService.updateStatus(retModel.getMaturitySysSeq(), retModel.getVersionNo(), EnmSysTask.RECIEVE_PAYMENT,
//					EnmSysStatus.Posted);
//			message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
//			}
//		}
//		else
//		{
//			maturityScheduleService.updateStatus(model.getSysSeq(), model.getVersionNo(), EnmSysTask.ADD, EnmSysStatus.InProcessAU);
//			message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
//		}
//		return message;
//	}

//	private PaymentModel createPayment(MaturityScheduleModel model) {
//		PaymentModel retModel;
//		retModel = paymentService.getPaymentFromMaturity(model);
//
//		retModel = (PaymentModel) paymentService.add(retModel,false);
//		return retModel;
//	}
	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid MaturityScheduleModel model, UriComponentsBuilder ucb) {

		MaturityScheduleModel retModel = null;
		retModel = (MaturityScheduleModel) maturityScheduleService.update(model.getSysSeq(), model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		maturityScheduleService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
