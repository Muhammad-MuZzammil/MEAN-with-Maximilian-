package com.corrtec.corrrisk.common.excessapprovalrequest;

import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.comment.CommentModel;
import com.corrtec.corrrisk.common.comment.CommentService;

import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto;

/**
 * @author Natesh Kumar
 *
 */
@RestController
//@RequestMapping("/excessapprovalrequest")
public class ExcessApprovalRequestController {

	@Autowired
	private MessageSource messageSource;
	private CommentService commentService;
	private ExcessApprovalRequestService excessApprovalService ;
	private ExcessApprovalRequestMapper excessApprovalMapper;
	
	@Autowired
	public ExcessApprovalRequestController(ExcessApprovalRequestService excessApprovalService, CommentService commentService ,ExcessApprovalRequestMapper excessApprovalMapper) {
		
		this.excessApprovalMapper = excessApprovalMapper;
		this.excessApprovalService = excessApprovalService;
		this.commentService = commentService;
	}
	
	@GetMapping(value = "/excessapprovalrequest/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		
		ExcessApprovalRequestDto excessApprovalRequestDto;
		
		excessApprovalRequestDto =  excessApprovalService.getDetail(id);
		
		CorrRiskResponse response = new CorrRiskResponse(excessApprovalRequestDto, HttpStatus.OK);
		
		return ResponseEntity.ok(response);
	}
	
	  @PostMapping("/excessapprovalrequest") 
	  public ResponseEntity<CorrRiskResponse>add(@RequestHeader("locale") Locale locale,@RequestBody @Valid ExcessApprovalRequestDto model, UriComponentsBuilder ucb) {
		 
		  ExcessApprovalRequestModel retModel;
		 System.out.println(">>In Controller");
		 System.out.println(model.toString());
		 
		 //ExcessApprovalRequestModel modelObject =  excessApprovalMapper.DlDistRequestDetailDtoToDlDistRequestModel(model);
		 ExcessApprovalRequestModel modelObject =  excessApprovalMapper.ExcessApprovalRequestDetailDtoToExcessApprovalRequestModel(model);
		 retModel = excessApprovalService.addExcessApproval(modelObject, model.getDealTypeCode());
		 
		 CorrRiskResponse response; 
		 if (retModel == null) { 
			 response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true); 
		 } 
		 else
		 { 
				CommentModel commentModel = new CommentModel();

				commentModel.setCommentText(model.getCommentText());
				commentModel.setCommentType(model.getCommentType());
				commentModel.setCommentTimeStamp(model.getCommentTimeStamp());
				commentModel.setCommentUserSysSeq(model.getCommentUserSysSeq());
				commentModel.setParentDealType(model.getParentDealType());
				commentModel.setParentDealStatus(model.getParentDealStatus());
				commentModel.setParentDealSysSeq(model.getParentDealSysSeq());
				commentModel.setCommentStatus(model.getCommentStatus());
				commentModel.setChildDealType(model.getChildDealType());
				commentModel.setChildDealSysSeq(model.getChildDealSysSeq());
				commentModel.setChildDealStatus(model.getChildDealStatus());
				
				
				commentService.add(commentModel);
			 
			 String message = messageSource.getMessage("Object.tskExcessApprAdd", null, locale);
			 response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED,message, false); 
		 }
				  
		return ResponseEntity.ok(response);
		  
	  }

	  @PostMapping("/pullbackexcessapproval")
		public ResponseEntity<CorrRiskResponse> pullbackExcessApproval(@RequestHeader("locale") Locale locale,
				@RequestBody DAAdealRequestModel model) {

			excessApprovalService.PullbackExcessApproval(model, model.getLongData().get("dealType"));
			String message = messageSource.getMessage("Object.tskExcessApprPulledBack", null, locale);
			return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
		}

		// Excess Approval Decline Request
		@PostMapping("/declineexcessapproval")
		public ResponseEntity<CorrRiskResponse> declineExcessApproval(@RequestHeader("locale") Locale locale,
				@RequestBody DAAdealRequestModel model) {

			excessApprovalService.DeclineExcessApproval(model, model.getLongData().get("dealType"));
			String message = messageSource.getMessage("Object.tskExcessApprDecline", null, locale);
			return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
		}

		// Excess Approval Decline Request
		@PostMapping("/approveexcessrequest")
		public ResponseEntity<CorrRiskResponse> ApproveExcessApproval(@RequestHeader("locale") Locale locale,
				@RequestBody DAAdealRequestModel model) {
			System.out.println(">>>>>>>>>>>>>>In controller");
			excessApprovalService.ApproveExcessApproval(model, model.getLongData().get("dealType"));
			String message = messageSource.getMessage("Object.tskExcessApprApprove", null, locale);
			return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
		}
	

}
