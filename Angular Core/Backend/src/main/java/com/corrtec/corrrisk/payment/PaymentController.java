package com.corrtec.corrrisk.payment;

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
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;




@RestController
@RequestMapping("/payment")
public class PaymentController extends BaseController<PaymentModel> {

 PaymentService paymentService;
 PaymentMapper paymentMapper;
 
 @Autowired
 private MessageSource messageSource;
	
 @Autowired
 public PaymentController(PaymentService paymentService,PaymentMapper paymentMapper) {
	 this.paymentService = paymentService; 
	 this.paymentMapper = paymentMapper;
 }

 	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<PaymentModel> paymentLst = paymentService.getAll();
		
		List<PaymentDto> dto = paymentMapper.PaymentModelToPaymentDtos(paymentLst);


		CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
 	
 	@GetMapping(value = "/getpaymentnotifications/{dealTypeSysSeq}")
	public ResponseEntity<CorrRiskResponse> getPaymentNotificationsGrid(@RequestHeader("locale") Locale locale,
			@PathVariable int dealTypeSysSeq) {
 		
 		long[] status = {10,140,20};
 		List<PendingNotification> dto;
 		if(EnumDealType.T.getIntDealTypeSysSeq() == dealTypeSysSeq)
 		{
 			 dto = paymentService.getPaymentNotifiForTrans(status);
 		}
 		else
 		{
 			 dto = paymentService.getPaymentNotifiForPartBought(status);
 		}
 		
		CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
 	
 	@GetMapping(value = "/getpaymentnotificationsfrompendingnotifications/{dealTypeSysSeq}")
	public ResponseEntity<CorrRiskResponse> getPaymentNotificationsFromPendingNotificationsGrid(@RequestHeader("locale") Locale locale,
			@PathVariable int dealTypeSysSeq) {
 		long[] status = {30};
 		List<PendingNotification> dto;
 		if(EnumDealType.T.getIntDealTypeSysSeq() == dealTypeSysSeq)
 		{
 			 dto = paymentService.getPaymentNotifiForTrans(status);
 		}
 		else
 		{
 			 dto = paymentService.getPaymentNotifiForPartBought(status);
 		}
 		
		CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
 	
 	
 
//For filter params, we need to secure data in PostMapping
		// ToDo: Need to change it to @PostMapping later
 		@GetMapping(value = "{id}/grid")
		public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
				@PathVariable Long id) {

//			Pageable pageable;
//			if (gridRequestObject.getSort() != null)
//				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
//						Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
//								getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
//			else
//				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

			// To disable the paging
			//pageable = Pageable.unpaged();

			List<PaymentModel> paymentLst = paymentService.getGrid(id);
			
			List<PaymentDto> dto = paymentMapper.PaymentModelToPaymentDtos(paymentLst);
//			Page<PaymentDto> pagedResponse = new PageImpl<>(dto, pageable, paymentLst.size());
			
			CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);
			return ResponseEntity.ok(response);
		}
		
		
		// getDetail() - It would be used to fetch the details of a single record
		@GetMapping(value = "/{id}")
		public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

			PaymentModel payment = paymentService.getDetail(id);
			
			//payment =   paymentService.updatePaymentRefNo(payment);
			PaymentDto dto = paymentMapper.PaymentModelToPaymentDto(payment);
			CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);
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

			// To disable the paging
			pageable = Pageable.unpaged();

			Page<PaymentModel> paymentLst = (Page<PaymentModel>) paymentService.getGrid(pageable);
			List<PaymentDto> dto = paymentMapper.PaymentModelToPaymentDtos(paymentLst);
			Page<PaymentDto> pagedResponse = new PageImpl<>(dto, pageable, paymentLst.getTotalElements());

			CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
			System.out.println("lookup data" + response);
			return ResponseEntity.ok(response);
		}
		
		
		@PostMapping("")
		public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
				@RequestBody @Valid PaymentDto modelDto, UriComponentsBuilder ucb) {
			
			PaymentModel retModel = paymentMapper.PaymentDtoToPaymentModel(modelDto);
			

			retModel = (PaymentModel) paymentService.add(retModel,false,false/*pvbIsCallFromBatch*/);
			CorrRiskResponse response;
			if (retModel == null) {
				response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
			} else {
				String message = messageSource.getMessage("Object.tskAdd", null, locale);
				response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
			}
			return ResponseEntity.ok(response);
		}
		
		@PutMapping("")
		public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
				@RequestBody @Valid PaymentDto modelDto, UriComponentsBuilder ucb) {

			PaymentModel retModel = paymentMapper.PaymentDtoToPaymentModel(modelDto);


			retModel = (PaymentModel) paymentService.update(retModel.getSysSeq(), retModel);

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
				@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo,@PathVariable Long id) {

			paymentService.delete(pvlsysSeq, pviversionNo);
			
			

			String message = messageSource.getMessage("Object.tskDelete", null, locale);
			return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
		}
	
	
	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
