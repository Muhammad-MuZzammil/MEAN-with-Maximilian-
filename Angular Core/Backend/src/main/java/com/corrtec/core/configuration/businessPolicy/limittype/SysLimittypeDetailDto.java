package com.corrtec.core.configuration.businessPolicy.limittype;

import javax.persistence.Column;

public class SysLimittypeDetailDto {

			private long sysSeq;
			
			private String lmtTypeCode;
			
			private String lmtTypeName;
			
			private Long systemSysSeq;
			
			private String systemName;
			
			private Long lmttCatSysSeq;
			
			private String lmtCategoryName;
			
			private Byte isCummLmtSturct;
			
			private Byte isThershldEnbl;
			
			//private Long exposurFormulaSysSeq;
		
			private Byte isAllowTenor;
			
			private Byte isMandatoryLmt;
			
			private Long thersholdPercent;

			private Byte isAllowAutoCreateLmt;
			 
			private Long riskweightingPercent;
		
			private Long tenorManualDef; 
			
			private Byte isLocalExp; 
			
			private Byte isAllowLmtSharing; 
			 
			private Byte isSettlementLmt; 

			private Byte isAllowExcessChecking;
			
			private Byte isAllowLinkWithSAF;
			
			private Byte isAllowMDL;

			private Long mitigationCalcFormula;
			
			private Long availabilityCalcFormula;
			
			private Long blockedCalcFormula;
			
			private Long utilizedCalcFormula;
			
			private Long submittedCalcFormula;
			
			private Integer isDisplayInGrid;
			
			private Byte isGrossLmt;

			
			public Long getMitigationCalcFormula() {
				return mitigationCalcFormula;
			}


			public void setMitigationCalcFormula(Long mitigationCalcFormula) {
				this.mitigationCalcFormula = mitigationCalcFormula;
			}


			public Long getAvailabilityCalcFormula() {
				return availabilityCalcFormula;
			}


			public String getLmtCategoryName() {
				return lmtCategoryName;
			}


			public void setLmtCategoryName(String lmtCategoryName) {
				this.lmtCategoryName = lmtCategoryName;
			}


			public void setAvailabilityCalcFormula(Long availabilityCalcFormula) {
				this.availabilityCalcFormula = availabilityCalcFormula;
			}


			public Long getBlockedCalcFormula() {
				return blockedCalcFormula;
			}


			public void setBlockedCalcFormula(Long blockedCalcFormula) {
				this.blockedCalcFormula = blockedCalcFormula;
			}


			public Long getUtilizedCalcFormula() {
				return utilizedCalcFormula;
			}


			public void setUtilizedCalcFormula(Long utilizedCalcFormula) {
				this.utilizedCalcFormula = utilizedCalcFormula;
			}


			public Long getSubmittedCalcFormula() {
				return submittedCalcFormula;
			}


			public String getSystemName() {
				return systemName;
			}


			public void setSystemName(String systemName) {
				this.systemName = systemName;
			}


			public void setSubmittedCalcFormula(Long submittedCalcFormula) {
				this.submittedCalcFormula = submittedCalcFormula;
			}


			public long getSysSeq() {
				return sysSeq;
			}

			
			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}

			
			public String getLmtTypeCode() {
				return lmtTypeCode;
			}

			
			public void setLmtTypeCode(String lmtTypeCode) {
				this.lmtTypeCode = lmtTypeCode;
			}

			
			public String getLmtTypeName() {
				return lmtTypeName;
			}

			
			public void setLmtTypeName(String lmtTypeName) {
				this.lmtTypeName = lmtTypeName;
			}

			
			public Long getSystemSysSeq() {
				return systemSysSeq;
			}



			public void setSystemSysSeq(Long systemSysSeq) {
				this.systemSysSeq = systemSysSeq;
			}



			public Long getLmttCatSysSeq() {
				return lmttCatSysSeq;
			}



			public void setLmttCatSysSeq(Long lmttCatSysSeq) {
				this.lmttCatSysSeq = lmttCatSysSeq;
			}



			public Byte getIsCummLmtSturct() {
				return isCummLmtSturct;
			}



			public void setIsCummLmtSturct(Byte isCummLmtSturct) {
				this.isCummLmtSturct = isCummLmtSturct;
			}



			public Byte getIsThershldEnbl() {
				return isThershldEnbl;
			}



			public void setIsThershldEnbl(Byte isThershldEnbl) {
				this.isThershldEnbl = isThershldEnbl;
			}



//			public Long getExposurFormulaSysSeq() {
//				return exposurFormulaSysSeq;
//			}
//
//
//
//			public void setExposurFormulaSysSeq(Long exposurFormulaSysSeq) {
//				this.exposurFormulaSysSeq = exposurFormulaSysSeq;
//			}



			public Byte getIsAllowTenor() {
				return isAllowTenor;
			}



			public void setIsAllowTenor(Byte isAllowTenor) {
				this.isAllowTenor = isAllowTenor;
			}


			public Byte getIsMandatoryLmt() {
				return isMandatoryLmt;
			}



			public void setIsMandatoryLmt(Byte isMandatoryLmt) {
				this.isMandatoryLmt = isMandatoryLmt;
			}



			public Long getThersholdPercent() {
				return thersholdPercent;
			}



			public void setThersholdPercent(Long thersholdPercent) {
				this.thersholdPercent = thersholdPercent;
			}



			public Byte getIsAllowAutoCreateLmt() {
				return isAllowAutoCreateLmt;
			}



			public void setIsAllowAutoCreateLmt(Byte isAllowAutoCreateLmt) {
				this.isAllowAutoCreateLmt = isAllowAutoCreateLmt;
			}



			public Long getRiskweightingPercent() {
				return riskweightingPercent;
			}



			public void setRiskweightingPercent(Long riskweightingPercent) {
				this.riskweightingPercent = riskweightingPercent;
			}



			public Long getTenorManualDef() {
				return tenorManualDef;
			}



			public void setTenorManualDef(Long tenorManualDef) {
				this.tenorManualDef = tenorManualDef;
			}



			public Byte getIsLocalExp() {
				return isLocalExp;
			}



			public void setIsLocalExp(Byte isLocalExp) {
				this.isLocalExp = isLocalExp;
			}



			public Byte getIsAllowLmtSharing() {
				return isAllowLmtSharing;
			}



			public void setIsAllowLmtSharing(Byte isAllowLmtSharing) {
				this.isAllowLmtSharing = isAllowLmtSharing;
			}



			public Byte getIsSettlementLmt() {
				return isSettlementLmt;
			}



			public void setIsSettlementLmt(Byte isSettlementLmt) {
				this.isSettlementLmt = isSettlementLmt;
			}



			public Byte getIsAllowExcessChecking() {
				return isAllowExcessChecking;
			}



			public void setIsAllowExcessChecking(Byte isAllowExcessChecking) {
				this.isAllowExcessChecking = isAllowExcessChecking;
			}



			public Byte getIsAllowLinkWithSAF() {
				return isAllowLinkWithSAF;
			}



			public void setIsAllowLinkWithSAF(Byte isAllowLinkWithSAF) {
				this.isAllowLinkWithSAF = isAllowLinkWithSAF;
			}



			public Byte getIsAllowMDL() {
				return isAllowMDL;
			}



			public void setIsAllowMDL(Byte isAllowMDL) {
				this.isAllowMDL = isAllowMDL;
			}


			public Integer getIsDisplayInGrid() {
				return isDisplayInGrid;
			}


			public void setIsDisplayInGrid(Integer isDisplayInGrid) {
				this.isDisplayInGrid = isDisplayInGrid;
			}


			public Byte getIsGrossLmt() {
				return isGrossLmt;
			}


			public void setIsGrossLmt(Byte isGrossLmt) {
				this.isGrossLmt = isGrossLmt;
			}



				

}
