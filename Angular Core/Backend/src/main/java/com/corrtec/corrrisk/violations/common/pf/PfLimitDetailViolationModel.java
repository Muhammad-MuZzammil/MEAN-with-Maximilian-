package com.corrtec.corrrisk.violations.common.pf;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailUVModel;
import com.corrtec.corrrisk.violations.common.LimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationModel;

@Entity
@Table(schema = "corrriskadmin", name = "DL_VIOLATION_PF_LIMIT_DET")
public class PfLimitDetailViolationModel extends LimitDetailViolationModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private Long pfLimitDetailViolationSysSeq;

	@Transient
	private Boolean isParentOfOrphan;
	
	
	//////////////////////////////////////


	@Column(name = "PF_LIMIT_DET_SYS_SEQ")
	private long pfLimitDetailSysSeq;

	@Column(name = "PRNT_PF_LIMIT_DET_SYS_SEQ")
	private Long prntDETSysSeq;
	
	@Column(name = "PF_LMT_SYS_SEQ", nullable = false, precision = 10)
	private long pfLimitSysSeq;
	
	@Column(name ="LMT_TYPE_SYS_SEQ")
	private Long lmtTypeSysSeq;
	
	@Column(name = "LMT_ENTY_SYS_SEQ")
	private Long lmtEntitySysSeq;
	
		
	
	@Column(name = "LMT_KEY")
	private String lmtKey;
	
	
	@Column(name = "LMT_NAME")
	private String lmtName;
	
	
	@Column(name = "CUMM_ALLOC_AMT")
	private BigDecimal cummAlloc;
	
	
	@Column(name = "CUMM_ALLOC_AMT_CV")
	private BigDecimal cummAllocCV;
	
	@Column(name = "NON_CUMM_ALLOC_AMT")
	private BigDecimal nonCummAlloc;
	
	
	@Column(name = "NON_CUMM_ALLOC_AMT_CV")
	private BigDecimal nonCummAllocCV;
	
	
	@Column(name = "MTGT_AMT_CV")
	private BigDecimal mtgAmtCV;
	
	
	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utlzAmtCV;
	
	
	@Column(name = "BLK_AMT_CV")
	private BigDecimal blkAmtCV;
	
	
	@Column(name = "HIERARCHY")
	private Long hierarchy;
	
	
	@Column(name = "SMT_AMT_CV")
	private BigDecimal submitAmtCV;
	
	
	@Column(name = "TOTAL_ALLOC")
	private BigDecimal totalAlloc;
	
	
	@Column(name = "TOTAL_ALLOC_CV")
	private BigDecimal totalAllocCV;
	
	@Column(name = "CODE")
	private String code;
	
	
	@Column(name = "CODE_VALUE")
	private String codeValue;
	
	
	@Column(name = "CODE_VALUE_DESC")
	private String codeValueDesc;
	
	@Column(name = "CODE_VALUE_SYS_SEQ")
	private String codeValueSysSeq;
	
	
	@Column(name = "LMT_STATE")
	private Integer lmtState;
	
	@Column(name = "HIERARCHY_LIST")
	private String hierarchyList;
	
	
	@Column (name="UNSOLD_AMT_CV")
	private Long unsoldAmtCv;
	
	@Column(name = "AMOUNT_EXCESS", precision = 20, scale = 3)
	private BigDecimal amountExcess;

	@Column(name = "FUTURE_THRSLD_AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal futureThrsldAvailAmtCV;

	@Column(name = "IS_AMOUNT_EXCESS", precision = 1)
	private Byte isAmountExcess;

	@Column(name = "IS_THRSLD_EXCESS", precision = 1)
	private Byte isThresholdExcess;

	@Column(name = "IS_TNR_EXCESS", precision = 1)
	private Byte isTenorExcess;

	@Column(name = "THRSLD_AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal thresholdAvailAmtCV;

	@Column(name = "THRSLD_EXCESS_PCNT", precision = 6, scale = 3)
	private BigDecimal thresholdExcessPcnt;

	@Column(name = "TNR_EXCESS", precision = 20, scale = 3)
	private Long tenorExcess;

	@Column(name="IS_REPORT")
	private Byte isReport;

	
	////////////////////////////////////////////////


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_VIOLATION_PF_LMT_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private PfLimitViolationModel dealViolationPfLimitModel;

	
	public PfLimitDetailViolationModel() {
	}


	public Long getPfLimitDetailViolationSysSeq() {
		return pfLimitDetailViolationSysSeq;
	}


	public void setPfLimitDetailViolationSysSeq(Long pfLimitDetailViolationSysSeq) {
		this.pfLimitDetailViolationSysSeq = pfLimitDetailViolationSysSeq;
	}


	public Boolean getIsParentOfOrphan() {
		return isParentOfOrphan;
	}


	public void setIsParentOfOrphan(Boolean isParentOfOrphan) {
		this.isParentOfOrphan = isParentOfOrphan;
	}


	public long getPfLimitDetailSysSeq() {
		return pfLimitDetailSysSeq;
	}


	public void setPfLimitDetailSysSeq(long pfLimitDetailSysSeq) {
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
	}


	public Long getPrntDETSysSeq() {
		return prntDETSysSeq;
	}


	public void setPrntDETSysSeq(Long prntDETSysSeq) {
		this.prntDETSysSeq = prntDETSysSeq;
	}


	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}


	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}


	public Long getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}


	public void setLmtEntitySysSeq(Long lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}


	public String getLmtKey() {
		return lmtKey;
	}


	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}


	public String getLmtName() {
		return lmtName;
	}


	public void setLmtName(String lmtName) {
		this.lmtName = lmtName;
	}


	public BigDecimal getCummAlloc() {
		return cummAlloc;
	}


	public void setCummAlloc(BigDecimal cummAlloc) {
		this.cummAlloc = cummAlloc;
	}


	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}


	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}


	public BigDecimal getNonCummAlloc() {
		return nonCummAlloc;
	}


	public void setNonCummAlloc(BigDecimal nonCummAlloc) {
		this.nonCummAlloc = nonCummAlloc;
	}


	public BigDecimal getNonCummAllocCV() {
		return nonCummAllocCV;
	}


	public void setNonCummAllocCV(BigDecimal nonCummAllocCV) {
		this.nonCummAllocCV = nonCummAllocCV;
	}


	public BigDecimal getMtgAmtCV() {
		return mtgAmtCV;
	}


	public void setMtgAmtCV(BigDecimal mtgAmtCV) {
		this.mtgAmtCV = mtgAmtCV;
	}


	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}


	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}


	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}


	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}


	public Long getHierarchy() {
		return hierarchy;
	}


	public void setHierarchy(Long hierarchy) {
		this.hierarchy = hierarchy;
	}


	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}


	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
	}


	public BigDecimal getTotalAlloc() {
		return totalAlloc;
	}


	public void setTotalAlloc(BigDecimal totalAlloc) {
		this.totalAlloc = totalAlloc;
	}


	public BigDecimal getTotalAllocCV() {
		return totalAllocCV;
	}


	public void setTotalAllocCV(BigDecimal totalAllocCV) {
		this.totalAllocCV = totalAllocCV;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getCodeValue() {
		return codeValue;
	}


	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}


	public String getCodeValueDesc() {
		return codeValueDesc;
	}


	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}


	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}


	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}


	public Integer getLmtState() {
		return lmtState;
	}


	public void setLmtState(Integer lmtState) {
		this.lmtState = lmtState;
	}


	public String getHierarchyList() {
		return hierarchyList;
	}


	public void setHierarchyList(String hierarchyList) {
		this.hierarchyList = hierarchyList;
	}


	public Long getUnsoldAmtCv() {
		return unsoldAmtCv;
	}


	public void setUnsoldAmtCv(Long unsoldAmtCv) {
		this.unsoldAmtCv = unsoldAmtCv;
	}


	public BigDecimal getAmountExcess() {
		return amountExcess;
	}


	public void setAmountExcess(BigDecimal amountExcess) {
		this.amountExcess = amountExcess;
	}


	public BigDecimal getFutureThrsldAvailAmtCV() {
		return futureThrsldAvailAmtCV;
	}


	public void setFutureThrsldAvailAmtCV(BigDecimal futureThrsldAvailAmtCV) {
		this.futureThrsldAvailAmtCV = futureThrsldAvailAmtCV;
	}


	public Byte getIsAmountExcess() {
		return isAmountExcess;
	}


	public void setIsAmountExcess(Byte isAmountExcess) {
		this.isAmountExcess = isAmountExcess;
	}


	public Byte getIsThresholdExcess() {
		return isThresholdExcess;
	}


	public void setIsThresholdExcess(Byte isThresholdExcess) {
		this.isThresholdExcess = isThresholdExcess;
	}


	public Byte getIsTenorExcess() {
		return isTenorExcess;
	}


	public void setIsTenorExcess(Byte isTenorExcess) {
		this.isTenorExcess = isTenorExcess;
	}


	public BigDecimal getThresholdAvailAmtCV() {
		return thresholdAvailAmtCV;
	}


	public void setThresholdAvailAmtCV(BigDecimal thresholdAvailAmtCV) {
		this.thresholdAvailAmtCV = thresholdAvailAmtCV;
	}


	public BigDecimal getThresholdExcessPcnt() {
		return thresholdExcessPcnt;
	}


	public void setThresholdExcessPcnt(BigDecimal thresholdExcessPcnt) {
		this.thresholdExcessPcnt = thresholdExcessPcnt;
	}


	public Long getTenorExcess() {
		return tenorExcess;
	}


	public void setTenorExcess(Long tenorExcess) {
		this.tenorExcess = tenorExcess;
	}


	public Byte getIsReport() {
		return isReport;
	}


	public void setIsReport(Byte isReport) {
		this.isReport = isReport;
	}


	public PfLimitViolationModel getDealViolationPfLimitModel() {
		return dealViolationPfLimitModel;
	}


	public void setDealViolationPfLimitModel(PfLimitViolationModel dealViolationPfLimitModel) {
		this.dealViolationPfLimitModel = dealViolationPfLimitModel;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	

	public long getPfLimitSysSeq() {
		return pfLimitSysSeq;
	}


	public void setPfLimitSysSeq(long pfLimitSysSeq) {
		this.pfLimitSysSeq = pfLimitSysSeq;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (pfLimitDetailSysSeq ^ (pfLimitDetailSysSeq >>> 32));
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PfLimitDetailViolationModel other = (PfLimitDetailViolationModel) obj;
		if (pfLimitDetailSysSeq != other.pfLimitDetailSysSeq)
			return false;
		return true;
	}




		
}
