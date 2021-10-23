package com.corrtec.corrrisk.messaging.common.email;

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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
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
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateDetailDto;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.corrrisk.messaging.common.message.MessageGridDto;
import com.corrtec.corrrisk.messaging.common.message.MessageMapper;
import com.corrtec.corrrisk.messaging.common.message.MessageModel;
import com.corrtec.corrrisk.messaging.common.message.MessageService;

@RestController
@RequestMapping("/failedEmailMsg")
public class FailedEmailMessageController extends BaseController<FailedEmailMessageModel> {

	FailedEmailMessageService failedEmailMessageService;
	FailedEmailMapper failedEmailMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public FailedEmailMessageController(FailedEmailMessageService failedEmailMessageService,
			FailedEmailMapper failedEmailMapper) {
		super(failedEmailMessageService);
		this.failedEmailMessageService = failedEmailMessageService;
		this.failedEmailMapper = failedEmailMapper;
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject, EnmSysTable enmSysTable, EnmSysTask enmSysTask) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<FailedEmailMessageModel> failedEmailModel = failedEmailMessageService.getGrid(pageable);

//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		List<FailedEmailGridDto> gridDtoList = failedEmailMapper.failedEmailModelToFailedEmailGridDtos(failedEmailModel);
//		List<FailedEmailGridDto> gridDtoList = messageService.getTodoMessagesOfCurrentUser(userObj.getId(), pageable);

		Page<FailedEmailGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable, failedEmailModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestBody List<Long> idsList) {
		
		
		failedEmailMessageService.deleteRecordFromDB(idsList);
//		for (Long id: ids) {
//			failedEmailMessageService.delete(id);
//			
//		}

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
