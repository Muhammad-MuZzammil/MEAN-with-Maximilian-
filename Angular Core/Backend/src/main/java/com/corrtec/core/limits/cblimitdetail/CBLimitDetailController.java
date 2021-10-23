/**
 * 
 */
package com.corrtec.core.limits.cblimitdetail;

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
import com.corrtec.core.limits.cblimit.CBLimitRepository;
import com.corrtec.core.limits.cblimit.CBLimitService;
import com.corrtec.core.limits.common.Calculations;

/**
 * @author SHAHID ALI
 *
 */

@RestController
@RequestMapping("/cblimitdetail")
public class CBLimitDetailController extends BaseController<CBLimitDetailUVModel> {

	@Autowired
	private MessageSource messageSource;

	@Autowired
	CBLimitDetailUVService cbLimitDetailUVService;
	CBLimitDetailService cbLimitDetailService;
	CBLimitService cbLimitService;
	CBLimitDetailMapper cbLimitDetailMapper;
	CBLimitRepository cBLimitRepository;
	//DealActionOnLimit dealActionOnLimit;
//	DealActionCustTrans dealActionCtryTrans;
	//DealActionCustTrans dealActionCustTrans;
	//DealActionCustTransDistribution dealActionCustTransDistribution;

	public CBLimitDetailController(CBLimitDetailUVService cbLimitDetailUVService,
			CBLimitDetailService cbLimitDetailService, CBLimitService cbLimitService,
			CBLimitDetailMapper cbLimitDetailMapper,
			CBLimitRepository cBLimitRepository
			//,DealActionCustTrans dealActionCustTrans
			//,DealActionCustTransDistribution dealActionCustTransDistribution
			) {
		super(cbLimitDetailUVService);
		this.cbLimitDetailService = cbLimitDetailService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailMapper = cbLimitDetailMapper;
		this.cBLimitRepository =cBLimitRepository;
//		this.dealActionCtryTrans = dealActionCtryTrans;
		//this.dealActionCustTrans = dealActionCustTrans;
		//this.dealActionCustTransDistribution = dealActionCustTransDistribution;

	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<CBLimitDetailUVModel> cbLimitDetailModel = cbLimitDetailUVService.getAll();

		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailGridDtos(cbLimitDetailModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		// cbLimitDetailUVService.autocreateLimit(id);
		//System.out.println(">>>>>>>>>>>>>>>>>Before Load Data");
		//dealActionCustTransDistribution.executeWorkFlow(Long.valueOf("68951"),EnumDealType.D,Long.valueOf("2"),EnmSysStatus.Submitted,EnmSysStatus.Submitted);
		//System.out.println(">>>>>>>>>>>>>>>>>After Load Data");
		System.out.println("SHD-getDetail");
		CBLimitDetailUVModel retModel = cbLimitDetailUVService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailDto(retModel), HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "{id}/grid")
	public ResponseEntity<CorrRiskResponse> getDetailGrid(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<CBLimitDetailUVModel> retModel = cbLimitDetailUVService.getDetailGrid(id);
		
		List<CBLimitDetailDto> retDto = cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailDtos(retModel);
		
		CorrRiskResponse response = new CorrRiskResponse(retDto	, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

//	
//	@GetMapping(value="reservelookup/{id}")
//	public ResponseEntity<CorrRiskResponse> getReservationLookup(@RequestHeader("locale") Locale locale, @PathVariable Long id)
//	{
//		List<CBLimitDetailUVModel> retModel = cbLimitDetailUVService.getDetailGrid(id);
//		
//		System.out.println("before dto");
//		CorrRiskResponse response = new CorrRiskResponse(cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailDtos(retModel),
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
//		CBLimitDetailUVModel cbLimitDetailModel = cbLimitDetailUVService.getDetail(id);
//		
//		CorrRiskResponse response = new CorrRiskResponse(cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailDto(cbLimitDetailModel),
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
		System.out.println("SHD-getGrid");

		Page<CBLimitDetailUVModel> cbLimitDetailModel = cbLimitDetailUVService.getGrid(pageable);
		System.out.println("After data fetch from sql");
		List<CBLimitDetailGridDto> toList = cbLimitDetailMapper
				.CBLimitDetailUVModelToCBLimitDetailGridDtos(cbLimitDetailModel);
		Page<CBLimitDetailGridDto> pagedResponse = new PageImpl<>(toList, pageable,
				cbLimitDetailModel.getTotalElements());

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

		Page<CBLimitDetailModel> cbLimitDetailModel = cbLimitDetailService.getGridForReservation(
				Long.parseLong(gridRequestObject.getLookupArgs().get("masterLmtSysSeq").toString()), pageable);

		List<CBLimitDetailLookupDto> toList = cbLimitDetailMapper
				.CBLimitDetailModelToCBLimitDetailLookupDtos(cbLimitDetailModel);
		
		Collections.sort(toList, Comparator.comparingInt(CBLimitDetailLookupDto::getSortOrder));
		
		Page<CBLimitDetailLookupDto> pagedResponse = new PageImpl<>(toList, pageable,
				cbLimitDetailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@GetMapping(value = "{id}/reservationtenors")
	public ResponseEntity<CorrRiskResponse> getReservationTenors(@RequestHeader("locale") Locale locale,
			@PathVariable Long id) {
		List<CBLimitDetailModel> retModel = cbLimitDetailService.getReservationTenors(id);

		System.out.println("before dto");
		CorrRiskResponse response = new CorrRiskResponse(
				cbLimitDetailMapper.CBLimitDetailModelToCBLimitDetailLookupDtos(retModel), HttpStatus.OK);
		System.out.println("after dto");
		// System.out.println();
		// CorrRiskResponse response = new CorrRiskResponse(retModel,HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CBLimitDetailDto pvoModelDto, UriComponentsBuilder ucb) {

		// CBLimitDetailUVModel model =new CBLimitDetailUVModel();
		// //=cbLimitDetailUVService.prepareLimitDetailModel(pvoModel);

		CBLimitDetailUVModel model = cbLimitDetailMapper.CBLimitDetailDtoToCBLimitDetailUVModel(pvoModelDto);
		// model = cbLimitDetailUVService.calculateTenor(model);
		// cbLimitDetailUVService.ValidateLimit(model);
		CBLimitDetailUVModel retModel = cbLimitDetailUVService.prepareLimitDetailModel(model);
		if(cBLimitRepository.existsById(model.getMasterLmtSysSeq())) {
		cbLimitService.updateParentStatus(retModel.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		String message = messageSource.getMessage("Object.tskAdd", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		return ResponseEntity.ok(response);
	}

//	@PostMapping("")
//	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid List<CBLimitDetailDto> pvoModel, UriComponentsBuilder ucb) {
//
//		
//		List<CBLimitDetailUVModel> model = cbLimitDetailMapper.CBLimitDetailDtoToCBLimitDetailUVModels(pvoModel);
//		
//		List<CBLimitDetailUVModel> retModel = (List<CBLimitDetailUVModel>) cbLimitDetailUVService.addAll(model);
//		
//		CorrRiskResponse response = new CorrRiskResponse(retModel.get(0).getSysSeq(), HttpStatus.CREATED);
//		return ResponseEntity.ok(response);
//	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid CBLimitDetailDto pvoModelDto, UriComponentsBuilder ucb) {

		CBLimitDetailUVModel model = cbLimitDetailMapper.CBLimitDetailDtoToCBLimitDetailUVModel(pvoModelDto);
		// cbLimitDetailUVService.ValidateLimit(model);
		System.out.println(    model.getCodeValueSysSeq()       + "shahid" +  model.getCodeValueSysSeq().substring(0,model.getCodeValueSysSeq().lastIndexOf(',') )  );
		model.setCodeValueSysSeq(  model.getCodeValueSysSeq().substring(0,model.getCodeValueSysSeq().lastIndexOf(',') ));

		CBLimitDetailUVModel retModel = cbLimitDetailUVService.prepareLimitDetailModel(model);
		if(cBLimitRepository.existsById(model.getMasterLmtSysSeq())) {
		cbLimitService.updateParentStatus(retModel.getMasterLmtSysSeq(), pvoModelDto.getMasterLmtVersionNo(),
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @PathVariable long id,
			@RequestParam("prntLmtSysSeq") int pviprntLmtSysSeq,
			@RequestParam("prntLmtVersionNo") int pviprntLmtVersionNo) {
//		System.out.println("affffffffffffffffffffffffff");
//		System.out.println("?????????????"+pUpdateRequest);
		cbLimitDetailUVService.deleted(id);
//
		if(cBLimitRepository.existsById((long) pviprntLmtSysSeq)) {
		cbLimitService.updateParentStatus(pviprntLmtSysSeq, pviprntLmtVersionNo,
				EnmSysTask.MODIFY, EnmSysStatus.Modified);
		}
		cbLimitService.updateStatus(pviprntLmtSysSeq, pviprntLmtVersionNo, EnmSysTask.MODIFY, EnmSysStatus.Modified);
		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		long retval = 1;
		cbLimitDetailUVService.verify(pUpdateRequest.getSysSeq());
		// CBLimitDetailUVModel retModel = null;
		// retModel = (CBLimitDetailUVModel)
		// cbLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			cbLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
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
		cbLimitDetailUVService.revertChanges(pUpdateRequest.getSysSeq());

		// CBLimitDetailUVModel retModel = null;
		// retModel = (CBLimitDetailUVModel)
		// cbLimitDetailUVService.updateStatus(pUpdateRequest.getSysSeq(),
		// pUpdateRequest.getVersionNo(),
		// EnmSysTask.VERIFY,
		// EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retval == 0) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
//			cbLimitService.updateStatus( pUpdateRequest.getPrntLmtSysSeq() , pUpdateRequest.getPrntLmtVersionNo() ,EnmSysTask.MODIFY,EnmSysStatus.Modified);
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
	
//	@PutMapping("/updateTest")
//	public ResponseEntity<CorrRiskResponse> updateB(@RequestHeader("locale") Locale locale, UriComponentsBuilder ucb) {
//		
//		List<CBLimitDetailModel> listModel = (List<CBLimitDetailModel>) cbLimitDetailService.Test(23257, 2);
////		List<CBLimitDetailModel> listModel = (List<CBLimitDetailModel>) cbLimitDetailService.getAll();
//		List<CBLimitDetailModel> customListmodel = new ArrayList<CBLimitDetailModel>();
////		customListmodel = listModel;
//		customListmodel.add(0, listModel.get(0));
////		customListmodel.add(0, listModel.get(1));
////		customListmodel.add(0, listModel.get(2));
////		customListmodel.add(1, listModel.get(1));
//		System.out.println("listModel");
//		System.out.println(customListmodel);
////		customListmodel.get(0).setCummAlloc(new BigDecimal(111));
////		customListmodel.get(1).setCummAlloc(new BigDecimal(20));
////		customListmodel.get(2).setCummAlloc(new BigDecimal(30));
//		
//		listModel.get(0).setCummAlloc(new BigDecimal(10));
//		System.out.println("sysSeqsss" + listModel.get(0).getSysSeq());
////		listModel.get(1).setCummAlloc(new BigDecimal(20));
////		System.out.println("sysSeqsss" + listModel.get(1).getSysSeq());
////		listModel.get(2).setCummAlloc(new BigDecimal(30));
////		System.out.println("sysSeqsss" + listModel.get(2).getSysSeq());
////		customListmodel.get(0).setGdsName("ABCaaaaaaaaaaaaaa");
//		System.out.println("listModelEdited");
//		System.out.println(customListmodel);
//		List<CBLimitDetailModel> retModel = (List<CBLimitDetailModel>) cbLimitDetailService.updateB(listModel);
//		System.out.println("retModel");
//		System.out.println(retModel);
//		String message = messageSource.getMessage("Object.tskModify", null, locale);
//		CorrRiskResponse response = new CorrRiskResponse(retModel, HttpStatus.OK, message, false);
//		return ResponseEntity.ok(response);
//	}

}
