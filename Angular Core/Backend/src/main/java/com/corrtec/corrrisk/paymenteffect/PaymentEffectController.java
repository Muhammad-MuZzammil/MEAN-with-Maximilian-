package com.corrtec.corrrisk.paymenteffect;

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
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.payment.PaymentService;


@RestController
@RequestMapping("/paymenteffect")
public class PaymentEffectController extends BaseController<PaymentEffectModel> {
	
	
	 PaymentEffectService paymentEffectService;
	 PaymentEffectMapper paymentEffectMapper;
	 
	 @Autowired
	 private MessageSource messageSource;
		
	 @Autowired
	 public PaymentEffectController(PaymentEffectService paymentEffectService,PaymentEffectMapper paymentEffectMapper) {
		 this.paymentEffectService = paymentEffectService; 
		 this.paymentEffectMapper = paymentEffectMapper;
	 }

	 	@GetMapping(value = "")
		public ResponseEntity<CorrRiskResponse> getAll() {

			Iterable<PaymentEffectModel> paymentLst = paymentEffectService.getAll();
			
			List<PaymentEffectDto> dto = paymentEffectMapper.PaymentEffectModelToPaymentEffectDtos(paymentLst);


			CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);

			return ResponseEntity.ok(response);
		}
	 
//	 		@GetMapping(value = "{id}/grid")
//			public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
//					@PathVariable Long id) {
//
//
//				List<PaymentEffectModel> paymentLst = paymentEffectService.getGrid(id);
//				
//				List<PaymentEffectDto> dto = paymentEffectMapper.PaymentEffectModelToPaymentEffectDtos(paymentLst);
//				
//				CorrRiskResponse response = new CorrRiskResponse(dto, HttpStatus.OK);
//				return ResponseEntity.ok(response);
//			}
			
			
			// getDetail() - It would be used to fetch the details of a single record
			@GetMapping(value = "/{id}")
			public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

				List<PaymentEffectDto> paymentLst = paymentEffectService.getPaymentEffect(id);
				
				//payment =   paymentEffectService.updatePaymentRefNo(payment);
				//PaymentEffectDto dto = paymentEffectMapper.PaymentEffectModelToPaymentEffectDto(payment);
				CorrRiskResponse response = new CorrRiskResponse(paymentLst, HttpStatus.OK);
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

				Page<PaymentEffectModel> paymentLst = (Page<PaymentEffectModel>) paymentEffectService.getGrid(pageable);
				List<PaymentEffectDto> dto = paymentEffectMapper.PaymentEffectModelToPaymentEffectDtos(paymentLst);
				Page<PaymentEffectDto> pagedResponse = new PageImpl<>(dto, pageable, paymentLst.getTotalElements());

				CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
				System.out.println("lookup data" + response);
				return ResponseEntity.ok(response);
			}
			
			
			@PostMapping("")
			public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
					@RequestBody @Valid PaymentEffectDto modelDto, UriComponentsBuilder ucb) {
				
				PaymentEffectModel retModel = paymentEffectMapper.PaymentEffectDtoToPaymentEffectModel(modelDto);
				

				retModel = (PaymentEffectModel) paymentEffectService.add(retModel);
				CorrRiskResponse response;
				if (retModel == null) {
					response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
				} else {
					String message = messageSource.getMessage("Object.tskAdd", null, locale);
					response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message, false);
				}
				return ResponseEntity.ok(response);
			}
			
			@PostMapping("/cancel/{id}")
			public ResponseEntity<CorrRiskResponse> cancel(@RequestHeader("locale") Locale locale,
					@PathVariable Long id, UriComponentsBuilder ucb) {
				
					paymentEffectService.cancel(id);

				CorrRiskResponse response;
					String message = messageSource.getMessage("Object.tskPaymentCancel", null, locale);
					response = new CorrRiskResponse(id, HttpStatus.CREATED, message, false);
				
				return ResponseEntity.ok(response);
			}
			
			
			
			
			
			
			@PostMapping("/{id}/post")
			public ResponseEntity<CorrRiskResponse> approveAndPost(@RequestHeader("locale") Locale locale,
					@RequestBody @Valid List<PaymentEffectDto> modelDto, UriComponentsBuilder ucb,
					@PathVariable Long id,@RequestParam Boolean isOverriddenDistAmendExists) {
				
				
				
				List<PaymentEffectModel> PayEffectModel = paymentEffectMapper.PaymentEffectDtosToPaymentEffectModels(modelDto);
				
				
				EnmPrivType retFlag = paymentEffectService.approveAndPost(id,PayEffectModel,null,null,isOverriddenDistAmendExists,false/*pvbIsCallFromBatch*/, false/*,boolean pvbIscallFromPaid*/);
				CorrRiskResponse response = null; 
				String message = "";
				
				switch(retFlag){
					case NONE:
						throw new CorrCustomException("genric.AuthorizeFailure", null); 
					case APPROVE:
						message = messageSource.getMessage("payment.VerifyPayment", null, locale);
						response = new CorrRiskResponse(id, HttpStatus.CREATED, message, false);
						break;
					case APPROVE_AND_POST:
						paymentEffectService.deleteMaturitySchedule();
						message = messageSource.getMessage("payment.ApproveAndPosted", null, locale);
						response = new CorrRiskResponse(id, HttpStatus.CREATED, message, false);
						break;
				}
				return ResponseEntity.ok(response);
			}
			
			
			@PutMapping("")
			public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
					@RequestBody @Valid PaymentEffectDto modelDto, UriComponentsBuilder ucb) {

				PaymentEffectModel retModel = paymentEffectMapper.PaymentEffectDtoToPaymentEffectModel(modelDto);


				retModel = (PaymentEffectModel) paymentEffectService.update(retModel.getSysSeq(), retModel);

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

				paymentEffectService.delete(pvlsysSeq, pviversionNo);

				String message = messageSource.getMessage("Object.tskDelete", null, locale);
				return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
			}
		
		
		@Override
		public String getFieldByModelName(String fieldobj) {
			// TODO Auto-generated method stub
			return null;
		}
	

}
