package com.corrtec.corrrisk.globalsearch;

import java.math.BigDecimal;
import java.util.Date;

public class GlobalSearchDto {
	public String cpCode;
	public String dealType;
	public BigDecimal amount;
	public String branchCode;
	public String contrRefNo;
	public String contrRefNoOptions;
	public String sellerRefNo; // where is this in transaction
	public String sellerRefNoOptions;
	public String tfsRefNo; 
	public String tfsRefNoOptions;
	public String othRefNo;
	public String othRefNoOptions;
	public String gfid; // where is this in transaction
	public String gfidOptions;
	public String branchName;
	public String branchNameOptions;
	public String cpName;
	public String cpNameOptions;
	public String beneName;
	public String beneNameOptions;
	public BigDecimal dealAmount; // where is this in transaction
	public BigDecimal dealAmount2;
	public String dealAmountOptions;
	public String ccyName;
	public String ccyOptions;
	public String ctryName;
	public String ctryOptions;
	public Boolean dcr;
	public int dcrV;
	public Boolean icr;
	public Boolean ctryBoth;
	public int icrV;
	public Date originalOpeningDate; // where is this in transaction
	public Date originalOpeningDate2;
	public String originalOpeningDateOptions;
	public Date openingDate; // where is this in transaction
	public Date openingDate2;
	public String openingDateOptions;
	public Date matDate;
	public Date matDate2;
	public String matDateOptions;
	public String prodName;
	public String prodOptions;
	public String gdsName;
	public String gdsOptions;
	public Boolean rdoBid;
	public Boolean rdoCredit;
	public Integer Bid;
	public Integer Credit;
	public Boolean applicationBoth;
	public String status;
	public Long ccySysSeq;
	public Long branchSysSeq;
	public Long cpSysSeq;
	public Long ctrySysSeq;
	public Long prodSysSeq;
	public Long gdsSysSeq;
	public Long beneSysSeq;
	public Long usrSysSeq;
	public GlobalSearchDto()
	{
		
	}
	public Integer getBid() {
		return Bid;
	}
	public void setBid(Integer bid) {
		Bid = bid;
	}
	public Integer getCredit() {
		return Credit;
	}
	public void setCredit(Integer credit) {
		Credit = credit;
	}
	public int getDcrV() {
		return dcrV;
	}
	public void setDcrV(int dcrV) {
		this.dcrV = dcrV;
	}
	public int getIcrV() {
		return icrV;
	}
	public void setIcrV(int icrV) {
		this.icrV = icrV;
	}
	public String getCpCode() {
		return cpCode;
	}
	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}
	public String getDealType() {
		return dealType;
	}
	public void setDealType(String dealType) {
		this.dealType = dealType;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getContrRefNo() {
		return contrRefNo;
	}
	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}
	public String getContrRefNoOptions() {
		return contrRefNoOptions;
	}
	public void setContrRefNoOptions(String contrRefNoOptions) {
		this.contrRefNoOptions = contrRefNoOptions;
	}
	public String getSellerRefNo() {
		return sellerRefNo;
	}
	public void setSellerRefNo(String sellerRefNo) {
		this.sellerRefNo = sellerRefNo;
	}
	public String getSellerRefNoOptions() {
		return sellerRefNoOptions;
	}
	public void setSellerRefNoOptions(String sellerRefNoOptions) {
		this.sellerRefNoOptions = sellerRefNoOptions;
	}
	public String getTfsRefNo() {
		return tfsRefNo;
	}
	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}
	public String getTfsRefNoOptions() {
		return tfsRefNoOptions;
	}
	public void setTfsRefNoOptions(String tfsRefNoOptions) {
		this.tfsRefNoOptions = tfsRefNoOptions;
	}
	public String getOthRefNo() {
		return othRefNo;
	}
	public void setOthRefNo(String othRefNo) {
		this.othRefNo = othRefNo;
	}
	public String getOthRefNoOptions() {
		return othRefNoOptions;
	}
	public void setOthRefNoOptions(String othRefNoOptions) {
		this.othRefNoOptions = othRefNoOptions;
	}
	public String getGfid() {
		return gfid;
	}
	public void setGfid(String gfid) {
		this.gfid = gfid;
	}
	public String getGfidOptions() {
		return gfidOptions;
	}
	public void setGfidOptions(String gfidOptions) {
		this.gfidOptions = gfidOptions;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBranchNameOptions() {
		return branchNameOptions;
	}
	public void setBranchNameOptions(String branchNameOptions) {
		this.branchNameOptions = branchNameOptions;
	}
	public String getCpName() {
		return cpName;
	}
	public void setCpName(String cpName) {
		this.cpName = cpName;
	}
	public String getCpNameOptions() {
		return cpNameOptions;
	}
	public void setCpNameOptions(String cpNameOptions) {
		this.cpNameOptions = cpNameOptions;
	}
	public String getBeneName() {
		return beneName;
	}
	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}
	public String getBeneNameOptions() {
		return beneNameOptions;
	}
	public void setBeneNameOptions(String beneNameOptions) {
		this.beneNameOptions = beneNameOptions;
	}
	public BigDecimal getDealAmount() {
		return dealAmount;
	}
	public void setDealAmount(BigDecimal dealAmount) {
		this.dealAmount = dealAmount;
	}
	public BigDecimal getDealAmount2() {
		return dealAmount2;
	}
	public void setDealAmount2(BigDecimal dealAmount2) {
		this.dealAmount2 = dealAmount2;
	}
	public String getDealAmountOptions() {
		return dealAmountOptions;
	}
	public void setDealAmountOptions(String dealAmountOptions) {
		this.dealAmountOptions = dealAmountOptions;
	}
	public String getCcyName() {
		return ccyName;
	}
	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}
	public String getCcyOptions() {
		return ccyOptions;
	}
	public void setCcyOptions(String ccyOptions) {
		this.ccyOptions = ccyOptions;
	}
	public String getCtryName() {
		return ctryName;
	}
	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}
	public String getCtryOptions() {
		return ctryOptions;
	}
	public void setCtryOptions(String ctryOptions) {
		this.ctryOptions = ctryOptions;
	}
	public Boolean getDcr() {
		return dcr;
	}
	public void setDcr(Boolean dcr) {
		this.dcr = dcr;
	}
	public Boolean getIcr() {
		return icr;
	}
	public void setIcr(Boolean icr) {
		this.icr = icr;
	}
	public Boolean getCtryBoth() {
		return ctryBoth;
	}
	public void setCtryBoth(Boolean ctryBoth) {
		this.ctryBoth = ctryBoth;
	}
	public Date getOriginalOpeningDate() {
		return originalOpeningDate;
	}
	public void setOriginalOpeningDate(Date originalOpeningDate) {
		this.originalOpeningDate = originalOpeningDate;
	}
	public Date getOriginalOpeningDate2() {
		return originalOpeningDate2;
	}
	public void setOriginalOpeningDate2(Date originalOpeningDate2) {
		this.originalOpeningDate2 = originalOpeningDate2;
	}
	public String getOriginalOpeningDateOptions() {
		return originalOpeningDateOptions;
	}
	public void setOriginalOpeningDateOptions(String originalOpeningDateOptions) {
		this.originalOpeningDateOptions = originalOpeningDateOptions;
	}
	public Date getOpeningDate() {
		return openingDate;
	}
	public void setOpeningDate(Date openingDate) {
		this.openingDate = openingDate;
	}
	public Date getOpeningDate2() {
		return openingDate2;
	}
	public void setOpeningDate2(Date openingDate2) {
		this.openingDate2 = openingDate2;
	}
	public String getOpeningDateOptions() {
		return openingDateOptions;
	}
	public void setOpeningDateOptions(String openingDateOptions) {
		this.openingDateOptions = openingDateOptions;
	}
	public Date getMatDate() {
		return matDate;
	}
	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}
	public Date getMatDate2() {
		return matDate2;
	}
	public void setMatDate2(Date matDate2) {
		this.matDate2 = matDate2;
	}
	public String getMatDateOptions() {
		return matDateOptions;
	}
	public void setMatDateOptions(String matDateOptions) {
		this.matDateOptions = matDateOptions;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public String getProdOptions() {
		return prodOptions;
	}
	public void setProdOptions(String prodOptions) {
		this.prodOptions = prodOptions;
	}
	public String getGdsName() {
		return gdsName;
	}
	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}
	public String getGdsOptions() {
		return gdsOptions;
	}
	public void setGdsOptions(String gdsOptions) {
		this.gdsOptions = gdsOptions;
	}
	public Boolean getRdoBid() {
		return rdoBid;
	}
	public void setRdoBid(Boolean rdoBid) {
		this.rdoBid = rdoBid;
	}
	public Boolean getRdoCredit() {
		return rdoCredit;
	}
	public void setRdoCredit(Boolean rdoCredit) {
		this.rdoCredit = rdoCredit;
	}
	public Boolean getApplicationBoth() {
		return applicationBoth;
	}
	public void setApplicationBoth(Boolean applicationBoth) {
		this.applicationBoth = applicationBoth;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getCcySysSeq() {
		return ccySysSeq;
	}
	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}
	public Long getBranchSysSeq() {
		return branchSysSeq;
	}
	public void setBranchSysSeq(Long branchSysSeq) {
		this.branchSysSeq = branchSysSeq;
	}
	public Long getCpSysSeq() {
		return cpSysSeq;
	}
	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}
	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}
	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}
	public Long getProdSysSeq() {
		return prodSysSeq;
	}
	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}
	public Long getGdsSysSeq() {
		return gdsSysSeq;
	}
	public void setGdsSysSeq(Long gdsSysSeq) {
		this.gdsSysSeq = gdsSysSeq;
	}
	public Long getBeneSysSeq() {
		return beneSysSeq;
	}
	public void setBeneSysSeq(Long beneSysSeq) {
		this.beneSysSeq = beneSysSeq;
	}
	public Long getUsrSysSeq() {
		return usrSysSeq;
	}
	public void setUsrSysSeq(Long usrSysSeq) {
		this.usrSysSeq = usrSysSeq;
	}
	
	
	
}

