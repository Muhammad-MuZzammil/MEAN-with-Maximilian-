package com.corrtec.corrrisk.distamend.uw.prtcpnt;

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

import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.distamend.DistributionAmendModel;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;

/**
 * @author Syed Maqsood Hafeez
 */


@Entity
@Table(name = "DIST_AMD_UW_PRTCPNT", schema = "CORRRISKADMIN")
public class DistAmdUWPrtcpntModel implements Serializable {


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DIST_AMD_UW_PRTCPNT_SYS_SEQ")
	private Long sysSeq;

	@Column(name = "DIST_UW_PRTCPNT_SYS_SEQ")
	private Long distUWPrtcpntSysSeq;
	
	@OneToOne()
	@JoinColumn(name = "DIST_UW_PRTCPNT_SYS_SEQ", referencedColumnName = "DIST_UW_PRTCPNT_SYS_SEQ", insertable = false, updatable = false)
	private UWPrtcpntModel DistUWPrtcpntModel;
	
	
	@Column(name = "TRX_DIST_AMD_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private Long trxDistAmendSysSeq;
	
	//@JsonIgnore()
	@ManyToOne()
	@JoinColumn(name = "TRX_DIST_AMD_SYS_SEQ", referencedColumnName = "TRX_DIST_AMD_SYS_SEQ", insertable = false, updatable = false)
	private DistributionAmendModel distAmendModel;
	
	@Column(name = "CP_SYS_SEQ", nullable = false)
	private Long cpSysSeq;
	
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel counterParty;
	
	@Column(name = "CP_IS_LCL_RISK", nullable = false , precision = 1)
	private Integer cpIsLclRisk;
	
	@Column(name = "CP_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCustGrpSysSeq ;
	
	
	@Column(name = "CUST_SYS_SEQ", nullable = false)
	private Long custSysSeq;

	@Column(name = "CUST_IS_LCL_RISK", nullable = false , precision = 1)
	private Integer custIsLclRisk;
	
	@Column(name = "CUST_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long custCustGrpSysSeq;

	@Column(name = "PCP_SYS_SEQ", nullable =true)
	private Long pcpSysSeq;
	
	
	@Column(name = "PCP_IS_LCL_RISK", nullable = true , precision = 1)
	private Integer pcpIsLclRisk;
	
	@Column(name = "PCP_CUST_GRP_SYS_SEQ", nullable = true , precision = 19)
	private Long pcpCustGrpSysSeq;
	
	@Column(name = "DCR_SYS_SEQ", nullable = false)
	private Long dcrSysSeq;
	
	@Column(name = "DCR_IS_LCL_RISK", nullable = false , precision = 1)
	private Integer dcrIsLclRisk;
	
	
	@Column(name = "DCR_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCustGrpSysSeq;
	
	
	@Column(name = "ICR_SYS_SEQ", nullable = true)
	private Long icrSysSeq;
	
	@Column(name = "ICR_IS_LCL_RISK", nullable = true , precision = 1)
	private Integer icrIsLclRisk;
	
	@Column(name = "ICR_CUST_GRP_SYS_SEQ", nullable = true , precision = 19)
	private Long icrCustGrpSysSeq;
	
	
	@Column(name = "ICR2_SYS_SEQ", nullable = true)
	private Long icr2SysSeq;

	@Column(name = "ICR2_IS_LCL_RISK", nullable = true , precision = 1)
	private Integer icr2IsLclRisk;
	
	@Column(name = "ICR2_CUST_GRP_SYS_SEQ", nullable = true , precision = 19)
	private Long icr2CustGrpSysSeq;

	
	@Column(name = "CP_BRANCH_NAME", nullable = true,length = 35)
	private String cpBranchName;	
	
	@Column(name = "COVER_TYPE", nullable = true , precision = 2)
	private Integer coverType;
	
	
	@Column(name = "UW_CCY_SYS_SEQ", nullable = true, precision = 19)
	private Long uwCcySysSeq;
	
	
	@Column(name = "UW_CCY_RATE", nullable = true, precision = 18, scale = 9)
	private BigDecimal uwCcyRate;
	
	@Column(name = "UW_PCNT", nullable = true, precision = 6, scale = 3)
	private BigDecimal uwPcnt;
	
	@Column(name = "UW_AMOUNT", nullable = true, precision = 20, scale = 3)
	private BigDecimal uwAmount;

	@Column(name = "UW_AMOUNT_CV", nullable = true, precision = 20, scale = 3)
	private BigDecimal uwAmountCv;
	
	@Column(name = "UW_EFTV_AMOUNT", nullable = true, precision = 20, scale = 3)
	private BigDecimal uwEftvAmount;

	@Column(name = "UW_EFTV_AMOUNT_CV", nullable = true, precision = 20, scale = 3)
	private BigDecimal uwEftvAmountCv;
	
	@Column(name = "UW_CP_SYS_SEQ")
	private Long uwCpSysSeq;


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "UW_CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel uwModel;

	@Column(name = "AGR_EXT_SYS_SEQ")
	private Long agrExtLmtSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "AGR_EXT_SYS_SEQ", referencedColumnName = "AGR_EXT_SYS_SEQ", insertable = false, updatable = false)
	private ExternalLimitModel extLmtModel;
	
	@Column(name = "CP_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCbtierSysSeq;

	@Column(name = "CUST_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long custCbtierSysSeq;


	@Column(name = "PCP_CBTIER_SYS_SEQ", nullable = true , precision = 19)
	private Long pcpCbtierSysSeq;
	
	@Column(name = "DCR_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCbtierSysSeq;


	@Column(name = "ICR_CBTIER_SYS_SEQ", nullable = true , precision = 19)
	private Long icrCbtierSysSeq;
	
	@Column(name = "ICR2_CBTIER_SYS_SEQ", nullable = true , precision = 19)
	private Long icr2CbtierSysSeq;

	public DistAmdUWPrtcpntModel() {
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

	public UWPrtcpntModel getDistUWPrtcpntModel() {
		return DistUWPrtcpntModel;
	}

	public void setDistUWPrtcpntModel(UWPrtcpntModel distUWPrtcpntModel) {
		DistUWPrtcpntModel = distUWPrtcpntModel;
	}

	public Long getTrxDistAmendSysSeq() {
		return trxDistAmendSysSeq;
	}

	public void setTrxDistAmendSysSeq(Long trxDistAmendSysSeq) {
		this.trxDistAmendSysSeq = trxDistAmendSysSeq;
	}

	public DistributionAmendModel getDistAmendModel() {
		return distAmendModel;
	}

	public void setDistAmendModel(DistributionAmendModel distAmendModel) {
		this.distAmendModel = distAmendModel;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public CounterPartyModel getCounterParty() {
		return counterParty;
	}

	public void setCounterParty(CounterPartyModel counterParty) {
		this.counterParty = counterParty;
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

	public Long getUwCcySysSeq() {
		return uwCcySysSeq;
	}

	public void setUwCcySysSeq(Long uwCcySysSeq) {
		this.uwCcySysSeq = uwCcySysSeq;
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

	public Long getUwCpSysSeq() {
		return uwCpSysSeq;
	}

	public void setUwCpSysSeq(Long uwCpSysSeq) {
		this.uwCpSysSeq = uwCpSysSeq;
	}

	public CounterPartyModel getUwModel() {
		return uwModel;
	}

	public void setUwModel(CounterPartyModel uwModel) {
		this.uwModel = uwModel;
	}

	public Long getAgrExtLmtSysSeq() {
		return agrExtLmtSysSeq;
	}

	public void setAgrExtLmtSysSeq(Long agrExtLmtSysSeq) {
		this.agrExtLmtSysSeq = agrExtLmtSysSeq;
	}

	public ExternalLimitModel getExtLmtModel() {
		return extLmtModel;
	}

	public void setExtLmtModel(ExternalLimitModel extLmtModel) {
		this.extLmtModel = extLmtModel;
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

			
}





