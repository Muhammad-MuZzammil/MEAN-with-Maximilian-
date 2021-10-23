package com.corrtec.corrrisk.transactionamendment;

public interface TransactionAmendValChecksDto {
//	Integer  getIsExists_Credit_Deal();
//	Integer  getIsExists_Detached_Credit_Deal();
	Integer  getisExistsInProcessPayment();
	Integer  getIsExistsActiveStatusDist();
	Integer  getIsExistsActiveStatusDistAmend();
	Integer  getisExistsReqDlDistReqInComplt();
	Integer  getisExistsDlDistReq();
	Integer  getIsExistsPreBookedTrans();
}
