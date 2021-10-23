/**
 * 
 */
package com.corrtec.core.common;

/**
 * Enumeration for system modules / objects / entities. 
 * The values in this enumeration have been derived from the meta table <b> CRSETUPADMIN.SYSTBL </b>
 * @author Asad Sheikh
 */

	public enum EnmSysTable {
		NONE(-1),
		SYSTEM_PARAMETERS (60),                                                         
		COUNTRY (120), 
		CITY_PLACE (123),
		CURRENCY (130),                                                                 
		BOOK_TYPE (140),                                                                
		CLIENT_TYPE (150),                                                              
		COUNTERPARTY_TYPE (160),                                                       
		STANDARD_COMMENTS (170),                                                        
		COLLATERAL (180),                                                               
		REGION (190),                                                                   
		FACILITY_TYPE (200),                                                            
		CUSTOMER_GROUP (210),                                                           
		GOODS (220),                                                        
		LEGAL_RISK_SCORE (230),                                                   
		LOSS_GIVEN_DEFAULT (240),                                                 
		FEE_TYPE (250),                                                                 
		SHIELDING_RESTRICTIONS (260),                                              
		REL_COUNTRY (261),                                                                  
		PRODUCT_TYPE (270),                                                             
		PRODUCT (280),                                                                  
		BENEFICIARY (290),                                                                                                                                
		CONTROLLING_UNIT (310),                                                         
        COUNTERPARTY (320),                                                            
        BUSINESS_PARAMETERS (420),                                                      
        SECTOR (440),                                                            
        INDUSTRY (450),                                                                 
        INTER_BANK_RATE (460),                                                           
        APPLICANT (470),                                                                
        PRICING_RULE (490),                                                             
        AUTO_APPROVAL (500),                                                            
        RISK_RATING (510),                                                         
        DEPARTMENT (520),                                                               
        STANDARD_RESTRICTIONS (550),                                                    
        LEGAL_ENTITY (680),                                                              
        COUNTERPARTY_TIER (690),                                                       
        RISK_RATING_TIER (710),                                                    
        PRICING_SCHEDULE (730),                                                         
        PRICING_SCHEDULE_DETAIL (740),                                                    
        EMAIL_MSG_TEMPLATE (750),
        USERS (50),
        PROCESS_PARAMETERS (5120),                                                      
        WORKING_HOUR_RULES (7010),
        SITE (40),
		PRODUCT_APPLICABLE_FEE (770), 
		SYSTEM (430),
		USER_GROUP (20),
		SYS_MENU(340),
		LIMIT_PARAMETERS(7020),
		CTRY_LIMIT(1010),
		CB_LIMIT(1020),
		AGREEMENT_LIMIT(1030),
		PORTFOLIO_LIMIT(1040),
		SMALL_AMOUNT_FACILITY(1080),
		// Operations related data entities 
		// These entries would be removed from this Enum (after the design is migrated to a microservice architecture)
		TRANSACTION(2010),
		PARTICIPATION(2020),
		TRANSACTION_AMEND(2050),
		PARTICIPATION_AMEND(2070),
		DISTRIBUTION(3020),
		DISTRIBUTION_AMEND(3040),
		PAYMENT(4070),
		MATURITY_SCHEDULE(4060),
		LAC(5100),
		GLOBAL_SEARCH(7280),
		TRANS_GUARANTOR(2030),
		TRANS_AMEND_GUARANTOR(2035), //New entry
		TRANS_COLLATERAL(2040),
		TRANS_AMEND_COLLATERAL(2045), //New Entry
		WF_DL_LMT_BLK_RULE(7281),
		WF_MSG_TEMPLATE(7290), //New Entry
		PROCESS_SCHEDULE(790),
		NOTIFICATION_MSG_QUEUE(5060), //New Entry
		FAIL_MESSAGES(7300); //New Entry
		

		private  final long tableID; 

		private EnmSysTable(long tableID) {
			this.tableID = tableID;
		}

		public long getTableID() {
			return tableID;
		}
		
	}
	

