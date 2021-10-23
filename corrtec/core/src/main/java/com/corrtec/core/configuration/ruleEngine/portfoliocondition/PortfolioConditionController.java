package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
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
import com.corrtec.core.common.UpdateRequest;

/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/portfoliocondition")
public class PortfolioConditionController extends BaseController<PortfolioConditionUVModel> {

	PortfolioConditionUVService portfolioConditionService;
	PortfolioConditionMapper portfolioConditionMapper;
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public PortfolioConditionController(PortfolioConditionUVService portfolioConditionService,
			PortfolioConditionMapper portfolioConditionMapper) {
		super(portfolioConditionService);
		this.portfolioConditionService = portfolioConditionService;
		this.portfolioConditionMapper = portfolioConditionMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		Iterable<PortfolioConditionUVModel> portfolioConditionModel = portfolioConditionService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(portfolioConditionMapper
				.portfolioConditionUVModelToPortfolioConditionDetailDtos(portfolioConditionModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		PortfolioConditionUVModel portfolioConditionUVModel = portfolioConditionService.getDetail(id);
		PortfolioConditionDetailDto portfolioConditionDetailDto = portfolioConditionMapper
				.portfolioConditionModelToPortfolioConditionDetailDto(portfolioConditionUVModel);

		CorrRiskResponse response = new CorrRiskResponse(portfolioConditionDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{condSetId}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long condSetId) {

		System.out.println("aaaaaaaaaaaaaaaaaaaaaaffffffffffff");

		List<PortfolioConditionUVModel> portfolioConditionUVModels = portfolioConditionService.getGrid(condSetId);
		System.out.println("portfolioConditionUVModels: " + portfolioConditionUVModels.size());

		List<PortfolioConditionDetailDto> portfolioConditionDetailDtos = portfolioConditionMapper
				.portfolioConditionUVModelToPortfolioConditionDetailDtos(portfolioConditionUVModels);
		System.out.println("portfolioConditionDetailDtos: " + portfolioConditionDetailDtos.size());

		CorrRiskResponse response = new CorrRiskResponse(portfolioConditionDetailDtos, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioConditionDetailDto pvoModel, UriComponentsBuilder ucb) {

		PortfolioConditionUVModel model = portfolioConditionMapper
				.portoflioConditionDetailDtoToPortfolioConditionUVModel(pvoModel);

		PortfolioConditionUVModel retModel = portfolioConditionService.add(model);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid PortfolioConditionDetailDto pvoModel, UriComponentsBuilder ucb) {

		PortfolioConditionUVModel model = portfolioConditionMapper
				.portoflioConditionDetailDtoToPortfolioConditionUVModel(pvoModel);

		PortfolioConditionUVModel retModel = portfolioConditionService.update(model.getSysSeq(), model);

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		portfolioConditionService.delete(id, 0);
//		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, "Deleted Successfully"));
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		portfolioConditionService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(), 0);

		// CBLimitReservationUVModel retModel = null;
		// retModel = (CBLimitReservationUVModel)
		// cbLimitReservationService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retval, HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		portfolioConditionService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		// CBLimitReservationUVModel retModel = null;
		// retModel = (CBLimitReservationUVModel)
		// cbLimitReservationService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			response = new CorrRiskResponse(retval, HttpStatus.OK);

			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
