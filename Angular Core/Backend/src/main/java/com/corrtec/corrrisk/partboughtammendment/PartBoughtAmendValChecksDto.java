package com.corrtec.corrrisk.partboughtammendment;

public interface PartBoughtAmendValChecksDto {
//	Integer  getIsExists_Credit_Deal();
//	Integer  getIsExists_Detached_Credit_Deal();
	Integer  getisExistsInProcessPayment();
	Integer  getIsExistsActiveStatusDist();
	Integer  getIsExistsActiveStatusDistAmend();
	Integer  getisExistsReqDlDistReqInComplt();
	Integer  getisExistsDlDistReq();
	Integer  getIsExistsPreBookedTransPB();
}
