package com.corrtec.corrrisk.partbought;

import java.util.Date;

public interface PartBoughtBidLookupValChecksDto {
	Long    getsysSeq();
	Double  getAmount();
	Double  getAmountCv();
	Double  getMaxTrxAmount();
	Double  getMaxTrxAmountCv();
	Long    getBrSysSeq();
	String  getBrSiteName();
	String  getCcySysSeq();
	String  getCcyCode();
    String  getContrRefNo();
    Long    getCpSysSeq();
    String  getCpCode();
    String  getCpName();
    Long    getCuSysSeq();
    String  getCuName();
    Long    getDcrSysSeq();
    String  getDcrName();
	Long    getLeSysSeq();
	String  getLeName();
	Date    getMatDate();
	Date 	getOrigStDate();
	String  getTfsRefNo();
	String  getTrxType();
	Long    getStatus();
	String  getStatusDescr();
	Integer getIsBidDeal();
	String  getBid_Credit_Deal();
	Integer getIsDetached();
	Integer getIsInterfaceDeal();
	Integer getIslockByOtherUser();
	Integer getIsLock();
	Integer getIsAllowedLinkedToBid();
	Integer getIsExistsBookDist();
	Integer getIsExistsPreAppDistAmend();
	Integer getIsApprovalValidityExpired();
	Integer getIsExistsPreAppDealAmend();
}
