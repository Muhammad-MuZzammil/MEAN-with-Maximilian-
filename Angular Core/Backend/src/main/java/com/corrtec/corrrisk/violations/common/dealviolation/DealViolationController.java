package com.corrtec.corrrisk.violations.common.dealviolation;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto;

@RestController
@RequestMapping("/limitcheck")
public class DealViolationController {

	@Autowired
	private MessageSource messageSource;

	private DealViolationService dealViolationService;

	public DealViolationController(DealViolationService dealViolationService) {
		super();
		this.dealViolationService = dealViolationService;
	}

	@GetMapping(value = "/committed/{violationid}/all")
	public ResponseEntity<CorrRiskResponse> getCommittedLimitsAll(@RequestHeader("locale") Locale locale,
			@PathVariable long violationid) {

		List<CommittedLimitsDetailDto> committedLimitsDetailDtos = dealViolationService
				.getCommittedLimitsAll(violationid);

		CorrRiskResponse response = new CorrRiskResponse(committedLimitsDetailDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/committed/{violationid}/actor/{actorid}")
	public ResponseEntity<CorrRiskResponse> getCommittedLimitsDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long violationid, @PathVariable long actorid) {

		List<CommittedLimitsDetailDto> committedLimitsDetailDto = dealViolationService.getCommittedLimitsDetail(violationid,
				actorid);

		CorrRiskResponse response = new CorrRiskResponse(committedLimitsDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/restricts/{violationid}/all")
	public ResponseEntity<CorrRiskResponse> getRestrictionsAll(@RequestHeader("locale") Locale locale,
			@PathVariable long violationid) {

		List<RestrictionsDetailDto> restrictionsDetailDtos = dealViolationService.getRestrictionsAll(violationid);

		CorrRiskResponse response = new CorrRiskResponse(restrictionsDetailDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/restricts/{violationid}/actor/{actorid}")
	public ResponseEntity<CorrRiskResponse> getRestrictionsDetail(@RequestHeader("locale") Locale locale,
			@PathVariable long violationid, @PathVariable long actorid) {

		List<RestrictionsDetailDto> restrictionsDetailDto = dealViolationService.getRestrictionsDetail(violationid, actorid);

		CorrRiskResponse response = new CorrRiskResponse(restrictionsDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{violationsSysSeq}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@PathVariable long violationsSysSeq) {
		dealViolationService.deleteViolations(violationsSysSeq);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
	
	@GetMapping(value = "/transaction/{dealSysSeq}/appviolations")
	public ResponseEntity<CorrRiskResponse> getTransAppViolations(@RequestHeader("locale") Locale locale,
			@PathVariable long dealSysSeq) {

		List<AppViolationsDto> appViolationsDtos = dealViolationService
				.getTransAppViolations(dealSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(appViolationsDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	
	@GetMapping(value = "/transactionamendment/{dealSysSeq}/appviolations")
	public ResponseEntity<CorrRiskResponse> getTransAmendAppViolations(@RequestHeader("locale") Locale locale,
			@PathVariable long dealSysSeq) {

		List<AppViolationsDto> appViolationsDtos = dealViolationService
				.getTransAmendAppViolations(dealSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(appViolationsDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "/partbought/{dealSysSeq}/appviolations")
	public ResponseEntity<CorrRiskResponse> getPartBoughtAppViolations(@RequestHeader("locale") Locale locale,
			@PathVariable long dealSysSeq) {

		List<AppViolationsDto> appViolationsDtos = dealViolationService
				.getPartBoughtAppViolations(dealSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(appViolationsDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	
	@GetMapping(value = "/distribution/{dealSysSeq}/appviolations")
	public ResponseEntity<CorrRiskResponse> getDistAppViolations(@RequestHeader("locale") Locale locale,
			@PathVariable long dealSysSeq) {

		List<AppViolationsDto> appViolationsDtos = dealViolationService
				.getDistAppViolations(dealSysSeq);

		CorrRiskResponse response = new CorrRiskResponse(appViolationsDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

}
