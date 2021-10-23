package com.corrtec.core.configuration.businessPolicy.limittype;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.cache.annotation.Cacheable;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.configuration.businessPolicy.exposureFormula.ExposureFromulaModel;;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="LMTTYPE", schema="CRLMTMETA") 
public class SysLimittypeModel extends BaseModel implements Serializable {
		
		
		
	private static final long serialVersionUID = 1L;
			
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="LMT_TYPE_SYS_SEQ")
			private long sysSeq;
			
			@NotNull
			@Column(name="LMT_TYPE_CODE")
			private String lmtTypeCode;
			
			@NotNull
			@Column(name="LMT_TYPE_NAME")
			private String lmtTypeName;
			
			//FK
			@NotNull
			@Column(name="SYSTEM_SEQ_NO")
			private Long systemSysSeq;
			
			//FK
			@Column(name="LMT_CATG_SYS_NO")
			private Long lmtCatSysSeq;
			
			@NotNull
			@Column(name="IS_CUMMULATIVE")
			private Byte isCummLmtSturct;
			
			@NotNull
			@Column(name="IS_ENABLE_THRSHLD")
			private Byte isThershldEnbl;
			
			//FK
//			@Column(name="EXP_CALC_FRML_SEQ_NO")
//			private Long exposurFormulaSysSeq;
			
			
						
			@NotNull
			@Column(name="IS_TNR_ALLOW")
			private Byte isAllowTenor;
			 
			@Column(name="IS_MDTRY")
			private Byte isMandatoryLmt;
			
			@Column(name="THRHLD_PCNT")
			private Long thersholdPercent;
			
			@Column(name="IS_AUTO_CRTN")
			private Byte isAllowAutoCreateLmt;
			 
			
			@Column(name="RISK_WGT_PCNT")
			private Long riskweightingPercent;
		
			
			@Column(name="TNR_MANUAL_DEF")
			private Long tenorManualDef; 
			
			
			@Column(name="IS_LOCAL_EXP")
			private Byte isLocalExp; 
			
			
			@Column(name="IS_ALLOW_LMT_SHRG")
			private Byte isAllowLmtSharing; 
			 
			
			
			@Column(name="IS_SPECL_SETTLM_LMT")
			private Byte isSettlementLmt; 

			
			
			@Column(name="IS_EXCESS_CHK")
			private Byte isAllowExcessChecking;
			
			
			@Column(name="IS_LNK_WITH_SAF")
			private Byte isAllowLinkWithSAF;
			
			
			@Column(name="IS_APP_FOR_MDL")
			private Byte isAllowMDL;

			//FK
			@Column(name="MTGT_CALC_FRML_SEQ_NO")
			private Long mitigationCalcFormula;
			
			
			//FK
			@Column(name="AVAIL_CALC_FRML_SEQ_NO")
			private Long availabilityCalcFormula;
			
			
			//FK
			@Column(name="BLCK_CALC_FRML_SEQ_NO")
			private Long blockedCalcFormula;
			
			
			//FK
			@Column(name="UTLZ_CALC_FRML_SEQ_NO")
			private Long utilizedCalcFormula;
			
			
			//FK
			@Column(name="SUBT_CALC_FRML_SEQ_NO")
			private Long submittedCalcFormula;
			
			
			@Column(name="IS_DSPLY_INGRID")
			private Integer isDisplayInGrid;
			
			//@NotNull
			@Column(name="IS_GRSS_LMT")
			private Byte isGrossLmt;
			
//			@ManyToOne(optional=true)
//			@JoinColumn(name="LMT_TYPE_SYS_SEQ", referencedColumnName="LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
//			private SysLimitHierarchyModel sysLimitHierarchyModel;
			
			@ManyToOne(optional=true)
			@JoinColumn(name="SYSTEM_SEQ_NO", referencedColumnName="SYSTEM_SEQ_NO", insertable=false, updatable=false)
			private SysSystemModel systemModel;
			
			@ManyToOne(optional=true)
			@JoinColumn(name="LMT_CATG_SYS_NO", referencedColumnName="LMT_CATG_SYS_SEQ", insertable=false, updatable=false)
			private SysLimitCategoryModel sysLmtCatModel;
			
			
			@OneToOne(optional=true)
			@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
			private LimittypeDisplayModel limittypeDisplayModel;


			public LimittypeDisplayModel getLimittypeDisplayModel() {
				return limittypeDisplayModel;
			}

			
//			@OneToOne(optional=true)
//			@JoinColumn(name = "AVAIL_CALC_FRML_SEQ_NO", referencedColumnName = "EXP_FRML_SYS_SEQ", insertable=false, updatable=false)
//			private ExposureFromulaModel exposureFromulaModel;
//			


			public void setLimittypeDisplayModel(LimittypeDisplayModel limittypeDisplayModel) {
				this.limittypeDisplayModel = limittypeDisplayModel;
			}



			public Long getLmtCatSysSeq() {
				return lmtCatSysSeq;
			}

			public void setLmtCatSysSeq(Long lmtCatSysSeq) {
				this.lmtCatSysSeq = lmtCatSysSeq;
			}

//			public SysLimitHierarchyModel getSysLimitHierarchyModel() {
//				return sysLimitHierarchyModel;
//			}
//
//			public void setSysLimitHierarchyModel(SysLimitHierarchyModel sysLimitHierarchyModel) {
//				this.sysLimitHierarchyModel = sysLimitHierarchyModel;
//			}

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
				return lmtCatSysSeq;
			}



			public void setLmttCatSysSeq(Long lmtCatSysSeq) {
				this.lmtCatSysSeq = lmtCatSysSeq;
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



			public SysSystemModel getSystemModel() {
				return systemModel;
			}



			public void setSystemModel(SysSystemModel systemModel) {
				this.systemModel = systemModel;
			}



			public static Long getSerialversionuid() {
				return serialVersionUID;
			}



			public Long getMitigationCalcFormula() {
				return mitigationCalcFormula;
			}



			public SysLimitCategoryModel getSysLmtCatModel() {
				return sysLmtCatModel;
			}



			public void setSysLmtCatModel(SysLimitCategoryModel sysLmtCatModel) {
				this.sysLmtCatModel = sysLmtCatModel;
			}



			public void setMitigationCalcFormula(Long mitigationCalcFormula) {
				this.mitigationCalcFormula = mitigationCalcFormula;
			}



			public Long getAvailabilityCalcFormula() {
				return availabilityCalcFormula;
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



			public void setSubmittedCalcFormula(Long submittedCalcFormula) {
				this.submittedCalcFormula = submittedCalcFormula;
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
