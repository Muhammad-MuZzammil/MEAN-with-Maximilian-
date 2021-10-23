package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Date;

public class TransactionAmendmentGuarantorDetailDto {

	private long prntTransactionAmdSysSeq;

	private long trxAmdGuarSysSeq;

	private Integer amendmentMode;

	private BigDecimal amendmentModeAmount;

	private BigDecimal amendmentModeAmountCv;

	private Date guarExpDate;

	private BigDecimal guarAmount;

	private BigDecimal guarAmountCv;

	private BigDecimal guarPaidAmount;
	private BigDecimal guarPaidAmountCv;

	private String guarInformation;

	private BigDecimal ccyRate;

	private BigDecimal guarPcnt;

	private BigDecimal prevEffGuarAmt;

	private BigDecimal prevEffGuarAmtCv;

	private BigDecimal effGuarAmount;

	private BigDecimal effGuarAmountCv;

	private long ccySysSeq;
	private String ccyName;

	private String cpBranchName;

	private long guarCpSysSeq;
	private String guarCpCode;
	private String guarCpName;

	private long custSysSeq;
	private String custCode;
	private String custName;

	private long dcrSysSeq;
	private String dcrCode;
	private String dcrName;

	private Long icrSysSeq;
	private String icrCode;
	private String icrName;

	private Long icr2SysSeq;
	private String icr2Code;
	private String icr2Name;

	private Long pcpSysSeq;
	private String pcpCode;
	private String pcpName;

	// The Counter Party Tier Name needs NOT TO BE fetched from the repository
	// Unless there is a special need, there is no need for the CBTier Name in the
	// Dto
	// No need for "code field" for CBTier and Customer Group data
	private Long cpCbtierSysSeq;
	private Long custCbtierSysSeq;
	private long dcrCbtierSysSeq;
	private Long icrCbtierSysSeq;
	private Long icr2CbtierSysSeq;
	private Long pcpCbtierSysSeq;

	private Long cpCustGrpSysSeq;
	private String cpCustGrpName;

	private long cpIsLclRisk;

	private Long custCustGrpSysSeq;
	private String custCustGrpName;

	private Integer custIsLclRisk;

	private Long dcrCustGrpSysSeq;
	private String dcrCustGrpName;

	private long dcrIsLclRisk;

	private Long icrCustGrpSysSeq;
	private String icrCustGrpName;

	private Integer icrIsLclRisk;

	private Long icr2CustGrpSysSeq;
	private String icr2CustGrpName;

	private Integer icr2IsLclRisk;

	private Long pcpCustGrpSysSeq;
	private String pcpCustGrpName;

	private Integer pcpIsLclRisk;
	
	public TransactionAmendmentGuarantorDetailDto() {
		
	}
	
	

	public TransactionAmendmentGuarantorDetailDto(long prntTransactionAmdSysSeq, long trxAmdGuarSysSeq,
			Integer amendmentMode, BigDecimal amendmentModeAmount, BigDecimal amendmentModeAmountCv, Date guarExpDate,
			BigDecimal guarAmount, BigDecimal guarAmountCv, BigDecimal guarPaidAmount, BigDecimal guarPaidAmountCv,
			String guarInformation, BigDecimal ccyRate, BigDecimal guarPcnt, BigDecimal prevEffGuarAmt,
			BigDecimal prevEffGuarAmtCv, BigDecimal effGuarAmount, BigDecimal effGuarAmountCv, long ccySysSeq,
			String ccyName, String cpBranchName, long guarCpSysSeq, String guarCpCode, String guarCpName,
			long custSysSeq, String custCode, String custName, long dcrSysSeq, String dcrCode, String dcrName,
			Long icrSysSeq, String icrCode, String icrName, Long icr2SysSeq, String icr2Code, String icr2Name,
			Long pcpSysSeq, String pcpCode, String pcpName, Long cpCbtierSysSeq, Long custCbtierSysSeq,
			long dcrCbtierSysSeq, Long icrCbtierSysSeq, Long icr2CbtierSysSeq, Long pcpCbtierSysSeq,
			Long cpCustGrpSysSeq, String cpCustGrpName, long cpIsLclRisk, Long custCustGrpSysSeq,
			String custCustGrpName, Integer custIsLclRisk, Long dcrCustGrpSysSeq, String dcrCustGrpName,
			long dcrIsLclRisk, Long icrCustGrpSysSeq, String icrCustGrpName, Integer icrIsLclRisk,
			Long icr2CustGrpSysSeq, String icr2CustGrpName, Integer icr2IsLclRisk, Long pcpCustGrpSysSeq,
			String pcpCustGrpName, Integer pcpIsLclRisk) {
		super();
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
		this.trxAmdGuarSysSeq = trxAmdGuarSysSeq;
		this.amendmentMode = amendmentMode;
		this.amendmentModeAmount = amendmentModeAmount;
		this.amendmentModeAmountCv = amendmentModeAmountCv;
		this.guarExpDate = guarExpDate;
		this.guarAmount = guarAmount;
		this.guarAmountCv = guarAmountCv;
		this.guarPaidAmount = guarPaidAmount;
		this.guarPaidAmountCv = guarPaidAmountCv;
		this.guarInformation = guarInformation;
		this.ccyRate = ccyRate;
		this.guarPcnt = guarPcnt;
		this.prevEffGuarAmt = prevEffGuarAmt;
		this.prevEffGuarAmtCv = prevEffGuarAmtCv;
		this.effGuarAmount = effGuarAmount;
		this.effGuarAmountCv = effGuarAmountCv;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.cpBranchName = cpBranchName;
		this.guarCpSysSeq = guarCpSysSeq;
		this.guarCpCode = guarCpCode;
		this.guarCpName = guarCpName;
		this.custSysSeq = custSysSeq;
		this.custCode = custCode;
		this.custName = custName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.icrSysSeq = icrSysSeq;
		this.icrCode = icrCode;
		this.icrName = icrName;
		this.icr2SysSeq = icr2SysSeq;
		this.icr2Code = icr2Code;
		this.icr2Name = icr2Name;
		this.pcpSysSeq = pcpSysSeq;
		this.pcpCode = pcpCode;
		this.pcpName = pcpName;
		this.cpCbtierSysSeq = cpCbtierSysSeq;
		this.custCbtierSysSeq = custCbtierSysSeq;
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
		this.icrCbtierSysSeq = icrCbtierSysSeq;
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
		this.cpCustGrpName = cpCustGrpName;
		this.cpIsLclRisk = cpIsLclRisk;
		this.custCustGrpSysSeq = custCustGrpSysSeq;
		this.custCustGrpName = custCustGrpName;
		this.custIsLclRisk = custIsLclRisk;
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
		this.dcrCustGrpName = dcrCustGrpName;
		this.dcrIsLclRisk = dcrIsLclRisk;
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
		this.icrCustGrpName = icrCustGrpName;
		this.icrIsLclRisk = icrIsLclRisk;
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
		this.icr2CustGrpName = icr2CustGrpName;
		this.icr2IsLclRisk = icr2IsLclRisk;
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
		this.pcpCustGrpName = pcpCustGrpName;
		this.pcpIsLclRisk = pcpIsLclRisk;
	}



	public long getPrntTransactionAmdSysSeq() {
		return prntTransactionAmdSysSeq;
	}

	public void setPrntTransactionAmdSysSeq(long prntTransactionAmdSysSeq) {
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
	}

	public long getTrxAmdGuarSysSeq() {
		return trxAmdGuarSysSeq;
	}

	public void setTrxAmdGuarSysSeq(long trxAmdGuarSysSeq) {
		this.trxAmdGuarSysSeq = trxAmdGuarSysSeq;
	}

	public Integer getAmendmentMode() {
		return amendmentMode;
	}

	public void setAmendmentMode(Integer amendmentMode) {
		this.amendmentMode = amendmentMode;
	}

	public BigDecimal getAmendmentModeAmount() {
		return amendmentModeAmount;
	}

	public void setAmendmentModeAmount(BigDecimal amendmentModeAmount) {
		this.amendmentModeAmount = amendmentModeAmount;
	}

	public BigDecimal getAmendmentModeAmountCv() {
		return amendmentModeAmountCv;
	}

	public void setAmendmentModeAmountCv(BigDecimal amendmentModeAmountCv) {
		this.amendmentModeAmountCv = amendmentModeAmountCv;
	}

	public Date getGuarExpDate() {
		return guarExpDate;
	}

	public void setGuarExpDate(Date guarExpDate) {
		this.guarExpDate = guarExpDate;
	}

	public BigDecimal getGuarAmount() {
		return guarAmount;
	}

	public void setGuarAmount(BigDecimal guarAmount) {
		this.guarAmount = guarAmount;
	}

	public BigDecimal getGuarAmountCv() {
		return guarAmountCv;
	}

	public void setGuarAmountCv(BigDecimal guarAmountCv) {
		this.guarAmountCv = guarAmountCv;
	}

	public BigDecimal getGuarPaidAmount() {
		return guarPaidAmount;
	}

	public void setGuarPaidAmount(BigDecimal guarPaidAmount) {
		this.guarPaidAmount = guarPaidAmount;
	}

	public BigDecimal getGuarPaidAmountCv() {
		return guarPaidAmountCv;
	}

	public void setGuarPaidAmountCv(BigDecimal guarPaidAmountCv) {
		this.guarPaidAmountCv = guarPaidAmountCv;
	}

	public String getGuarInformation() {
		return guarInformation;
	}

	public void setGuarInformation(String guarInformation) {
		this.guarInformation = guarInformation;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public BigDecimal getGuarPcnt() {
		return guarPcnt;
	}

	public void setGuarPcnt(BigDecimal guarPcnt) {
		this.guarPcnt = guarPcnt;
	}

	public BigDecimal getPrevEffGuarAmt() {
		return prevEffGuarAmt;
	}

	public void setPrevEffGuarAmt(BigDecimal prevEffGuarAmt) {
		this.prevEffGuarAmt = prevEffGuarAmt;
	}

	public BigDecimal getPrevEffGuarAmtCv() {
		return prevEffGuarAmtCv;
	}

	public void setPrevEffGuarAmtCv(BigDecimal prevEffGuarAmtCv) {
		this.prevEffGuarAmtCv = prevEffGuarAmtCv;
	}

	public BigDecimal getEffGuarAmount() {
		return effGuarAmount;
	}

	public void setEffGuarAmount(BigDecimal effGuarAmount) {
		this.effGuarAmount = effGuarAmount;
	}

	public BigDecimal getEffGuarAmountCv() {
		return effGuarAmountCv;
	}

	public void setEffGuarAmountCv(BigDecimal effGuarAmountCv) {
		this.effGuarAmountCv = effGuarAmountCv;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public String getCpBranchName() {
		return cpBranchName;
	}

	public void setCpBranchName(String cpBranchName) {
		this.cpBranchName = cpBranchName;
	}

	public long getGuarCpSysSeq() {
		return guarCpSysSeq;
	}

	public void setGuarCpSysSeq(long guarCpSysSeq) {
		this.guarCpSysSeq = guarCpSysSeq;
	}

	public String getGuarCpCode() {
		return guarCpCode;
	}

	public void setGuarCpCode(String guarCpCode) {
		this.guarCpCode = guarCpCode;
	}

	public String getGuarCpName() {
		return guarCpName;
	}

	public void setGuarCpName(String guarCpName) {
		this.guarCpName = guarCpName;
	}

	public long getCustSysSeq() {
		return custSysSeq;
	}

	public void setCustSysSeq(long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}

	public String getCustCode() {
		return custCode;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public String getDcrCode() {
		return dcrCode;
	}

	public void setDcrCode(String dcrCode) {
		this.dcrCode = dcrCode;
	}

	public String getDcrName() {
		return dcrName;
	}

	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
	}

	public Long getIcrSysSeq() {
		return icrSysSeq;
	}

	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}

	public String getIcrCode() {
		return icrCode;
	}

	public void setIcrCode(String icrCode) {
		this.icrCode = icrCode;
	}

	public String getIcrName() {
		return icrName;
	}

	public void setIcrName(String icrName) {
		this.icrName = icrName;
	}

	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}

	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}

	public String getIcr2Code() {
		return icr2Code;
	}

	public void setIcr2Code(String icr2Code) {
		this.icr2Code = icr2Code;
	}

	public String getIcr2Name() {
		return icr2Name;
	}

	public void setIcr2Name(String icr2Name) {
		this.icr2Name = icr2Name;
	}

	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}

	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}

	public String getPcpCode() {
		return pcpCode;
	}

	public void setPcpCode(String pcpCode) {
		this.pcpCode = pcpCode;
	}

	public String getPcpName() {
		return pcpName;
	}

	public void setPcpName(String pcpName) {
		this.pcpName = pcpName;
	}

	public Long getCpCbtierSysSeq() {
		return cpCbtierSysSeq;
	}

	public void setCpCbtierSysSeq(Long cpCbtierSysSeq) {
		this.cpCbtierSysSeq = cpCbtierSysSeq;
	}

	public Long getCustCbtierSysSeq() {
		return custCbtierSysSeq;
	}

	public void setCustCbtierSysSeq(Long custCbtierSysSeq) {
		this.custCbtierSysSeq = custCbtierSysSeq;
	}

	public long getDcrCbtierSysSeq() {
		return dcrCbtierSysSeq;
	}

	public void setDcrCbtierSysSeq(long dcrCbtierSysSeq) {
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
	}

	public Long getIcrCbtierSysSeq() {
		return icrCbtierSysSeq;
	}

	public void setIcrCbtierSysSeq(Long icrCbtierSysSeq) {
		this.icrCbtierSysSeq = icrCbtierSysSeq;
	}

	public Long getIcr2CbtierSysSeq() {
		return icr2CbtierSysSeq;
	}

	public void setIcr2CbtierSysSeq(Long icr2CbtierSysSeq) {
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
	}

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public Long getCpCustGrpSysSeq() {
		return cpCustGrpSysSeq;
	}

	public void setCpCustGrpSysSeq(Long cpCustGrpSysSeq) {
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
	}

	public String getCpCustGrpName() {
		return cpCustGrpName;
	}

	public void setCpCustGrpName(String cpCustGrpName) {
		this.cpCustGrpName = cpCustGrpName;
	}

	public long getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(long cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
	}

	public Long getCustCustGrpSysSeq() {
		return custCustGrpSysSeq;
	}

	public void setCustCustGrpSysSeq(Long custCustGrpSysSeq) {
		this.custCustGrpSysSeq = custCustGrpSysSeq;
	}

	public String getCustCustGrpName() {
		return custCustGrpName;
	}

	public void setCustCustGrpName(String custCustGrpName) {
		this.custCustGrpName = custCustGrpName;
	}

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
	}

	public Long getDcrCustGrpSysSeq() {
		return dcrCustGrpSysSeq;
	}

	public void setDcrCustGrpSysSeq(Long dcrCustGrpSysSeq) {
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
	}

	public String getDcrCustGrpName() {
		return dcrCustGrpName;
	}

	public void setDcrCustGrpName(String dcrCustGrpName) {
		this.dcrCustGrpName = dcrCustGrpName;
	}

	public long getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(long dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public Long getIcrCustGrpSysSeq() {
		return icrCustGrpSysSeq;
	}

	public void setIcrCustGrpSysSeq(Long icrCustGrpSysSeq) {
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
	}

	public String getIcrCustGrpName() {
		return icrCustGrpName;
	}

	public void setIcrCustGrpName(String icrCustGrpName) {
		this.icrCustGrpName = icrCustGrpName;
	}

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
	}

	public Long getIcr2CustGrpSysSeq() {
		return icr2CustGrpSysSeq;
	}

	public void setIcr2CustGrpSysSeq(Long icr2CustGrpSysSeq) {
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
	}

	public String getIcr2CustGrpName() {
		return icr2CustGrpName;
	}

	public void setIcr2CustGrpName(String icr2CustGrpName) {
		this.icr2CustGrpName = icr2CustGrpName;
	}

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
	}

	public Long getPcpCustGrpSysSeq() {
		return pcpCustGrpSysSeq;
	}

	public void setPcpCustGrpSysSeq(Long pcpCustGrpSysSeq) {
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
	}

	public String getPcpCustGrpName() {
		return pcpCustGrpName;
	}

	public void setPcpCustGrpName(String pcpCustGrpName) {
		this.pcpCustGrpName = pcpCustGrpName;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}



	public TransactionAmendmentGuarantorDetailDto(long prntTransactionAmdSysSeq, Date guarExpDate,
			BigDecimal guarAmount, BigDecimal guarAmountCv, BigDecimal guarPaidAmount, BigDecimal guarPaidAmountCv,
			String guarInformation, BigDecimal ccyRate, BigDecimal guarPcnt, BigDecimal prevEffGuarAmt,
			BigDecimal prevEffGuarAmtCv, BigDecimal effGuarAmount, BigDecimal effGuarAmountCv, long ccySysSeq,
			long guarCpSysSeq, long custSysSeq, long dcrSysSeq, Long icrSysSeq, Long icr2SysSeq, Long pcpSysSeq,
			Long cpCbtierSysSeq, Long custCbtierSysSeq, long dcrCbtierSysSeq, Long icrCbtierSysSeq,
			Long icr2CbtierSysSeq, Long pcpCbtierSysSeq, Long cpCustGrpSysSeq, long cpIsLclRisk, Long custCustGrpSysSeq,
			Integer custIsLclRisk, Long dcrCustGrpSysSeq, long dcrIsLclRisk, Long icrCustGrpSysSeq,
			Integer icrIsLclRisk, Long icr2CustGrpSysSeq, Integer icr2IsLclRisk, Long pcpCustGrpSysSeq,
			Integer pcpIsLclRisk) {
		super();
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
		this.guarExpDate = guarExpDate;
		this.guarAmount = guarAmount;
		this.guarAmountCv = guarAmountCv;
		this.guarPaidAmount = guarPaidAmount;
		this.guarPaidAmountCv = guarPaidAmountCv;
		this.guarInformation = guarInformation;
		this.ccyRate = ccyRate;
		this.guarPcnt = guarPcnt;
		this.prevEffGuarAmt = prevEffGuarAmt;
		this.prevEffGuarAmtCv = prevEffGuarAmtCv;
		this.effGuarAmount = effGuarAmount;
		this.effGuarAmountCv = effGuarAmountCv;
		this.ccySysSeq = ccySysSeq;
		this.guarCpSysSeq = guarCpSysSeq;
		this.custSysSeq = custSysSeq;
		this.dcrSysSeq = dcrSysSeq;
		this.icrSysSeq = icrSysSeq;
		this.icr2SysSeq = icr2SysSeq;
		this.pcpSysSeq = pcpSysSeq;
		this.cpCbtierSysSeq = cpCbtierSysSeq;
		this.custCbtierSysSeq = custCbtierSysSeq;
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
		this.icrCbtierSysSeq = icrCbtierSysSeq;
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
		this.cpIsLclRisk = cpIsLclRisk;
		this.custCustGrpSysSeq = custCustGrpSysSeq;
		this.custIsLclRisk = custIsLclRisk;
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
		this.dcrIsLclRisk = dcrIsLclRisk;
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
		this.icrIsLclRisk = icrIsLclRisk;
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
		this.icr2IsLclRisk = icr2IsLclRisk;
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
		this.pcpIsLclRisk = pcpIsLclRisk;
		
		this.amendmentMode = 1;
		this.amendmentModeAmount = BigDecimal.ZERO;
		this.amendmentModeAmountCv = BigDecimal.ZERO;
	}



	
	
	

}
