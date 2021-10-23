package com.corrtec.corrrisk.violations.common.cust;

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
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.corrrisk.violations.common.LimitDetailViolationModel;

/**
 * The persistent class for the DL_VIOLATION_CB_LIMIT_DET database table.
 * 
 * @author Asad Sheikh
 *
 */

@Entity
@Table(schema = "corrriskadmin", name = "DL_VIOLATION_CB_LIMIT_DET")
public class CustLimitDetailViolationModel extends LimitDetailViolationModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private Long custLimitDetailViolationSysSeq;

	@Transient
	private Boolean isParentOfOrphan;

	@Column(name = "AMOUNT_EXCESS", precision = 20, scale = 3)
	private BigDecimal amountExcess;

	@Column(name = "AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal availAmtCV;

	@Column(name = "AVLBL_RESERV_AMT_CV", precision = 20, scale = 3)
	private BigDecimal availableReserveAmtCV;

	@Column(name = "BLK_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal blkAmtCV;

	@Column(name = "CB_LIMIT_SYS_SEQ", nullable = false, precision = 10)
	private long cbLimitSysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ", nullable = false, precision = 10)
	private long cbLimitDetailSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_VIOLATION_CB_LMT_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private CustLimitViolationModel dealViolationCustLimitModel;

	@Column(name = "CB_LIMIT_TYPE_INFO_SYS_SEQ")
	private Long cbLimitTypeInfoSysSeq;

	@Column(nullable = false, length = 50)
	private String code;

	@Column(name = "CODE_VALUE", nullable = false, length = 100)
	private String codeValue;

	@Column(name = "CODE_VALUE_DESC", nullable = false, length = 255)
	private String codeValueDesc;

	@Column(name = "CODE_VALUE_SYS_SEQ", length = 255)
	private String codeValueSysSeq;

	@Column(name = "CUMM_ALLOC_AMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummAlloc;

	@Column(name = "CUMM_ALLOC_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummAllocCV;

	@Column(name = "FUTURE_AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal futureAvailAmtCV;

	@Column(name = "FUTURE_THRSLD_AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal futureThrsldAvailAmtCV;

	@Column(nullable = false, precision = 10)
	private int hierarchy;

	@Column(name = "IS_AMOUNT_EXCESS", precision = 1)
	private Byte isAmountExcess;

	@Column(name = "IS_AUTO_CREATED", nullable = false, precision = 1)
	private Byte isAutoCreated;

	@Column(name = "IS_THRSLD_EXCESS", precision = 1)
	private Byte isThresholdExcess;

	@Column(name = "IS_TMP", nullable = false, precision = 1)
	private Byte isTemp;

	@Column(name = "IS_TNR_EXCESS", precision = 1)
	private Byte isTenorExcess;

	@Column(name = "IS_TWO_HNDR_PCNT", precision = 1)
	private Byte isTwoHndrdPrcnt;

	@Column(name = "LMT_ENTY_SYS_SEQ", nullable = false, precision = 10)
	private int lmtEntitySysSeq;

	@Column(name = "LMT_KEY", nullable = false, length = 255)
	private String lmtKey;

	@Column(name = "LMT_KEY_FROM_TNR", precision = 10)
	private Integer lmtKeyFrmTenor;

	@Column(name = "LMT_NAME", nullable = false, length = 255)
	private String lmtName;

	@Column(name = "LMT_STATE", nullable = false, precision = 1)
	private int lmtState;

	@Column(name = "MDL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal mdlAmtCV;

	@Column(name = "MTGT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal mtgAmtCV;

	@Column(name = "NON_CUMM_ALLOC_AMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal nonCummAlloc;

	@Column(name = "NON_CUMM_ALLOC_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal nonCummAllocCV;

	@Column(name = "PRNT_CB_LIMIT_DET_SYS_SEQ", precision = 10)
	private long prntDETSysSeq;

	@Column(name = "SMT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal submitAmtCV;

	@Column(name = "TBD_BORR_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal borrowAmtCV;

	@Column(name = "TBD_LOAN_AMT_CV", precision = 20, scale = 3)
	private BigDecimal loanAmtCV;

	@Column(name = "THRSLD_AVAIL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal thresholdAvailAmtCV;

	@Column(name = "THRSLD_EXCESS_PCNT", precision = 6, scale = 3)
	private BigDecimal thresholdExcessPcnt;

	@Column(name = "TMP_ALLOC_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal tempAllocCV;

	@Column(name = "TNR_EXCESS", precision = 20, scale = 3)
	private Long tenorExcess;

	@Column(name = "TOTAL_ALLOC", nullable = false, precision = 20, scale = 3)
	private BigDecimal totalAlloc;

	@Column(name = "TOTAL_ALLOC_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal totalAllocCV;

	@Column(name = "UTLZ_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal utlzAmtCV;

	@Column(name = "IS_REPORT")
	private Byte isReport;

	public CustLimitDetailViolationModel() {
	}

	public Byte getIsReport() {
		return isReport;
	}

	public void setIsReport(Byte isReport) {
		this.isReport = isReport;
	}

	public Boolean getIsParentOfOrphan() {
		return isParentOfOrphan;
	}

	public void setIsParentOfOrphan(Boolean isParentOfOrphan) {
		this.isParentOfOrphan = isParentOfOrphan;
	}

	public Long getCustLimitDetailViolationSysSeq() {
		return custLimitDetailViolationSysSeq;
	}

	public void setCustLimitDetailViolationSysSeq(Long custLimitDetailViolationSysSeq) {
		this.custLimitDetailViolationSysSeq = custLimitDetailViolationSysSeq;
	}

	public BigDecimal getAmountExcess() {
		return amountExcess;
	}

	public void setAmountExcess(BigDecimal amountExcess) {
		this.amountExcess = amountExcess;
	}

	public BigDecimal getAvailAmtCV() {
		return availAmtCV;
	}

	public void setAvailAmtCV(BigDecimal availAmtCV) {
		this.availAmtCV = availAmtCV;
	}

	public BigDecimal getAvailableReserveAmtCV() {
		return availableReserveAmtCV;
	}

	public void setAvailableReserveAmtCV(BigDecimal availableReserveAmtCV) {
		this.availableReserveAmtCV = availableReserveAmtCV;
	}

	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}

	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}

	public long getCbLimitSysSeq() {
		return cbLimitSysSeq;
	}

	public void setCbLimitSysSeq(long cbLimitSysSeq) {
		this.cbLimitSysSeq = cbLimitSysSeq;
	}

	public long getCbLimitDetailSysSeq() {
		return cbLimitDetailSysSeq;
	}

	public void setCbLimitDetailSysSeq(long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}

	public CustLimitViolationModel getDealViolationCustLimitModel() {
		return dealViolationCustLimitModel;
	}

	public void setDealViolationCustLimitModel(CustLimitViolationModel dealViolationCustLimitModel) {
		this.dealViolationCustLimitModel = dealViolationCustLimitModel;
	}

	public Long getCbLimitTypeInfoSysSeq() {
		return cbLimitTypeInfoSysSeq;
	}

	public void setCbLimitTypeInfoSysSeq(Long cbLimitTypeInfoSysSeq) {
		this.cbLimitTypeInfoSysSeq = cbLimitTypeInfoSysSeq;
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

	public BigDecimal getFutureAvailAmtCV() {
		return futureAvailAmtCV;
	}

	public void setFutureAvailAmtCV(BigDecimal futureAvailAmtCV) {
		this.futureAvailAmtCV = futureAvailAmtCV;
	}

	public BigDecimal getFutureThrsldAvailAmtCV() {
		return futureThrsldAvailAmtCV;
	}

	public void setFutureThrsldAvailAmtCV(BigDecimal futureThrsldAvailAmtCV) {
		this.futureThrsldAvailAmtCV = futureThrsldAvailAmtCV;
	}

	public int getHierarchy() {
		return hierarchy;
	}

	public void setHierarchy(int hierarchy) {
		this.hierarchy = hierarchy;
	}

	public Byte getIsAmountExcess() {
		return isAmountExcess;
	}

	public void setIsAmountExcess(Byte isAmountExcess) {
		this.isAmountExcess = isAmountExcess;
	}

	public Byte getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Byte isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}

	public Byte getIsThresholdExcess() {
		return isThresholdExcess;
	}

	public void setIsThresholdExcess(Byte isThresholdExcess) {
		this.isThresholdExcess = isThresholdExcess;
	}

	public Byte getIsTemp() {
		return isTemp;
	}

	public void setIsTemp(Byte isTemp) {
		this.isTemp = isTemp;
	}

	public Byte getIsTenorExcess() {
		return isTenorExcess;
	}

	public void setIsTenorExcess(Byte isTenorExcess) {
		this.isTenorExcess = isTenorExcess;
	}

	public Byte getIsTwoHndrdPrcnt() {
		return isTwoHndrdPrcnt;
	}

	public void setIsTwoHndrdPrcnt(Byte isTwoHndrdPrcnt) {
		this.isTwoHndrdPrcnt = isTwoHndrdPrcnt;
	}

	public int getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}

	public void setLmtEntitySysSeq(int lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}

	public String getLmtKey() {
		return lmtKey;
	}

	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}

	public Integer getLmtKeyFrmTenor() {
		return lmtKeyFrmTenor;
	}

	public void setLmtKeyFrmTenor(Integer lmtKeyFrmTenor) {
		this.lmtKeyFrmTenor = lmtKeyFrmTenor;
	}

	public String getLmtName() {
		return lmtName;
	}

	public void setLmtName(String lmtName) {
		this.lmtName = lmtName;
	}

	public int getLmtState() {
		return lmtState;
	}

	public void setLmtState(int lmtState) {
		this.lmtState = lmtState;
	}

	public BigDecimal getMdlAmtCV() {
		return mdlAmtCV;
	}

	public void setMdlAmtCV(BigDecimal mdlAmtCV) {
		this.mdlAmtCV = mdlAmtCV;
	}

	public BigDecimal getMtgAmtCV() {
		return mtgAmtCV;
	}

	public void setMtgAmtCV(BigDecimal mtgAmtCV) {
		this.mtgAmtCV = mtgAmtCV;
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

	public long getPrntDETSysSeq() {
		return prntDETSysSeq;
	}

	public void setPrntDETSysSeq(long prntDETSysSeq) {
		this.prntDETSysSeq = prntDETSysSeq;
	}

	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
	}

	public BigDecimal getBorrowAmtCV() {
		return borrowAmtCV;
	}

	public void setBorrowAmtCV(BigDecimal borrowAmtCV) {
		this.borrowAmtCV = borrowAmtCV;
	}

	public BigDecimal getLoanAmtCV() {
		return loanAmtCV;
	}

	public void setLoanAmtCV(BigDecimal loanAmtCV) {
		this.loanAmtCV = loanAmtCV;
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

	public BigDecimal getTempAllocCV() {
		return tempAllocCV;
	}

	public void setTempAllocCV(BigDecimal tempAllocCV) {
		this.tempAllocCV = tempAllocCV;
	}

	public Long getTenorExcess() {
		return tenorExcess;
	}

	public void setTenorExcess(Long tenorExcess) {
		this.tenorExcess = tenorExcess;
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

	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}

	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (cbLimitDetailSysSeq ^ (cbLimitDetailSysSeq >>> 32));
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
		CustLimitDetailViolationModel other = (CustLimitDetailViolationModel) obj;
		if (cbLimitDetailSysSeq != other.cbLimitDetailSysSeq)
			return false;
		return true;
	}


}