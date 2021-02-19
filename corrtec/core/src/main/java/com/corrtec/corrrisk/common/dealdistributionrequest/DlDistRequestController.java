package com.corrtec.corrrisk.common.dealdistributionrequest;

import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.distribution.DistributionDetailDto;
import com.corrtec.corrrisk.distribution.DistributionModel;

/**
 * @author Natesh Kumar
 *
 */
@RestController
@RequestMapping("/dldistrequest")
public class DlDistRequestController {
	
   @Autowired
   private MessageSource messageSource;

   private DlDistRequestService dlDistRequestService;
   private DlDistRequestMapper  dlDistRequestMapper;



@Autowired
public DlDistRequestController(DlDistRequestService dlDistRequestService,DlDistRequestMapper  dlDistRequestMapper) {
	this.dlDistRequestService= dlDistRequestService;
	this.dlDistRequestMapper = dlDistRequestMapper;
	
}
@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		DlDistRequestDetailDto dldistReqDetailDto  = dlDistRequestService.getDetail(id);

		//DlDistRequestDetailDto dldistReqDetailDto = dlDistRequestMapper.DlDistRequestModelToDlDistRequestDetailDto(dldistReqModel);
		CorrRiskResponse response = new CorrRiskResponse(dldistReqDetailDto, HttpStatus.OK);
	
	return ResponseEntity.ok(response);

	} 
	
	  @PostMapping("") public ResponseEntity<CorrRiskResponse>
	  add(@RequestHeader("locale") Locale locale,
	 
	  @RequestBody @Valid DlDistRequestDetailDto model, UriComponentsBuilder ucb) {
	  
	  DlDistRequestModel retModel = null; DlDistRequestModel modelobj =
	  dlDistRequestMapper.DlDistRequestDetailDtoToDlDistRequestModel(model);
	  
	  retModel = dlDistRequestService.add(modelobj,model.getDealTypeCode());
	  
	  CorrRiskResponse response; if (retModel == null) { response = new
	  CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); } else
	  { String message = messageSource.getMessage("Object.tskDistRequestAdd", null, locale);
	  response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED,
	  message, false); }
	  
	  return ResponseEntity.ok(response);
	  
	  }
	 /* 
	 * @PutMapping("") public ResponseEntity<CorrRiskResponse>
	 * update(@RequestHeader("locale") Locale locale,
	 * 
	 * @RequestBody @Valid DlDistRequestDetailDto model, UriComponentsBuilder ucb) {
	 * 
	 * DlDistRequestModel retModel = null; DlDistRequestModel modelobj =
	 * dlDistRequestMapper.DlDistRequestDetailDtoToDlDistRequestModel(model);
	 * 
	 * System.out.print("Inside Distribution Controller - Update");
	 * 
	 * retModel = dlDistRequestService.update(modelobj);
	 * 
	 * CorrRiskResponse response; if (retModel == null) { response = new
	 * CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); } else
	 * { String message = messageSource.getMessage("Object.tskModify", null,
	 * locale); response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK,
	 * message, false); }
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * }
	 * 
	 * 
	 */	
}
