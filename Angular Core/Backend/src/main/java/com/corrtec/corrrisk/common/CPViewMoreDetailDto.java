/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.io.Serializable;

/**
 * @author asad
 *
 */
@SuppressWarnings("serial")
public class CPViewMoreDetailDto implements Serializable {

	private long trxSysSeq;

	private long leSysSeq;
	private String leCode;
	private String leName;

	private long cuSysSeq;
	private String cuCode;
	private String cuName;

	private long cpSysSeq;
	private String cpCode;
	private String cpName;
	private String cpUcrCode;

	private String cpCpTypeCode;
	private String cpCpTypeName;
	private String cpCpTierCode;
	private String cpCpTierName;

	private long custSysSeq;
	private String custCode;
	private String custName;
	private String custUcrCode;

	private Long pcpSysSeq;
	private String pcpCode;
	private String pcpName;
	private String pcpUcrCode;

	private long dcrSysSeq;
	private String dcrCode;
	private String dcrName;
	private String dcrRegionName;
	private String dcrUcrCode;

	private Long icrSysSeq;
	private String icrCode;
	private String icrName;
	private String icrRegionName;
	private String icrUcrCode;

	private Long icr2SysSeq;
	private String icr2Code;
	private String icr2Name;
	private String icr2RegionName;
	private String icr2UcrCode;

	private Long cpCbtierSysSeq;
	private Long custCbtierSysSeq;
	private long dcrCbtierSysSeq;
	private Long icrCbtierSysSeq;
	private Long icr2CbtierSysSeq;
	private Long pcpCbtierSysSeq;

	private Long cpCustGrpSysSeq;
	private String cpCustGrpName;
	private int cpIsLclRisk;

	private Long custCustGrpSysSeq;
	private String custCustGrpName;
	private Integer custIsLclRisk;

	private Long dcrCustGrpSysSeq;
	private String dcrCustGrpName;
	private int dcrIsLclRisk;

	private Long icrCustGrpSysSeq;
	private String icrCustGrpName;
	private Integer icrIsLclRisk;

	private Long icr2CustGrpSysSeq;
	private String icr2CustGrpName;
	private Integer icr2IsLclRisk;

	private Long pcpCustGrpSysSeq;
	private String pcpCustGrpName;
	private Integer pcpIsLclRisk;

	public CPViewMoreDetailDto() {

	}

	public CPViewMoreDetailDto(long trxSysSeq, long leSysSeq, String leCode, String leName, long cuSysSeq,
			String cuCode, String cuName, long cpSysSeq, String cpCode, String cpName, String cpUcrCode,
			String cpCpTypeCode, String cpCpTypeName, String cpCpTierCode, String cpCpTierName, long custSysSeq,
			String custCode, String custName, String custUcrCode, Long pcpSysSeq, String pcpCode, String pcpName,
			String pcpUcrCode, long dcrSysSeq, String dcrCode, String dcrName, String dcrRegionName, String dcrUcrCode,
			Long icrSysSeq, String icrCode, String icrName, String icrRegionName, String icrUcrCode, Long icr2SysSeq,
			String icr2Code, String icr2Name, String icr2RegionName, String icr2UcrCode, Long cpCbtierSysSeq,
			Long custCbtierSysSeq, long dcrCbtierSysSeq, Long icrCbtierSysSeq, Long icr2CbtierSysSeq,
			Long pcpCbtierSysSeq, Long cpCustGrpSysSeq, String cpCustGrpName, int cpIsLclRisk, Long custCustGrpSysSeq,
			String custCustGrpName, Integer custIsLclRisk, Long dcrCustGrpSysSeq, String dcrCustGrpName, int dcrIsLclRisk,
			Long icrCustGrpSysSeq, String icrCustGrpName, Integer icrIsLclRisk, Long icr2CustGrpSysSeq,
			String icr2CustGrpName, Integer icr2IsLclRisk, Long pcpCustGrpSysSeq, String pcpCustGrpName, Integer pcpIsLclRisk) {
		super();
		this.trxSysSeq = trxSysSeq;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cpUcrCode = cpUcrCode;
		this.cpCpTypeCode = cpCpTypeCode;
		this.cpCpTypeName = cpCpTypeName;
		this.cpCpTierCode = cpCpTierCode;
		this.cpCpTierName = cpCpTierName;
		this.custSysSeq = custSysSeq;
		this.custCode = custCode;
		this.custName = custName;
		this.custUcrCode = custUcrCode;
		this.pcpSysSeq = pcpSysSeq;
		this.pcpCode = pcpCode;
		this.pcpName = pcpName;
		this.pcpUcrCode = pcpUcrCode;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.dcrRegionName = dcrRegionName;
		this.dcrUcrCode = dcrUcrCode;
		this.icrSysSeq = icrSysSeq;
		this.icrCode = icrCode;
		this.icrName = icrName;
		this.icrRegionName = icrRegionName;
		this.icrUcrCode = icrUcrCode;
		this.icr2SysSeq = icr2SysSeq;
		this.icr2Code = icr2Code;
		this.icr2Name = icr2Name;
		this.icr2RegionName = icr2RegionName;
		this.icr2UcrCode = icr2UcrCode;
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

	public long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public String getCpCode() {
		return cpCode;
	}

	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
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

	public int getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(int cpIsLclRisk) {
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

	public int getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(int dcrIsLclRisk) {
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

	public String getCpUcrCode() {
		return cpUcrCode;
	}

	public void setCpUcrCode(String cpUcrCode) {
		this.cpUcrCode = cpUcrCode;
	}

	public String getCustUcrCode() {
		return custUcrCode;
	}

	public void setCustUcrCode(String custUcrCode) {
		this.custUcrCode = custUcrCode;
	}

	public String getPcpUcrCode() {
		return pcpUcrCode;
	}

	public void setPcpUcrCode(String pcpUcrCode) {
		this.pcpUcrCode = pcpUcrCode;
	}

	public String getDcrRegionName() {
		return dcrRegionName;
	}

	public void setDcrRegionName(String dcrRegionName) {
		this.dcrRegionName = dcrRegionName;
	}

	public String getDcrUcrCode() {
		return dcrUcrCode;
	}

	public void setDcrUcrCode(String dcrUcrCode) {
		this.dcrUcrCode = dcrUcrCode;
	}

	public String getIcrRegionName() {
		return icrRegionName;
	}

	public void setIcrRegionName(String icrRegionName) {
		this.icrRegionName = icrRegionName;
	}

	public String getIcrUcrCode() {
		return icrUcrCode;
	}

	public void setIcrUcrCode(String icrUcrCode) {
		this.icrUcrCode = icrUcrCode;
	}

	public String getIcr2RegionName() {
		return icr2RegionName;
	}

	public void setIcr2RegionName(String icr2RegionName) {
		this.icr2RegionName = icr2RegionName;
	}

	public String getIcr2UcrCode() {
		return icr2UcrCode;
	}

	public void setIcr2UcrCode(String icr2UcrCode) {
		this.icr2UcrCode = icr2UcrCode;
	}

	public String getCpCpTypeCode() {
		return cpCpTypeCode;
	}

	public void setCpCpTypeCode(String cpCpTypeCode) {
		this.cpCpTypeCode = cpCpTypeCode;
	}

	public String getCpCpTypeName() {
		return cpCpTypeName;
	}

	public void setCpCpTypeName(String cpCpTypeName) {
		this.cpCpTypeName = cpCpTypeName;
	}

	public String getCpCpTierCode() {
		return cpCpTierCode;
	}

	public void setCpCpTierCode(String cpCpTierCode) {
		this.cpCpTierCode = cpCpTierCode;
	}

	public String getCpCpTierName() {
		return cpCpTierName;
	}

	public void setCpCpTierName(String cpCpTierName) {
		this.cpCpTierName = cpCpTierName;
	}

}
