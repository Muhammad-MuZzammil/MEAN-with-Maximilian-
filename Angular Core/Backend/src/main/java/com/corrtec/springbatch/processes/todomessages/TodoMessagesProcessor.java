package com.corrtec.springbatch.processes.todomessages;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.corrrisk.common.PaymentNotificationMsgDto;
import com.corrtec.corrrisk.common.VoaNotificationMsgDto;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.springbatch.DealProcessDto;

public class TodoMessagesProcessor implements ItemProcessor<DealProcessDto, DealProcessDto> {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");

	@Autowired
	private TodoMessagesProcessService todoMessagesProcessService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private TransactionService transService;

	@Autowired
	private PartBoughtService partBoughtService;

	@Override
	public DealProcessDto process(DealProcessDto item) throws Exception {

		processAppLogger.info("TODO-MESSAGES PROCESS STARTED");

		deleteOldTodoMessages();

		sendPaymentNotificationsForTrans(processAppLogger);
		sendPaymentNotificationsForPB(processAppLogger);

		sendVoaNotificationsForTrans(processAppLogger);
		sendVoaNotificationsForPB(processAppLogger);

		processAppLogger.info("TODO-MESSAGES PROCESS ENDED.");

		return null;
	}

	private void sendPaymentNotificationsForPB(Logger processAppLogger) {
		processAppLogger.info("PROCESSING PAYMENT NOTIFICATIONS FOR PB:");

		List<PaymentNotificationMsgDto> paymentNotifications = partBoughtService
				.getApplicableMaturitySchedulesForNotificationProcess();

		processAppLogger.info("Number of Payment Notifications to be sent: " + paymentNotifications.size());

		for (PaymentNotificationMsgDto notification : paymentNotifications) {

			processAppLogger.info("Sending the payment notification for PB: " + notification.getDealSysSeq());

			todoMessagesProcessService.sendPaymentNotificationForPB(notification);

		}
	}

	private void sendPaymentNotificationsForTrans(Logger processAppLogger) {
		processAppLogger.info("PROCESSING PAYMENT NOTIFICATIONS FOR TRANS:");

		List<PaymentNotificationMsgDto> paymentNotifications = transService
				.getApplicableMaturitySchedulesForNotificationProcess();

		processAppLogger.info("Number of Payment Notifications to be sent: " + paymentNotifications.size());

		for (PaymentNotificationMsgDto notification : paymentNotifications) {

			processAppLogger.info("Sending the payment notification for Trx: " + notification.getDealSysSeq());

			todoMessagesProcessService.sendPaymentNotificationForTrans(notification);

		}
	}

	private void sendVoaNotificationsForTrans(Logger processAppLogger) {
		processAppLogger.info("PROCESSING VOA NOTIFICATIONS FOR TRANS:");

		List<VoaNotificationMsgDto> voaNotifications = transService.getApplicableVoaRecordsForNotificationProcess();

		processAppLogger.info("VOA Notifications count: " + voaNotifications.size());

		for (VoaNotificationMsgDto notification : voaNotifications) {

			processAppLogger.info("Sending the voa notification for Trx: " + notification.getDealSysSeq());

			todoMessagesProcessService.sendVoaNotificationForTrans(notification);

		}

	}

	private void sendVoaNotificationsForPB(Logger processAppLogger) {
		processAppLogger.info("PROCESSING VOA NOTIFICATIONS FOR PB:");

		List<VoaNotificationMsgDto> voaNotifications = partBoughtService
				.getApplicableVoaRecordsForNotificationProcess();

		processAppLogger.info("VOA Notifications count: " + voaNotifications.size());

		for (VoaNotificationMsgDto notification : voaNotifications) {
			processAppLogger.info("Sending the voa notification for PB: " + notification.getDealSysSeq());
			todoMessagesProcessService.sendVoaNotificationForPB(notification);

		}

	}

	private void deleteOldTodoMessages() {
		processAppLogger.info("TODO-MESSAGES DELETION STARTED.");
		todoMessagesProcessService.deleteOldTodoMessages();
		processAppLogger.info("TODO-MESSAGES DELETION COMPLETED.");
	}

}
