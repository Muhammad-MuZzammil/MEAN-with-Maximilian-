package com.corrtec.corrrisk.common.deallock;

import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto;

/**
 * @author Natesh Kumar
 *
 */
@RestController
@RequestMapping("/deallock")
public class DealLockController {

	@Autowired
	private MessageSource messageSource;
	
	 private DealLockService dealLockService;
	
	 @Autowired
	public DealLockController(DealLockService dealLockService) {
		
		this.dealLockService = dealLockService;
	}
	 

	  @PostMapping("") public ResponseEntity<CorrRiskResponse>
	  add(@RequestHeader("locale") Locale locale,@RequestBody @Valid DealLockModel model, UriComponentsBuilder ucb) {
		  
		  DealLockModel retModel = dealLockService.add(model,model.getDlTypeSysSeq());
		  CorrRiskResponse response; 
		  if (retModel == null) { 
			  response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); 
			
		  } else
			{ 
				  String message = messageSource.getMessage("Object.tsklock", null, locale);
				  response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false); 
		 }
				  
		  return ResponseEntity.ok(response); 
	  }
	  
	 
	@PostMapping("/releasealllocks")
	public ResponseEntity<CorrRiskResponse> releaseAutoAndParentLocks(@RequestHeader("locale") Locale locale) {
		dealLockService.releaseAutoAndParentLocks();
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
	  
	@PostMapping("/releaseparentlock/{sysSeq}")
	public ResponseEntity<CorrRiskResponse> releaseParentLock(@RequestHeader("locale") Locale locale, @PathVariable Long sysSeq) {

		dealLockService.releaseParentLock(sysSeq);
		
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "", false));
	}
	
}
