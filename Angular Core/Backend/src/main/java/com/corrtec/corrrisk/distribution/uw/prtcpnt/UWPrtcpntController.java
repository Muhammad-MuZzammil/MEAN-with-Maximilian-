package com.corrtec.corrrisk.distribution.uw.prtcpnt;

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
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.*;
import com.corrtec.core.setup.country.CountryDetailDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.distribution.DistributionDetailDto;

/**
 * @author Syed Maqsood Hafeez
 *
 */

@RestController
@RequestMapping("/uwprtcpnt")
public class UWPrtcpntController extends BaseController<UWPrtcpntModel> {

	@Autowired
	UWPrtcpntService uwPrtcpntService;
	UWPrtcpntMapper uwPrtcpntMapper;
	private MessageSource messageSource;


	public UWPrtcpntController(UWPrtcpntService uwPrtcpntService, UWPrtcpntMapper uwPrtcpntMapper) {
		super();
		this.uwPrtcpntService = uwPrtcpntService;
		this.uwPrtcpntMapper = uwPrtcpntMapper;
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		UWPrtcpntModel uwPrtcpntModel = uwPrtcpntService.getDetail(id);
		UWPrtcpntDto  uwPrtcpntDto = uwPrtcpntMapper.UWPrtcpntModelToUWPrtcpntDto(uwPrtcpntModel);
		
		CorrRiskResponse response = new CorrRiskResponse(uwPrtcpntDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/exuwgrid")
	public ResponseEntity<CorrRiskResponse> getUWGrid(@RequestHeader("locale") Locale locale,
			@RequestBody DAAdealRequestModel model, UriComponentsBuilder ucb) {
		
		
		long dealSysSeq  = model.getLongData().get("dealSysSeq") ;
		int dealTypeSysSeq = model.getIntData().get("dealTypeSysSeq");
		long agrSysSeq = model.getLongData().get("agrSysSeq") ;
		long brSysSeq = model.getLongData().get("brSysSeq") ;
		
		List<UWPrtcpntDto> utPrtcpntGrid = uwPrtcpntService.getUnderWriterList(dealSysSeq, dealTypeSysSeq, agrSysSeq, brSysSeq );
		
		CorrRiskResponse response = new CorrRiskResponse(utPrtcpntGrid, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/exuwgrid1")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		//pageable = PageRequest.of((int)gridRequestObject.getLookupArgs().get("page"), (int)gridRequestObject.getLookupArgs().get("size"));

		

		// To disable the paging
		pageable = Pageable.unpaged();

		
		long dealSysSeq  = (Long.valueOf(gridRequestObject.getLookupArgs().get("dealSysSeq").toString())) ;
		int dealTypeSysSeq = (int) gridRequestObject.getLookupArgs().get("dealTypeSysSeq");
		long agrSysSeq = (Long.valueOf(gridRequestObject.getLookupArgs().get("agrSysSeq").toString())) ;
		long brSysSeq = (Long.valueOf(gridRequestObject.getLookupArgs().get("brSysSeq").toString())) ;
		
		List<UWPrtcpntDto> utPrtcpntGrid = uwPrtcpntService.getUnderWriterList(dealSysSeq, dealTypeSysSeq, agrSysSeq, brSysSeq );
		
		Page<UWPrtcpntDto> pagedResponse = new PageImpl<>(utPrtcpntGrid, pageable, utPrtcpntGrid.size());
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@GetMapping("/exuwgrid/{id}/{brSysSeq}")
	public ResponseEntity<CorrRiskResponse> getExUWGrid(@RequestHeader("locale") Locale locale, @PathVariable Long id, @PathVariable Long brSysSeq) {

		List<UWPrtcpntDto> utPrtcpntGrid = uwPrtcpntService.getUnderWriterList2(id, brSysSeq );
		//uwSysSeq
		
		CorrRiskResponse response = new CorrRiskResponse(utPrtcpntGrid, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@GetMapping("/exuwgrid1/{id}")
	public ResponseEntity<CorrRiskResponse> getExUWGrid1(@RequestHeader("locale") Locale locale, @PathVariable Long id) {

		CPViewMoreDetailDto utPrtcpntGrid = uwPrtcpntService.getUnderWriterList1(id);
		//uwSysSeq
		
		CorrRiskResponse response = new CorrRiskResponse(utPrtcpntGrid, HttpStatus.OK);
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
