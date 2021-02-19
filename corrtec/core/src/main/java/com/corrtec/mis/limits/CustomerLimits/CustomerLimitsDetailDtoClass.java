package com.corrtec.mis.limits.CustomerLimits;

import java.math.BigDecimal;

public class CustomerLimitsDetailDtoClass {
	
	public String curentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;


	public String ctrySysSeq;
	public String ctryName;


	public String cbCustName;
	public long cbCustSysSeq;

	public String rskRtngIGName;
	public String rskRtngIGValue;
	public String rskRtngIGOptions;

	public String globlAloctnAmtName;
	public BigDecimal globlAloctnAmtValue1;
	public BigDecimal globlAloctnAmtValue2;
	public String globlAloctnAmtOptions;


	public String globlAvbleAmtName;
	public BigDecimal globlAvbleAmtValue1;
	public BigDecimal globlAvbleAmtValue2;
	public String globlAvbleAmtOptions;


	public String cutOffPcntName;
	public BigDecimal cutOffPcnt;
	public BigDecimal cutOffPcnt2;
	public String cutOffPcntOptions;
	
	
	public String fileName;
    
    public String reportOutput;
    
    public long rptSysSeq;
 	
    public long tblId;

    public String statusName;
         	                
	            
	public String reportType;     

	public String statusValue;
	
	
public CustomerLimitsDetailDtoClass() {
		
	}
	
	

	public CustomerLimitsDetailDtoClass(String curentUserName, long currentUserSysSeq, String currentSiteCode,
			String ctrySysSeq, String ctryName, String cbCustName, long cbCustSysSeq, String rskRtngIGName,
			String rskRtngIGValue, String rskRtngIGOptions, String globlAloctnAmtName, BigDecimal globlAloctnAmtValue1,
			BigDecimal globlAloctnAmtValue2, String globlAloctnAmtOptions, String globlAvbleAmtName,
			BigDecimal globlAvbleAmtValue1, BigDecimal globlAvbleAmtValue2, String globlAvbleAmtOptions,
			String cutOffPcntName, BigDecimal cutOffPcnt, BigDecimal cutOffPcnt2, String cutOffPcntOptions,
			String fileName, String reportOutput, long rptSysSeq, long tblId, String statusName, String reportType,
			String statusValue) {
		super();
		this.curentUserName = curentUserName;
		this.currentUserSysSeq = currentUserSysSeq;
		this.currentSiteCode = currentSiteCode;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryName = ctryName;
		this.cbCustName = cbCustName;
		this.cbCustSysSeq = cbCustSysSeq;
		this.rskRtngIGName = rskRtngIGName;
		this.rskRtngIGValue = rskRtngIGValue;
		this.rskRtngIGOptions = rskRtngIGOptions;
		this.globlAloctnAmtName = globlAloctnAmtName;
		this.globlAloctnAmtValue1 = globlAloctnAmtValue1;
		this.globlAloctnAmtValue2 = globlAloctnAmtValue2;
		this.globlAloctnAmtOptions = globlAloctnAmtOptions;
		this.globlAvbleAmtName = globlAvbleAmtName;
		this.globlAvbleAmtValue1 = globlAvbleAmtValue1;
		this.globlAvbleAmtValue2 = globlAvbleAmtValue2;
		this.globlAvbleAmtOptions = globlAvbleAmtOptions;
		this.cutOffPcntName = cutOffPcntName;
		this.cutOffPcnt = cutOffPcnt;
		this.cutOffPcnt2 = cutOffPcnt2;
		this.cutOffPcntOptions = cutOffPcntOptions;
		this.fileName = fileName;
		this.reportOutput = reportOutput;
		this.rptSysSeq = rptSysSeq;
		this.tblId = tblId;
		this.statusName = statusName;
		this.reportType = reportType;
		this.statusValue = statusValue;
	}



	public String getCurentUserName() {
		return curentUserName;
	}



	public void setCurentUserName(String curentUserName) {
		this.curentUserName = curentUserName;
	}



	public long getCurrentUserSysSeq() {
		return currentUserSysSeq;
	}



	public void setCurrentUserSysSeq(long currentUserSysSeq) {
		this.currentUserSysSeq = currentUserSysSeq;
	}



	public String getCurrentSiteCode() {
		return currentSiteCode;
	}



	public void setCurrentSiteCode(String currentSiteCode) {
		this.currentSiteCode = currentSiteCode;
	}



	public String getCtrySysSeq() {
		return ctrySysSeq;
	}



	public void setCtrySysSeq(String ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}



	public String getCtryName() {
		return ctryName;
	}



	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}



	public String getCbCustName() {
		return cbCustName;
	}



	public void setCbCustName(String cbCustName) {
		this.cbCustName = cbCustName;
	}



	public long getCbCustSysSeq() {
		return cbCustSysSeq;
	}



	public void setCbCustSysSeq(long cbCustSysSeq) {
		this.cbCustSysSeq = cbCustSysSeq;
	}



	public String getRskRtngIGName() {
		return rskRtngIGName;
	}



	public void setRskRtngIGName(String rskRtngIGName) {
		this.rskRtngIGName = rskRtngIGName;
	}



	public String getRskRtngIGValue() {
		return rskRtngIGValue;
	}



	public void setRskRtngIGValue(String rskRtngIGValue) {
		this.rskRtngIGValue = rskRtngIGValue;
	}



	public String getRskRtngIGOptions() {
		return rskRtngIGOptions;
	}



	public void setRskRtngIGOptions(String rskRtngIGOptions) {
		this.rskRtngIGOptions = rskRtngIGOptions;
	}



	public String getGloblAloctnAmtName() {
		return globlAloctnAmtName;
	}



	public void setGloblAloctnAmtName(String globlAloctnAmtName) {
		this.globlAloctnAmtName = globlAloctnAmtName;
	}



	public BigDecimal getGloblAloctnAmtValue1() {
		return globlAloctnAmtValue1;
	}



	public void setGloblAloctnAmtValue1(BigDecimal globlAloctnAmtValue1) {
		this.globlAloctnAmtValue1 = globlAloctnAmtValue1;
	}



	public BigDecimal getGloblAloctnAmtValue2() {
		return globlAloctnAmtValue2;
	}



	public void setGloblAloctnAmtValue2(BigDecimal globlAloctnAmtValue2) {
		this.globlAloctnAmtValue2 = globlAloctnAmtValue2;
	}



	public String getGloblAloctnAmtOptions() {
		return globlAloctnAmtOptions;
	}



	public void setGloblAloctnAmtOptions(String globlAloctnAmtOptions) {
		this.globlAloctnAmtOptions = globlAloctnAmtOptions;
	}



	public String getGloblAvbleAmtName() {
		return globlAvbleAmtName;
	}



	public void setGloblAvbleAmtName(String globlAvbleAmtName) {
		this.globlAvbleAmtName = globlAvbleAmtName;
	}



	public BigDecimal getGloblAvbleAmtValue1() {
		return globlAvbleAmtValue1;
	}



	public void setGloblAvbleAmtValue1(BigDecimal globlAvbleAmtValue1) {
		this.globlAvbleAmtValue1 = globlAvbleAmtValue1;
	}



	public BigDecimal getGloblAvbleAmtValue2() {
		return globlAvbleAmtValue2;
	}



	public void setGloblAvbleAmtValue2(BigDecimal globlAvbleAmtValue2) {
		this.globlAvbleAmtValue2 = globlAvbleAmtValue2;
	}



	public String getGloblAvbleAmtOptions() {
		return globlAvbleAmtOptions;
	}



	public void setGloblAvbleAmtOptions(String globlAvbleAmtOptions) {
		this.globlAvbleAmtOptions = globlAvbleAmtOptions;
	}



	public String getCutOffPcntName() {
		return cutOffPcntName;
	}



	public void setCutOffPcntName(String cutOffPcntName) {
		this.cutOffPcntName = cutOffPcntName;
	}



	public BigDecimal getCutOffPcnt() {
		return cutOffPcnt;
	}



	public void setCutOffPcnt(BigDecimal cutOffPcnt) {
		this.cutOffPcnt = cutOffPcnt;
	}



	public BigDecimal getCutOffPcnt2() {
		return cutOffPcnt2;
	}



	public void setCutOffPcnt2(BigDecimal cutOffPcnt2) {
		this.cutOffPcnt2 = cutOffPcnt2;
	}



	public String getCutOffPcntOptions() {
		return cutOffPcntOptions;
	}



	public void setCutOffPcntOptions(String cutOffPcntOptions) {
		this.cutOffPcntOptions = cutOffPcntOptions;
	}



	public String getFileName() {
		return fileName;
	}



	public void setFileName(String fileName) {
		this.fileName = fileName;
	}



	public String getReportOutput() {
		return reportOutput;
	}



	public void setReportOutput(String reportOutput) {
		this.reportOutput = reportOutput;
	}



	public long getRptSysSeq() {
		return rptSysSeq;
	}



	public void setRptSysSeq(long rptSysSeq) {
		this.rptSysSeq = rptSysSeq;
	}



	public long getTblId() {
		return tblId;
	}



	public void setTblId(long tblId) {
		this.tblId = tblId;
	}



	public String getStatusName() {
		return statusName;
	}



	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}



	public String getReportType() {
		return reportType;
	}



	public void setReportType(String reportType) {
		this.reportType = reportType;
	}



	public String getStatusValue() {
		return statusValue;
	}



	public void setStatusValue(String statusValue) {
		this.statusValue = statusValue;
	}
	
	
	
	
	                 

}
