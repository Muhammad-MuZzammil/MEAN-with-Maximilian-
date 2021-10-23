package com.corrtec.springbatch.processes.todomessages;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTask;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.PaymentNotificationMsgDto;
import com.corrtec.corrrisk.common.VoaNotificationMsgDto;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtMsgTokenDto;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;

@Service
public class TodoMessagesProcessService {

	@Autowired
	private MessageService messageService;

	@Autowired
	private TransactionRepository transRepository;

	@Autowired
	private TransactionService transService;

	@Autowired
	private PartBoughtRepository partBoughtRepository;

	@Autowired
	private PartBoughtService partBoughtService;

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void sendPaymentNotificationForPB(PaymentNotificationMsgDto notification) {
		PartBoughtMsgTokenDto partBoughtMsgTokenDto = partBoughtRepository
				.findPbFieldsForGenerateMsg(notification.getDealSysSeq());

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		partBoughtService.fillDealTokenValuesDto(dealTokenValuesDto, partBoughtMsgTokenDto);

		messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
				EnmSysTask.SEND_MATURITY_SCHEDULE_NOTIFICATION.getTaskID(), notification.getStatus(),
				dealTokenValuesDto);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void sendPaymentNotificationForTrans(PaymentNotificationMsgDto notification) {
		TransactionMsgTokenDto transactionMsgTokenDto = transRepository
				.findTrxFieldsForGenerateMsg(notification.getDealSysSeq());

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		transService.fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);

		messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
				EnmSysTask.SEND_MATURITY_SCHEDULE_NOTIFICATION.getTaskID(), notification.getStatus(),
				dealTokenValuesDto);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void sendVoaNotificationForTrans(VoaNotificationMsgDto notification) {
		TransactionMsgTokenDto transactionMsgTokenDto = transRepository
				.findTrxFieldsForGenerateMsg(notification.getDealSysSeq());

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		transService.fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);

		if (notification.getDays() == 0) {

			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_EQUAL_ZERO.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		} else if (notification.getDays() < 0) {
			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_LESS_ZERO.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		} else if (notification.getDays() > 0) {
			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_NOTIFICATION.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		}
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void sendVoaNotificationForPB(VoaNotificationMsgDto notification) {

		PartBoughtMsgTokenDto partBoughtMsgTokenDto = partBoughtRepository
				.findPbFieldsForGenerateMsg(notification.getDealSysSeq());

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		partBoughtService.fillDealTokenValuesDto(dealTokenValuesDto, partBoughtMsgTokenDto);

		if (notification.getDays() == 0) {

			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_EQUAL_ZERO.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		} else if (notification.getDays() < 0) {
			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_LESS_ZERO.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		} else if (notification.getDays() > 0) {
			messageService.generateMessage(notification.getDealSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
					EnmSysTask.SEND_VOA_NOTIFICATION.getTaskID(), notification.getStatus(), dealTokenValuesDto);

		}
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
	public void deleteOldTodoMessages() {
		messageService.deleteOldTodoMessages();
	}

}
