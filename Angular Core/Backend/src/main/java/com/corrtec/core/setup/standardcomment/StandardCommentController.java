/**
 * 
 */
package com.corrtec.core.setup.standardcomment;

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
import com.corrtec.core.setup.cu.CUDetailDto;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;
import com.corrtec.core.setup.sector.SectorGridDto;
import com.corrtec.core.setup.sector.SectorMapper;
import com.corrtec.core.setup.sector.SectorModel;

/**
 * @author asad
 *
 */

@RestController
@RequestMapping("/standardcomment")
public class StandardCommentController extends BaseController<StandardCommentModel> {

	@Autowired
	private MessageSource messageSource;

	private StandardCommentService standardcommentService;
	private StandardCommentMapper standardcommentMapper;

	@Autowired
	public StandardCommentController(StandardCommentService standardcommentService, StandardCommentMapper standardcommentMapper) {
		super(standardcommentService);
		this.standardcommentService = standardcommentService;
		this.standardcommentMapper = standardcommentMapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
		
		Iterable<StandardCommentModel> std_rest = standardcommentService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(std_rest, HttpStatus.OK );
				
		return ResponseEntity.ok(response);
		
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<StandardCommentModel> standardcomment = standardcommentService.getGrid(pageable);

		List<StandardCommentGridDto> dtoList = standardcommentMapper.StandardCommentModelToStandardCommentGridDtos(standardcomment);
	//	List<SiteGridDto> dtoList = convertSiteModelToSiteGridDto(site);
		Page<StandardCommentGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, standardcomment.getTotalElements());
		
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK );		
		return ResponseEntity.ok(response);
		
		
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public  ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		
		StandardCommentModel std_rest = standardcommentService.getDetail(id);
		StandardCommentDetailDto standardCommentDetailDto = standardcommentMapper.ConvertStandardCommentModelToStandardCommentDetailDto(std_rest);
		CorrRiskResponse response = new CorrRiskResponse(standardCommentDetailDto, HttpStatus.OK );				
		return ResponseEntity.ok(response);
	}
	

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid StandardCommentDetailDto model, UriComponentsBuilder ucb) {

		StandardCommentModel retModel = null;
		StandardCommentModel modelobj = standardcommentMapper.ConvertStandardCommentDetailDtoToStandardCommentModel(model);

		retModel = (StandardCommentModel) standardcommentService.add(modelobj);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid StandardCommentDetailDto model, UriComponentsBuilder ucb) {

		StandardCommentModel retModel = null;
		StandardCommentModel modelobj = standardcommentMapper.ConvertStandardCommentDetailDtoToStandardCommentModel(model);
		retModel = (StandardCommentModel) standardcommentService.update(modelobj.getSysSeq(), modelobj);
		
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {
		
		standardcommentService.delete(pvlsysSeq,pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}
	
	
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		StandardCommentModel retModel = null;
		retModel = (StandardCommentModel) standardcommentService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate,
				EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		StandardCommentModel retModel = null;
		retModel = (StandardCommentModel) standardcommentService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate,
				EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		StandardCommentModel retModel = null;
		retModel = (StandardCommentModel) standardcommentService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY,
				EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}
	
	
	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
	
}
