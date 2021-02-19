package com.corrtec.mis.limits.CustomerLimits;

import java.math.BigDecimal;
import java.util.Date;

public class CustomerLimitsDetailDBClass {
	
	public String lgEntityName;
	
	public String cuName;
	
	public String ctryName;
	
	public String custCode;
	
	public String custName;
	
	public String prntOffcCode;
	
	public String prntOffcName;
	
	public long rskRtng;
	
	public String rskType;
	
	public String ccyCode;
	
	public String lmtTypeFclty;
	
	public String tenor;
	
	public BigDecimal globlAlctd;
	
	public BigDecimal globlAvlblRsrvd;
	
	public BigDecimal globlBlck;
	
	public BigDecimal globlUtlzd;
	
	public BigDecimal globlMtgt;
	
	public String globlOsCtry;
	
	public BigDecimal globlAvlbl;
	
	public BigDecimal tenorAlctd;
	
	public BigDecimal tenorAvlblRsrvd;
	
	public BigDecimal tenorBlck;
	
	public BigDecimal tenorutlzd;
	
	public BigDecimal tenorMtgt;
	
	public String tenorOsCtry;
	
	public BigDecimal tenorAvlbl;
	
	public BigDecimal tenorutlzdPrnct; //27
	
	public BigDecimal tenorAmtExcs;
	
	public long cutOfFlg;
	
	public String status;
	
	public Date exprDate;
	
	public Date rvwDate;
	
	public String gnrlRstr;
	
	public String excptnlRstr;
	
	public long unlmtd;
	
	
public CustomerLimitsDetailDBClass() {
		
	}
	
	

	public CustomerLimitsDetailDBClass(String lgEntityName, String cuName, String ctryName, String custCode,
			String custName, String prntOffcCode, String prntOffcName, long rskRtng, String rskType, String ccyCode,
			String lmtTypeFclty, String tenor, BigDecimal globlAlctd, BigDecimal globlAvlblRsrvd, BigDecimal globlBlck,
			BigDecimal globlUtlzd, BigDecimal globlMtgt, String globlOsCtry, BigDecimal globlAvlbl,
			BigDecimal tenorAlctd, BigDecimal tenorAvlblRsrvd, BigDecimal tenorBlck, BigDecimal tenorutlzd,
			BigDecimal tenorMtgt, String tenorOsCtry, BigDecimal tenorAvlbl, BigDecimal tenorutlzdPrnct,
			BigDecimal tenorAmtExcs, long cutOfFlg, String status, Date exprDate, Date rvwDate, String gnrlRstr,
			String excptnlRstr, long unlmtd) {
		super();
		this.lgEntityName = lgEntityName;
		this.cuName = cuName;
		this.ctryName = ctryName;
		this.custCode = custCode;
		this.custName = custName;
		this.prntOffcCode = prntOffcCode;
		this.prntOffcName = prntOffcName;
		this.rskRtng = rskRtng;
		this.rskType = rskType;
		this.ccyCode = ccyCode;
		this.lmtTypeFclty = lmtTypeFclty;
		this.tenor = tenor;
		this.globlAlctd = globlAlctd;
		this.globlAvlblRsrvd = globlAvlblRsrvd;
		this.globlBlck = globlBlck;
		this.globlUtlzd = globlUtlzd;
		this.globlMtgt = globlMtgt;
		this.globlOsCtry = globlOsCtry;
		this.globlAvlbl = globlAvlbl;
		this.tenorAlctd = tenorAlctd;
		this.tenorAvlblRsrvd = tenorAvlblRsrvd;
		this.tenorBlck = tenorBlck;
		this.tenorutlzd = tenorutlzd;
		this.tenorMtgt = tenorMtgt;
		this.tenorOsCtry = tenorOsCtry;
		this.tenorAvlbl = tenorAvlbl;
		this.tenorutlzdPrnct = tenorutlzdPrnct;
		this.tenorAmtExcs = tenorAmtExcs;
		this.cutOfFlg = cutOfFlg;
		this.status = status;
		this.exprDate = exprDate;
		this.rvwDate = rvwDate;
		this.gnrlRstr = gnrlRstr;
		this.excptnlRstr = excptnlRstr;
		this.unlmtd = unlmtd;
	}

	public String getLgEntityName() {
		return lgEntityName;
	}

	public void setLgEntityName(String lgEntityName) {
		this.lgEntityName = lgEntityName;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public String getCtryName() {
		return ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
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

	public String getPrntOffcCode() {
		return prntOffcCode;
	}

	public void setPrntOffcCode(String prntOffcCode) {
		this.prntOffcCode = prntOffcCode;
	}

	public String getPrntOffcName() {
		return prntOffcName;
	}

	public void setPrntOffcName(String prntOffcName) {
		this.prntOffcName = prntOffcName;
	}

	public long getRskRtng() {
		return rskRtng;
	}

	public void setRskRtng(long rskRtng) {
		this.rskRtng = rskRtng;
	}

	public String getRskType() {
		return rskType;
	}

	public void setRskType(String rskType) {
		this.rskType = rskType;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getLmtTypeFclty() {
		return lmtTypeFclty;
	}

	public void setLmtTypeFclty(String lmtTypeFclty) {
		this.lmtTypeFclty = lmtTypeFclty;
	}

	public String getTenor() {
		return tenor;
	}

	public void setTenor(String tenor) {
		this.tenor = tenor;
	}

	public BigDecimal getGloblAlctd() {
		return globlAlctd;
	}

	public void setGloblAlctd(BigDecimal globlAlctd) {
		this.globlAlctd = globlAlctd;
	}

	public BigDecimal getGloblAvlblRsrvd() {
		return globlAvlblRsrvd;
	}

	public void setGloblAvlblRsrvd(BigDecimal globlAvlblRsrvd) {
		this.globlAvlblRsrvd = globlAvlblRsrvd;
	}

	public BigDecimal getGloblBlck() {
		return globlBlck;
	}

	public void setGloblBlck(BigDecimal globlBlck) {
		this.globlBlck = globlBlck;
	}

	public BigDecimal getGloblUtlzd() {
		return globlUtlzd;
	}

	public void setGloblUtlzd(BigDecimal globlUtlzd) {
		this.globlUtlzd = globlUtlzd;
	}

	public BigDecimal getGloblMtgt() {
		return globlMtgt;
	}

	public void setGloblMtgt(BigDecimal globlMtgt) {
		this.globlMtgt = globlMtgt;
	}

	public String getGloblOsCtry() {
		return globlOsCtry;
	}

	public void setGloblOsCtry(String globlOsCtry) {
		this.globlOsCtry = globlOsCtry;
	}

	public BigDecimal getGloblAvlbl() {
		return globlAvlbl;
	}

	public void setGloblAvlbl(BigDecimal globlAvlbl) {
		this.globlAvlbl = globlAvlbl;
	}

	public BigDecimal getTenorAlctd() {
		return tenorAlctd;
	}

	public void setTenorAlctd(BigDecimal tenorAlctd) {
		this.tenorAlctd = tenorAlctd;
	}

	public BigDecimal getTenorAvlblRsrvd() {
		return tenorAvlblRsrvd;
	}

	public void setTenorAvlblRsrvd(BigDecimal tenorAvlblRsrvd) {
		this.tenorAvlblRsrvd = tenorAvlblRsrvd;
	}

	public BigDecimal getTenorBlck() {
		return tenorBlck;
	}

	public void setTenorBlck(BigDecimal tenorBlck) {
		this.tenorBlck = tenorBlck;
	}

	public BigDecimal getTenorutlzd() {
		return tenorutlzd;
	}

	public void setTenorutlzd(BigDecimal tenorutlzd) {
		this.tenorutlzd = tenorutlzd;
	}

	public BigDecimal getTenorMtgt() {
		return tenorMtgt;
	}

	public void setTenorMtgt(BigDecimal tenorMtgt) {
		this.tenorMtgt = tenorMtgt;
	}

	public String getTenorOsCtry() {
		return tenorOsCtry;
	}

	public void setTenorOsCtry(String tenorOsCtry) {
		this.tenorOsCtry = tenorOsCtry;
	}

	public BigDecimal getTenorAvlbl() {
		return tenorAvlbl;
	}

	public void setTenorAvlbl(BigDecimal tenorAvlbl) {
		this.tenorAvlbl = tenorAvlbl;
	}

	public BigDecimal getTenorutlzdPrnct() {
		return tenorutlzdPrnct;
	}

	public void setTenorutlzdPrnct(BigDecimal tenorutlzdPrnct) {
		this.tenorutlzdPrnct = tenorutlzdPrnct;
	}

	public BigDecimal getTenorAmtExcs() {
		return tenorAmtExcs;
	}

	public void setTenorAmtExcs(BigDecimal tenorAmtExcs) {
		this.tenorAmtExcs = tenorAmtExcs;
	}

	public long getCutOfFlg() {
		return cutOfFlg;
	}

	public void setCutOfFlg(long cutOfFlg) {
		this.cutOfFlg = cutOfFlg;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getExprDate() {
		return exprDate;
	}

	public void setExprDate(Date exprDate) {
		this.exprDate = exprDate;
	}

	public Date getRvwDate() {
		return rvwDate;
	}

	public void setRvwDate(Date rvwDate) {
		this.rvwDate = rvwDate;
	}

	public String getGnrlRstr() {
		return gnrlRstr;
	}

	public void setGnrlRstr(String gnrlRstr) {
		this.gnrlRstr = gnrlRstr;
	}

	public String getExcptnlRstr() {
		return excptnlRstr;
	}

	public void setExcptnlRstr(String excptnlRstr) {
		this.excptnlRstr = excptnlRstr;
	}

	public long getUnlmtd() {
		return unlmtd;
	}

	public void setUnlmtd(long unlmtd) {
		this.unlmtd = unlmtd;
	}
	
	
	

}
