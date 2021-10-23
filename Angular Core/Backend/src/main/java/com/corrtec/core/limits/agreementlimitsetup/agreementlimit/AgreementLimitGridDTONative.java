package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
public interface AgreementLimitGridDTONative {
	
	 Long getSNO();
     String getGRP_KEY();
     Long getSysSeq();
     String getAgreementCode();
     String getAgreementName();
     BigDecimal getAllocationAmt();
     BigDecimal getBlockAmt();
     BigDecimal getUtilizeAmt();
     BigDecimal getSubmitAmt();
     BigDecimal getAvailableAmt();
     Long getSt_sysSeq();
     String getStatusDescr();
     Long getVersionNo();
      
      
}
