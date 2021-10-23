package com.corrtec.corrrisk.distribution;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;



public class DistributionOptimizedDetailDto {
	
	
	private long sysSeq;
	private String distRefNo;

	//Join
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private Long trxAmdSysSeq;
	private Long trxPbAmdSysSeq;
	private int distType;
	private String prntDlType;
	private Integer isReserveReq;
	private int status;
	private Long secStatus;
	private Long lstActnStatus;
	private long leSysSeq;
	private int versionNo;
	private Long bidTrxDistSysSeq;
	private BigDecimal amount;
	private BigDecimal amountCv;
	private BigDecimal balAmount;
	private BigDecimal balAmountCv;
	private Integer isResrvLmt;
	private Long reqstSysSeq;
	private Date origStDate;
	private Date stDate;
	private Date matDate;
	private long ccySysSeq;
	private BigDecimal ccyRate;
	private Integer isBidDeal;
	private Integer isDetached;
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;
	private BigDecimal bidDetchAmount;
	private BigDecimal bidDetchAmountCv;




	
	public Integer getIsResrvLmt() {
		return isResrvLmt;
	}
	public void setIsResrvLmt(Integer isResrvLmt) {
		this.isResrvLmt = isResrvLmt;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	
	public String getDistRefNo() {
		return distRefNo;
	}
	public void setDistRefNo(String distRefNo) {
		this.distRefNo = distRefNo;
	}
	public Long getTrxSysSeq() {
		return trxSysSeq;
	}
	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}
	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}
	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}
	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}
	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}
	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}
	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}
	public int getDistType() {
		return distType;
	}
	public void setDistType(int distType) {
		this.distType = distType;
	}
	public String getPrntDlType() {
		return prntDlType;
	}
	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
	}
	public Integer getIsReserveReq() {
		return isReserveReq;
	}
	public void setIsReserveReq(Integer isReserveReq) {
		this.isReserveReq = isReserveReq;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Long getSecStatus() {
		return secStatus;
	}
	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}
	public Long getLstActnStatus() {
		return lstActnStatus;
	}
	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}
	public long getLeSysSeq() {
		return leSysSeq;
	}
	public void setLeSysSeq(long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	public Long getBidTrxDistSysSeq() {
		return bidTrxDistSysSeq;
	}
	public void setBidTrxDistSysSeq(Long bidTrxDistSysSeq) {
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getAmountCv() {
		return amountCv;
	}
	public void setAmountCv(BigDecimal amountCv) {
		this.amountCv = amountCv;
	}
	public BigDecimal getBalAmount() {
		return balAmount;
	}
	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}
	public BigDecimal getBalAmountCv() {
		return balAmountCv;
	}
	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}

	public Long getReqstSysSeq() {
		return reqstSysSeq;
	}
	public void setReqstSysSeq(Long reqstSysSeq) {
		this.reqstSysSeq = reqstSysSeq;
	}
	

	public Date getOrigStDate() {
		return origStDate;
	}
	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}
	public Date getStDate() {
		return stDate;
	}
	public void setStDate(Date stDate) {
		this.stDate = stDate;
	}
	public Date getMatDate() {
		return matDate;
	}
	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}
	public long getCcySysSeq() {
		return ccySysSeq;
	}
	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}
	public BigDecimal getCcyRate() {
		return ccyRate;
	}
	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}
	
	
	
	public Integer getIsBidDeal() {
		return isBidDeal;
	}
	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}
	public Integer getIsDetached() {
		return isDetached;
	}
	public void setIsDetached(Integer isDetached) {
		this.isDetached = isDetached;
	}
	
	
	
	public BigDecimal getBidInprocessAmount() {
		return bidInprocessAmount;
	}
	public void setBidInprocessAmount(BigDecimal bidInprocessAmount) {
		this.bidInprocessAmount = bidInprocessAmount;
	}
	public BigDecimal getBidInprocessAmountCv() {
		return bidInprocessAmountCv;
	}
	public void setBidInprocessAmountCv(BigDecimal bidInprocessAmountCv) {
		this.bidInprocessAmountCv = bidInprocessAmountCv;
	}
	
	
	
	public BigDecimal getBidDetchAmount() {
		return bidDetchAmount;
	}
	public void setBidDetchAmount(BigDecimal bidDetchAmount) {
		this.bidDetchAmount = bidDetchAmount;
	}
	public BigDecimal getBidDetchAmountCv() {
		return bidDetchAmountCv;
	}
	public void setBidDetchAmountCv(BigDecimal bidDetchAmountCv) {
		this.bidDetchAmountCv = bidDetchAmountCv;
	}
	public DistributionOptimizedDetailDto()
	{}
	
	
	public Long  getPrntDealSysSeq()
	{
		if (ConstDealType.getDealTypeLongConst(this.getPrntDlType()) == ConstDealType.PB || ConstDealType.getDealTypeLongConst(this.getPrntDlType()) == ConstDealType.PBA )
		{
			 return this.getTrxPbSysSeq();
		}
		System.out.println("SHD_A: TrxSysSeq " + this.getTrxSysSeq());
		return this.getTrxSysSeq();
		
	}
	
	public Long  getPrntDealTypeSysSeq()
	{
		switch(this.getPrntDlType()) {
		case "T":
			return  EnumDealType.T.getDealTypeSysSeq();
		case "PB":
			return  EnumDealType.PB.getDealTypeSysSeq();
		case "TA":
			return  EnumDealType.TA.getDealTypeSysSeq();
		case "PBA":
				return  EnumDealType.PBA.getDealTypeSysSeq();
			
			
		default :
			return 1l;
		}
		
	}
	
	
	public Long getDistAgainstDealSysSeq()
	{
		
		switch(this.getPrntDlType()) {
		case "T":
			return this.getTrxSysSeq();
		case "PB":
			return this.getTrxPbSysSeq();
		case "TA":
			return this.getTrxAmdSysSeq();
		case "PBA":
				return  this.getTrxPbAmdSysSeq();
			
			
		default :
			return 1l;
		}
		
	}
	
	public DistributionOptimizedDetailDto(long sysSeq,String distRefNo, Long trxSysSeq, Long trxPbSysSeq, Long trxAmdSysSeq,
			Long trxPbAmdSysSeq, int distType, String prntDlType, Integer isReserveReq, int status, Long secStatus,
			Long lstActnStatus, long leSysSeq, int versionNo, Long bidTrxDistSysSeq, BigDecimal amount,
			BigDecimal amountCv, BigDecimal balAmount, BigDecimal balAmountCv, Integer isResrvLmt,
			Date origStDate,Date stDate,Date matDate,long ccySysSeq,BigDecimal ccyRate,Integer isBidDeal,
			Integer isDetached, BigDecimal bidInprocessAmount,BigDecimal bidInprocessAmountCv,
			BigDecimal bidDetchAmount,BigDecimal bidDetchAmountCv) {
		super();
		this.sysSeq = sysSeq;
		this.distRefNo = distRefNo;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.distType = distType;
		this.prntDlType = prntDlType;
		this.isReserveReq = isReserveReq;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.leSysSeq = leSysSeq;
		this.versionNo = versionNo;
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.isResrvLmt = isResrvLmt;
		this.origStDate = origStDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.bidInprocessAmount= bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
				
	}
	
	public DistributionOptimizedDetailDto(long sysSeq,String distRefNo, Long trxSysSeq, Long trxPbSysSeq, Long trxAmdSysSeq,
			Long trxPbAmdSysSeq, int distType, String prntDlType, Integer isReserveReq, int status, Long secStatus,
			Long lstActnStatus, long leSysSeq, int versionNo, Long bidTrxDistSysSeq, BigDecimal amount,
			BigDecimal amountCv, BigDecimal balAmount, BigDecimal balAmountCv, Integer isResrvLmt, Long reqstSysSeq,
			Date origStDate,Date stDate,Date matDate,long ccySysSeq,BigDecimal ccyRate,Integer isBidDeal,
			Integer isDetached, BigDecimal bidInprocessAmount,BigDecimal bidInprocessAmountCv,
			BigDecimal bidDetchAmount,BigDecimal bidDetchAmountCv) {
		super();
		this.sysSeq = sysSeq;
		this.distRefNo = distRefNo;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.distType = distType;
		this.prntDlType = prntDlType;
		this.isReserveReq = isReserveReq;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.leSysSeq = leSysSeq;
		this.versionNo = versionNo;
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.isResrvLmt = isResrvLmt;
		this.reqstSysSeq = reqstSysSeq;
		this.origStDate = origStDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.bidInprocessAmount= bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		
	}

	
	
	
	
	
	

//	private Long cpSysSeq;
//	private Long custSysSeq;
//	private Long pcpSysSeq;
//
//	private Long dcrSysSeq;
//	private Long icrSysSeq;
//	private Long icr2SysSeq;


	

//	private Long cuSysSeq;
//
//	
//	private Date origStDate;
//	private Date stDate;
//	
//	private Integer isCntrGuarDeal;
//	private Integer extTnrDays;
//	private Date exMatDate;
//	private Long agrmtSysSeq;
//	private Long facltySysSeq;
//	private Long uwSysSeq;
//	private Integer isSettle;
//	private Date settleDate;
//	private Date settledOnDate;
//	private Date valueDt;
//	private Date valOfAppDt;
//	private BigDecimal matGraceDays;
//	private BigDecimal tnrDays;
//	private Long reqstSysSeq;
//	private int isEffctAppl;
//	private Date expSettleDate;
//	private BigDecimal distPcnt;
//	private BigDecimal prevBalAmount;
//	private BigDecimal prevBalAmountCv;
//	private Integer isFunded;
//	private int coverType;
//	private Integer isResrvLmt;

	
//	private Long cpCustGrpSysSeq ;
//	private Long custCustGrpSysSeq;
//	private Long pcpCustGrpSysSeq;
//
//	
//	private Long dcrCustGrpSysSeq;
//	private Long icrCustGrpSysSeq;
//	private Long icr2CustGrpSysSeq;
//	
//	private Long cpCbtierSysSeq;
//	private Long custCbtierSysSeq;
//	private Long pcpCbtierSysSeq;
//	
//		
//	private Long dcrCbtierSysSeq;
//	private String dcrCbtierCode;
//	private String dcrCbtierName;
//	
//	
//	private Long icrCbtierSysSeq;
//	private String icrCbtierCode;
//	private String icrCbtierName;
//	private Long icr2CbtierSysSeq;
//	
//	
//	private Integer isApprStp;
//
//	private Integer isRefrReq;


	
	
	
	//Insurance premium amount
//	private BigDecimal insPremAmt;
//	
//	//Insurance premium amount Counter Value
//	private BigDecimal insPremAmtCntrval;
//	
//	private String agreementCode;
//
//	private int isLock;
//	private Integer isBidDeal;
//	private BigDecimal totallinkedAmount;
//	private BigDecimal  totallinkedAmountCv;
//	
//	// Payment Info on dist Screen
//	private BigDecimal postedPaymentAmount;
//	private BigDecimal postedPaymentAmountCv;
//	private Long inProcessPaymentCount;

	

}
