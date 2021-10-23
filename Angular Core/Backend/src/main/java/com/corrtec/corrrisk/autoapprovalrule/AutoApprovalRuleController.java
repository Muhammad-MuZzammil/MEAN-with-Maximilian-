/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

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
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineService;
import com.corrtec.corrrisk.autoapprovalrule.dealautoapprovalaudit.DealAutoApprovalAuditModel;

/**
 * @author asadsheikh
 *
 */

@RestController
@RequestMapping("/autoapprovalrule")
public class AutoApprovalRuleController extends BaseController<AutoApprovalRuleModel> {

	@Autowired
	private MessageSource messageSource;

	private AutoApprovalRuleService autoApprovalRuleService;
	private AutoApprovalRuleMapper autoApprovalRuleMapper;
	private AutoApprovalRoutineService autoApprovalRoutineSrv;
	
	@Autowired
	AutoApprovalRuleRepository autoApprovalRuleRepository;

	@Autowired
	public AutoApprovalRuleController(AutoApprovalRuleService autoApprovalRuleService,
			AutoApprovalRuleMapper autoApprovalRuleMapper, AutoApprovalRoutineService autoApprovalRoutineSr) {
		super(autoApprovalRuleService);
		this.autoApprovalRuleService = autoApprovalRuleService;
		this.autoApprovalRuleMapper = autoApprovalRuleMapper;
		this.autoApprovalRoutineSrv = autoApprovalRoutineSr;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<AutoApprovalRuleModel> autoapprule = autoApprovalRuleService.getAll();
		CorrRiskResponse response = new CorrRiskResponse(autoapprule, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/grid")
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

		Page<AutoApprovalRuleGridDto> autopprule = autoApprovalRuleService.getAutoApprovalRuleGrid(pageable);
		List<AutoApprovalRuleGridDto> toList = autopprule.getContent();
		Page<AutoApprovalRuleGridDto> pagedResponse = new PageImpl<>(toList, pageable, autopprule.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

	// TODO: Add methods for Associate STP routines and some condition set related
	// as well
	// Refer to Country and Country CU Controller classes.

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		AutoApprovalRuleModel autoAppRule = autoApprovalRuleService.getDetail(id);
		AutoApprovalRuleDetailDto autoAppRuleDto = autoApprovalRuleMapper.autoApprovalRuleModelToDetailDto(autoAppRule);

		CorrRiskResponse response = new CorrRiskResponse(autoAppRuleDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AutoApprovalRuleDetailDto detailDto, UriComponentsBuilder ucb)
	{

		AutoApprovalRuleModel retModel = null;
		AutoApprovalRuleModel model = autoApprovalRuleMapper.autoApprovalRuleDetailDtoToModel(detailDto);

		retModel = (AutoApprovalRuleModel) autoApprovalRuleService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid AutoApprovalRuleDetailDto detailDto, UriComponentsBuilder ucb) {

		AutoApprovalRuleModel retModel = null;
		AutoApprovalRuleModel model = autoApprovalRuleMapper.autoApprovalRuleDetailDtoToModel(detailDto);

		retModel = (AutoApprovalRuleModel) autoApprovalRuleService.update(model.getSysSeq(), model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		autoApprovalRuleService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		AutoApprovalRuleModel retModel = null;
		retModel = (AutoApprovalRuleModel) autoApprovalRuleService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		AutoApprovalRuleModel retModel = null;
		retModel = (AutoApprovalRuleModel) autoApprovalRuleService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		AutoApprovalRuleModel retModel = null;
		retModel = autoApprovalRuleService.verify(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/{id}/routine")
	public ResponseEntity<CorrRiskResponse> getAutoApprovalRoutineList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		List<AutoApprovalRoutineModel> modelList = autoApprovalRoutineSrv.getGrid(id);

		CorrRiskResponse response = new CorrRiskResponse(modelList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PutMapping(value = "/{id}/routine/associate")
	public ResponseEntity<CorrRiskResponse> associateRoutine(@RequestHeader("locale") Locale locale,
			@PathVariable long id,
			@RequestBody @Valid List<AutoApprovalRoutineModel> modelObj,
			UriComponentsBuilder ucb) {

		Iterable<AutoApprovalRoutineModel> modelObj2 = modelObj;
		
		Iterable<AutoApprovalRoutineModel> retModelList = autoApprovalRoutineSrv.addMultipleRoutines(modelObj2, id);
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(id);
		 if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
			
			autoApprovalRuleService.updateParentStatus(id, autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
		 }
		
		//Not needed for now because the .saveAll() call would save and return all entities
		//List<AutoApprovalRoutineModel> retModelList = autoApprovalRoutineSrv.getGrid(id);

		String message = messageSource.getMessage("Object.tskAssociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModelList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping(value = "/{id}/routine/{routineId}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateRoutine(@RequestHeader("locale") Locale locale,
			@PathVariable long id, @PathVariable long routineId) {

		autoApprovalRoutineSrv.deleteByAutoApprovalRuleIdAndRoutineId(id,routineId);

		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(id);
if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
	autoApprovalRuleService.updateParentStatus(id, autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
			
			
		}
		List<AutoApprovalRoutineModel> modelList = autoApprovalRoutineSrv.getGrid(id);
		

		String message = messageSource.getMessage("Object.tskDissociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(modelList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@GetMapping(value = "/autoapprovalaudit/{dealtypeid}/{id}")
	public ResponseEntity<CorrRiskResponse> getAutoApprovalAudit(@RequestHeader("locale") Locale locale, 
				@PathVariable long dealtypeid, @PathVariable long id) {

		DealAutoApprovalAuditModel dealAutoAppAuditModel = autoApprovalRuleService.getAutoApprovalAudit(dealtypeid, id);
		
		CorrRiskResponse response = new CorrRiskResponse(dealAutoAppAuditModel, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
