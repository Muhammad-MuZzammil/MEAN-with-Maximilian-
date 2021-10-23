package com.corrtec.corrrisk.transaction;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public interface TransactionLookupValChecksDto {
	Long    getsysSeq();
    String  getContrRefNo();
    String  getTfsRefNo();
    Long    getCpSysSeq();
    String  getCbCode();
    String  getCbName();
	Long    getDcrSysSeq();
    String  getDcrCode();
    Double  getAmount();
    Double  getMaxAmount();
	String  getStatusDescr();
	Integer getIsReservationReq();
	Long    getLeSysSeq();
	String  getCcyCode();
	Long    getStatus();
	Long    getSecStatus();
	Integer getIsBidDeal();
	Double  getBidInprocessAmount();
	Integer getIsExistsUnApproveAmend();
	Integer getIsExistsCreditApp();
	Integer getIsExistsActiveDist();
	Integer getIsExistsActiveAmend();
	Integer getIsExistsUnAppCredit();
	Integer getIsDue();
	Long    getTransAmendSysSeq();
	Long    getPBAmendSysSeq();
	
}
