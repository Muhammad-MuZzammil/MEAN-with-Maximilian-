package com.corrtec.corrrisk.messaging.common.message;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.menu.MenuRepository;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;
import com.corrtec.core.configuration.workflow.messaging.template.token.MessageTokenModel;
import com.corrtec.core.configuration.workflow.messaging.template.token.MessageTokenRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.messaging.common.email.FailedEmailMessageModel;
import com.corrtec.corrrisk.messaging.common.email.FailedEmailMessageService;

@Service
public class MessageService extends BaseService<MessageModel> {
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	SysParamsService sysParamsService;
	MessageRepository messageRepository;
	MessageTokenRepository messageTokenRepository;
	FailedEmailMessageService failedEmailMessageService;

//	@Value("${gmail.username}")
//	private String username;
//
//	@Value("${gmail.password}")
//	private String password;

	ILoggerService logger;
	@Autowired
	MenuRepository menuRepository;

	@Autowired
	public MessageService(MessageRepository messageRepository, FailedEmailMessageService failedEmailMessageService,
			MessageTokenRepository messageTokenRepository, SysParamsService sysParamsService,
			@Qualifier("setupLogService") ILoggerService logger) { // want
		super(messageRepository, logger);
//		this.tableID = EnmSysTable.NOTIFICATION_MSG_QUEUE; // Setting base class's TableID / ModuleID for audit logging
		this.tableID = EnmSysTable.NOTIFICATION_MSG_QUEUE;
		this.messageRepository = messageRepository;
		this.messageTokenRepository = messageTokenRepository;
		this.failedEmailMessageService = failedEmailMessageService;
		this.sysParamsService = sysParamsService;

	}

	@Override
	public long getSysSeq(MessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setStatus(MessageModel objModel, int s) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getStatus(MessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(MessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(MessageModel objModel, int v) {
		// TODO Auto-generated method stub

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void generateMessage(long dealSysSeq, long dealType, Long taskId, long toStatus,
			DealTokenValuesDto dealTokenValuesDto) {
		System.out.println("==========AlgoStarted==========");
		Long dealActionSysSeq = messageRepository.findDealActionForMessageTemplate(dealType, taskId);
		System.out.println("==========findDealAction==========");
		// read messageTemplate from db for this dealActionSysSeqRow

		List<MessageTemplateModel> messagetemplateList = messageRepository.findMessagetemplate(dealType,
				dealActionSysSeq);
		System.out.println("==========findMessagetemplate==========");
		for (MessageTemplateModel messagetemplate : messagetemplateList) {
			if (messagetemplate.getDisabled().equals(GlobalConstants.BYTE_FALSE)) {
				System.out.println("========================" + messagetemplate);

				// replace tokens in subject with actual deal values.
				String subjectStr = replaceTokens(dealType, messagetemplate.getMsgSubject(), dealTokenValuesDto);
				System.out.println("==========subjectStr==========" + subjectStr);
				// replace tokens in message with actual deal values.
				String messageDetailStr = replaceTokens(dealType, messagetemplate.getMsgDetail(), dealTokenValuesDto);
				System.out.println("==========messageDetailStr==========" + messageDetailStr);
				// loop for emailRecipients and fill and save Message

				System.out.println("==========End Switch Case==========");
				// fetch all todoRecipients for this messageTemplate.
				List<Long> todoRecipientSysSeqList = messageRepository
						.getTodoRecipientsFromDB(messagetemplate.getSysSeq());
				MessageModel messageModel;
				for (long todoRecipientSySeq : todoRecipientSysSeqList) {

					// now create MessageModel and set subject, message and other values.
					messageModel = new MessageModel();
					setMessageFields(dealSysSeq, dealType, toStatus, subjectStr, messageDetailStr, messageModel,dealTokenValuesDto);

					messageModel.setMsgTemplateTodoSysSeq(todoRecipientSySeq);
//					messageModel.setSysSeq(0);
					messageRepository.save(messageModel);
				}
				System.out.println("==========save Todo==========");
				// fetch all emailRecipients for this messageTemplate.
				SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);
				if (sysParamsModel.getIsEmailSent().equals(GlobalConstants.BYTE_TRUE)) {
					List<Long> emailRecipientFields = messageRepository
							.getEmailRecipientsFromDB(messagetemplate.getSysSeq());
					for (long emailRecipientSySeq : emailRecipientFields) {

						messageModel = new MessageModel();
						setMessageFields(dealSysSeq, dealType, toStatus, subjectStr, messageDetailStr, messageModel,dealTokenValuesDto);

						messageModel.setMsgTemplateEmailSysSeq(emailRecipientSySeq);
//						messageModel.setSysSeq(0);
						messageRepository.save(messageModel);
					}
					System.out.println("==========save Email==========");
					if (messagetemplate.getGenerateEmail().equals(GlobalConstants.BYTE_TRUE)) {
						emailSent(messagetemplate.getSysSeq(), subjectStr, messageDetailStr, dealSysSeq, dealType,
								taskId, toStatus);
					}
				}
			}

		}

	}

	private void emailSent(long msgTemplateSysSeq, String msgSubject, String msgDetail, long dealSysSeq, long dealType,
			Long taskId, long toStatus) {

		String addressTo = getAddresses(msgTemplateSysSeq, GlobalConstants.BYTE_TRUE, GlobalConstants.BYTE_FALSE,
				GlobalConstants.BYTE_FALSE);
		String addressCc = getAddresses(msgTemplateSysSeq, GlobalConstants.BYTE_FALSE, GlobalConstants.BYTE_TRUE,
				GlobalConstants.BYTE_FALSE);
		String addressBcc = getAddresses(msgTemplateSysSeq, GlobalConstants.BYTE_FALSE, GlobalConstants.BYTE_FALSE,
				GlobalConstants.BYTE_TRUE);

		// create EmailMessageDto object and set its fields like subject, messageDetail,
		// to, cc, bcc, from

		EmailMessageDto emailMessageDto = new EmailMessageDto();

		emailMessageDto.setTo_Address(addressTo);
		emailMessageDto.setBcc_Address(addressCc);
		emailMessageDto.setCc_Address(addressBcc);
		emailMessageDto.setSubject(msgSubject);
		emailMessageDto.setBody(msgDetail);

		try {
			sendmail(emailMessageDto);

		} catch (AddressException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			appLogger.info(e.getMessage());
			addFailureMsgInDB(msgTemplateSysSeq, dealSysSeq, dealType, taskId, toStatus, e);
			System.out.println("Address EXCEPTION" + e);
		} catch (MessagingException e) {
			appLogger.info(e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
			addFailureMsgInDB(msgTemplateSysSeq, dealSysSeq, dealType, taskId, toStatus, e);
			System.out.println("MESSAGING EXCEPTION" + e);
		} catch (IOException e) {
			appLogger.info(e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
			addFailureMsgInDB(msgTemplateSysSeq, dealSysSeq, dealType, taskId, toStatus, e);
			System.out.println("Address EXCEPTION" + e);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			appLogger.info(e.getMessage());
			e.printStackTrace();
			addFailureMsgInDB(msgTemplateSysSeq, dealSysSeq, dealType, taskId, toStatus, e);
			System.out.println(" EXCEPTION" + e);
		}

	}

	private String getAddresses(long msgTemplateSysSeq, Byte toAddress, Byte ccAddress, Byte bccAddress) {
		// TODO Auto-generated method stub
		List<String> emailsOfGroups = messageRepository.getEmailsOfGroups(msgTemplateSysSeq, toAddress, ccAddress,
				bccAddress);
		List<String> emailsOfUsers = messageRepository.getEmailsOfTUser(msgTemplateSysSeq, toAddress, ccAddress,
				bccAddress);
		List<String> emailsOfFreeText = messageRepository.getEmailsOfFreeText(msgTemplateSysSeq, toAddress, ccAddress,
				bccAddress);

		emailsOfGroups.addAll(emailsOfUsers);
		emailsOfGroups.addAll(emailsOfFreeText);
		emailsOfGroups.removeIf(p -> p == null);

		String str = String.join(",", emailsOfGroups);

		return str;
	}
//	private List<Long> getCcAddress(long msgTempolateSysSeq) {
//		// TODO Auto-generated method stub
//		List<Long> emailsOfCcAddressList = messageRepository.getEmailsOfCcAddress(msgTempolateSysSeq);
//		return emailsOfCcAddressList;
//	}
//	private List<Long> getBccAddress(long msgTempolateSysSeq) {
//		// TODO Auto-generated method stub
//		List<Long> emailsOfBccAddressList = messageRepository.getEmailsOfBccAddress(msgTempolateSysSeq);
//		return emailsOfBccAddressList;
//	}

	public void sendmail(EmailMessageDto emailMessageDto)
			throws AddressException, MessagingException, IOException, Exception {
		SysParamsModel sysParamsModel = sysParamsService.getDetail(1L);

		// TODO Auto-generated method stub
		Properties props = new Properties();

		props.put("mail.smtp.auth", sysParamsModel.getIsAuth() == 1 ? "true" : "false");
//		props.put("mail.smtp.auth", "true" );
		props.put("mail.smtp.host", sysParamsModel.getHost());
//		props.put("mail.smtp.host", "smtp.gmail.com");
//		props.put("mail.smtp.host", "192.168.1.75");
//		props.put("mail.smtp.host", "pop.corrtec.com");
//		if (sysParamsModel.getIsAuth() == 1) {
		if (sysParamsModel.getIsSSL() == 1) {
			props.put("mail.smtp.startssl.enable", sysParamsModel.getIsSSL() == 1 ? "true" : "false");
			props.put("mail.smtp.port", sysParamsModel.getSslPort().toString());

//			props.put("mail.smtp.port", "465");
		} else if (sysParamsModel.getIsTls() == 1) {
			props.put("mail.smtp.starttls.enable", sysParamsModel.getIsTls() == 1 ? "true" : "false");
			props.put("mail.smtp.port", sysParamsModel.getTlsPort().toString());
//				props.put("mail.smtp.port", "587");
		} else {
			throw new CorrCustomException("Email parameters for protocol / port not set properly", null);
		}
//		}

		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(sysParamsModel.getUsername(), sysParamsModel.getPassword());
			}
		});

		Message msg = new MimeMessage(session);
		msg.setFrom(new InternetAddress(sysParamsModel.getUsername(), false));
		msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailMessageDto.getTo_Address()));
		msg.setRecipients(Message.RecipientType.CC, InternetAddress.parse(emailMessageDto.getCc_Address()));
		msg.setRecipients(Message.RecipientType.BCC, InternetAddress.parse(emailMessageDto.getBcc_Address()));
		msg.setSubject(emailMessageDto.getSubject());
		msg.setContent(emailMessageDto.getBody(), "text/html");
		msg.setSentDate(new Date());

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		messageBodyPart.setContent(emailMessageDto.getBody(), "text/html");

		Multipart multipart = new MimeMultipart();

		multipart.addBodyPart(messageBodyPart);

		// MimeBodyPart attachPart = new MimeBodyPart();

		// attachPart.attachFile("/home/mmuzzammil/Pictures/Screenshot_from 2020-03-04
		// 11-57-02.png");

		// multipart.addBodyPart(attachPart);
		msg.setContent(multipart);

		Transport.send(msg);

	}

	private void setMessageFields(long dealSysSeq, long dealType, long toStatus, String subjectStr,
			String messageDetailStr, MessageModel messageModel, DealTokenValuesDto dealTokenValuesDto) {
		messageModel.setDealStatus(toStatus);
		messageModel.setMsgSubject(subjectStr);
		messageModel.setMsgDetail(messageDetailStr);
		messageModel.setRead(GlobalConstants.BYTE_FALSE);
		messageModel.setSentOn(new Date());
		System.out.println("==========setmessageModel==========");
		switch ((int) dealType) {
		case ConstDealType.T:
			messageModel.setTrxSysSeq(dealSysSeq);

			break;

		case ConstDealType.PB:
			messageModel.setTrxPbSysSeq(dealSysSeq);

			break;
		case ConstDealType.D:
			messageModel.setTrxDistSeq(dealSysSeq);

			break;
		case ConstDealType.TA:
			messageModel.setTrxAmendSysSeq(dealSysSeq);

			break;
		case ConstDealType.PBA:
			messageModel.setTrxPbAmendSysSeq(dealSysSeq);

			break;
		case ConstDealType.DA:
			messageModel.setTrxDistAmendSysSeq(dealSysSeq);

			break;
		case ConstDealType.MS:
			messageModel.setTrxPbSysSeq(dealTokenValuesDto.getMsPartBoughtSysSeq());
			messageModel.setTrxSysSeq(dealTokenValuesDto.getMsTrxSysSeq());
			break;
		default:
			break;
		}
	}

	private String replaceTokens(long dealType, String str, DealTokenValuesDto dealTokenValuesDto) {

		// fetch all tokens from db.

		List<MessageTokenModel> messageTokenModels = (List<MessageTokenModel>) messageTokenRepository.findAll();

		// extract list of tokens from the string and store in a map as key.
		Map<String, String> tokensMap = extractsAllTokensFromTheString(str, messageTokenModels);

		// for each token key get the respective value from the deal object.
		fillTokenMapWithDealValues(dealType, tokensMap, dealTokenValuesDto);

		// replace tokens in str with token values from tokensMap.
		Set<String> keySet = tokensMap.keySet();
		for (String key : keySet) {
			str = str.replace(key, tokensMap.get(key));
		}

		return str;
	}

	private Map<String, String> extractsAllTokensFromTheString(String str, List<MessageTokenModel> messageTokenModels) {

		Map<String, String> tokensMap = new HashMap<>();

		for (MessageTokenModel token : messageTokenModels) {
			// check if the token.tokenCode is present in str
			if (str.contains(token.getTokenCode())) {
				// add this tokenCode into the map with value null.
				tokensMap.put(token.getTokenCode(), null);
			}
		}
		return tokensMap;
	}
private String nullDateReturnEmptyString(Date dateField) {
	return Objects.toString(dateField, "");
}
	private void fillTokenMapWithDealValues(long dealType, Map<String, String> tokensMap,
			DealTokenValuesDto dealTokenValuesDto) {
		String handlingNullFields="";
		
//passing deal type in this function from top and make 3 ifs and also make 3 switch cases problem resolved.
		Set<String> keySet = tokensMap.keySet();

		// for(int i=0; i<tokensMap.size(); i++) {
		for (String key : keySet) {
			try {
			if (dealType == EnumDealType.T.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.T_APPLICANTNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxAppName());
					break;
				case ConstMsgTokens.T_BENEFICIARYNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxBeneName());
					break;
				case ConstMsgTokens.T_BOOKINGBRANCHCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxSiteCode());
					break;
				case ConstMsgTokens.T_DEALAMOUNTCCYRATEAGAINSTBASECCY:
					tokensMap.put(key, dealTokenValuesDto.getTrxCcyRate().toString());
					break;
				case ConstMsgTokens.T_CTCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxCtCode());
					break;
				case ConstMsgTokens.T_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getTrxContrRefNo());
					break;
				case ConstMsgTokens.T_CBNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxCbname());
					break;
				case ConstMsgTokens.T_DCR:
					tokensMap.put(key, dealTokenValuesDto.getTrxDcrName());
					break;
				case ConstMsgTokens.T_GOODSCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxGdsCode());
					break;
				case ConstMsgTokens.T_TOTALMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getTrxTotalGrosMrgn().toString());
					break;
				case ConstMsgTokens.T_MATURITYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxMatDate()));
					break;
				case ConstMsgTokens.T_TOTALCONVERTEDMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getTrxTotalNetMrgn().toString());
					break;
				case ConstMsgTokens.T_PRODNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxProductName());
					break;
				case ConstMsgTokens.T_LCEXPIRYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxExpDate()));
					break;
				case ConstMsgTokens.T_LATESTSHIPMENTDATE:					
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxLastShipDate()));
					break;
				case ConstMsgTokens.T_SHIPMENTFINALDESTINATIONCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxShipmentFinalDestCtryName());
					break;
				case ConstMsgTokens.T_SHIPMENTFROMCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxShipmentFromCtryName());
					break;
				case ConstMsgTokens.T_SHIPMENTTOCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxShipmentToCtryName());
					break;
				case ConstMsgTokens.T_SHIPMENTVIACOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxShipmentViaCtryName());
					break;
				case ConstMsgTokens.T_TFSREFNO:
					tokensMap.put(key, dealTokenValuesDto.getTrxTfsRefNo());
					break;
				case ConstMsgTokens.T_MAXTRANSACTIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getTrxMaxTrxAmount().toString());
					break;
				case ConstMsgTokens.T_TRANS_TRANSBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getTrxBalAmount().toString());
					break;
				case ConstMsgTokens.T_DAYS_TO_VOA_DATE:
					if(dealTokenValuesDto.getTrxAApprValDate() != null) {
					LocalDate voaDate = CommonComputations.convertToLocalDate(dealTokenValuesDto.getTrxApprValDate());
					LocalDate businessDateLocal = CommonComputations.convertToLocalDate(new Date());
					Long days = null;
					days = Math.abs(ChronoUnit.DAYS.between(businessDateLocal, voaDate));
					tokensMap.put(key, days.toString());
					}else {
						tokensMap.put(key, "null");	
					}
					break;

				default:
					break;

				}
			}
			if (dealType == EnumDealType.TA.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.TA_APPLICANTNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxAAppName());
					break;
				case ConstMsgTokens.TA_BENEFICIARYNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxABeneName());
					break;
				case ConstMsgTokens.TA_BOOKINGBRANCHCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxASiteCode());
					break;
				case ConstMsgTokens.TA_DEALAMOUNTCCYRATEAGAINSTBASECCY:
					tokensMap.put(key, dealTokenValuesDto.getTrxACcyRate().toString());
					break;
				case ConstMsgTokens.TA_CTCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxACtCode());
					break;
				case ConstMsgTokens.TA_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getTrxAContrRefNo());
					break;
				case ConstMsgTokens.TA_CBNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxACbname());
					break;
				case ConstMsgTokens.TA_DCR:
					tokensMap.put(key, dealTokenValuesDto.getTrxADcrName());
					break;
				case ConstMsgTokens.TA_GOODSCODE:
					tokensMap.put(key, dealTokenValuesDto.getTrxAGdsCode());
					break;
				case ConstMsgTokens.TA_TOTALMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getTrxATotalGrosMrgn().toString());
					break;
				case ConstMsgTokens.TA_MATURITYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxAMatDate()));
					break;
				case ConstMsgTokens.TA_TOTALCONVERTEDMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getTrxATotalNetMrgn().toString());
					break;
				case ConstMsgTokens.TA_PRODNAME:
					tokensMap.put(key, dealTokenValuesDto.getTrxAProductName());
					break;
				case ConstMsgTokens.TA_LCEXPIRYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxAExpDate()));
					break;
				case ConstMsgTokens.TA_LATESTSHIPMENTDATE:					
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getTrxALastShipDate()));
					break;
				case ConstMsgTokens.TA_SHIPMENTFINALDESTINATIONCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxAShipmentFinalDestCtryName());
					break;
				case ConstMsgTokens.TA_SHIPMENTFROMCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxAShipmentFromCtryName());
					break;
				case ConstMsgTokens.TA_SHIPMENTTOCOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxAShipmentToCtryName());
					break;
				case ConstMsgTokens.TA_SHIPMENTVIACOUNTRY:
					tokensMap.put(key, dealTokenValuesDto.getTrxAShipmentViaCtryName());
					break;
				case ConstMsgTokens.TA_TFSREFNO:
					tokensMap.put(key, dealTokenValuesDto.getTrxATfsRefNo());
					break;
				case ConstMsgTokens.TA_MAXTRANSACTIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getTrxAMaxTrxAmount().toString());
					break;
				case ConstMsgTokens.TA_TRANS_TRANSBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getTrxABalAmount().toString());
					break;
				case ConstMsgTokens.TA_DAYS_TO_VOA_DATE:
					if(dealTokenValuesDto.getTrxAApprValDate() != null) {
					LocalDate voaDate = CommonComputations.convertToLocalDate(dealTokenValuesDto.getTrxAApprValDate());
					LocalDate businessDateLocal = CommonComputations.convertToLocalDate(new Date());
					Long days = null;
					days = Math.abs(ChronoUnit.DAYS.between(businessDateLocal, voaDate));
					tokensMap.put(key, days.toString());
					}else {
						tokensMap.put(key, "null");	
					}
					break;

				default:
					break;

				}
			}
			if (dealType == EnumDealType.PB.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.PB_APPLICANTNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbAppName());
					break;
				case ConstMsgTokens.PB_BENEFICIARYNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbBeneName());
					break;
				case ConstMsgTokens.PB_BOOKINGBRANCHCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbSiteCode());
					break;
				case ConstMsgTokens.PB_DEALAMOUNTCCYRATEAGAINSTBASECCY:
					tokensMap.put(key, dealTokenValuesDto.getPbCcyRate().toString());
					break;
				case ConstMsgTokens.PB_CTCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbCtCode());
					break;
				case ConstMsgTokens.PB_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbContrRefNo());
					break;
				case ConstMsgTokens.PB_CBNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbCbname());
					break;
				case ConstMsgTokens.PB_DCR:
					tokensMap.put(key, dealTokenValuesDto.getPbCtryName());
					break;
				case ConstMsgTokens.PB_GOODSCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbGdsCode());
					break;
				case ConstMsgTokens.PB_TOTALMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getPbTotalGrosMrgn().toString());
					break;
				case ConstMsgTokens.PB_LATESTSHIPMENTDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbLastShipDate()));
					break;
				case ConstMsgTokens.PB_LCEXPIRYDATE:
					 tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbExpDate()));
					break;
				case ConstMsgTokens.PB_MATURITYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbMatDate()));
					break;
				case ConstMsgTokens.PB_TOTALCONVERTEDMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getPbTotalNetMrgn().toString());
					break;
				case ConstMsgTokens.PB_PARTICIPATIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbPurchaseAmount().toString());
					break;
				case ConstMsgTokens.PB_PARTICIPATIONBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbBalAmount().toString());
					break;
				case ConstMsgTokens.PB_PRODNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbProductName());
					break;
				case ConstMsgTokens.PB_PURCHASEDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbPurchaseDate()));
					break;
				case ConstMsgTokens.PB_SELLERCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbSellerCbName());
					break;
				case ConstMsgTokens.PB_SELLERREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbSellerRefNo());
					break;
				case ConstMsgTokens.PB_TFSREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbTfsRefNo());
					break;
				case ConstMsgTokens.PB_MAXTRANSACTIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbMaxTrxAmount().toString());
					break;
				case ConstMsgTokens.PB_TRANS_TRANSBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbTrxBalAmount().toString());
					break;
				case ConstMsgTokens.PB_DAYS_TO_VOA_DATE:
					if(dealTokenValuesDto.getTrxAApprValDate() != null) {
					LocalDate voaDate = CommonComputations.convertToLocalDate(dealTokenValuesDto.getTrxApprValDate());
					LocalDate businessDateLocal = CommonComputations.convertToLocalDate(new Date());
					Long days = null;
					days = Math.abs(ChronoUnit.DAYS.between(businessDateLocal, voaDate));
					tokensMap.put(key, days.toString());
					}else {
						tokensMap.put(key, "null");	
					}
					break;
					
				default:
					break;
				}

			} 
			if (dealType == EnumDealType.PBA.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.PBA_APPLICANTNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbAAppName());
					break;
				case ConstMsgTokens.PBA_BENEFICIARYNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbABeneName());
					break;
				case ConstMsgTokens.PBA_BOOKINGBRANCHCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbASiteCode());
					break;
				case ConstMsgTokens.PBA_DEALAMOUNTCCYRATEAGAINSTBASECCY:
					tokensMap.put(key, dealTokenValuesDto.getPbACcyRate().toString());
					break;
				case ConstMsgTokens.PBA_CTCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbACtCode());
					break;
				case ConstMsgTokens.PBA_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbAContrRefNo());
					break;
				case ConstMsgTokens.PB_CBNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbACbname());
					break;
				case ConstMsgTokens.PBA_DCR:
					tokensMap.put(key, dealTokenValuesDto.getPbACtryName());
					break;
				case ConstMsgTokens.PBA_GOODSCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbAGdsCode());
					break;
				case ConstMsgTokens.PBA_TOTALMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getPbATotalGrosMrgn().toString());
					break;
				case ConstMsgTokens.PBA_LATESTSHIPMENTDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbALastShipDate()));
					break;
				case ConstMsgTokens.PBA_LCEXPIRYDATE:
					 tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbAExpDate()));
					break;
				case ConstMsgTokens.PBA_MATURITYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbAMatDate()));
					break;
				case ConstMsgTokens.PBA_TOTALCONVERTEDMARGIN:
					tokensMap.put(key, dealTokenValuesDto.getPbATotalNetMrgn().toString());
					break;
				case ConstMsgTokens.PBA_PARTICIPATIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbAPurchaseAmount().toString());
					break;
				case ConstMsgTokens.PBA_PARTICIPATIONBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbABalAmount().toString());
					break;
				case ConstMsgTokens.PBA_PRODNAME:
					tokensMap.put(key, dealTokenValuesDto.getPbAProductName());
					break;
				case ConstMsgTokens.PBA_PURCHASEDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getPbAPurchaseDate()));
					break;
				case ConstMsgTokens.PBA_SELLERCODE:
					tokensMap.put(key, dealTokenValuesDto.getPbASellerCbName());
					break;
				case ConstMsgTokens.PBA_SELLERREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbASellerRefNo());
					break;
				case ConstMsgTokens.PBA_TFSREFNO:
					tokensMap.put(key, dealTokenValuesDto.getPbATfsRefNo());
					break;
				case ConstMsgTokens.PBA_MAXTRANSACTIONAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbAMaxTrxAmount().toString());
					break;
				case ConstMsgTokens.PBA_TRANS_TRANSBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getPbATrxBalAmount().toString());
					break;
				case ConstMsgTokens.PBA_DAYS_TO_VOA_DATE:
					if(dealTokenValuesDto.getTrxAApprValDate() != null) {
					LocalDate voaDate = CommonComputations.convertToLocalDate(dealTokenValuesDto.getPbAApprValDate());
					LocalDate businessDateLocal = CommonComputations.convertToLocalDate(new Date());
					Long days = null;
					days = Math.abs(ChronoUnit.DAYS.between(businessDateLocal, voaDate));
					tokensMap.put(key, days.toString());
					}else {
						tokensMap.put(key, "null");	

					}
					break;
					
				default:
					break;
				}

			} 
//			else if (dealType == EnumDealType.D.getDealTypeSysSeq()) {
			if (dealType == EnumDealType.D.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.DIST_BOOKINGBRANCHCODE:
					tokensMap.put(key, dealTokenValuesDto.getDistSiteCode());
					break;
				case ConstMsgTokens.DIST_DEALAMOUNTCCYRATEAGAINSTBASECCY:
					tokensMap.put(key, dealTokenValuesDto.getDistCcyRate().toString());
					break;
				case ConstMsgTokens.DIST_DCR:
					tokensMap.put(key, dealTokenValuesDto.getDistCtryName());
					break;
				case ConstMsgTokens.DIST_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getDistRefNo());
					break;
				case ConstMsgTokens.DIST_EFFECTEDAMOUNTCOUNTERVALUE:
					tokensMap.put(key, dealTokenValuesDto.getDistBalAmount().toString());
					break;
//				case ConstMsgTokens.DIST_TOTALMARGIN:
//					tokensMap.put(key, dealTokenValuesDto.getDistGrossTotalMarginAmount().toString());
//					break;
				case ConstMsgTokens.DIST_MATURITYDATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getDistMatDate()));
					break;
//				case ConstMsgTokens.DIST_TOTALCONVERTEDMARGIN:
//					tokensMap.put(key, dealTokenValuesDto.getDistNetTotalMarginAmount().toString());
//					break;
				case ConstMsgTokens.DIST_TRANS_TRANSBALANCEAMOUNT:
					tokensMap.put(key, dealTokenValuesDto.getDistTrxBalAmount().toString());
					break;
						
				default:
					break;
				}
			}
			
//			else if (dealType == EnumDealType.MS.getDealTypeSysSeq()) {
				if (dealType == EnumDealType.MS.getDealTypeSysSeq()) {
				switch (key) {
				case ConstMsgTokens.MS_MTRY_REFNO:
					tokensMap.put(key, dealTokenValuesDto.getMaturityRefNo());
					break;
				case ConstMsgTokens.MS_MTRY_EXPCTD_PAY_DATE:
					tokensMap.put(key, nullDateReturnEmptyString(dealTokenValuesDto.getExpPaymentDate()));
					break;
				case ConstMsgTokens.MS_CONTRACTREFNO:
					tokensMap.put(key, dealTokenValuesDto.getMsContrRefNo());
					break;
				case ConstMsgTokens.MS_CBNAME:
					tokensMap.put(key, dealTokenValuesDto.getMsCbname());
					break;
						
				default:
					break;
				}
			}
		} catch(Exception e) {
			
//				throw new CorrCustomException(handlingNullFields, null);
//				tokensMap.put
			if(key == handlingNullFields) {
				tokensMap.put(key, "");
			}
			
		}
		}

	}

	private void addFailureMsgInDB(long msgTemplateSysSeq, long dealSysSeq, long dealType, Long taskId,
			long toStatus, Exception e) {
		FailedEmailMessageModel failedEmailMsg = new FailedEmailMessageModel();

		failedEmailMsg.setMsgTemplateSysSeq(msgTemplateSysSeq);
		failedEmailMsg.setDateStamp(new Date());
		failedEmailMsg.setDealInfo("DealSysSeq = " + dealSysSeq + ", DealTyp = " + dealType + ", From Status = "
				+ taskId + ", To Status = " + toStatus);
		failedEmailMsg.setSmtpErrorMsg(e.getMessage());

		failedEmailMessageService.add(failedEmailMsg);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<MessageGridDto> getTodoMessagesOfCurrentUser(Long userId, Pageable pageable) {
		List<MessageGridDto> model = messageRepository.findTodoMessagesForCurrentUser(userId, pageable);
		return model;
	}

//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public List<MessageModel> getMessageModel(List<Long> sysSeqList) {
		return messageRepository.getDetailBySesSeq(sysSeqList);

	}

	public Iterable<MessageModel> updateMessageModelByRead(List<MessageModel> messageModel, UserPrinciple userObj) {
		List<MessageModel> messageModelList = new ArrayList<>();

		for (int i = 0; i < messageModel.size(); i++) {
			MessageModel messageModel1 = messageModel.get(i);
			if (messageModel1.getRead() == GlobalConstants.BYTE_FALSE) {
				messageModel1.setRead(GlobalConstants.BYTE_TRUE);
				messageModel1.setReadOn(new Date());
				messageModel1.setReadBy(userObj.getId());
			}
			messageModelList.add(messageModel1);

		}

		Iterable<MessageModel> retModel = null;
		retModel = messageRepository.saveAll(messageModelList);
		return retModel;

	}

	public Iterable<MessageModel> updateMessageModelByUnRead(List<MessageModel> messageModel) {
		List<MessageModel> messageModelList = new ArrayList<>();

		for (int i = 0; i < messageModel.size(); i++) {
			MessageModel messageModel1 = messageModel.get(i);
			if (messageModel1.getRead() == GlobalConstants.BYTE_TRUE) {
				messageModel1.setRead(GlobalConstants.BYTE_FALSE);
				messageModel1.setReadOn(null);
				messageModel1.setReadBy(null);
			}
			messageModelList.add(messageModel1);

		}

		Iterable<MessageModel> retModel = null;
		retModel = messageRepository.saveAll(messageModelList);
		return retModel;

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteEmailMsgsForTransaction(Long dealSysSeq) {

		messageRepository.deleteByTrxSysSeq(dealSysSeq);

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteEmailMsgsForPartBought(Long dealSysSeq) {

		messageRepository.deleteByTrxPbSysSeq(dealSysSeq);

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteEmailMsgsForDistribution(Long dealSysSeq) {

		messageRepository.deleteByTrxDistSeq(dealSysSeq);

	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void deleteOldTodoMessages() {
	
		//messageRepository.markDeletedOldUnreadTodoMessages();
		messageRepository.deleteOldTodoMessages();
		
	}
	
}
