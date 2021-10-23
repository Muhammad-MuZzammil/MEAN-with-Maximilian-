/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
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
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitService;

/**
 * @author SHAHID ALI
 *
 */

@RestController
@RequestMapping("/ctrylimitdetail")
public class CtryLimitDetailController extends BaseController<CtryLimitDetailUVModel> {

	@Autowired
	CtryLimitDetailUVService ctryLimitDetailUVService;
	CtryLimitDetailService ctryLimitDetailService;
	CtryLimitService ctryLimitService;
	CtryLimitDetailMapper ctryLimitDetailMapper;
	CtryLimitRepository ctryLimitRepository;

	@Autowired
	private MessageSource messageSource;

	public CtryLimitDetailController(CtryLimitDetailUVService ctryLimitDetailUVService,
			CtryLimitDetailService ctryLimitDetailService, CtryLimitService ctryLimitService,
			CtryLimitDetailMapper ctryLimitDetailMapper,
			CtryLimitRepository ctryLimitRepository) {
		super(ctryLimitDetailUVService);
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.ctryLimitService = ctryLimitService;
		this.ctryLimitDetailMapper = ctryLimitDetailMapper;
		this.ctryLimitRepository = ctryLimitRepository;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CtryLimitDetailUVModel> ctryLimitDetailModel = ctryLimitDetailUVService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailGridDtos(ctryLimitDetailModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {
		// ctryLimitDetailUVService.autocreateLimit(id);

		CtryLimitDetailUVModel retModel = ctryLimitDetailUVService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailDto(retModel), HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<CtryLimitDetailUVModel> retModel = ctryLimitDetailUVService.getDetailGrid(id);
		
		
	

		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailDtos(retModel), HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

//	
//	@GetMapping(value="reservelookup/{id}")
//	public ResponseEntity<CorrRiskResponse> getReservationLookup(@RequestHeader("locale") Locale locale, @PathVariable Long id)
//	{
//		List<CtryLimitDetailUVModel> retModel = ctryLimitDetailUVService.getDetailGrid(id);
//		
//		System.out.println("before dto");
//		CorrRiskResponse response = new CorrRiskResponse(ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailDtos(retModel),
//						HttpStatus.OK);
//		System.out.println("after dto");
//		//System.out.println();
//		//CorrRiskResponse response = new CorrRiskResponse(retModel,HttpStatus.OK);
//		
//		return ResponseEntity.ok(response);
//	}

//	
//	@GetMapping(value="/{id}")
//	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id)
//	{
//		CtryLimitDetailUVModel ctryLimitDetailModel = ctryLimitDetailUVService.getDetail(id);
//		
//		CorrRiskResponse response = new CorrRiskResponse(ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailDto(ctryLimitDetailModel),
//						HttpStatus.OK);
//		
//		return ResponseEntity.ok(response);
//	}

	@PostMapping("/grid")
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

		Page<CtryLimitDetailUVModel> ctryLimitDetailModel = ctryLimitDetailUVService.getGrid(pageable);
		System.out.println("After data fetch from sql");
		List<CtryLimitDetailGridDto> toList = ctryLimitDetailMapper
				.CtryLimitDetailUVModelToCtryLimitDetailGridDtos(ctryLimitDetailModel);
		Page<CtryLimitDetailGridDto> pagedResponse = new PageImpl<>(toList, pageable,
				ctryLimitDetailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("/lookupforreservation")
	public ResponseEntity<CorrRiskResponse> getLookupForReservation(@RequestHeader("locale") Locale locale,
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

		Page<CtryLimitDetailModel> ctryLimitDetailModel = ctryLimitDetailService.getGridForReservation(
				Long.parseLong(gridRequestObject.getLookupArgs().get("masterLmtSysSeq").toString()), pageable);

		List<CtryLimitDetailLookupDto> toList = ctryLimitDetailMapper
				.CtryLimitDetailModelToCtryLimitDetailLookupDtos(ctryLimitDetailModel);
		Collections.sort(toList, Comparator.comparingInt(CtryLimitDetailLookupDto::getSortOrder));
		
		Page<CtryLimitDetailLookupDto> pagedResponse = new PageImpl<>(toList, pageable,
				ctryLimitDetailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "{id}/reservationtenors")
	public ResponseEntity<CorrRiskResponse> getReservationTenors(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<CtryLimitDetailModel> retModel = ctryLimitDetailService.getReservationTenors(id);

		System.out.println("before dto");
		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitDetailMapper.CtryLimitDetailModelToCtryLimitDetailLookupDtos(retModel), HttpStatus.OK);
		System.out.println("after dto");
		// System.out.println();
		// CorrRiskResponse response = new CorrRiskResponse(retModel,HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitDetailDto pvoModelDto, UriComponentsBuilder uctry) {

		// CtryLimitDetailUVModel model =new CtryLimitDetailUVModel();
		// //=ctryLimitDetailUVService.prepareLimitDetailModel(pvoModel);

		CtryLimitDetailUVModel model = ctryLimitDetailMapper.CtryLimitDetailDtoToCtryLimitDetailUVModel(pvoModelDto);
		// ctryLimitDetailUVService.ValidateLimit(model);
		
		//model.setCodeValueSysSeq(  model.getCodeValueSysSeq().substring(0,model.getCodeValueSysSeq().lastIndexOf(',') ));
		
		CtryLimitDetailUVModel retModel = ctryLimitDetailUVService.prepareLimitDetailModel(model);
		if(ctryLimitRepository.existsById(model.getMasterLmtSysSeq())) {
		ctryLimitService.updateParentStatus(pvoModelDto.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		// ctryLimitService.updateStatus(retModel.getMasterLmtSysSeq(),
		// pvoModelDto.getMasterLmtVersionNo(),EnmSysTask.MODIFY,EnmSysStatus.Modified);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

//	@PostMapping("")
//	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid List<CtryLimitDetailDto> pvoModel, UriComponentsBuilder uctry) {
//
//		
//		List<CtryLimitDetailUVModel> model = ctryLimitDetailMapper.CtryLimitDetailDtoToCtryLimitDetailUVModels(pvoModel);
//		
//		List<CtryLimitDetailUVModel> retModel = (List<CtryLimitDetailUVModel>) ctryLimitDetailUVService.addAll(model);
//		
//		CorrRiskResponse response = new CorrRiskResponse(retModel.get(0).getSysSeq(), HttpStatus.CREATED);
//		return ResponseEntity.ok(response);
//	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitDetailDto pvoModelDto, UriComponentsBuilder uctry) {

		CtryLimitDetailUVModel model = ctryLimitDetailMapper.CtryLimitDetailDtoToCtryLimitDetailUVModel(pvoModelDto);
		// ctryLimitDetailUVService.ValidateLimit(model);
		model.setCodeValueSysSeq(  model.getCodeValueSysSeq().substring(0,model.getCodeValueSysSeq().lastIndexOf(',') ));
		CtryLimitDetailUVModel retModel = ctryLimitDetailUVService.prepareLimitDetailModel(model);
		
		if(ctryLimitRepository.existsById(model.getMasterLmtSysSeq())) {
		ctryLimitService.updateParentStatus(pvoModelDto.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("prntLmtSysSeq") int pviprntLmtSysSeq,
			@RequestParam("prntLmtVersionNo") int pviprntLmtVersionNo) {
		ctryLimitDetailUVService.deleted(id);
		if(ctryLimitRepository.existsById((long) pviprntLmtSysSeq)) {
		ctryLimitService.updateParentStatus(pviprntLmtSysSeq, pviprntLmtVersionNo, EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder uctry) {

		long retval = 1;
		ctryLimitDetailUVService.verify(pUpdateRequest.getSysSeq());
		// CtryLimitDetailUVModel retModel = null;
		// retModel = (CtryLimitDetailUVModel)
		// ctryLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			ctryLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
//			response = new CorrRiskResponse(retval, HttpStatus.OK);

			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retval, HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder uctry) {

		long retval = 1;
		ctryLimitDetailUVService.revertChanges(pUpdateRequest.getSysSeq());

		// CtryLimitDetailUVModel retModel = null;
		// retModel = (CtryLimitDetailUVModel)
		// ctryLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			ctryLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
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
