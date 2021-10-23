package com.corrtec.corrrisk.messaging.common.message;

import java.util.Date;
import java.util.List;
import java.util.Locale;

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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.security.user.UserPrinciple;

@RestController
@RequestMapping("/messages")
public class MessageController extends BaseController<MessageModel> {

	MessageService messageService;
	MessageMapper messageMapper;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public MessageController(MessageService messageService, MessageMapper messageMapper) {
		super(messageService);
		this.messageService = messageService;
		this.messageMapper = messageMapper;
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

		Page<MessageModel> messageModel = messageService.getGrid(pageable);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
//		List<MessageGridDto> gridDtoList = messageMapper.messageModelToMessageGridDtos(messageModel);
		List<MessageGridDto> gridDtoList = messageService.getTodoMessagesOfCurrentUser(userObj.getId(),pageable);

		Page<MessageGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable, messageModel.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PutMapping(value = "/read")
	public ResponseEntity<CorrRiskResponse> markRead(@RequestHeader("locale") Locale locale,
			@RequestBody List<Long> sysSeqList) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();

		 
		 List<MessageModel> messageModel = messageService.getMessageModel(sysSeqList);
		 Iterable<MessageModel> updatedModel = messageService.updateMessageModelByRead(messageModel,userObj);
		

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeqList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);

	}

	@PutMapping(value = "/unread")
	public ResponseEntity<CorrRiskResponse> unRead(@RequestHeader("locale") Locale locale,
			@RequestBody List<Long> sysSeqList) {
		List<MessageModel> messageModel = messageService.getMessageModel(sysSeqList);
		Iterable<MessageModel> updatedModel = messageService.updateMessageModelByUnRead(messageModel);

//		CorrRiskResponse response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK);
		String message = messageSource.getMessage("Object.tskModify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(sysSeqList, HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);

	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}
