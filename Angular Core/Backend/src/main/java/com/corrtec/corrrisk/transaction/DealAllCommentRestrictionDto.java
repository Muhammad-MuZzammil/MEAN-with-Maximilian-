package com.corrtec.corrrisk.transaction;
import java.math.BigDecimal;
public interface DealAllCommentRestrictionDto {

	 String getActorCode();
     String getComments();
     String getGeneralRestrictions();
     String getExceptionalRestrictions();
     String getCommittedLimitComments();
     Long getCommitedLimitCcy();	
     String getCommitedLimitCcyCode();
     BigDecimal getCommittedLimitAmt();
     BigDecimal getCommittedLimitAmtCV();
	 String getActorName();
	 Long getIsCommitedLimitCommentEmpty();
	 

}
