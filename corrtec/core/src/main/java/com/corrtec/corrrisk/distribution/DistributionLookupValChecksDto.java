package com.corrtec.corrrisk.distribution;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public interface DistributionLookupValChecksDto {
     long getSysSeq();
     String getDistRefNo();
     Long getTrxSysSeq();
     Long getTrxPbSysSeq();
     String getPrntDlType();
     Long getCpSysSeq();
     String getCpCode();
     String getCpName();
     String getDcrCode();
     String getCcyCode();
     String getStatusDescr();    
     BigDecimal getAmount();
     Integer getIsExistsUnApproveAmend();
     Integer getIssBidDeal();
     Integer getIsUnAppCreditExistsAgainstPrnt();

	
}
