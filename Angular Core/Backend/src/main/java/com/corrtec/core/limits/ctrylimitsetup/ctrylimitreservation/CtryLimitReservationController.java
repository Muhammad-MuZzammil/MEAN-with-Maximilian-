package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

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
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoDetailDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoGridDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author M. ALI
 *
 */

@RestController
@RequestMapping("/ctrylimitreservation")
public class CtryLimitReservationController extends BaseController<CtryLimitReservationUVModel> {

	@Autowired
	CtryLimitReservationUVService ctryLimitReservationService;
	CtryLimitReservationMapper ctryLimitReservationMapper;

	@Autowired
	private MessageSource messageSource;

	public CtryLimitReservationController(CtryLimitReservationUVService ctryLimitReservationService,
			CtryLimitReservationMapper ctryLimitReservationMapper) {
		super(ctryLimitReservationService);
		this.ctryLimitReservationService = ctryLimitReservationService;
		this.ctryLimitReservationMapper = ctryLimitReservationMapper;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CtryLimitReservationUVModel> ctryLimitReservationModel = ctryLimitReservationService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(ctryLimitReservationMapper
				.CtryLimitReservationUVModelToCtryLimitReservationGridDtos(ctryLimitReservationModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {
		CtryLimitReservationDetailDto ctryLimitReservationDetail = ctryLimitReservationService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(ctryLimitReservationDetail, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		List<CtryLimitReservationGridDto> ctryLimitReservationGrid = ctryLimitReservationService.getGrid(id);

		CorrRiskResponse response = new CorrRiskResponse(ctryLimitReservationGrid, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitReservationDetailDto pvoModel, UriComponentsBuilder ucb) {

		CtryLimitReservationUVModel model = ctryLimitReservationMapper
				.CtryLimitReservationDetailDtoToCtryLimitReservationUVModel(pvoModel);

		CtryLimitReservationUVModel retModel = ctryLimitReservationService.add(model);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

//	@PostMapping("")
//	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid List<CBLimitReservationDto> pvoModel, UriComponentsBuilder ucb) {
//
//		
//		List<CBLimitReservationUVModel> model = cbLimitReservationMapper.CBLimitReservationDtoToCBLimitReservationUVModels(pvoModel);
//		
//		List<CBLimitReservationUVModel> retModel = (List<CBLimitReservationUVModel>) cbLimitReservationService.addAll(model);
//		
//		CorrRiskResponse response = new CorrRiskResponse(retModel.get(0).getSysSeq(), HttpStatus.CREATED);
//		return ResponseEntity.ok(response);
//	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitReservationDetailDto pvoModel, UriComponentsBuilder ucb) {

		CtryLimitReservationUVModel model = ctryLimitReservationMapper
				.CtryLimitReservationDetailDtoToCtryLimitReservationUVModel(pvoModel);

		CtryLimitReservationUVModel retModel = ctryLimitReservationService.update(model.getSysSeq(), model);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("versionNo") int pviversionNo) {

		ctryLimitReservationService.delete(id);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		ctryLimitReservationService.verifyWithRevertChangesConsideration(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo());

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
		ctryLimitReservationService.revertChanges(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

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
