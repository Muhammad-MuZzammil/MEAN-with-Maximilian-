package com.corrtec.core.configuration.workflow.messaging.template;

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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientMapper;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientModel;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientRepository;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientService;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientDto;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientRepository;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.messaging.common.message.MessageRepository;

@RestController
@RequestMapping("/messageworkflow")
public class MessageTemplateController extends BaseController<MessageTemplateModel> {

	private MessageTemplateService messageTemplateService;
	MessageRepository messageRepository;
	private TodoRecipientService todoRecipientService;
	private EmailRecipientService emailRecipientService;
	private MessageTemplateMapper messageTemplateMapper;
	private EmailRecipientMapper emailRecipientMapper;
	TodoRecipientRepository todoRecipientsRepository;
	EmailRecipientRepository emailRecipientRepository;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public MessageTemplateController(MessageTemplateService messageTemplateService,
			EmailRecipientService emailRecipientService, TodoRecipientService todoRecipientService,
			MessageTemplateMapper messageTemplateMapper, EmailRecipientMapper emailRecipientMapper,
			TodoRecipientRepository todoRecipientsRepository, EmailRecipientRepository emailRecipientRepository,
			MessageRepository messageRepository) {
		super(messageTemplateService);
		this.messageTemplateService = messageTemplateService;
		this.emailRecipientService = emailRecipientService;
		this.todoRecipientService = todoRecipientService;
		this.emailRecipientMapper = emailRecipientMapper;
		this.messageTemplateMapper = messageTemplateMapper;
		this.todoRecipientsRepository = todoRecipientsRepository;
		this.emailRecipientRepository = emailRecipientRepository;
		this.messageRepository = messageRepository;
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

		Iterable<MessageTemplateModel> messageTemplModel = messageTemplateService.getAll();

		List<MessageTemplateGridDto> dtoList;

		dtoList = messageTemplateMapper.messageTemplateModelsToMessageTemplateGridDtos(messageTemplModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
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

		Page<MessageTemplateModel> messageTemplModel = messageTemplateService.getGrid(pageable);

		List<MessageTemplateGridDto> gridDtoList = messageTemplateMapper
				.messageTemplateModelsToMessageTemplateGridDtos(messageTemplModel);
		Page<MessageTemplateGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable,
				messageTemplModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookupForMsgTkn")
	public ResponseEntity<CorrRiskResponse> getLookupForMsgTkn(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		// Pageable pageable = getPageable(gridRequestObject);

		Pageable pageable = Pageable.unpaged();
		Long dealTypeSysSeq = getLookupParameter(gridRequestObject, "dealTypeSysSeq");
		dealTypeSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("dealTypeSysSeq").toString());

		List<TokenLookupDto> tokenLookupDto = messageTemplateService.getLookupForMessageToken(dealTypeSysSeq, pageable);

		Page<TokenLookupDto> pagedResponse = new PageImpl<>(tokenLookupDto, pageable, tokenLookupDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookupForDealAction")
	public ResponseEntity<CorrRiskResponse> getLookupForDealAction(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		// Pageable pageable = getPageable(gridRequestObject);

		Pageable pageable = Pageable.unpaged();
		Long dlType = getLookupParameter(gridRequestObject, "dlType");
		dlType = Long.parseLong(gridRequestObject.getLookupArgs().get("dlType").toString());

		List<DealActionLookupDto> dealActionLookupDto = messageTemplateService.getLookupForDealAction(dlType, pageable);

		Page<DealActionLookupDto> pagedResponse = new PageImpl<>(dealActionLookupDto, pageable,
				dealActionLookupDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookupForGroupsFromMessageTemplate")
	public ResponseEntity<CorrRiskResponse> getLookupForGroups(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();
		List<GroupLookupDto> groupLookupDtos = messageTemplateService
				.getLookupForGroup(AppConstant.getStatustoshowatlookup(), pageable);

		Page<GroupLookupDto> pagedResponse = new PageImpl<>(groupLookupDtos, pageable, groupLookupDtos.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookupForUserFromMessageTemplate")
	public ResponseEntity<CorrRiskResponse> getLookupForUser(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable = Pageable.unpaged();
		List<UserLookupDto> userLookupDto = messageTemplateService
				.getLookupForUser(AppConstant.getStatustoshowatlookup(), pageable);

		Page<UserLookupDto> pagedResponse = new PageImpl<>(userLookupDto, pageable, userLookupDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		MessageTemplateModel messageTemplModel = messageTemplateService.getDetail(id);

		MessageTemplateDetailDto messageTemplDetailDto = messageTemplateMapper
				.messageTemplateModelToMessageTemplateDetailDto(messageTemplModel);

		CorrRiskResponse response = new CorrRiskResponse(messageTemplDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid MessageTemplateDetailDto messageTempleDetailDto, UriComponentsBuilder ucb) {
		MessageTemplateModel messageTemplRetModel = null;
		MessageTemplateModel messageModelobj = messageTemplateMapper
				.messageTemplateDetailDtoToMessageTemplateModel(messageTempleDetailDto);

		messageTemplRetModel = (MessageTemplateModel) messageTemplateService.add(messageModelobj);

		CorrRiskResponse response;
		if (messageTemplRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(messageTemplRetModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid MessageTemplateDetailDto messageTempleDetailDto, UriComponentsBuilder ucb) {

		MessageTemplateModel messageTemplRetModel = null;
		MessageTemplateModel messagetemplModelobj = messageTemplateMapper
				.messageTemplateDetailDtoToMessageTemplateModel(messageTempleDetailDto);
		// messagetemplModelobj.setVersionNo(messagetemplModelobj.getVersionNo() + 1);
		messageTemplRetModel = messageTemplateService.update(messagetemplModelobj.getSysSeq(), messagetemplModelobj);

		CorrRiskResponse response;
		if (messageTemplRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(messageTemplRetModel, HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {

		try {
			messageTemplateService.deleteChildRecipientsAndMasterTemplate(pvlsysSeq, pviversionNo);
		} catch (Exception e) {
			if (todoRecipientsRepository.existsByMsgTemplateSysSeq(pvlsysSeq)) {
				throw new CorrCustomException("messageWf.cannotDeleteRecord", null);
			}
			if (emailRecipientRepository.existsByMsgTemplateSysSeq(pvlsysSeq)) {
				throw new CorrCustomException("messageWf.cannotDeleteRecord", null);
			}
			// TODO: handle exception

		}
		// messageTemplateService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		MessageTemplateModel retModel = messageTemplateService.getDetail(pUpdateRequest.getSysSeq());
		retModel.setDisabled(GlobalConstants.BYTE_FALSE);

		// CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(),
		// HttpStatus.OK);
		
		retModel = messageTemplateService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Activate, EnmSysStatus.Verified);
		
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		MessageTemplateModel retModel = messageTemplateService.getDetail(pUpdateRequest.getSysSeq());
		retModel.setDisabled(GlobalConstants.BYTE_TRUE);


		retModel = messageTemplateService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		// CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(),
		// HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		MessageTemplateModel messageTemplRetModel = null;
		//
		messageTemplRetModel = (MessageTemplateModel) messageTemplateService.updateStatus(pUpdateRequest.getSysSeq(),
				pUpdateRequest.getVersionNo(), EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (messageTemplRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(messageTemplRetModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	///////////////////////////////////////////////////////////////////////////////
	//////////////////////// Todo Recipient End-Points ///////////////////////////
	///////////////////////////////////////////////////////////////////////////////

	// To fetch all the todoRecipients associated with a Message Template.
	@GetMapping(value = "/{id}/todoRecipient")
	public ResponseEntity<CorrRiskResponse> getTodoRecipientList(@RequestHeader("locale") Locale locale,
			@PathVariable long id) {

		Iterable<TodoRecipientModel> todoRecipientModelList = todoRecipientService.getAll(id);
		List<TodoRecipientDto> todoRecipientDtoList;
		todoRecipientDtoList = messageTemplateMapper.todoRecipientModelToTodoRecipientDtos(todoRecipientModelList);

		CorrRiskResponse response = new CorrRiskResponse(todoRecipientDtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// Associates a Todo Recipient with a Message Template.
	@PutMapping(value = "/{messageTemplateId}/todoRecipient/{groupId}/associate")

	public ResponseEntity<CorrRiskResponse> associateTodoRecipient(@RequestHeader("locale") Locale locale,
			@PathVariable long messageTemplateId, @PathVariable long groupId) {
		TodoRecipientModel todoRecipientModel = new TodoRecipientModel();

		todoRecipientModel.setGrpSysSeq(groupId);
		todoRecipientModel.setMsgTemplateSysSeq(messageTemplateId);
		todoRecipientModel.setVersionNo(0); // remove this field, later
		todoRecipientModel.setStatus(10); // remove this field, later
		todoRecipientModel = todoRecipientService.add(todoRecipientModel);

		CorrRiskResponse response;
		if (todoRecipientModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(todoRecipientModel, HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	// Dissociates a Todo Recipient with a Message Template.
	@PutMapping(value = "/{messageTemplateId}/todoRecipient/{todoRecipientId}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociatetodoRecipients(@RequestHeader("locale") Locale locale,
			@PathVariable long messageTemplateId, @PathVariable long todoRecipientId) {

		try {
			todoRecipientService.deleteRecord(messageTemplateId, todoRecipientId);
		} catch (Exception e) {
			// TODO: handle exception
			if (messageRepository.existsByMsgTemplateTodoSysSeq(todoRecipientId))
				throw new CorrCustomException("messageWf.cannotDeleteRecord", null);

		}

		String message = messageSource.getMessage("Object.tskDissociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse("", HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	///////////////////////////////////////////////////////////////////////////////
	//////////////////////// Email Recipient End-Points ///////////////////////////
	///////////////////////////////////////////////////////////////////////////////
	@GetMapping(value = "/{messageTemplateId}/emailRecipient")
	public ResponseEntity<CorrRiskResponse> getEmailRecipients(@RequestHeader("locale") Locale locale,
			@PathVariable Long messageTemplateId) {

		Iterable<EmailRecipientModel> EmailRecipientModelList = emailRecipientService.getAll(messageTemplateId);
		List<EmailRecipientDto> EmailRecipientDtoList;
		EmailRecipientDtoList = messageTemplateMapper.emailRecipientModelToEmailRecipientDtos(EmailRecipientModelList);

		CorrRiskResponse response = new CorrRiskResponse(EmailRecipientDtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{messageTemplateId}/emailRecipient/{emailRecipientId}")
	public ResponseEntity<CorrRiskResponse> getDetailForEmailRecipient(@RequestHeader("locale") Locale locale,
			@PathVariable long emailRecipientId) {

		EmailRecipientModel emailRecipientModel = emailRecipientService.getDetail(emailRecipientId);
		EmailRecipientDto emailRecipientDto;
		emailRecipientDto = messageTemplateMapper.emailRecipientModelToEmailRecipientDto(emailRecipientModel);

		CorrRiskResponse response = new CorrRiskResponse(emailRecipientDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// Associates a Email Recipient with a Message Template.

	@PutMapping(value = "/{messageTemplateId}/emailRecipient/associate")
	public ResponseEntity<CorrRiskResponse> associateEmailRecipient(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid EmailRecipientDetailDto emailRecipientDetailDto, UriComponentsBuilder ucb) {
		// EmailRecipientModel emailRecipientModel = new EmailRecipientModel();

		EmailRecipientModel emailRecipientRetModel = null;
		EmailRecipientModel emailRecipientModelObj = messageTemplateMapper
				.EmailRecipientDtoToEmailRecipientModel(emailRecipientDetailDto);

		// emailRecipientModelObj.setStatus(10);

		// emailRecipientRetModel = (EmailRecipientModel)
		// emailRecipientService.add(emailRecipientModelObj);
		emailRecipientRetModel = emailRecipientService.add(emailRecipientModelObj);

		CorrRiskResponse response;
		if (emailRecipientRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(emailRecipientRetModel, HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	// Dissociates a Email Recipient with a Message Template.

	@PutMapping(value = "/{messageTemplateId}/emailRecipient/{emailRecipientId}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateEmailRecipients(@RequestHeader("locale") Locale locale,
			@PathVariable long messageTemplateId, @PathVariable long emailRecipientId) {

		try {
			emailRecipientService.deleteRecord(messageTemplateId, emailRecipientId);
		} catch (Exception e) {
			// TODO: handle exception
			if (messageRepository.existsByMsgTemplateEmailSysSeq(emailRecipientId))
				throw new CorrCustomException("messageWf.cannotDeleteRecord", null);

		}

		String message = messageSource.getMessage("Object.tskDissociate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse("", HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

	@PutMapping("/updateEmailRecipient")
	public ResponseEntity<CorrRiskResponse> updateEmailRecipient(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid EmailRecipientDetailDto emailRecipientDetailDto, UriComponentsBuilder ucb) {

		EmailRecipientModel emailRecipientRetModel = null;
		EmailRecipientModel emailRecipientModelobj = messageTemplateMapper
				.EmailRecipientDtoToEmailRecipientModel(emailRecipientDetailDto);

		// emailRecipientModelobj.setStatus(10);
		// emailRecipientRetModel = (EmailRecipientModel)
		// emailRecipientService.updateRecord(emailRecipientModelobj.getMsgTemplateSysSeq(),emailRecipientModelobj.getSysSeq(),
		// emailRecipientModelobj);
		emailRecipientRetModel = emailRecipientService.updateRecord(emailRecipientModelobj.getMsgTemplateSysSeq(),
				emailRecipientModelobj.getSysSeq(), emailRecipientModelobj);
		CorrRiskResponse response;
		if (emailRecipientRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(emailRecipientRetModel, HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}
}
