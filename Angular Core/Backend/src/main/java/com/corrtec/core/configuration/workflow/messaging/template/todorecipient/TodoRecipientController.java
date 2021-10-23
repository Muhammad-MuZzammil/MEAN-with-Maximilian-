package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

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

@RestController
@RequestMapping("/todoRecipients")
public class TodoRecipientController extends BaseController<TodoRecipientModel> {

	private TodoRecipientService todoRecipientsService;
	private TodoRecipientsMapper todoRecipientsMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public TodoRecipientController(TodoRecipientService todoRecipientsService,
			TodoRecipientsMapper todoRecipientsMapper) {
		super(todoRecipientsService);
		this.todoRecipientsService = todoRecipientsService;
		this.todoRecipientsMapper = todoRecipientsMapper;
	}

	/**
	 * This method returns the list of all records from a repository. No column or
	 * row filtering would be applied while fetching the records.
	 * 
	 * @return A response Entity, containing a customized response object
	 *         {@link com.corrtec.core.common.CorrRiskResponse CorrRiskResponse}.
	 *         The list of records are enclosed in the CorrRiskResponse object.
	 */
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<TodoRecipientModel> todoRecipientsModel = todoRecipientsService.getAll();

		List<TodoRecipientsGridDto> dtoList;

		dtoList = todoRecipientsMapper.todoRecipientsModelsToTodoRecipientsGridDtos(todoRecipientsModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		TodoRecipientModel todoRecipientModel = todoRecipientsService.getDetail(id);

		TodoRecipientsDetailDto todoRecipientDetailDto = todoRecipientsMapper
				.todoRecipientsModelToTodoRecipientsDetailDto(todoRecipientModel);

		CorrRiskResponse response = new CorrRiskResponse(todoRecipientDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

//	// For filter params, we need to secure data in PostMapping
//	// ToDo: Need to change it to @PostMapping later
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

		Page<TodoRecipientModel> todoRecipientsModel = todoRecipientsService.getGrid(pageable);

		List<TodoRecipientsGridDto> gridDtoList = todoRecipientsMapper
				.todoRecipientsModelsToTodoRecipientsGridDtos(todoRecipientsModel);
		Page<TodoRecipientsGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable,
				todoRecipientsModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid TodoRecipientsDetailDto todoRecipientDetailDto, UriComponentsBuilder ucb) {
		TodoRecipientModel todoRecipientRetModel = null;
		TodoRecipientModel todoRecipientModelObj = todoRecipientsMapper
				.TodoRecipientsDetailDtoTotodoRecipientsModel(todoRecipientDetailDto);

		todoRecipientRetModel = (TodoRecipientModel) todoRecipientsService.add(todoRecipientModelObj);
		CorrRiskResponse response;
		if (todoRecipientRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(todoRecipientRetModel, HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid TodoRecipientsDetailDto todoRecipientDetailDto, UriComponentsBuilder ucb) {

		TodoRecipientModel todoRecipientRetModel = null;
		TodoRecipientModel todoRecipientModelObj = todoRecipientsMapper
				.TodoRecipientsDetailDtoTotodoRecipientsModel(todoRecipientDetailDto);

		todoRecipientRetModel = (TodoRecipientModel) todoRecipientsService.update(todoRecipientModelObj.getSysSeq(),
				todoRecipientModelObj);

		CorrRiskResponse response;
		if (todoRecipientRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(todoRecipientRetModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}
//

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		todoRecipientsService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}
//
	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		TodoRecipientModel todoRecipientRetModel =null;
//		
		todoRecipientRetModel = (TodoRecipientModel) todoRecipientsService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (todoRecipientRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(todoRecipientRetModel.getSysSeq(), HttpStatus.OK, message, false);
		}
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
