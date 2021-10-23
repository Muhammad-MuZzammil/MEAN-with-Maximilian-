/**
 * 
 */
package com.corrtec.core.common;

/**
 * Enumeration for the various actions / tasks which can be performed in the system. 
 * The values in this enumeration have been derived from the meta table <b> CRSETUPADMIN.SYSTSK </b>
 * @author Asad Sheikh
 */

public enum EnmSysTask {
	ADD (10),                                                                       
	MODIFY (20),                                                                    
	VERIFY (30),                                                                    
	DELETE (40),
	Deactivate(50),
//	ACTIVATE_DEACTIVATE (50),                                                     
	VIEW (60),                                                                      
	ADD_CURRENCY (70),                                                              
	DELETE_CURRENCY (80),                                                           
	DELETE_COUNTRY (90),                                                            
	ADD_COUNTRY (100),                                                              
	ADD_PRODUCT (110),                                                              
	DELETE_PRODUCT (120),                                                           
	ADD_PRICING (130),                                                              
	DELETE_PRICING (140),                                                           
	ADD_COUNTER_PARTY (150),                                                        
	DELETE_COUNTER_PARTY (160),                                                     
	ADD_CITY (170),                                                         
	DELETE_CITY (180),                                                      
	MODIFY_CITY (190),                                                      
	MODIFY_PRICING (200),                                                           
	REVERT_CHANGES (210),
	Activate(250),
	ADD_ROLE (380),                                                                 
	DELETE_ROLE (390),                                                              
	SELF_VERIFY (430),                                                              
	ADD_REGION (540),                                                               
	DELETE_REGION (550),     
	ADD_USER_GROUP (560),
	REBOUND(610),
	UNBOUND(640),
	ROLLBACK(1060),
	DECLINE(650),
	FIRST_DECLINE(651),
	ADD_RULE_CONDITION (820),                                                       
	DELETE_RULE_CONDITION (830),                                                    
	ADD_RISK_RATING (890),                                                     
	DELETE_RISK_RATING (900),                                                  
	ADD_APPLICABLE_FEE (910),                                                       
	MODIFY_APPLICABLE_FEE (920),                                                    
	DELETE_APPLICABLE_FEE (930),                                                    
	ADD_FEE_PRIORITY_BASIS (940),                                                   
	MODIFY_FEE_PRIORITY_BASIS (950),                                                
	DELETE_FEE_PRIORITY_BASIS (960),
	TRANS_PAYMENT_APP_POST(980),
	DIST_PAYMENT_APP_POST(990),
	AUDIT_TRAIL (1630),                                                             
	ADD_ROUTINE (1720),                                                             
	DELETE_ROUTINE (1730),                                                          
	ADD_FEE_TARIFF (3290),                                                          
	MODIFY_FEE_TARIFF (3300),                                                       
	DELETE_FEE_TARIFF (3310),
	APPLY_TENOR_EXTENSION_FOR_DEALS (3410),                                         
	ADD_CROSS_MAPPING (4010),                                                       
	UPDATE_CROSS_MAPPING (4020),                                                    
	DELETE_CROSS_MAPPING (4030),
	ADD_USER_USERGROUP (220),
	DELETE_USER_USERGROUP (230),
	MODIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION (440),
	DELETE_LIMIT_RESERVATION_TEMPORARY_ALLOCATION (450),
	VERIFY_LIMIT_RESERVATION_TEMPORARY_ALLOCATION (460),
	REVERT_RESERVATION (470),
	ADD_LIMIT_RESERVATION_TEMPORARY_ALLOCATION (480),
	ADD_LIMIT_THRESHOLD (481),
	MODIFY_LIMIT_SHARE (490),
	DELETE_LIMIT_SHARE (500),
	VERIFY_LIMIT_SHARE (510),
	REVERT_SHARE (520),
	ADD_LIMIT_SHARE (530),
	APPROVE(580),
	FIRST_APPROVE(581),
	SUBMIT (620),
	RE_SUBMIT(1100),
	FIRST_SUBMIT (621),
	BOOK(690),
	CANCEL(700),
	Mature_Paid(710),
	REVERT_RULE_CONDITION (840),
	VERIFY_RULE_CONDITION (850),
	RESERVE (730),
	REBOUNDED_RESERVE(1990),
	UNRESERVE(970),
	PULL_BACK(630),
	ADD_TODO_RECIPIENT(4080),
	DELETE_TODO_RECIPIENT(4090),
	ADD_EMAIL_RECIPIENT(5005),
	DELETE_EMAIL_RECIPIENT(5015),
	MODIFY_EMAIL_RECIPIENT(5010),
	OVERRIDE_VIOLATIONS(1500),
	PULLBACK_DECLINE(5070),

	/*
	440	'Modify Limit Reservation / Temporary Allocation'
	450	'Delete Limit Reservation / Temporary Allocation'
	460	'Verify Limit Reservation / Temporary Allocation'
	470	'Revert Reservation'
	480	'Add Limit Reservation / Temporary Allocation'
	481	'Add Limit Threshold'
    */
	
	// Operations related data entities 
	// These entries would be removed from this Enum (after the design is migrated to a microservice architecture)
	ADD_COLLATERAL (4040),
	DELETE_COLLATERAL (4045),
	MODIFY_COLLATERAL (4050),
	VIEW_COLLATERAL (4055),
	RECIEVE_PAYMENT(1350),
	ADD_MATURITY_SCHEDULE (1300),
	DELETE_MATURITY_SCHEDULE (1320),
	MODIFY_MATURITY_SCHEDULE (1310),
	
	VALIDITY_OF_APPROVAL (1360),
	ADD_VALIDITY_OF_APPROVAL (1240),
	UPDATE_VALUE_DATE (1250),
	
	ADD_GUARANTOR (4060),
	DELETE_GUARANTOR (4065),
	MODIFY_GUARANTOR (4070),
	Modify_Rule_Condition (860),
	DISTRIBUTE(1260),
	VIEW_GUARANTOR (4075),    
	
	ADD_ATTACHMENT (5040),
	MODIFY_ATTACHMENT (5050),
	DELETE_ATTACHMENT (5060),
	
	/*
	670|Submit Deal Distribution Request  
	680|Pullback Distribution Request 
	740|Release Distribution Request  
	1180|Reject Distribution Request 
  */
	SUBMIT_DIST_REQUEST(670),
	PULLBACK_DIST_REQUEST(680),
	RELEASE_DIST_REQUEST(740),
	REJECT_DIST_REQUEST(1180),
	
	ADD_VALUE_DATE (1240),
	/* 
 1190|Submit Excess Approval Request
 1200|Pullback Excess Approval Request
 1210|Approve Excess Approval Request
 1211|First Approve Excess Approval Request
 1220|Decline Excess Approval Request
 1221|First Decline Excess Approval Request */

	SUBMIT_EXCESS_APPROVAL_REQUEST(1190),
	PULLBACK_EXCESS_APPROVAL_REQUEST(1200),
	APPROVE_EXCESS_APPROVAL_REQUEST(1210),
	FIRST_EXCESS_APPROVAL_REQUEST(1211),
	DECLINE_EXCESS_APPROVAL_REQUEST(1220),
	FIRST_DECLINE_EXCESS_APPROVAL_REQUEST(1221),
	
	DEAL_PERMIT (3370),
	DEAL_DECLINE_FOR_DIST_BID(3380),
	
	//DEAL lOCKING TASKS 
	MANUAL_LOCK_DEAL(660),
	UNLOCK_MANUAL_LOCK_DEAL(5030),
	FORCE_UNLOCK_MANUAL_LOCK_DEAL(1280),
	
	//NOTIFICATION MESSAGES
	SEND_MATURITY_SCHEDULE_NOTIFICATION(3242),
	SEND_VOA_NOTIFICATION(1400),
	SEND_VOA_LESS_ZERO(1560),
	SEND_VOA_EQUAL_ZERO(1570);
	
	
	private  final long taskID; 

	private EnmSysTask(long taskID) {
		this.taskID = taskID;
	}

	public long getTaskID() {
		return taskID;
	}
}
