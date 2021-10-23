package com.corrtec.corrrisk.common;

import java.math.BigDecimal;

public class DistInfoDto {
	
	
	private long dealSysSeq;
	private long dealType;
	private long distType;
	
	private long parentDealSysSeq;
	private long parentDealType;
	
	//Extra Work - For Deciding Parent
	
//	private Long trxSysSeq;
//	private Long trxPbSysSeq;
//	private Long trxAmdSysSeq;
//	private Long trxPbAmdSysSeq;
	//
	
	private BigDecimal amount;
	private BigDecimal amountCV;
	private BigDecimal balAmount;
	private BigDecimal balAmountCV;
	
	private int status;
	private Long secStatus;
	private Long lstActnStatus;
	private Long leSysSeq;
	private Long bidTrxDistSysSeq ;
	private int versionNo;
	private int coverType;
	
	public DistInfoDto()
	{}

	public DistInfoDto(long dealSysSeq,int distType,String parentDealType,
			Long trxSysSeq, Long trxPbSysSeq, Long trxAmdSysSeq, Long trxPbAmdSysSeq, BigDecimal amount,
			BigDecimal amountCV, BigDecimal balAmount, BigDecimal balAmountCV,
			int status,Long secStatus,Long lstActnStatus,Long leSysSeq,Long bidTrxDistSysSeq , int versionNo,int coverType) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.dealType = 5L;
		this.distType = distType;
		//this.parentDealSysSeq = parentDealSysSeq;
		//this.parentDealType = parentDealType;
//		this.trxSysSeq = trxSysSeq;
//		this.trxPbSysSeq = trxPbSysSeq;
//		this.trxAmdSysSeq = trxAmdSysSeq;
//		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.amount = amount;
		this.amountCV = amountCV;
		this.balAmount = balAmount;
		this.balAmountCV = balAmountCV;
		this.status = status;
		this.secStatus = secStatus;
				
		this.lstActnStatus = lstActnStatus;
		this.leSysSeq = leSysSeq;
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
		this.versionNo = versionNo;
		this.coverType = coverType;
				
		
		switch (parentDealType) {
		case "T":
			this.parentDealType = EnumDealType.T.getDealTypeSysSeq();
			this.parentDealSysSeq = trxSysSeq;
			break;
		case "PB":
			this.parentDealType = EnumDealType.PB.getDealTypeSysSeq();
			this.parentDealSysSeq = trxPbSysSeq;
			break;
		case "TA":
			this.parentDealType = EnumDealType.TA.getDealTypeSysSeq();
			this.parentDealSysSeq = trxAmdSysSeq;
			break;
		case "PBA":
			this.parentDealType = EnumDealType.PBA.getDealTypeSysSeq();
			this.parentDealSysSeq = trxPbAmdSysSeq;
			break;
		default:
			break;
		}
		
		
	}
	public long getDealSysSeq() {
		return dealSysSeq;
	}
	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}
	public long getDealType() {
		return dealType;
	}
	public void setDealType(long dealType) {
		this.dealType = dealType;
	}
	public long getDistType() {
		return distType;
	}
	public void setDistType(long distType) {
		this.distType = distType;
	}
	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}
	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}
	public long getParentDealType() {
		return parentDealType;
	}
	public void setParentDealType(long parentDealType) {
		this.parentDealType = parentDealType;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getAmountCV() {
		return amountCV;
	}
	public void setAmountCV(BigDecimal amountCV) {
		this.amountCV = amountCV;
	}
	public BigDecimal getBalAmount() {
		return balAmount;
	}
	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}
	public BigDecimal getBalAmountCV() {
		return balAmountCV;
	}
	public void setBalAmountCV(BigDecimal balAmountCV) {
		this.balAmountCV = balAmountCV;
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
	public Long getLeSysSeq() {
		return leSysSeq;
	}
	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}
	public Long getBidTrxDistSysSeq() {
		return bidTrxDistSysSeq;
	}
	public void setBidTrxDistSysSeq(Long bidTrxDistSysSeq) {
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getCoverType() {
		return coverType;
	}

	public void setCoverType(int coverType) {
		this.coverType = coverType;
	}
	
	
//	public Long getTrxSysSeq() {
//		return trxSysSeq;
//	}
//
//	public void setTrxSysSeq(Long trxSysSeq) {
//		this.trxSysSeq = trxSysSeq;
//	}
//
//	public Long getTrxPbSysSeq() {
//		return trxPbSysSeq;
//	}
//
//	public void setTrxPbSysSeq(Long trxPbSysSeq) {
//		this.trxPbSysSeq = trxPbSysSeq;
//	}
//
//	public Long getTrxAmdSysSeq() {
//		return trxAmdSysSeq;
//	}
//
//	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
//		this.trxAmdSysSeq = trxAmdSysSeq;
//	}
//
//	public Long getTrxPbAmdSysSeq() {
//		return trxPbAmdSysSeq;
//	}
//
//	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
//		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
//	}

	
	//
	

}
