package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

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
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoGridDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitService;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.goods.GoodsModel;

@RestController
@RequestMapping("/ctrylimittypeinfo")
public class CtryLimitTypeInfoController extends BaseController<CtryLimitTypeInfoUVModel> {

	@Autowired
	private CtryLimitTypeInfoUVService ctryLimitTypeInfoUVService;
	private CtryLimitTypeInfoService ctryLimitTypeInfoService;
	private CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper;
	private CtryLimitService ctryLimitService;

	@Autowired
	private MessageSource messageSource;

	public CtryLimitTypeInfoController(CtryLimitTypeInfoUVService ctryLimitTypeInfoUVService,
			CtryLimitTypeInfoService ctryLimitTypeInfoService, CtryLimitService ctryLimitService,
			CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper) {
		super(ctryLimitTypeInfoUVService);
		this.ctryLimitTypeInfoUVService = ctryLimitTypeInfoUVService;
		this.ctryLimitTypeInfoService = ctryLimitTypeInfoService;
		this.ctryLimitService = ctryLimitService;
		this.ctryLimitTypeInfoMapper = ctryLimitTypeInfoMapper;

	}

	@GetMapping("")
	public ResponseEntity<CorrRiskResponse> getAll() {
		Iterable<CtryLimitTypeInfoUVModel> cbInfo = ctryLimitTypeInfoUVService.getAll();

		// List <CBLimitTypeInfoGridDto> dtoList;
		// dtoList =
		// cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoGridDtos(cbInfo) ;

		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoGridDtos(cbInfo), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		CtryLimitTypeInfoUVModel cbInfo = ctryLimitTypeInfoUVService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModelDetailDto(cbInfo),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {

		/* Temp SMH
		List<CtryLimitTypeInfoUVModel> retModel = ctryLimitTypeInfoUVService.getDetailGrid(id);
		CorrRiskResponse response = new CorrRiskResponse(
				ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModelDetailDtos(retModel),
				HttpStatus.OK);
		return ResponseEntity.ok(response);
		 */
		
		List<CtryLimitTypeInfoUVModel> retModel = ctryLimitTypeInfoUVService.getDetailGrid(id);
		List<CtryLimitTypeInfoGridDto> toList = ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoGridDtos(retModel);
		Collections.sort(toList, Comparator.comparingInt(CtryLimitTypeInfoGridDto::getSortOrder));
		
		CorrRiskResponse response = new CorrRiskResponse(toList, HttpStatus.OK);
		return ResponseEntity.ok(response);
//		Pageable pageable;
//	if (gridRequestObject.getSort() != null)
//		pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
//	else
//		pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
//	
//	// To disable the paging 
//	pageable = Pageable.unpaged();
//	
//	Page<CBLimitTypeInfoModel> cbInfo = cbLimitTypeInfoService.getGrid(pageable);
//	List<CBLimitTypeInfoGridDto> toList = cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoGridDtos(cbInfo);
//	Page<CBLimitTypeInfoGridDto> pagedResponse = new PageImpl<>(toList, pageable, cbInfo.getTotalElements());
//	
		// CorrRiskResponse response = new CorrRiskResponse(pagedResponse,
		// HttpStatus.OK);
		// return ResponseEntity.ok(response);

	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		CorrRiskResponse response;
		CtryLimitTypeInfoModel cbLimitTypeInfoModel = ctryLimitTypeInfoService.verify(pUpdateRequest.getSysSeq());

		if (cbLimitTypeInfoModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {

			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK, message, false);
			ctryLimitService.updateStatus(pUpdateRequest.getPrntLmtSysSeq(), pUpdateRequest.getPrntLmtVersionNo(),
					EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		System.out.println("cb syslimittype info = " + pUpdateRequest.getSysSeq());
		CorrRiskResponse response;
		if ((ctryLimitTypeInfoService.revertChanges(pUpdateRequest.getSysSeq())) == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			ctryLimitService.updateStatus(pUpdateRequest.getPrntLmtSysSeq(), pUpdateRequest.getPrntLmtVersionNo(),
					EnmSysTask.MODIFY, EnmSysStatus.Modified);

			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PostMapping("/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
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

		Page<CtryLimitTypeInfoModel> cbInfo = ctryLimitTypeInfoService
				.getLookup(Long.parseLong(gridRequestObject.getLookupArgs().get("cbLmtSysSeq").toString()), pageable);
		;
		List<CtryLimitTypeInfoGridDto> toList = ctryLimitTypeInfoMapper
				.CtryLimitTypeInfoModelToCtryLimitTypeInfoGridDtos(cbInfo);
		Collections.sort(toList, Comparator.comparingInt(CtryLimitTypeInfoGridDto::getSortOrder));
		
		Page<CtryLimitTypeInfoGridDto> pagedResponse = new PageImpl<>(toList, pageable, cbInfo.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitTypeInfoDetailDto pvoModel, UriComponentsBuilder ucb) {

		CtryLimitTypeInfoUVModel model = ctryLimitTypeInfoMapper
				.CtryLimitTypeInfoDetailDtoToCtryLimitTypeInfoUVModel(pvoModel);

		System.out.println("before add");
		model.setStatus(EnmSysStatus.Entered.getStatusIdInt());
		CtryLimitTypeInfoUVModel retModel = ctryLimitTypeInfoUVService.add(model);
		ctryLimitTypeInfoService.verify(retModel.getSysSeq());
		System.out.println("after add");
		ctryLimitService.updateStatus((pvoModel.getCtryLmtSysSeq()).longValue(), pvoModel.getCtryLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);

		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CtryLimitTypeInfoDetailDto pvoModel, UriComponentsBuilder ucb) {

		CtryLimitTypeInfoUVModel model = ctryLimitTypeInfoMapper
				.CtryLimitTypeInfoDetailDtoToCtryLimitTypeInfoUVModel(pvoModel);
		model.setStatus(EnmSysStatus.Modified.getStatusIdInt());
		CtryLimitTypeInfoUVModel retModel = ctryLimitTypeInfoUVService.update(model.getSysSeq(), model);
		ctryLimitTypeInfoService.verify(retModel.getSysSeq());
		ctryLimitService.updateStatus((pvoModel.getCtryLmtSysSeq()).longValue(), pvoModel.getCtryLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);

		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("prntLmtSysSeq") int pviprntLmtSysSeq,
			@RequestParam("prntLmtVersionNo") int pviprntLmtVersionNo) {

		ctryLimitTypeInfoService.delete(id);
		ctryLimitTypeInfoUVService.delete(id);
		ctryLimitService.updateStatus(pviprntLmtSysSeq, pviprntLmtVersionNo, EnmSysTask.MODIFY, EnmSysStatus.Modified);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
