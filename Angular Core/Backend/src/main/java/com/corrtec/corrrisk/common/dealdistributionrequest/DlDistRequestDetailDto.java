package com.corrtec.corrrisk.common.dealdistributionrequest;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.corrtec.core.security.user.UserModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author Natesh Kumar
 *
 */
public class DlDistRequestDetailDto {

	private long sysSeq;
	
	private Long trxSysSeq;

	private Long trxPbSysSeq;
		
	private Long trxAmdSysSeq;
	
	private Long trxPbAmdSysSeq;
	
	private Long usrSysSeq;
	
	private Date rqstDate;
	
	private int rqstType;
	
	private BigDecimal nominalPcnt;
	
	private int coverType;	
	
	private int isPulledBack;
	
	private int isCmptd;
	
	private String dealTypeCode;
	
	private String dealTypeName;
	
	private String name;
	
	private String remarks;
	
	private Long dlTypeSysSeq;
	
//	private BigDecimal balAmount;
//
//	private BigDecimal balAmountCv;
	

	public DlDistRequestDetailDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	public DlDistRequestDetailDto(long sysSeq, Long trxSysSeq, Long trxPbSysSeq, Long trxAmdSysSeq,
			Long trxPbAmdSysSeq,Long usrSysSeq,Date rqstDate, int rqstType, BigDecimal nominalPcnt, int coverType,
			int isPulledBack, int isCmptd,String remarks, Long dlTypeSysSeq,String dealTypeCode, String dealTypeName,
			/*BigDecimal balAmount, BigDecimal balAmountCv,*/ String name) {
		this.sysSeq= sysSeq;
		this.trxSysSeq= trxSysSeq;
		this.trxAmdSysSeq=trxAmdSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxPbAmdSysSeq= trxPbAmdSysSeq;
		this.usrSysSeq=usrSysSeq;
		this.rqstDate=rqstDate;
		this.rqstType= rqstType;
		this.nominalPcnt= nominalPcnt;
		this.coverType= coverType;
		this.isPulledBack= isPulledBack;
		this.isCmptd= isCmptd;
		this.remarks= remarks;
		this.dlTypeSysSeq=dlTypeSysSeq;
		this.dealTypeCode= dealTypeCode;
		this.dealTypeName=this.dealTypeName;
		/*
		this.balAmount=balAmount;
		this.balAmountCv= balAmountCv;
		*/		
		this.name=name;
		
	}
	


	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	/*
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
*/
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

	public Long getUsrSysSeq() {
		return usrSysSeq;
	}

	public void setUsrSysSeq(Long usrSysSeq) {
		this.usrSysSeq = usrSysSeq;
	}


	public Date getRqstDate() {
		return rqstDate;
	}

	public void setRqstDate(Date rqstDate) {
		this.rqstDate = rqstDate;
	}

	public int getRqstType() {
		return rqstType;
	}

	public void setRqstType(int rqstType) {
		this.rqstType = rqstType;
	}

	

	public BigDecimal getNominalPcnt() {
		return nominalPcnt;
	}


	public void setNominalPcnt(BigDecimal nominalPcnt) {
		this.nominalPcnt = nominalPcnt;
	}


	public int getCoverType() {
		return coverType;
	}

	public void setCoverType(int coverType) {
		this.coverType = coverType;
	}

	public int getIsPulledBack() {
		return isPulledBack;
	}

	public void setIsPulledBack(int isPulledBack) {
		this.isPulledBack = isPulledBack;
	}

	public int getIsCmptd() {
		return isCmptd;
	}

	public void setIsCmptd(int isCmptd) {
		this.isCmptd = isCmptd;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}

	public void setDlTypeSysSeq(Long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
	}

	public String getDealTypeCode() {
		return dealTypeCode;
	}

	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
	}

	public String getDealTypeName() {
		return dealTypeName;
	}

	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}
	
	
}
