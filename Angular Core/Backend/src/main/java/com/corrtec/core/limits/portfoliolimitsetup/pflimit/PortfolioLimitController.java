/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetUVRepository;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionUVRepository;
import com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto;

/**
 * @author Asad Sheikh
 *
 */

@RestController
@RequestMapping(value = "/portfoliolimit")
public class PortfolioLimitController extends BaseController<PortfolioLimitModel> {

	private PortfolioLimitService portfolioService;
	private PortfolioLimitMapper portfolioMapper;
	 private PortfolioConditionSetUVRepository portfolioConditionSetUVRepository;
	 private PortfolioConditionUVRepository portfolioConditionUVRepository;
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public PortfolioLimitController(PortfolioLimitService pfLimitService, 
			PortfolioLimitMapper pfMapper,
			PortfolioConditionSetUVRepository portfolioConditionSetUVRepository,
			PortfolioConditionUVRepository portfolioConditionUVRepository) {
		this.portfolioService = pfLimitService;
		this.portfolioMapper = pfMapper;
		this.portfolioConditionSetUVRepository = portfolioConditionSetUVRepository;
		this.portfolioConditionUVRepository = portfolioConditionUVRepository;
	}

/*
	@GetMapping(value = "/getportfoliolimitgrid")
	public ResponseEntity<CorrRiskResponse> getAll() {

		// TODO: This might be an obsolete call. Could be removed in future
		Iterable<PortfolioLimitUVModel> pfLimitModel = portfolioService.getAll();
		List<PortfolioLimitGridDto> dtoList = portfolioMapper.portfolioLimitModelToportfolioLimitGridDtos(pfLimitModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
*/

	/////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getCBUnderwriterLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable = Pageable.unpaged();
		List<PortfolioLimitLookupDto> portfolioLimitDtos = portfolioService.getPortfolioLimitLookup(pageable);
		
		Page<PortfolioLimitLookupDto> pagedResponse = new PageImpl<>(portfolioLimitDtos, pageable, portfolioLimitDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	/////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////	
	
	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getPortfolioLimitGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		//Pageable pageable = Pageable.unpaged();
		//Page<PortfolioLimitGridDto> pfLimitGridDtos = portfolioService.getPortfolioLimitGrid(pageable);

		List<PortfolioLimitGridDto> pfLimitGridDtos = portfolioService.getPortfolioLimitGrid();
		
		CorrRiskResponse response = new CorrRiskResponse(pfLimitGridDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		PortfolioLimitUVModel pfLimitModel = portfolioService.getDetail(id);
		PortfolioLimitDto pfLimitDto = portfolioMapper.portfolioLimitModelToportfolioLimitDto(pfLimitModel);

		CorrRiskResponse response = new CorrRiskResponse(pfLimitDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioLimitDto pfLimitDto, UriComponentsBuilder uctry) {

		// CtryLimitDetailUVModel model =new CtryLimitDetailUVModel();
		// //=ctryLimitDetailUVService.prepareLimitDetailModel(pvoModel);

		PortfolioLimitUVModel model = portfolioMapper.portfolioLimitDtoToportfolioLimitModel(pfLimitDto);
		// ctryLimitDetailUVService.ValidateLimit(model);
		PortfolioLimitUVModel retModel = portfolioService.add(model);
		// ctryLimitService.updateStatus(retModel.getMasterLmtSysSeq(),
		// pvoModelDto.getMasterLmtVersionNo(),EnmSysTask.MODIFY,EnmSysStatus.Modified);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioLimitDto pfLimitDto, UriComponentsBuilder ucb) {

		PortfolioLimitUVModel modelobj = portfolioMapper.portfolioLimitDtoToportfolioLimitModel(pfLimitDto);
		PortfolioLimitUVModel retModel = portfolioService.update(modelobj.getSysSeq(), modelobj);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel==null?null:retModel.getSysSeq(), HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		
		// TODO: Add code to delete stp routine and stp conditions and condition sets.
//		PortfolioLimitUVModel portfolioLimitUVModel = portfolioService.getDetail(pvlsysSeq);
//				if(portfolioLimitUVModel.getStatus() == EnmSysStatus.Entered.getStatusId()) {
//					
//
//					
//					List<Long> conditionSetSysSequences = (List<Long>)portfolioConditionSetUVRepository.findAllIdsByPortfolioSysSeq(pvlsysSeq);
//					
//					
//					portfolioConditionUVRepository.deleteByCondSetSysSeq(conditionSetSysSequences);
//					
//					portfolioConditionSetUVRepository.deleteByPortfolioSysSeq(pvlsysSeq);
//					
//				}
				portfolioService.delete(pvlsysSeq, pviversionNo);
		
		
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		PortfolioLimitUVModel retModel = portfolioService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		PortfolioLimitUVModel retModel = null;
		retModel = portfolioService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);

//		CorrRiskResponse response = getCorrRiskResponseObject(retModel == null ? null : retModel.getSysSeq(),
//				HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel == null ? null : retModel.getSysSeq(), HttpStatus.OK,
				message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = portfolioService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revertChanges(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		Long sysSeq = portfolioService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

//		CorrRiskResponse response = getCorrRiskResponseObject(sysSeq, HttpStatus.OK);

		String message = messageSource.getMessage("Object.tskRevert", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeq, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
