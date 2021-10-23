package com.corrtec.corrrisk.distamend.uw.prtcpnt;

import java.math.BigDecimal;

import javax.persistence.Id;

@SuppressWarnings("serial")
public class DistAmdUWPrtcpntDto {


	@Id
	private Long sysSeq;

	private Long distUWPrtcpntSysSeq;
	private Long trxAmdDistSysSeq;
	private Long cpSysSeq;
	private Integer cpIsLclRisk;
	
	private Long cpCustGrpSysSeq ;
	
	private Long custSysSeq;
	private Integer custIsLclRisk;
	
	private Long custCustGrpSysSeq;
	
	private Long pcpSysSeq;
	private Integer pcpIsLclRisk;
	
	private Long pcpCustGrpSysSeq;
	
	private Long dcrSysSeq;
	private Integer dcrIsLclRisk;
	
	private Long dcrCustGrpSysSeq;
	
	private Long icrSysSeq;
	private Integer icrIsLclRisk;
	
	private Long icrCustGrpSysSeq;
	
	private Long icr2SysSeq;
	private Integer icr2IsLclRisk;
	
	private Long icr2CustGrpSysSeq;
	
	private String cpBranchName;	
	private Integer coverType;
	
	private Long uwCpSysSeq;
	private String uwCpCode;
	private String uwCpName;
	
	private Long uwCcySysSeq;
	private String uwCcyCode;
	private String uwCcyName;
	
	private BigDecimal uwCcyRate;
	private BigDecimal uwPcnt;
	private BigDecimal uwAmount;
	private BigDecimal uwAmountCv;
	private BigDecimal uwEftvAmount;
	private BigDecimal uwEftvAmountCv;

	private Long cpCbtierSysSeq;
	
	private Long custCbtierSysSeq;
	
	private Long pcpCbtierSysSeq;

	private Long dcrCbtierSysSeq;
	
	private Long icrCbtierSysSeq;
	private Long icr2CbtierSysSeq;
	
	private Long agrExtLmtSysSeq;
//	private Long agreementSysSeq;
//	private String agreementCode;
//	private String agreementName;
	
	public DistAmdUWPrtcpntDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getDistUWPrtcpntSysSeq() {
		return distUWPrtcpntSysSeq;
	}

	public void setDistUWPrtcpntSysSeq(Long distUWPrtcpntSysSeq) {
		this.distUWPrtcpntSysSeq = distUWPrtcpntSysSeq;
	}

	public Long getTrxAmdDistSysSeq() {
		return trxAmdDistSysSeq;
	}


	public void setTrxAmdDistSysSeq(Long trxAmdDistSysSeq) {
		this.trxAmdDistSysSeq = trxAmdDistSysSeq;
	}


	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public Integer getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(Integer cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
	}

	public Long getCpCustGrpSysSeq() {
		return cpCustGrpSysSeq;
	}

	public void setCpCustGrpSysSeq(Long cpCustGrpSysSeq) {
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
	}

	public Long getCustSysSeq() {
		return custSysSeq;
	}

	public void setCustSysSeq(Long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
	}

	public Long getCustCustGrpSysSeq() {
		return custCustGrpSysSeq;
	}

	public void setCustCustGrpSysSeq(Long custCustGrpSysSeq) {
		this.custCustGrpSysSeq = custCustGrpSysSeq;
	}

	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}

	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}

	public Long getPcpCustGrpSysSeq() {
		return pcpCustGrpSysSeq;
	}

	public void setPcpCustGrpSysSeq(Long pcpCustGrpSysSeq) {
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
	}

	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public Integer getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(Integer dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public Long getDcrCustGrpSysSeq() {
		return dcrCustGrpSysSeq;
	}

	public void setDcrCustGrpSysSeq(Long dcrCustGrpSysSeq) {
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
	}

	public Long getIcrSysSeq() {
		return icrSysSeq;
	}

	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
	}

	public Long getIcrCustGrpSysSeq() {
		return icrCustGrpSysSeq;
	}

	public void setIcrCustGrpSysSeq(Long icrCustGrpSysSeq) {
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
	}

	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}

	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
	}

	public Long getIcr2CustGrpSysSeq() {
		return icr2CustGrpSysSeq;
	}

	public void setIcr2CustGrpSysSeq(Long icr2CustGrpSysSeq) {
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
	}

	public String getCpBranchName() {
		return cpBranchName;
	}

	public void setCpBranchName(String cpBranchName) {
		this.cpBranchName = cpBranchName;
	}

	public Integer getCoverType() {
		return coverType;
	}

	public void setCoverType(Integer coverType) {
		this.coverType = coverType;
	}

	public Long getUwCpSysSeq() {
		return uwCpSysSeq;
	}

	public void setUwCpSysSeq(Long uwCpSysSeq) {
		this.uwCpSysSeq = uwCpSysSeq;
	}

	public String getUwCpCode() {
		return uwCpCode;
	}

	public void setUwCpCode(String uwCpCode) {
		this.uwCpCode = uwCpCode;
	}

	public String getUwCpName() {
		return uwCpName;
	}

	public void setUwCpName(String uwCpName) {
		this.uwCpName = uwCpName;
	}

	public Long getUwCcySysSeq() {
		return uwCcySysSeq;
	}

	public void setUwCcySysSeq(Long uwCcySysSeq) {
		this.uwCcySysSeq = uwCcySysSeq;
	}

	public String getUwCcyCode() {
		return uwCcyCode;
	}

	public void setUwCcyCode(String uwCcyCode) {
		this.uwCcyCode = uwCcyCode;
	}

	public String getUwCcyName() {
		return uwCcyName;
	}

	public void setUwCcyName(String uwCcyName) {
		this.uwCcyName = uwCcyName;
	}

	public BigDecimal getUwCcyRate() {
		return uwCcyRate;
	}

	public void setUwCcyRate(BigDecimal uwCcyRate) {
		this.uwCcyRate = uwCcyRate;
	}

	public BigDecimal getUwPcnt() {
		return uwPcnt;
	}

	public void setUwPcnt(BigDecimal uwPcnt) {
		this.uwPcnt = uwPcnt;
	}

	public BigDecimal getUwAmount() {
		return uwAmount;
	}

	public void setUwAmount(BigDecimal uwAmount) {
		this.uwAmount = uwAmount;
	}

	public BigDecimal getUwAmountCv() {
		return uwAmountCv;
	}

	public void setUwAmountCv(BigDecimal uwAmountCv) {
		this.uwAmountCv = uwAmountCv;
	}

	public BigDecimal getUwEftvAmount() {
		return uwEftvAmount;
	}

	public void setUwEftvAmount(BigDecimal uwEftvAmount) {
		this.uwEftvAmount = uwEftvAmount;
	}

	public BigDecimal getUwEftvAmountCv() {
		return uwEftvAmountCv;
	}

	public void setUwEftvAmountCv(BigDecimal uwEftvAmountCv) {
		this.uwEftvAmountCv = uwEftvAmountCv;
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

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public Long getDcrCbtierSysSeq() {
		return dcrCbtierSysSeq;
	}

	public void setDcrCbtierSysSeq(Long dcrCbtierSysSeq) {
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

	public Long getAgrExtLmtSysSeq() {
		return agrExtLmtSysSeq;
	}

	public void setAgrExtLmtSysSeq(Long agrExtLmtSysSeq) {
		this.agrExtLmtSysSeq = agrExtLmtSysSeq;
	}



    
		
}





