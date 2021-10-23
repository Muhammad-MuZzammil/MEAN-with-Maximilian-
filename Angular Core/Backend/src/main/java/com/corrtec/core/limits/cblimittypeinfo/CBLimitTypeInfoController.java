package com.corrtec.core.limits.cblimittypeinfo;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.persistence.EntityNotFoundException;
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
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeGridDto;
import com.corrtec.core.limits.cblimit.CBLimitService;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.goods.GoodsModel;

import reactor.core.Exceptions;

@RestController
@RequestMapping("/cblimittypeinfo")
public class CBLimitTypeInfoController extends BaseController<CBLimitTypeInfoUVModel> {

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private CBLimitTypeInfoUVService cbLimitTypeInfoUVService;
	private CBLimitTypeInfoService cbLimitTypeInfoService;
	private CBLimitTypeInfoMapper cbLimitTypeInfoMapper;
	private CBLimitService cbLimitService;

	public CBLimitTypeInfoController(CBLimitTypeInfoUVService cbLimitTypeInfoUVService,
			CBLimitTypeInfoService cbLimitTypeInfoService, CBLimitService cbLimitService,
			CBLimitTypeInfoMapper cbLimitTypeInfoMapper) {
		super(cbLimitTypeInfoUVService);
		this.cbLimitTypeInfoUVService = cbLimitTypeInfoUVService;
		this.cbLimitTypeInfoService = cbLimitTypeInfoService;
		this.cbLimitService = cbLimitService;
		this.cbLimitTypeInfoMapper = cbLimitTypeInfoMapper;

	}

	@GetMapping("")
	public ResponseEntity<CorrRiskResponse> getAll() {
		Iterable<CBLimitTypeInfoUVModel> cbInfo = cbLimitTypeInfoUVService.getAll();

		// List <CBLimitTypeInfoGridDto> dtoList;
		// dtoList =
		// cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoGridDtos(cbInfo) ;

		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoGridDtos(cbInfo), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		CBLimitTypeInfoUVModel cbInfo = cbLimitTypeInfoUVService.getDetail(id);

		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoModelDetailDto(cbInfo), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {

		/* Temp SMH 
		List<CBLimitTypeInfoUVModel> retModel = cbLimitTypeInfoUVService.getDetailGrid(id);
		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoModelDetailDtos(retModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
		*/
		
		
		List<CBLimitTypeInfoUVModel> retModel = cbLimitTypeInfoUVService.getDetailGrid(id);
		List<CBLimitTypeInfoGridDto> toList = cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoGridDtos(retModel);
		Collections.sort(toList, Comparator.comparingInt(CBLimitTypeInfoGridDto::getSortOrder));
		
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

		// System.out.println("cb syslimittype info = " + pUpdateRequest.getSysSeq());
		CorrRiskResponse response;
		CBLimitTypeInfoModel cbLimitTypeInfoModel = cbLimitTypeInfoService.verify(pUpdateRequest.getSysSeq());
		System.out.println("in controller " + cbLimitTypeInfoModel);
		if (cbLimitTypeInfoModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//					response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK, message, false);
			// System.out.println("before parent status ");
			// System.out.println(pUpdateRequest.getUpdateArgs().get("prntLmtSysSeq").toString());
			// pUpdateRequest.getUpdateArgs().get("prntLmtVersionNo").toString()

			// cbLimitService.updateStatus(
			// Long.parseLong(pUpdateRequest.getUpdateArgs().get("prntLmtSysSeq").toString())
			// ,
			// Integer.parseInt(pUpdateRequest.getUpdateArgs().get("prntLmtVersionNo").toString())
			// ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
			cbLimitService.updateStatus(pUpdateRequest.getPrntLmtSysSeq(), pUpdateRequest.getPrntLmtVersionNo(),
					EnmSysTask.MODIFY, EnmSysStatus.Modified);
			System.out.println("after parent status ");
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/revert")
	public ResponseEntity<CorrRiskResponse> revert(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		System.out.println("cb syslimittype info = " + pUpdateRequest.getSysSeq());
		CorrRiskResponse response;
		if ((cbLimitTypeInfoService.revertChanges(pUpdateRequest.getSysSeq())) == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//					response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK);
			String message = messageSource.getMessage("Object.tskRevert", null, locale);
			response = new CorrRiskResponse(pUpdateRequest.getSysSeq(), HttpStatus.OK, message, false);
			cbLimitService.updateStatus(pUpdateRequest.getPrntLmtSysSeq(), pUpdateRequest.getPrntLmtVersionNo(),
					EnmSysTask.MODIFY, EnmSysStatus.Modified);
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

		Page<CBLimitTypeInfoModel> cbInfo = cbLimitTypeInfoService
				.getLookup(Long.parseLong(gridRequestObject.getLookupArgs().get("cbLmtSysSeq").toString()), pageable);

		List<CBLimitTypeInfoGridDto> toList = cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoGridDtos(cbInfo);
		
		Collections.sort(toList, Comparator.comparingInt(CBLimitTypeInfoGridDto::getSortOrder));
		
		Page<CBLimitTypeInfoGridDto> pagedResponse = new PageImpl<>(toList, pageable, cbInfo.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CBLimitTypeInfoDetailDto pvoModel, UriComponentsBuilder ucb) {

		CBLimitTypeInfoUVModel model = cbLimitTypeInfoMapper.CBLimitTypeInfoDetailDtoToCBLimitTypeInfoUVModel(pvoModel);

		model.setStatus(EnmSysStatus.Entered.getStatusIdInt());
		CBLimitTypeInfoUVModel retModel = cbLimitTypeInfoUVService.add(model);
		cbLimitTypeInfoService.verify(retModel.getSysSeq());
		System.out.println("after add");
		cbLimitService.updateStatus((pvoModel.getCbLmtSysSeq()).longValue(), pvoModel.getCbLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		
		
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED);
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.CREATED, message,
				false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CBLimitTypeInfoDetailDto pvoModel, UriComponentsBuilder ucb) {

		System.out.println("in update");
		CBLimitTypeInfoUVModel model = cbLimitTypeInfoMapper.CBLimitTypeInfoDetailDtoToCBLimitTypeInfoUVModel(pvoModel);
		model.setStatus(EnmSysStatus.Modified.getStatusIdInt());
		CBLimitTypeInfoUVModel retModel = cbLimitTypeInfoUVService.update(model.getSysSeq(), model);
		cbLimitTypeInfoService.verify(retModel.getSysSeq());
		cbLimitService.updateStatus((pvoModel.getCbLmtSysSeq()).longValue(), pvoModel.getCbLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq().longValue(), HttpStatus.OK, message,
				false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("prntLmtSysSeq") int pviprntLmtSysSeq,
			@RequestParam("prntLmtVersionNo") int pviprntLmtVersionNo) {

		cbLimitTypeInfoService.delete(id);

		cbLimitTypeInfoUVService.delete(id);
		cbLimitService.updateStatus(pviprntLmtSysSeq, pviprntLmtVersionNo, EnmSysTask.MODIFY, EnmSysStatus.Modified);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
