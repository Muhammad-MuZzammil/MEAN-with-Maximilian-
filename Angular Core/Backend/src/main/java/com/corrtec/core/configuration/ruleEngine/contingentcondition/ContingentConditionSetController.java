package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.limits.cblimit.CBLimitModel;

/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/contingentconditionset")
public class ContingentConditionSetController extends BaseController<ContingentConditionSetUVModel> {

	ContingentConditionSetUVService contingentConditionSetService;
	ContingentConditionSetMapper contingentConditionSetMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public ContingentConditionSetController(ContingentConditionSetUVService contingentConditionSetService,
			ContingentConditionSetMapper contingentConditionSetMapper) {
		super(contingentConditionSetService);
		this.contingentConditionSetService = contingentConditionSetService;
		this.contingentConditionSetMapper = contingentConditionSetMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<ContingentConditionSetUVModel> contingentConditionSetModel = contingentConditionSetService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(contingentConditionSetMapper
				.contingentConditionSetUVModelToContingentConditionSetDetailDtos(contingentConditionSetModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		ContingentConditionSetUVModel contingentConditionSetUVModels = contingentConditionSetService.getDetail(id);
		ContingentConditionSetDetailDto contingentConditionSetDetailDtos = contingentConditionSetMapper
				.contingentConditionSetModelToContingentConditionSetDetailDto(contingentConditionSetUVModels);

		CorrRiskResponse response = new CorrRiskResponse(contingentConditionSetDetailDtos, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	/**
	 * This method fetches the grid of all condition sets which are linked to a Agreement limit record (parent / Master).
	 * This grid is used to display all condition sets grouped according to their parent external or internal limit record 
	 * (i.e. the Underwriter limit record).
	 * @param locale Users's locale, en or fr or es etc.
	 * @param id The Id of the parent Agreement limit record (not the external or internal limit id) 
	 * @param fetchtype External limits fetch --> 0; Internal limit fetch --> 1
	 * @return Response Entity object containing Grid data.
	 */
	@GetMapping("{id}/{fetchtype}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, 
					@PathVariable Long id, @PathVariable int fetchtype) {

		// The path variable {id} represents the Id of the parent Agreement limit record (not the external or internal limit id)
		List<ContingentConditionSetGridDto> contingentCondSetGridDto = contingentConditionSetService.getGridAll(id, fetchtype);

		CorrRiskResponse response = new CorrRiskResponse(contingentCondSetGridDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ContingentConditionSetDetailDto pvoModel, UriComponentsBuilder ucb) {

		ContingentConditionSetUVModel model = contingentConditionSetMapper
				.PortoflioConditionSetDetailDtoToContingentConditionSetUVModel(pvoModel);

		ContingentConditionSetUVModel retModel = contingentConditionSetService.add(model);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ContingentConditionSetDetailDto pvoModel, UriComponentsBuilder ucb) {

		ContingentConditionSetUVModel model = contingentConditionSetMapper
				.PortoflioConditionSetDetailDtoToContingentConditionSetUVModel(pvoModel);

		ContingentConditionSetUVModel retModel = contingentConditionSetService.update(model.getSysSeq(), model);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		contingentConditionSetService.delete(id, pviversionNo);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		contingentConditionSetService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(), 0);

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
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		contingentConditionSetService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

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
