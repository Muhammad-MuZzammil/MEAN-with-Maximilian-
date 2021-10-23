package com.corrtec.core.setup.counterparty;

import java.math.BigDecimal;
import java.util.Date;

public class CounterPartyLookupDto {

	private Long sysSeq;
	private String cbcode;
	private String cbname;
	
	private Long ctrySysSeq;
	private String ctryCode;
	private String ctryName;
	
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;
	
	private Long custgrpSysSeq;
	private String custgrpName;
	
	private Long cbtierSysSeq;
	private String cbtierName;
	private String cbtierCode;
	
	private Long ucrSysSeq;
	private String ucrDescr;
	
	private Long cptSysSeq;
	private String cptypeName;
	
	private Long status;
	private String statusDescr;
	
	private String swiftCode;
	private String wwid;
	private String ctryRiskType;	
	
	private String subsdryOf; // PRNT_CB_SYS_SEQ
	private String branchCode;
	private String branchName;
	
	private Byte isGntr;
	private Byte isInsurer;
	private Byte isUndrWrter;
	private Long isLmtMutlp;
	
	private Date ucrbRewDte;
	private String cityName;
	private String cbtype;
	private Integer cpActAs;
	private BigDecimal eqtyPrcnt;
	
	private String cuCode;
	
	private String cuName;
	
	private Long isDistReq;
	
	CounterPartyLookupDto(){}

//	public CounterPartyLookupDto(Long sysSeq, String cbcode, String cbname, Long ctrySysSeq, String ctryCode,
//			String ctryName, Long cpSysSeq, String cpCode, String cpName, Long custgrpSysSeq, String custgrpName,
//			Long cbtierSysSeq, String cbtierName, String cbtierCode, Long ucrSysSeq, String ucrDescr, Long cptSysSeq,
//			String cptypeName, Long status, String statusDescr, String swiftCode, String wwid, String ctryRiskType,
//			String subsdryOf, String branchCode, String branchName, Byte isGntr, Byte isInsurer, Byte isUndrWrter,
//			Long isLmtMutlp, Date ucrbRewDte, String cityName, String cbtype, Integer cpActAs, Long eqtyPrcnt,
//			String cuCode, String cuName, Long isDistReq) {
//		super();
//		this.sysSeq = sysSeq;
//		this.cbcode = cbcode;
//		this.cbname = cbname;
//		this.ctrySysSeq = ctrySysSeq;
//		this.ctryCode = ctryCode;
//		this.ctryName = ctryName;
//		this.cpSysSeq = cpSysSeq;
//		this.cpCode = cpCode;
//		this.cpName = cpName;
//		this.custgrpSysSeq = custgrpSysSeq;
//		this.custgrpName = custgrpName;
//		this.cbtierSysSeq = cbtierSysSeq;
//		this.cbtierName = cbtierName;
//		this.cbtierCode = cbtierCode;
//		this.ucrSysSeq = ucrSysSeq;
//		this.ucrDescr = ucrDescr;
//		this.cptSysSeq = cptSysSeq;
//		this.cptypeName = cptypeName;
//		this.status = status;
//		this.statusDescr = statusDescr;
//		this.swiftCode = swiftCode;
//		this.wwid = wwid;
//		this.ctryRiskType = ctryRiskType;
//		this.subsdryOf = subsdryOf;
//		this.branchCode = branchCode;
//		this.branchName = branchName;
//		this.isGntr = isGntr;
//		this.isInsurer = isInsurer;
//		this.isUndrWrter = isUndrWrter;
//		this.isLmtMutlp = isLmtMutlp;
//		this.ucrbRewDte = ucrbRewDte;
//		this.cityName = cityName;
//		this.cbtype = cbtype;
//		this.cpActAs = cpActAs;
//		this.eqtyPrcnt = eqtyPrcnt;
//		this.cuCode = cuCode;
//		this.cuName = cuName;
//		this.isDistReq= isDistReq;
//	}

	
	public CounterPartyLookupDto(Long sysSeq, String cbcode, String cbname, Long ctrySysSeq, String ctryCode,
			String ctryName, Long status, String statusDescr, String swiftCode, String wwid) {
		
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.swiftCode = swiftCode;
		this.wwid = wwid;

	}
	
	public CounterPartyLookupDto(Long sysSeq, String cbcode, String cbname, Long ctrySysSeq, String ctryCode,
			String ctryName, Long cpSysSeq, String cpCode, String cpName, Long custgrpSysSeq, String custgrpName,
			Long cbtierSysSeq, String cbtierName, String cbtierCode, Long ucrSysSeq, String ucrDescr, Long cptSysSeq,
			String cptypeName, Long status, String statusDescr, String swiftCode, String wwid, String ctryRiskType,
			String subsdryOf, String branchCode, String branchName, Byte isGntr, Byte isInsurer, Byte isUndrWrter,
			Long isLmtMutlp, Date ucrbRewDte, String cityName, String cbtype, Integer cpActAs, BigDecimal eqtyPrcnt,
			String cuCode, String cuName, Long isDistReq) {
		super();
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.custgrpSysSeq = custgrpSysSeq;
		this.custgrpName = custgrpName;
		this.cbtierSysSeq = cbtierSysSeq;
		this.cbtierName = cbtierName;
		this.cbtierCode = cbtierCode;
		this.ucrSysSeq = ucrSysSeq;
		this.ucrDescr = ucrDescr;
		this.cptSysSeq = cptSysSeq;
		this.cptypeName = cptypeName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.swiftCode = swiftCode;
		this.wwid = wwid;
		this.ctryRiskType = ctryRiskType;
		this.subsdryOf = subsdryOf;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.isGntr = isGntr;
		this.isInsurer = isInsurer;
		this.isUndrWrter = isUndrWrter;
		this.isLmtMutlp = isLmtMutlp;
		this.ucrbRewDte = ucrbRewDte;
		this.cityName = cityName;
		this.cbtype = cbtype;
		this.cpActAs = cpActAs;
		this.eqtyPrcnt = eqtyPrcnt;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.isDistReq = isDistReq;
	}

	
	

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCbcode() {
		return cbcode;
	}

	public void setCbcode(String cbcode) {
		this.cbcode = cbcode;
	}

	public String getCbname() {
		return cbname;
	}

	public void setCbname(String cbname) {
		this.cbname = cbname;
	}

	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public String getCtryCode() {
		return ctryCode;
	}

	public void setCtryCode(String ctryCode) {
		this.ctryCode = ctryCode;
	}

	public String getCtryName() {
		return ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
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

	public Long getCustgrpSysSeq() {
		return custgrpSysSeq;
	}

	public void setCustgrpSysSeq(Long custgrpSysSeq) {
		this.custgrpSysSeq = custgrpSysSeq;
	}

	public String getCustgrpName() {
		return custgrpName;
	}

	public void setCustgrpName(String custgrpName) {
		this.custgrpName = custgrpName;
	}

	public Long getCbtierSysSeq() {
		return cbtierSysSeq;
	}

	public void setCbtierSysSeq(Long cbtierSysSeq) {
		this.cbtierSysSeq = cbtierSysSeq;
	}

	public String getCbtierName() {
		return cbtierName;
	}

	public void setCbtierName(String cbtierName) {
		this.cbtierName = cbtierName;
	}

	public String getCbtierCode() {
		return cbtierCode;
	}

	public void setCbtierCode(String cbtierCode) {
		this.cbtierCode = cbtierCode;
	}

	public Long getUcrSysSeq() {
		return ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	public String getUcrDescr() {
		return ucrDescr;
	}

	public void setUcrDescr(String ucrDescr) {
		this.ucrDescr = ucrDescr;
	}

	public Long getCptSysSeq() {
		return cptSysSeq;
	}

	public void setCptSysSeq(Long cptSysSeq) {
		this.cptSysSeq = cptSysSeq;
	}

	public String getCptypeName() {
		return cptypeName;
	}

	public void setCptypeName(String cptypeName) {
		this.cptypeName = cptypeName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public String getSwiftCode() {
		return swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	public String getWwid() {
		return wwid;
	}

	public void setWwid(String wwid) {
		this.wwid = wwid;
	}

	public String getCtryRiskType() {
		return ctryRiskType;
	}

	public void setCtryRiskType(String ctryRiskType) {
		this.ctryRiskType = ctryRiskType;
	}

	public String getSubsdryOf() {
		return subsdryOf;
	}

	public void setSubsdryOf(String subsdryOf) {
		this.subsdryOf = subsdryOf;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Byte getIsGntr() {
		return isGntr;
	}

	public void setIsGntr(Byte isGntr) {
		this.isGntr = isGntr;
	}

	public Byte getIsInsurer() {
		return isInsurer;
	}

	public void setIsInsurer(Byte isInsurer) {
		this.isInsurer = isInsurer;
	}

	public Byte getIsUndrWrter() {
		return isUndrWrter;
	}

	public void setIsUndrWrter(Byte isUndrWrter) {
		this.isUndrWrter = isUndrWrter;
	}

	public Long getIsLmtMutlp() {
		return isLmtMutlp;
	}

	public void setIsLmtMutlp(Long isLmtMutlp) {
		this.isLmtMutlp = isLmtMutlp;
	}

	public Date getUcrbRewDte() {
		return ucrbRewDte;
	}

	public void setUcrbRewDte(Date ucrbRewDte) {
		this.ucrbRewDte = ucrbRewDte;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getCbtype() {
		return cbtype;
	}

	public void setCbtype(String cbtype) {
		this.cbtype = cbtype;
	}

	public Integer getCpActAs() {
		return cpActAs;
	}

	public void setCpActAs(Integer cpActAs) {
		this.cpActAs = cpActAs;
	}

	public BigDecimal getEqtyPrcnt() {
		return eqtyPrcnt;
	}

	public void setEqtyPrcnt(BigDecimal eqtyPrcnt) {
		this.eqtyPrcnt = eqtyPrcnt;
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

	public Long getIsDistReq() {
		return isDistReq;
	}

	public void setIsDistReq(Long isDistReq) {
		this.isDistReq = isDistReq;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((branchCode == null) ? 0 : branchCode.hashCode());
		result = prime * result + ((branchName == null) ? 0 : branchName.hashCode());
		result = prime * result + ((cbcode == null) ? 0 : cbcode.hashCode());
		result = prime * result + ((cbname == null) ? 0 : cbname.hashCode());
		result = prime * result + ((cbtierCode == null) ? 0 : cbtierCode.hashCode());
		result = prime * result + ((cbtierName == null) ? 0 : cbtierName.hashCode());
		result = prime * result + ((cbtierSysSeq == null) ? 0 : cbtierSysSeq.hashCode());
		result = prime * result + ((cbtype == null) ? 0 : cbtype.hashCode());
		result = prime * result + ((cityName == null) ? 0 : cityName.hashCode());
		result = prime * result + ((cpActAs == null) ? 0 : cpActAs.hashCode());
		result = prime * result + ((cpCode == null) ? 0 : cpCode.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((cptSysSeq == null) ? 0 : cptSysSeq.hashCode());
		result = prime * result + ((cptypeName == null) ? 0 : cptypeName.hashCode());
		result = prime * result + ((ctryCode == null) ? 0 : ctryCode.hashCode());
		result = prime * result + ((ctryName == null) ? 0 : ctryName.hashCode());
		result = prime * result + ((ctryRiskType == null) ? 0 : ctryRiskType.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((cuCode == null) ? 0 : cuCode.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + ((custgrpName == null) ? 0 : custgrpName.hashCode());
		result = prime * result + ((custgrpSysSeq == null) ? 0 : custgrpSysSeq.hashCode());
		result = prime * result + ((eqtyPrcnt == null) ? 0 : eqtyPrcnt.hashCode());
		result = prime * result + ((isDistReq == null) ? 0 : isDistReq.hashCode());
		result = prime * result + ((isGntr == null) ? 0 : isGntr.hashCode());
		result = prime * result + ((isInsurer == null) ? 0 : isInsurer.hashCode());
		result = prime * result + ((isLmtMutlp == null) ? 0 : isLmtMutlp.hashCode());
		result = prime * result + ((isUndrWrter == null) ? 0 : isUndrWrter.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + ((subsdryOf == null) ? 0 : subsdryOf.hashCode());
		result = prime * result + ((swiftCode == null) ? 0 : swiftCode.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + ((ucrDescr == null) ? 0 : ucrDescr.hashCode());
		result = prime * result + ((ucrSysSeq == null) ? 0 : ucrSysSeq.hashCode());
		result = prime * result + ((ucrbRewDte == null) ? 0 : ucrbRewDte.hashCode());
		result = prime * result + ((wwid == null) ? 0 : wwid.hashCode());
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
		CounterPartyLookupDto other = (CounterPartyLookupDto) obj;
		if (branchCode == null) {
			if (other.branchCode != null)
				return false;
		} else if (!branchCode.equals(other.branchCode))
			return false;
		if (branchName == null) {
			if (other.branchName != null)
				return false;
		} else if (!branchName.equals(other.branchName))
			return false;
		if (cbcode == null) {
			if (other.cbcode != null)
				return false;
		} else if (!cbcode.equals(other.cbcode))
			return false;
		if (cbname == null) {
			if (other.cbname != null)
				return false;
		} else if (!cbname.equals(other.cbname))
			return false;
		if (cbtierCode == null) {
			if (other.cbtierCode != null)
				return false;
		} else if (!cbtierCode.equals(other.cbtierCode))
			return false;
		if (cbtierName == null) {
			if (other.cbtierName != null)
				return false;
		} else if (!cbtierName.equals(other.cbtierName))
			return false;
		if (cbtierSysSeq == null) {
			if (other.cbtierSysSeq != null)
				return false;
		} else if (!cbtierSysSeq.equals(other.cbtierSysSeq))
			return false;
		if (cbtype == null) {
			if (other.cbtype != null)
				return false;
		} else if (!cbtype.equals(other.cbtype))
			return false;
		if (cityName == null) {
			if (other.cityName != null)
				return false;
		} else if (!cityName.equals(other.cityName))
			return false;
		if (cpActAs == null) {
			if (other.cpActAs != null)
				return false;
		} else if (!cpActAs.equals(other.cpActAs))
			return false;
		if (cpCode == null) {
			if (other.cpCode != null)
				return false;
		} else if (!cpCode.equals(other.cpCode))
			return false;
		if (cpName == null) {
			if (other.cpName != null)
				return false;
		} else if (!cpName.equals(other.cpName))
			return false;
		if (cpSysSeq == null) {
			if (other.cpSysSeq != null)
				return false;
		} else if (!cpSysSeq.equals(other.cpSysSeq))
			return false;
		if (cptSysSeq == null) {
			if (other.cptSysSeq != null)
				return false;
		} else if (!cptSysSeq.equals(other.cptSysSeq))
			return false;
		if (cptypeName == null) {
			if (other.cptypeName != null)
				return false;
		} else if (!cptypeName.equals(other.cptypeName))
			return false;
		if (ctryCode == null) {
			if (other.ctryCode != null)
				return false;
		} else if (!ctryCode.equals(other.ctryCode))
			return false;
		if (ctryName == null) {
			if (other.ctryName != null)
				return false;
		} else if (!ctryName.equals(other.ctryName))
			return false;
		if (ctryRiskType == null) {
			if (other.ctryRiskType != null)
				return false;
		} else if (!ctryRiskType.equals(other.ctryRiskType))
			return false;
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (cuCode == null) {
			if (other.cuCode != null)
				return false;
		} else if (!cuCode.equals(other.cuCode))
			return false;
		if (cuName == null) {
			if (other.cuName != null)
				return false;
		} else if (!cuName.equals(other.cuName))
			return false;
		if (custgrpName == null) {
			if (other.custgrpName != null)
				return false;
		} else if (!custgrpName.equals(other.custgrpName))
			return false;
		if (custgrpSysSeq == null) {
			if (other.custgrpSysSeq != null)
				return false;
		} else if (!custgrpSysSeq.equals(other.custgrpSysSeq))
			return false;
		if (eqtyPrcnt == null) {
			if (other.eqtyPrcnt != null)
				return false;
		} else if (!eqtyPrcnt.equals(other.eqtyPrcnt))
			return false;
		if (isDistReq == null) {
			if (other.isDistReq != null)
				return false;
		} else if (!isDistReq.equals(other.isDistReq))
			return false;
		if (isGntr == null) {
			if (other.isGntr != null)
				return false;
		} else if (!isGntr.equals(other.isGntr))
			return false;
		if (isInsurer == null) {
			if (other.isInsurer != null)
				return false;
		} else if (!isInsurer.equals(other.isInsurer))
			return false;
		if (isLmtMutlp == null) {
			if (other.isLmtMutlp != null)
				return false;
		} else if (!isLmtMutlp.equals(other.isLmtMutlp))
			return false;
		if (isUndrWrter == null) {
			if (other.isUndrWrter != null)
				return false;
		} else if (!isUndrWrter.equals(other.isUndrWrter))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (subsdryOf == null) {
			if (other.subsdryOf != null)
				return false;
		} else if (!subsdryOf.equals(other.subsdryOf))
			return false;
		if (swiftCode == null) {
			if (other.swiftCode != null)
				return false;
		} else if (!swiftCode.equals(other.swiftCode))
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		if (ucrDescr == null) {
			if (other.ucrDescr != null)
				return false;
		} else if (!ucrDescr.equals(other.ucrDescr))
			return false;
		if (ucrSysSeq == null) {
			if (other.ucrSysSeq != null)
				return false;
		} else if (!ucrSysSeq.equals(other.ucrSysSeq))
			return false;
		if (ucrbRewDte == null) {
			if (other.ucrbRewDte != null)
				return false;
		} else if (!ucrbRewDte.equals(other.ucrbRewDte))
			return false;
		if (wwid == null) {
			if (other.wwid != null)
				return false;
		} else if (!wwid.equals(other.wwid))
			return false;
		return true;
	}

	
	
	
		
}