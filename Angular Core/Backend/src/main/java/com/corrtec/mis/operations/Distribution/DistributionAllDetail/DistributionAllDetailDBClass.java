package com.corrtec.mis.operations.Distribution.DistributionAllDetail;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.stereotype.Component;

public class DistributionAllDetailDBClass {
	
	public String distType;
	
//	public String dstrType;
	
	public long dstrSysRefNo;
	
	public String dstrStatus;
	
	public long dstrAmndCount;
	
	public long dstrHstry;						//TODO

	public String dstrRefNo;
	
	public String dstrCbCode;
	
	public String dstrCbName;
	
    public BigDecimal distPcnt;

	public String dstrCbType;

	public String dstrCustCode;
	
	public String dstrCustName;
	
	public String dstrPrntOffcCode;
	
	public String dstrPrntOffcName;
	
	public String dstrDrctCtryRisk;
	
	public String dstrInDrctCtryRisk;
	
	public String prntDlType;
	
	public String txStatus;
	
	public String txCbType;
	
	public String txCustCode;

	public String txCustName;
	
	public String txBkngBrnchName;

	public String txCbCode;
	
	public String txCbName;
	
	public String txPrntOffcCode;
	
	public String txPrntOffcName;

	public String txCntrRefNo;
	
	public String txTfsLcRefNo;
	
	public String txOthrExtRefNo;
	
    public BigDecimal txMaxTransAmtDeal;
    
    public BigDecimal txMaxTransAmtCcVal;
    
    public BigDecimal txBalAmtDeal;
    
    public BigDecimal txBalAmtDealCcVal;
    
    public Date txOrgExpDate;
    
    public Date txExpDate;
    
    public Date txMatDate;
    
  
    
    public String txDrctCtryRisk;
	
	public String txInDrctCtryRisk;
    
	public String txPrdctName;
	
	public String txSctrName;

	public String dstrlctnCity;						//TODO
	
	public Date dstrOrgExpDate;	
    
    public Date dstrExpDate;
    
    public Date dstrMatDate;
    
	public String dstrRskCover;

	public long dstrDistAs;

    public BigDecimal dstrTotlDistPcnt;
    
    public String dstrCcy;
    
    public BigDecimal dstrAmtDistCcy;
    
    public BigDecimal dstrAmtDistCcValue;
    
    public BigDecimal dstrBalAmtDeal;
    
    public BigDecimal dstrBalAmtDealCcVal;
    
    public BigDecimal dstrFeeBppa;						//TODO
    
    public BigDecimal dstrFeeAmtDistCcy;
    
    public BigDecimal dstrFeeAmtDistCcVal;
    
    public BigDecimal dstrSkmAmtDistCcy;
    
    public BigDecimal dstrSkmAmtDistCcVal;
    
    public BigDecimal dstrCustExpAmtDistCcy;						//TODO
//    
    public BigDecimal dstrCustExpAmtDistCcVal;						//TODO
    
    public BigDecimal dstrPrntOffcExpAmtDistCcy;						//TODO
//    
    public BigDecimal dstrPrntOffcExpAmtDistCcVal;						//TODO
    
    public BigDecimal dstrDrctCtryExpAmtDistCcy;						//TODO
//
    public BigDecimal dstrDrctCtryExpAmtDistCcVal;						//TODO
//
    public BigDecimal dstrInDrctCtryExpAmtDistCcy;						//TODO
//    
    public BigDecimal dstrInDrctCtryExpAmtDistCcVal;						//TODO
    
	public String dstrFrstAprvd;

    public Date dstrFrstAprvdDate;

    public String dstrScndAprvd;

    public Date dstrScndAprvdDate;
    
    

	public DistributionAllDetailDBClass() {
		// TODO Auto-generated constructor stub
	}

	public DistributionAllDetailDBClass(Date testDate) {
		
	}

	



	public DistributionAllDetailDBClass(String distType, long dstrSysRefNo, String dstrStatus, long dstrAmndCount,
			long dstrHstry, String dstrRefNo, String dstrCbCode, String dstrCbName, BigDecimal distPcnt,
			String dstrCbType, String dstrCustCode, String dstrCustName, String dstrPrntOffcCode,
			String dstrPrntOffcName, String dstrDrctCtryRisk, String dstrInDrctCtryRisk, String prntDlType,
			String txStatus, String txCbType, String txCustCode, String txCustName, String txBkngBrnchName,
			String txCbCode, String txCbName, String txPrntOffcCode, String txPrntOffcName, String txCntrRefNo,
			String txTfsLcRefNo, String txOthrExtRefNo, BigDecimal txMaxTransAmtDeal, BigDecimal txMaxTransAmtCcVal,
			BigDecimal txBalAmtDeal, BigDecimal txBalAmtDealCcVal, Date txOrgExpDate, Date txExpDate, Date txMatDate,
			String txDrctCtryRisk, String txInDrctCtryRisk, String txPrdctName, String txSctrName, String dstrlctnCity,
			Date dstrOrgExpDate, Date dstrExpDate, Date dstrMatDate, String dstrRskCover, long dstrDistAs,
			BigDecimal dstrTotlDistPcnt, String dstrCcy, BigDecimal dstrAmtDistCcy, BigDecimal dstrAmtDistCcValue,
			BigDecimal dstrBalAmtDeal, BigDecimal dstrBalAmtDealCcVal, BigDecimal dstrFeeBppa,
			BigDecimal dstrFeeAmtDistCcy, BigDecimal dstrFeeAmtDistCcVal, BigDecimal dstrSkmAmtDistCcy,
			BigDecimal dstrSkmAmtDistCcVal, BigDecimal dstrCustExpAmtDistCcy, BigDecimal dstrCustExpAmtDistCcVal,
			BigDecimal dstrPrntOffcExpAmtDistCcy, BigDecimal dstrPrntOffcExpAmtDistCcVal,
			BigDecimal dstrDrctCtryExpAmtDistCcy, BigDecimal dstrDrctCtryExpAmtDistCcVal,
			BigDecimal dstrInDrctCtryExpAmtDistCcy, BigDecimal dstrInDrctCtryExpAmtDistCcVal, String dstrFrstAprvd,
			Date dstrFrstAprvdDate, String dstrScndAprvd, Date dstrScndAprvdDate) {
		super();
		this.distType = distType;
		this.dstrSysRefNo = dstrSysRefNo;
		this.dstrStatus = dstrStatus;
		this.dstrAmndCount = dstrAmndCount;
		this.dstrHstry = dstrHstry;
		this.dstrRefNo = dstrRefNo;
		this.dstrCbCode = dstrCbCode;
		this.dstrCbName = dstrCbName;
		this.distPcnt = distPcnt;
		this.dstrCbType = dstrCbType;
		this.dstrCustCode = dstrCustCode;
		this.dstrCustName = dstrCustName;
		this.dstrPrntOffcCode = dstrPrntOffcCode;
		this.dstrPrntOffcName = dstrPrntOffcName;
		this.dstrDrctCtryRisk = dstrDrctCtryRisk;
		this.dstrInDrctCtryRisk = dstrInDrctCtryRisk;
		this.prntDlType = prntDlType;
		this.txStatus = txStatus;
		this.txCbType = txCbType;
		this.txCustCode = txCustCode;
		this.txCustName = txCustName;
		this.txBkngBrnchName = txBkngBrnchName;
		this.txCbCode = txCbCode;
		this.txCbName = txCbName;
		this.txPrntOffcCode = txPrntOffcCode;
		this.txPrntOffcName = txPrntOffcName;
		this.txCntrRefNo = txCntrRefNo;
		this.txTfsLcRefNo = txTfsLcRefNo;
		this.txOthrExtRefNo = txOthrExtRefNo;
		this.txMaxTransAmtDeal = txMaxTransAmtDeal;
		this.txMaxTransAmtCcVal = txMaxTransAmtCcVal;
		this.txBalAmtDeal = txBalAmtDeal;
		this.txBalAmtDealCcVal = txBalAmtDealCcVal;
		this.txOrgExpDate = txOrgExpDate;
		this.txExpDate = txExpDate;
		this.txMatDate = txMatDate;
		this.txDrctCtryRisk = txDrctCtryRisk;
		this.txInDrctCtryRisk = txInDrctCtryRisk;
		this.txPrdctName = txPrdctName;
		this.txSctrName = txSctrName;
		this.dstrlctnCity = dstrlctnCity;
		this.dstrOrgExpDate = dstrOrgExpDate;
		this.dstrExpDate = dstrExpDate;
		this.dstrMatDate = dstrMatDate;
		this.dstrRskCover = dstrRskCover;
		this.dstrDistAs = dstrDistAs;
		this.dstrTotlDistPcnt = dstrTotlDistPcnt;
		this.dstrCcy = dstrCcy;
		this.dstrAmtDistCcy = dstrAmtDistCcy;
		this.dstrAmtDistCcValue = dstrAmtDistCcValue;
		this.dstrBalAmtDeal = dstrBalAmtDeal;
		this.dstrBalAmtDealCcVal = dstrBalAmtDealCcVal;
		this.dstrFeeBppa = dstrFeeBppa;
		this.dstrFeeAmtDistCcy = dstrFeeAmtDistCcy;
		this.dstrFeeAmtDistCcVal = dstrFeeAmtDistCcVal;
		this.dstrSkmAmtDistCcy = dstrSkmAmtDistCcy;
		this.dstrSkmAmtDistCcVal = dstrSkmAmtDistCcVal;
		this.dstrCustExpAmtDistCcy = dstrCustExpAmtDistCcy;
		this.dstrCustExpAmtDistCcVal = dstrCustExpAmtDistCcVal;
		this.dstrPrntOffcExpAmtDistCcy = dstrPrntOffcExpAmtDistCcy;
		this.dstrPrntOffcExpAmtDistCcVal = dstrPrntOffcExpAmtDistCcVal;
		this.dstrDrctCtryExpAmtDistCcy = dstrDrctCtryExpAmtDistCcy;
		this.dstrDrctCtryExpAmtDistCcVal = dstrDrctCtryExpAmtDistCcVal;
		this.dstrInDrctCtryExpAmtDistCcy = dstrInDrctCtryExpAmtDistCcy;
		this.dstrInDrctCtryExpAmtDistCcVal = dstrInDrctCtryExpAmtDistCcVal;
		this.dstrFrstAprvd = dstrFrstAprvd;
		this.dstrFrstAprvdDate = dstrFrstAprvdDate;
		this.dstrScndAprvd = dstrScndAprvd;
		this.dstrScndAprvdDate = dstrScndAprvdDate;
	}

	public String getDistType() {
		return distType;
	}



	public void setDistType(String distType) {
		this.distType = distType;
	}



	public long getDstrSysRefNo() {
		return dstrSysRefNo;
	}



	public void setDstrSysRefNo(long dstrSysRefNo) {
		this.dstrSysRefNo = dstrSysRefNo;
	}



	public String getDstrStatus() {
		return dstrStatus;
	}



	public void setDstrStatus(String dstrStatus) {
		this.dstrStatus = dstrStatus;
	}



	public long getDstrAmndCount() {
		return dstrAmndCount;
	}



	public void setDstrAmndCount(long dstrAmndCount) {
		this.dstrAmndCount = dstrAmndCount;
	}



	public String getDstrRefNo() {
		return dstrRefNo;
	}



	public void setDstrRefNo(String dstrRefNo) {
		this.dstrRefNo = dstrRefNo;
	}



	public String getDstrCbCode() {
		return dstrCbCode;
	}



	public void setDstrCbCode(String dstrCbCode) {
		this.dstrCbCode = dstrCbCode;
	}



	public String getDstrCbName() {
		return dstrCbName;
	}



	public void setDstrCbName(String dstrCbName) {
		this.dstrCbName = dstrCbName;
	}



	public BigDecimal getDistPcnt() {
		return distPcnt;
	}



	public void setDistPcnt(BigDecimal distPcnt) {
		this.distPcnt = distPcnt;
	}



	public String getDstrCbType() {
		return dstrCbType;
	}



	public void setDstrCbType(String dstrCbType) {
		this.dstrCbType = dstrCbType;
	}



	public String getDstrCustCode() {
		return dstrCustCode;
	}



	public void setDstrCustCode(String dstrCustCode) {
		this.dstrCustCode = dstrCustCode;
	}



	public String getDstrCustName() {
		return dstrCustName;
	}



	public void setDstrCustName(String dstrCustName) {
		this.dstrCustName = dstrCustName;
	}



	public String getDstrPrntOffcCode() {
		return dstrPrntOffcCode;
	}



	public void setDstrPrntOffcCode(String dstrPrntOffcCode) {
		this.dstrPrntOffcCode = dstrPrntOffcCode;
	}



	public String getDstrPrntOffcName() {
		return dstrPrntOffcName;
	}



	public void setDstrPrntOffcName(String dstrPrntOffcName) {
		this.dstrPrntOffcName = dstrPrntOffcName;
	}



	public String getDstrDrctCtryRisk() {
		return dstrDrctCtryRisk;
	}



	public void setDstrDrctCtryRisk(String dstrDrctCtryRisk) {
		this.dstrDrctCtryRisk = dstrDrctCtryRisk;
	}



	public String getDstrInDrctCtryRisk() {
		return dstrInDrctCtryRisk;
	}



	public void setDstrInDrctCtryRisk(String dstrInDrctCtryRisk) {
		this.dstrInDrctCtryRisk = dstrInDrctCtryRisk;
	}



	public String getPrntDlType() {
		return prntDlType;
	}



	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
	}



	public String getTxStatus() {
		return txStatus;
	}



	public void setTxStatus(String txStatus) {
		this.txStatus = txStatus;
	}



	public String getTxCbType() {
		return txCbType;
	}



	public void setTxCbType(String txCbType) {
		this.txCbType = txCbType;
	}



	public String getTxCustCode() {
		return txCustCode;
	}



	public void setTxCustCode(String txCustCode) {
		this.txCustCode = txCustCode;
	}



	public String getTxCustName() {
		return txCustName;
	}



	public void setTxCustName(String txCustName) {
		this.txCustName = txCustName;
	}



	public String getTxBkngBrnchName() {
		return txBkngBrnchName;
	}



	public void setTxBkngBrnchName(String txBkngBrnchName) {
		this.txBkngBrnchName = txBkngBrnchName;
	}



	public String getTxCbCode() {
		return txCbCode;
	}



	public void setTxCbCode(String txCbCode) {
		this.txCbCode = txCbCode;
	}



	public String getTxCbName() {
		return txCbName;
	}



	public void setTxCbName(String txCbName) {
		this.txCbName = txCbName;
	}



	public String getTxPrntOffcCode() {
		return txPrntOffcCode;
	}



	public void setTxPrntOffcCode(String txPrntOffcCode) {
		this.txPrntOffcCode = txPrntOffcCode;
	}



	public String getTxPrntOffcName() {
		return txPrntOffcName;
	}



	public void setTxPrntOffcName(String txPrntOffcName) {
		this.txPrntOffcName = txPrntOffcName;
	}



	public String getTxCntrRefNo() {
		return txCntrRefNo;
	}



	public void setTxCntrRefNo(String txCntrRefNo) {
		this.txCntrRefNo = txCntrRefNo;
	}



	public String getTxTfsLcRefNo() {
		return txTfsLcRefNo;
	}



	public void setTxTfsLcRefNo(String txTfsLcRefNo) {
		this.txTfsLcRefNo = txTfsLcRefNo;
	}



	public String getTxOthrExtRefNo() {
		return txOthrExtRefNo;
	}



	public void setTxOthrExtRefNo(String txOthrExtRefNo) {
		this.txOthrExtRefNo = txOthrExtRefNo;
	}



	public BigDecimal getTxMaxTransAmtDeal() {
		return txMaxTransAmtDeal;
	}



	public void setTxMaxTransAmtDeal(BigDecimal txMaxTransAmtDeal) {
		this.txMaxTransAmtDeal = txMaxTransAmtDeal;
	}



	public BigDecimal getTxMaxTransAmtCcVal() {
		return txMaxTransAmtCcVal;
	}



	public void setTxMaxTransAmtCcVal(BigDecimal txMaxTransAmtCcVal) {
		this.txMaxTransAmtCcVal = txMaxTransAmtCcVal;
	}



	public BigDecimal getTxBalAmtDeal() {
		return txBalAmtDeal;
	}



	public void setTxBalAmtDeal(BigDecimal txBalAmtDeal) {
		this.txBalAmtDeal = txBalAmtDeal;
	}



	public BigDecimal getTxBalAmtDealCcVal() {
		return txBalAmtDealCcVal;
	}



	public void setTxBalAmtDealCcVal(BigDecimal txBalAmtDealCcVal) {
		this.txBalAmtDealCcVal = txBalAmtDealCcVal;
	}



	public Date getTxOrgExpDate() {
		return txOrgExpDate;
	}



	public void setTxOrgExpDate(Date txOrgExpDate) {
		this.txOrgExpDate = txOrgExpDate;
	}



	public Date getTxExpDate() {
		return txExpDate;
	}



	public void setTxExpDate(Date txExpDate) {
		this.txExpDate = txExpDate;
	}



	public Date getTxMatDate() {
		return txMatDate;
	}



	public void setTxMatDate(Date txMatDate) {
		this.txMatDate = txMatDate;
	}



	public String getTxDrctCtryRisk() {
		return txDrctCtryRisk;
	}



	public void setTxDrctCtryRisk(String txDrctCtryRisk) {
		this.txDrctCtryRisk = txDrctCtryRisk;
	}



	public String getTxInDrctCtryRisk() {
		return txInDrctCtryRisk;
	}



	public void setTxInDrctCtryRisk(String txInDrctCtryRisk) {
		this.txInDrctCtryRisk = txInDrctCtryRisk;
	}



	public String getTxPrdctName() {
		return txPrdctName;
	}



	public void setTxPrdctName(String txPrdctName) {
		this.txPrdctName = txPrdctName;
	}



	public String getTxSctrName() {
		return txSctrName;
	}



	public void setTxSctrName(String txSctrName) {
		this.txSctrName = txSctrName;
	}



	public Date getDstrOrgExpDate() {
		return dstrOrgExpDate;
	}



	public void setDstrOrgExpDate(Date dstrOrgExpDate) {
		this.dstrOrgExpDate = dstrOrgExpDate;
	}



	public Date getDstrExpDate() {
		return dstrExpDate;
	}



	public void setDstrExpDate(Date dstrExpDate) {
		this.dstrExpDate = dstrExpDate;
	}



	public Date getDstrMatDate() {
		return dstrMatDate;
	}



	public void setDstrMatDate(Date dstrMatDate) {
		this.dstrMatDate = dstrMatDate;
	}



	public String getDstrRskCover() {
		return dstrRskCover;
	}



	public void setDstrRskCover(String dstrRskCover) {
		this.dstrRskCover = dstrRskCover;
	}



	public long getDstrDistAs() {
		return dstrDistAs;
	}



	public void setDstrDistAs(long dstrDistAs) {
		this.dstrDistAs = dstrDistAs;
	}



	public BigDecimal getDstrTotlDistPcnt() {
		return dstrTotlDistPcnt;
	}



	public void setDstrTotlDistPcnt(BigDecimal dstrTotlDistPcnt) {
		this.dstrTotlDistPcnt = dstrTotlDistPcnt;
	}



	public String getDstrCcy() {
		return dstrCcy;
	}



	public void setDstrCcy(String dstrCcy) {
		this.dstrCcy = dstrCcy;
	}



	public BigDecimal getDstrAmtDistCcy() {
		return dstrAmtDistCcy;
	}



	public void setDstrAmtDistCcy(BigDecimal dstrAmtDistCcy) {
		this.dstrAmtDistCcy = dstrAmtDistCcy;
	}



	public BigDecimal getDstrAmtDistCcValue() {
		return dstrAmtDistCcValue;
	}



	public void setDstrAmtDistCcValue(BigDecimal dstrAmtDistCcValue) {
		this.dstrAmtDistCcValue = dstrAmtDistCcValue;
	}



	public BigDecimal getDstrBalAmtDeal() {
		return dstrBalAmtDeal;
	}



	public void setDstrBalAmtDeal(BigDecimal dstrBalAmtDeal) {
		this.dstrBalAmtDeal = dstrBalAmtDeal;
	}



	public BigDecimal getDstrBalAmtDealCcVal() {
		return dstrBalAmtDealCcVal;
	}



	public void setDstrBalAmtDealCcVal(BigDecimal dstrBalAmtDealCcVal) {
		this.dstrBalAmtDealCcVal = dstrBalAmtDealCcVal;
	}



	public BigDecimal getDstrFeeAmtDistCcy() {
		return dstrFeeAmtDistCcy;
	}



	public void setDstrFeeAmtDistCcy(BigDecimal dstrFeeAmtDistCcy) {
		this.dstrFeeAmtDistCcy = dstrFeeAmtDistCcy;
	}



	public BigDecimal getDstrFeeAmtDistCcVal() {
		return dstrFeeAmtDistCcVal;
	}



	public void setDstrFeeAmtDistCcVal(BigDecimal dstrFeeAmtDistCcVal) {
		this.dstrFeeAmtDistCcVal = dstrFeeAmtDistCcVal;
	}



	public BigDecimal getDstrSkmAmtDistCcy() {
		return dstrSkmAmtDistCcy;
	}



	public void setDstrSkmAmtDistCcy(BigDecimal dstrSkmAmtDistCcy) {
		this.dstrSkmAmtDistCcy = dstrSkmAmtDistCcy;
	}



	public BigDecimal getDstrSkmAmtDistCcVal() {
		return dstrSkmAmtDistCcVal;
	}



	public void setDstrSkmAmtDistCcVal(BigDecimal dstrSkmAmtDistCcVal) {
		this.dstrSkmAmtDistCcVal = dstrSkmAmtDistCcVal;
	}



	public String getDstrFrstAprvd() {
		return dstrFrstAprvd;
	}



	public void setDstrFrstAprvd(String dstrFrstAprvd) {
		this.dstrFrstAprvd = dstrFrstAprvd;
	}



	public Date getDstrFrstAprvdDate() {
		return dstrFrstAprvdDate;
	}



	public void setDstrFrstAprvdDate(Date dstrFrstAprvdDate) {
		this.dstrFrstAprvdDate = dstrFrstAprvdDate;
	}



	public String getDstrScndAprvd() {
		return dstrScndAprvd;
	}



	public void setDstrScndAprvd(String dstrScndAprvd) {
		this.dstrScndAprvd = dstrScndAprvd;
	}



	public Date getDstrScndAprvdDate() {
		return dstrScndAprvdDate;
	}



	public void setDstrScndAprvdDate(Date dstrScndAprvdDate) {
		this.dstrScndAprvdDate = dstrScndAprvdDate;
	}



	public long getDstrHstry() {
		return dstrHstry;
	}



	public void setDstrHstry(long dstrHstry) {
		this.dstrHstry = dstrHstry;
	}

	public String getDstrlctnCity() {
		return dstrlctnCity;
	}

	public void setDstrlctnCity(String dstrlctnCity) {
		this.dstrlctnCity = dstrlctnCity;
	}

	public BigDecimal getDstrFeeBppa() {
		return dstrFeeBppa;
	}

	public void setDstrFeeBppa(BigDecimal dstrFeeBppa) {
		this.dstrFeeBppa = dstrFeeBppa;
	}

	public BigDecimal getDstrCustExpAmtDistCcy() {
		return dstrCustExpAmtDistCcy;
	}

	public void setDstrCustExpAmtDistCcy(BigDecimal dstrCustExpAmtDistCcy) {
		this.dstrCustExpAmtDistCcy = dstrCustExpAmtDistCcy;
	}

	public BigDecimal getDstrCustExpAmtDistCcVal() {
		return dstrCustExpAmtDistCcVal;
	}

	public void setDstrCustExpAmtDistCcVal(BigDecimal dstrCustExpAmtDistCcVal) {
		this.dstrCustExpAmtDistCcVal = dstrCustExpAmtDistCcVal;
	}

	public BigDecimal getDstrPrntOffcExpAmtDistCcy() {
		return dstrPrntOffcExpAmtDistCcy;
	}

	public void setDstrPrntOffcExpAmtDistCcy(BigDecimal dstrPrntOffcExpAmtDistCcy) {
		this.dstrPrntOffcExpAmtDistCcy = dstrPrntOffcExpAmtDistCcy;
	}

	public BigDecimal getDstrPrntOffcExpAmtDistCcVal() {
		return dstrPrntOffcExpAmtDistCcVal;
	}

	public void setDstrPrntOffcExpAmtDistCcVal(BigDecimal dstrPrntOffcExpAmtDistCcVal) {
		this.dstrPrntOffcExpAmtDistCcVal = dstrPrntOffcExpAmtDistCcVal;
	}

	public BigDecimal getDstrDrctCtryExpAmtDistCcy() {
		return dstrDrctCtryExpAmtDistCcy;
	}

	public void setDstrDrctCtryExpAmtDistCcy(BigDecimal dstrDrctCtryExpAmtDistCcy) {
		this.dstrDrctCtryExpAmtDistCcy = dstrDrctCtryExpAmtDistCcy;
	}

	public BigDecimal getDstrDrctCtryExpAmtDistCcVal() {
		return dstrDrctCtryExpAmtDistCcVal;
	}

	public void setDstrDrctCtryExpAmtDistCcVal(BigDecimal dstrDrctCtryExpAmtDistCcVal) {
		this.dstrDrctCtryExpAmtDistCcVal = dstrDrctCtryExpAmtDistCcVal;
	}

	public BigDecimal getDstrInDrctCtryExpAmtDistCcy() {
		return dstrInDrctCtryExpAmtDistCcy;
	}

	public void setDstrInDrctCtryExpAmtDistCcy(BigDecimal dstrInDrctCtryExpAmtDistCcy) {
		this.dstrInDrctCtryExpAmtDistCcy = dstrInDrctCtryExpAmtDistCcy;
	}

	public BigDecimal getDstrInDrctCtryExpAmtDistCcVal() {
		return dstrInDrctCtryExpAmtDistCcVal;
	}

	public void setDstrInDrctCtryExpAmtDistCcVal(BigDecimal dstrInDrctCtryExpAmtDistCcVal) {
		this.dstrInDrctCtryExpAmtDistCcVal = dstrInDrctCtryExpAmtDistCcVal;
	}
	




}
