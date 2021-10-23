package com.corrtec.mis.operations.Distribution.DistributionAllDetail;

import java.math.BigDecimal;
import java.util.Date;

public class DistributionAllDetailDtoClass {
	
	public String curentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	
	public long distType;
	public String distName; 

	
	public String distRefNoName;
	public String distRefNoValue;
	public String distRefNoOptions;
	
	public String distCbName;
    public long distCbValue;
    public String distCbOptions;
    
    public String distPcntName;
    public BigDecimal distPcnt;
    public BigDecimal distPcnt2;
    public String distPcntOptions;
    
    public String distCustName;
    public long distCustValue;
    public String distCustOptions;
    
    public String maxAmountCcyName;
    public BigDecimal maxAmountCcyValue1;
    public BigDecimal maxAmountCcyValue2;
    public String maxAmountCcyOptions;
    
    public String maxAmountExpName;
    public BigDecimal maxAmountExpValue1;
    public BigDecimal maxAmountExpValue2;
    public String maxAmountExpOptions;
    
    public String transctrySysSeq;
	 public String transctryName;						//TODO

	 public String distctrySysSeq;
    public String distctryName;						//TODO
    
    public String exposuredateName;
    public String exposuredateValue;
    public String exposuredateValue2;
    public String exposuredateOptions;

    public String maturitydateName;
    public String maturitydateValue1;
    public String maturitydateValue2;
    public String maturitydateOptions;
    
	public long riskCoverType;
	public String riskCoverTypeName; 
	
	 public String distAmountCcyName;
	 public BigDecimal distAmountCcyValue1;
	 public BigDecimal distAmountCcyValue2;
	 public String distAmountCcyOptions;
	 
	 public String distAmountExpName;
	 public BigDecimal distAmountExpValue1;
	 public BigDecimal distAmountExpValue2;
	 public String distAmountExpOptions;
	 
	 public String distFeeBpaName;
	 public BigDecimal distFeeBpaValue1;						//TODO
	 public BigDecimal distFeeBpaValue2;
	 public String distFeeBpaOptions;
	 
	 public String distFeeAmtName;
	 public BigDecimal distFeeAmtValue1;
	 public BigDecimal distFeeAmtValue2;
	 public String distFeeAmtOptions;

	 public String distSkimAmtName;
	 public BigDecimal distSkimAmtValue1;
	 public BigDecimal distSkimAmtValue2;
	 public String distSkimAmtOptions;
    
	 public String distCustExpAmtName;
	 public BigDecimal distCustExpAmtValue1;						//TODO
	 public BigDecimal distCustExpAmtValue2;
	 public String distCustExpAmtOptions;
	 
	public long distActionType;
	public String distActionName; 
	
	public String distLstActdateName;
    public String distLstActdateValue1;
    public String distLstActdateValue2;
    public String distLstActdateOptions;

    public String fileName;
    
    public String reportOutput;
    
    public long rptSysSeq;
 	
    public long tblId;
    
    

	public DistributionAllDetailDtoClass() {
		
	}



	public DistributionAllDetailDtoClass(String curentUserName, long currentUserSysSeq, String currentSiteCode,
			long distType, String distName, String distRefNoName, String distRefNoValue, String distRefNoOptions,
			String distCbName, long distCbValue, String distCbOptions, String distPcntName, BigDecimal distPcnt,
			BigDecimal distPcnt2, String distPcntOptions, String distCustName, long distCustValue,
			String distCustOptions, String maxAmountCcyName, BigDecimal maxAmountCcyValue1,
			BigDecimal maxAmountCcyValue2, String maxAmountCcyOptions, String maxAmountExpName,
			BigDecimal maxAmountExpValue1, BigDecimal maxAmountExpValue2, String maxAmountExpOptions,
			String transctrySysSeq, String transctryName, String distctrySysSeq, String distctryName,
			String exposuredateName, String exposuredateValue, String exposuredateValue2, String exposuredateOptions,
			String maturitydateName, String maturitydateValue1, String maturitydateValue2, String maturitydateOptions,
			long riskCoverType, String riskCoverTypeName, String distAmountCcyName, BigDecimal distAmountCcyValue1,
			BigDecimal distAmountCcyValue2, String distAmountCcyOptions, String distAmountExpName,
			BigDecimal distAmountExpValue1, BigDecimal distAmountExpValue2, String distAmountExpOptions,
			String distFeeBpaName, BigDecimal distFeeBpaValue1, BigDecimal distFeeBpaValue2, String distFeeBpaOptions,
			String distFeeAmtName, BigDecimal distFeeAmtValue1, BigDecimal distFeeAmtValue2, String distFeeAmtOptions,
			String distSkimAmtName, BigDecimal distSkimAmtValue1, BigDecimal distSkimAmtValue2,
			String distSkimAmtOptions, String distCustExpAmtName, BigDecimal distCustExpAmtValue1,
			BigDecimal distCustExpAmtValue2, String distCustExpAmtOptions, long distActionType, String distActionName,
			String distLstActdateName, String distLstActdateValue1, String distLstActdateValue2,
			String distLstActdateOptions, String fileName, String reportOutput, long rptSysSeq, long tblId) {
		super();
		this.curentUserName = curentUserName;
		this.currentUserSysSeq = currentUserSysSeq;
		this.currentSiteCode = currentSiteCode;
		this.distType = distType;
		this.distName = distName;
		this.distRefNoName = distRefNoName;
		this.distRefNoValue = distRefNoValue;
		this.distRefNoOptions = distRefNoOptions;
		this.distCbName = distCbName;
		this.distCbValue = distCbValue;
		this.distCbOptions = distCbOptions;
		this.distPcntName = distPcntName;
		this.distPcnt = distPcnt;
		this.distPcnt2 = distPcnt2;
		this.distPcntOptions = distPcntOptions;
		this.distCustName = distCustName;
		this.distCustValue = distCustValue;
		this.distCustOptions = distCustOptions;
		this.maxAmountCcyName = maxAmountCcyName;
		this.maxAmountCcyValue1 = maxAmountCcyValue1;
		this.maxAmountCcyValue2 = maxAmountCcyValue2;
		this.maxAmountCcyOptions = maxAmountCcyOptions;
		this.maxAmountExpName = maxAmountExpName;
		this.maxAmountExpValue1 = maxAmountExpValue1;
		this.maxAmountExpValue2 = maxAmountExpValue2;
		this.maxAmountExpOptions = maxAmountExpOptions;
		this.transctrySysSeq = transctrySysSeq;
		this.transctryName = transctryName;
		this.distctrySysSeq = distctrySysSeq;
		this.distctryName = distctryName;
		this.exposuredateName = exposuredateName;
		this.exposuredateValue = exposuredateValue;
		this.exposuredateValue2 = exposuredateValue2;
		this.exposuredateOptions = exposuredateOptions;
		this.maturitydateName = maturitydateName;
		this.maturitydateValue1 = maturitydateValue1;
		this.maturitydateValue2 = maturitydateValue2;
		this.maturitydateOptions = maturitydateOptions;
		this.riskCoverType = riskCoverType;
		this.riskCoverTypeName = riskCoverTypeName;
		this.distAmountCcyName = distAmountCcyName;
		this.distAmountCcyValue1 = distAmountCcyValue1;
		this.distAmountCcyValue2 = distAmountCcyValue2;
		this.distAmountCcyOptions = distAmountCcyOptions;
		this.distAmountExpName = distAmountExpName;
		this.distAmountExpValue1 = distAmountExpValue1;
		this.distAmountExpValue2 = distAmountExpValue2;
		this.distAmountExpOptions = distAmountExpOptions;
		this.distFeeBpaName = distFeeBpaName;
		this.distFeeBpaValue1 = distFeeBpaValue1;
		this.distFeeBpaValue2 = distFeeBpaValue2;
		this.distFeeBpaOptions = distFeeBpaOptions;
		this.distFeeAmtName = distFeeAmtName;
		this.distFeeAmtValue1 = distFeeAmtValue1;
		this.distFeeAmtValue2 = distFeeAmtValue2;
		this.distFeeAmtOptions = distFeeAmtOptions;
		this.distSkimAmtName = distSkimAmtName;
		this.distSkimAmtValue1 = distSkimAmtValue1;
		this.distSkimAmtValue2 = distSkimAmtValue2;
		this.distSkimAmtOptions = distSkimAmtOptions;
		this.distCustExpAmtName = distCustExpAmtName;
		this.distCustExpAmtValue1 = distCustExpAmtValue1;
		this.distCustExpAmtValue2 = distCustExpAmtValue2;
		this.distCustExpAmtOptions = distCustExpAmtOptions;
		this.distActionType = distActionType;
		this.distActionName = distActionName;
		this.distLstActdateName = distLstActdateName;
		this.distLstActdateValue1 = distLstActdateValue1;
		this.distLstActdateValue2 = distLstActdateValue2;
		this.distLstActdateOptions = distLstActdateOptions;
		this.fileName = fileName;
		this.reportOutput = reportOutput;
		this.rptSysSeq = rptSysSeq;
		this.tblId = tblId;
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



	public long getDistType() {
		return distType;
	}



	public void setDistType(long distType) {
		this.distType = distType;
	}



	public String getDistName() {
		return distName;
	}



	public void setDistName(String distName) {
		this.distName = distName;
	}



	public String getDistRefNoName() {
		return distRefNoName;
	}



	public void setDistRefNoName(String distRefNoName) {
		this.distRefNoName = distRefNoName;
	}



	public String getDistRefNoValue() {
		return distRefNoValue;
	}



	public void setDistRefNoValue(String distRefNoValue) {
		this.distRefNoValue = distRefNoValue;
	}



	public String getDistRefNoOptions() {
		return distRefNoOptions;
	}



	public void setDistRefNoOptions(String distRefNoOptions) {
		this.distRefNoOptions = distRefNoOptions;
	}



	public String getDistCbName() {
		return distCbName;
	}



	public void setDistCbName(String distCbName) {
		this.distCbName = distCbName;
	}



	public long getDistCbValue() {
		return distCbValue;
	}



	public void setDistCbValue(long distCbValue) {
		this.distCbValue = distCbValue;
	}



	public String getDistCbOptions() {
		return distCbOptions;
	}



	public void setDistCbOptions(String distCbOptions) {
		this.distCbOptions = distCbOptions;
	}



	public String getDistPcntName() {
		return distPcntName;
	}



	public void setDistPcntName(String distPcntName) {
		this.distPcntName = distPcntName;
	}



	public BigDecimal getDistPcnt() {
		return distPcnt;
	}



	public void setDistPcnt(BigDecimal distPcnt) {
		this.distPcnt = distPcnt;
	}



	public BigDecimal getDistPcnt2() {
		return distPcnt2;
	}



	public void setDistPcnt2(BigDecimal distPcnt2) {
		this.distPcnt2 = distPcnt2;
	}



	public String getDistPcntOptions() {
		return distPcntOptions;
	}



	public void setDistPcntOptions(String distPcntOptions) {
		this.distPcntOptions = distPcntOptions;
	}



	public String getDistCustName() {
		return distCustName;
	}



	public void setDistCustName(String distCustName) {
		this.distCustName = distCustName;
	}



	public long getDistCustValue() {
		return distCustValue;
	}



	public void setDistCustValue(long distCustValue) {
		this.distCustValue = distCustValue;
	}



	public String getDistCustOptions() {
		return distCustOptions;
	}



	public void setDistCustOptions(String distCustOptions) {
		this.distCustOptions = distCustOptions;
	}



	public String getMaxAmountCcyName() {
		return maxAmountCcyName;
	}



	public void setMaxAmountCcyName(String maxAmountCcyName) {
		this.maxAmountCcyName = maxAmountCcyName;
	}



	public BigDecimal getMaxAmountCcyValue1() {
		return maxAmountCcyValue1;
	}



	public void setMaxAmountCcyValue1(BigDecimal maxAmountCcyValue1) {
		this.maxAmountCcyValue1 = maxAmountCcyValue1;
	}



	public BigDecimal getMaxAmountCcyValue2() {
		return maxAmountCcyValue2;
	}



	public void setMaxAmountCcyValue2(BigDecimal maxAmountCcyValue2) {
		this.maxAmountCcyValue2 = maxAmountCcyValue2;
	}



	public String getMaxAmountCcyOptions() {
		return maxAmountCcyOptions;
	}



	public void setMaxAmountCcyOptions(String maxAmountCcyOptions) {
		this.maxAmountCcyOptions = maxAmountCcyOptions;
	}



	public String getMaxAmountExpName() {
		return maxAmountExpName;
	}



	public void setMaxAmountExpName(String maxAmountExpName) {
		this.maxAmountExpName = maxAmountExpName;
	}



	public BigDecimal getMaxAmountExpValue1() {
		return maxAmountExpValue1;
	}



	public void setMaxAmountExpValue1(BigDecimal maxAmountExpValue1) {
		this.maxAmountExpValue1 = maxAmountExpValue1;
	}



	public BigDecimal getMaxAmountExpValue2() {
		return maxAmountExpValue2;
	}



	public void setMaxAmountExpValue2(BigDecimal maxAmountExpValue2) {
		this.maxAmountExpValue2 = maxAmountExpValue2;
	}



	public String getMaxAmountExpOptions() {
		return maxAmountExpOptions;
	}



	public void setMaxAmountExpOptions(String maxAmountExpOptions) {
		this.maxAmountExpOptions = maxAmountExpOptions;
	}



	public String getTransctrySysSeq() {
		return transctrySysSeq;
	}



	public void setTransctrySysSeq(String transctrySysSeq) {
		this.transctrySysSeq = transctrySysSeq;
	}



	public String getTransctryName() {
		return transctryName;
	}



	public void setTransctryName(String transctryName) {
		this.transctryName = transctryName;
	}



	public String getDistctrySysSeq() {
		return distctrySysSeq;
	}



	public void setDistctrySysSeq(String distctrySysSeq) {
		this.distctrySysSeq = distctrySysSeq;
	}



	public String getDistctryName() {
		return distctryName;
	}



	public void setDistctryName(String distctryName) {
		this.distctryName = distctryName;
	}



	public String getExposuredateName() {
		return exposuredateName;
	}



	public void setExposuredateName(String exposuredateName) {
		this.exposuredateName = exposuredateName;
	}



	public String getExposuredateValue() {
		return exposuredateValue;
	}



	public void setExposuredateValue(String exposuredateValue) {
		this.exposuredateValue = exposuredateValue;
	}



	public String getExposuredateValue2() {
		return exposuredateValue2;
	}



	public void setExposuredateValue2(String exposuredateValue2) {
		this.exposuredateValue2 = exposuredateValue2;
	}



	public String getExposuredateOptions() {
		return exposuredateOptions;
	}



	public void setExposuredateOptions(String exposuredateOptions) {
		this.exposuredateOptions = exposuredateOptions;
	}



	public String getMaturitydateName() {
		return maturitydateName;
	}



	public void setMaturitydateName(String maturitydateName) {
		this.maturitydateName = maturitydateName;
	}



	public String getMaturitydateValue1() {
		return maturitydateValue1;
	}



	public void setMaturitydateValue1(String maturitydateValue1) {
		this.maturitydateValue1 = maturitydateValue1;
	}



	public String getMaturitydateValue2() {
		return maturitydateValue2;
	}



	public void setMaturitydateValue2(String maturitydateValue2) {
		this.maturitydateValue2 = maturitydateValue2;
	}



	public String getMaturitydateOptions() {
		return maturitydateOptions;
	}



	public void setMaturitydateOptions(String maturitydateOptions) {
		this.maturitydateOptions = maturitydateOptions;
	}



	public long getRiskCoverType() {
		return riskCoverType;
	}



	public void setRiskCoverType(long riskCoverType) {
		this.riskCoverType = riskCoverType;
	}



	public String getRiskCoverTypeName() {
		return riskCoverTypeName;
	}



	public void setRiskCoverTypeName(String riskCoverTypeName) {
		this.riskCoverTypeName = riskCoverTypeName;
	}



	public String getDistAmountCcyName() {
		return distAmountCcyName;
	}



	public void setDistAmountCcyName(String distAmountCcyName) {
		this.distAmountCcyName = distAmountCcyName;
	}



	public BigDecimal getDistAmountCcyValue1() {
		return distAmountCcyValue1;
	}



	public void setDistAmountCcyValue1(BigDecimal distAmountCcyValue1) {
		this.distAmountCcyValue1 = distAmountCcyValue1;
	}



	public BigDecimal getDistAmountCcyValue2() {
		return distAmountCcyValue2;
	}



	public void setDistAmountCcyValue2(BigDecimal distAmountCcyValue2) {
		this.distAmountCcyValue2 = distAmountCcyValue2;
	}



	public String getDistAmountCcyOptions() {
		return distAmountCcyOptions;
	}



	public void setDistAmountCcyOptions(String distAmountCcyOptions) {
		this.distAmountCcyOptions = distAmountCcyOptions;
	}



	public String getDistAmountExpName() {
		return distAmountExpName;
	}



	public void setDistAmountExpName(String distAmountExpName) {
		this.distAmountExpName = distAmountExpName;
	}



	public BigDecimal getDistAmountExpValue1() {
		return distAmountExpValue1;
	}



	public void setDistAmountExpValue1(BigDecimal distAmountExpValue1) {
		this.distAmountExpValue1 = distAmountExpValue1;
	}



	public BigDecimal getDistAmountExpValue2() {
		return distAmountExpValue2;
	}



	public void setDistAmountExpValue2(BigDecimal distAmountExpValue2) {
		this.distAmountExpValue2 = distAmountExpValue2;
	}



	public String getDistAmountExpOptions() {
		return distAmountExpOptions;
	}



	public void setDistAmountExpOptions(String distAmountExpOptions) {
		this.distAmountExpOptions = distAmountExpOptions;
	}



	public String getDistFeeBpaName() {
		return distFeeBpaName;
	}



	public void setDistFeeBpaName(String distFeeBpaName) {
		this.distFeeBpaName = distFeeBpaName;
	}



	public BigDecimal getDistFeeBpaValue1() {
		return distFeeBpaValue1;
	}



	public void setDistFeeBpaValue1(BigDecimal distFeeBpaValue1) {
		this.distFeeBpaValue1 = distFeeBpaValue1;
	}



	public BigDecimal getDistFeeBpaValue2() {
		return distFeeBpaValue2;
	}



	public void setDistFeeBpaValue2(BigDecimal distFeeBpaValue2) {
		this.distFeeBpaValue2 = distFeeBpaValue2;
	}



	public String getDistFeeBpaOptions() {
		return distFeeBpaOptions;
	}



	public void setDistFeeBpaOptions(String distFeeBpaOptions) {
		this.distFeeBpaOptions = distFeeBpaOptions;
	}



	public String getDistFeeAmtName() {
		return distFeeAmtName;
	}



	public void setDistFeeAmtName(String distFeeAmtName) {
		this.distFeeAmtName = distFeeAmtName;
	}



	public BigDecimal getDistFeeAmtValue1() {
		return distFeeAmtValue1;
	}



	public void setDistFeeAmtValue1(BigDecimal distFeeAmtValue1) {
		this.distFeeAmtValue1 = distFeeAmtValue1;
	}



	public BigDecimal getDistFeeAmtValue2() {
		return distFeeAmtValue2;
	}



	public void setDistFeeAmtValue2(BigDecimal distFeeAmtValue2) {
		this.distFeeAmtValue2 = distFeeAmtValue2;
	}



	public String getDistFeeAmtOptions() {
		return distFeeAmtOptions;
	}



	public void setDistFeeAmtOptions(String distFeeAmtOptions) {
		this.distFeeAmtOptions = distFeeAmtOptions;
	}



	public String getDistSkimAmtName() {
		return distSkimAmtName;
	}



	public void setDistSkimAmtName(String distSkimAmtName) {
		this.distSkimAmtName = distSkimAmtName;
	}



	public BigDecimal getDistSkimAmtValue1() {
		return distSkimAmtValue1;
	}



	public void setDistSkimAmtValue1(BigDecimal distSkimAmtValue1) {
		this.distSkimAmtValue1 = distSkimAmtValue1;
	}



	public BigDecimal getDistSkimAmtValue2() {
		return distSkimAmtValue2;
	}



	public void setDistSkimAmtValue2(BigDecimal distSkimAmtValue2) {
		this.distSkimAmtValue2 = distSkimAmtValue2;
	}



	public String getDistSkimAmtOptions() {
		return distSkimAmtOptions;
	}



	public void setDistSkimAmtOptions(String distSkimAmtOptions) {
		this.distSkimAmtOptions = distSkimAmtOptions;
	}



	public String getDistCustExpAmtName() {
		return distCustExpAmtName;
	}



	public void setDistCustExpAmtName(String distCustExpAmtName) {
		this.distCustExpAmtName = distCustExpAmtName;
	}



	public BigDecimal getDistCustExpAmtValue1() {
		return distCustExpAmtValue1;
	}



	public void setDistCustExpAmtValue1(BigDecimal distCustExpAmtValue1) {
		this.distCustExpAmtValue1 = distCustExpAmtValue1;
	}



	public BigDecimal getDistCustExpAmtValue2() {
		return distCustExpAmtValue2;
	}



	public void setDistCustExpAmtValue2(BigDecimal distCustExpAmtValue2) {
		this.distCustExpAmtValue2 = distCustExpAmtValue2;
	}



	public String getDistCustExpAmtOptions() {
		return distCustExpAmtOptions;
	}



	public void setDistCustExpAmtOptions(String distCustExpAmtOptions) {
		this.distCustExpAmtOptions = distCustExpAmtOptions;
	}



	public long getDistActionType() {
		return distActionType;
	}



	public void setDistActionType(long distActionType) {
		this.distActionType = distActionType;
	}



	public String getDistActionName() {
		return distActionName;
	}



	public void setDistActionName(String distActionName) {
		this.distActionName = distActionName;
	}



	public String getDistLstActdateName() {
		return distLstActdateName;
	}



	public void setDistLstActdateName(String distLstActdateName) {
		this.distLstActdateName = distLstActdateName;
	}



	public String getDistLstActdateValue1() {
		return distLstActdateValue1;
	}



	public void setDistLstActdateValue1(String distLstActdateValue1) {
		this.distLstActdateValue1 = distLstActdateValue1;
	}



	public String getDistLstActdateValue2() {
		return distLstActdateValue2;
	}



	public void setDistLstActdateValue2(String distLstActdateValue2) {
		this.distLstActdateValue2 = distLstActdateValue2;
	}



	public String getDistLstActdateOptions() {
		return distLstActdateOptions;
	}



	public void setDistLstActdateOptions(String distLstActdateOptions) {
		this.distLstActdateOptions = distLstActdateOptions;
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
	
	


}