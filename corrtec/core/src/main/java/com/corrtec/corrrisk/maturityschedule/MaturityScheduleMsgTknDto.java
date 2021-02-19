package com.corrtec.corrrisk.maturityschedule;

import java.math.BigDecimal;
import java.util.Date;

public class MaturityScheduleMsgTknDto {
	
	private Long sysSeq;
	private Long trxSysSeq;
	private Long partBoughtSysSeq;
	private String maturityRefNo;// RefNo
	private Date expPaymentDate;
	private String msContrRefNo; // contrRefNo
	private String msCbname; // CBNAME
	
	
	public MaturityScheduleMsgTknDto(Long sysSeq, Long trxSysSeq, Long partBoughtSysSeq, String maturityRefNo,
			Date expPaymentDate, String msContrRefNo, String msCbname) {
		super();
		this.sysSeq = sysSeq;
		this.trxSysSeq = trxSysSeq;
		this.partBoughtSysSeq = partBoughtSysSeq;
		this.maturityRefNo = maturityRefNo;
		this.expPaymentDate = expPaymentDate;
		this.msContrRefNo = msContrRefNo;
		this.msCbname = msCbname;
	}


	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getTrxSysSeq() {
		return trxSysSeq;
	}


	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}


	public Long getPartBoughtSysSeq() {
		return partBoughtSysSeq;
	}


	public void setPartBoughtSysSeq(Long partBoughtSysSeq) {
		this.partBoughtSysSeq = partBoughtSysSeq;
	}


	public String getMaturityRefNo() {
		return maturityRefNo;
	}


	public void setMaturityRefNo(String maturityRefNo) {
		this.maturityRefNo = maturityRefNo;
	}


	public Date getExpPaymentDate() {
		return expPaymentDate;
	}


	public void setExpPaymentDate(Date expPaymentDate) {
		this.expPaymentDate = expPaymentDate;
	}


	public String getMsContrRefNo() {
		return msContrRefNo;
	}


	public void setMsContrRefNo(String msContrRefNo) {
		this.msContrRefNo = msContrRefNo;
	}


	public String getMsCbname() {
		return msCbname;
	}


	public void setMsCbname(String msCbname) {
		this.msCbname = msCbname;
	}

	
	
	
	
	

}
