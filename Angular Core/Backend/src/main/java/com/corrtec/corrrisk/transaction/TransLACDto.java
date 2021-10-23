package com.corrtec.corrrisk.transaction;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
public interface TransLACDto {
    
	 Long getQtyP(); 
     Long getOrderKey2();
     Long getLimitDetailSysSeq();  
	 String getActorCode();
	 Long getActorSysSeq();
	 Long getHierarchy();
	 String getLimitTypeHeader();
	 String getLimitTypeHeaderDesc();
	 Long getOrderKey();
     Long getOrderKey3();
     
     String getRestrictions();
     String getComments();
     String getCommitedLimitComment();
     Long getCommitedLimitCcy();		
     BigDecimal getCommitedLimitAmount();
     BigDecimal getComiitedLimitCounterValue();
	 
	 
	 String getActorName();
	 String getActorName4DDBreadCrumb();
	 Long getIsUnLimitedLines();
	 
	 
     String getCtryName();
     
     String getCBName();  
     String getUWName();  
     String getActorDesc();  
     String getLimitTypeDescr();  
     Long getIsAutoCreated();  
     Long getActorType();
       
     Long getPrntSysSeq(); 
     Long getLimitType();
     String getLimitKey();  
	 String getLimitName();
	 
	 Long getIsTemp();
     String getCode();  
     String getCodeValue();  
     String getCodeValueDescr();

	 BigDecimal getCummAllocation();  
	 BigDecimal getCummAllocationCountervalue();  
	 BigDecimal getNonCummAllocation();  
	 BigDecimal getNonCummAllocationCountervalue();  
	 BigDecimal getMitigatedAmtCountervalue();  
	 BigDecimal getLimitBorrwedAmt();  
	 BigDecimal getUtilizedAmtCountervalue();  
	 BigDecimal getBlockedAmtCountervalue();  
	 BigDecimal getLimitLoanAmt();  

	 Long getHierarchy2();
     BigDecimal getAvailableReservedAmt();  
     BigDecimal getAvailableAmt();  
     BigDecimal getMDLBlockUtilizedAmt();
     BigDecimal getEffectiveCollateralAmt();  
     BigDecimal getSubmitedAmt();
     BigDecimal getFutureAvailableAmt();
     BigDecimal getTotalAllocation();  
     BigDecimal getTempAllocation();  
     BigDecimal getTotalAllocationCountervalue();  
     BigDecimal getTempAllocationCountervalue();
     
	 Long getDealTypeCode();
	 Long getDealApplicableActorCode();  
	 Long getDealRefNo();  
	 Long getDealType();  
     String getParentDealType();  
     String getParentRefNo();  
     String getActorTypeCode();  
     String getActorCode2();  
     Long getBlockLimit();
     BigDecimal getGrossExp(); 
     BigDecimal getGrossExpCountervalue(); 
     BigDecimal getCummExp();
     BigDecimal getCummExpCountervalue(); 
     BigDecimal getNetExp(); 
     BigDecimal getNetExpCountervalue();
     String getRiskTypeCode();  
    
     String getCustomerGroupCode();  
     String getFacilityTypeCode();  
     Long getDAADSysSeq();  
     Long getDealApplicableActorCode2();  
     String getEntityCode();  
     Long getHittingCounter();   
     Long getReservationSysSeq();  
     Long getfnDealTenor();
     
     String getTenorAcess();
     Long getIsForSAF();
     Long getIsSAF();
     String getConditions();
     Long getIsSmallAmount(); 
     Long getKEYORDER();
     Long getIsMultipleTenorAllowed();
     Long getIsOpenEnded();
     String getActorCodeId();
     String getGroupKey();
     String getSubKey();
     String getParents();
     Long getGhost();
     BigDecimal getMDLExposureAmountCounterValue();
     Long getIsParentGhost();
     Long getIsLinkedWithMDL();
     Long getIsLinkedWithMDLForOS();
     Long getgetNULLMDLDisplay();
     String getTenors();
     Long getIsCommitedLimitCommentEmpty();
     Long getIsRestrictionEmpty();
     Long getLegalEntitySysSeq();
     Long getActorSort();
     Long getSortGroupIndex();
     String getGeneralRestrictions();
     String getExceptionalRestrictions();
     String getCommittedLimitComments();
     String getCommitedLimitCcyCode();
     BigDecimal getCommittedLimitAmt();
     BigDecimal getCommittedLimitAmtCV();
     String getWhereClauseDescr();
      
      
}
