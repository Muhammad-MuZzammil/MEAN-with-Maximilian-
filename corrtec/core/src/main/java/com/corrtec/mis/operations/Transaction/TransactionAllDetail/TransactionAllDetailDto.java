package com.corrtec.mis.operations.Transaction.TransactionAllDetail;

import java.math.BigDecimal;
import java.util.Date;

public class TransactionAllDetailDto {
	
	public String curentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	
	public String contractRefNoName;
	public String contractRefNoValue;
	public String contractRefNoOptions;
	
	public String otherRefNoName;
	public String otherRefNoValue;
	public String otherRefNoOptions;
	
	public String tfsLcNoName;
	public String tfsLcfNoValue;
	public String tfsLcNoOptions;
	
	 public String ctrySysSeq; 				// TODO
	 public String ctryName;

	 public String beneHOctrySysSeq; 				// TODO
     public String beneHOctryName;

     public String dcrRegionName;
     public long dcrRegionValue;
     public String dcrRegionOptions;

     public String icrRegionName;
     public long icrRegionValue;
     public String icrRegionOptions;

     public String siteName;
     public long siteValue;
     public String siteOptions;
     
     public String sectorName;
     public long sectorValue;
     public String sectorOptions;

     public String counterpartyName;
     public long counterpartyValue;
     public String counterpartyOptions;

     public String customerName;
     public long customerValue;
     public String customerOptions;
     
     public String productName;
     public long productValue;
     public String productOptions;

     public String valuedateName;
     public String valuedateValue1;
     public String valuedateValue2;
     public String valuedateOptions;
     
     public String productTypeName;
     public long productTypeValue;
     public String productTypeOptions;
     
     public String transactionTypeName;
     public String transactionType;

     public String lastShipmentdateName;
     public String lastShipmentdateValue1;
     public String lastShipmentdateValue2;
     public String lastShipmentdateOptions;

     public String counterpartyTypeName;
     public long counterpartyTypeValue;
     public String counterpartyTypeOptions;

     public String exposuredateName;
     public String exposuredateValue1;
     public String exposuredateValue2;
     public String exposuredateOptions;

     public String maturitydateName;
     public String maturitydateValue1;
     public String maturitydateValue2;
     public String maturitydateOptions;

     public String currencyName;
     public long currencyValue;
     public String currencyOptions;

     public String amountName;
     public BigDecimal amountValue1;
     public BigDecimal amountValue2;
     public String amountOptions;

     public String dcrexposureName;
     public BigDecimal dcrexposureValue1; 				// TODO
     public BigDecimal dcrexposureValue2;
     public String dcrexposureOptions;

     public String counterpartyexposureName;
     public BigDecimal counterpartyexposureValue1; 				// TODO
     public BigDecimal counterpartyexposureValue2;
     public String counterpartyexposureOptions;

     public String icrexposureName;
     public BigDecimal icrexposureValue1; 				// TODO
     public BigDecimal icrexposureValue2;
     public String icrexposureOptions;

     public String totalmarginName;
     public BigDecimal totalmarginValue1; 				// TODO
     public BigDecimal totalmarginValue2;
     public String totalmarginOptions;

     public String maturityscheduleCreated; 				// TODO

     public String collateralTypeName;
     public long collateralTypeValue; 				// TODO
     public String collateralTypeOptions;

     public String reservationRequiredName;
 	 public long reservationRequired; // This is for reservation required field.

//     public String autoRenewal;

     public String beneficiaryName;
     public long beneficiaryValue;
     public String beneficiaryOptions;

     public String reportType;

     public String reportOutput;

     public String statusName;
     public String statusValue;

     public String fileName;
     
     public long rptSysSeq;
 	
     public long tblId;
 	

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

	public String getContractRefNoName() {
		return contractRefNoName;
	}

	public void setContractRefNoName(String contractRefNoName) {
		this.contractRefNoName = contractRefNoName;
	}

	public String getContractRefNoValue() {
		return contractRefNoValue;
	}

	public void setContractRefNoValue(String contractRefNoValue) {
		this.contractRefNoValue = contractRefNoValue;
	}

	public String getContractRefNoOptions() {
		return contractRefNoOptions;
	}

	public void setContractRefNoOptions(String contractRefNoOptions) {
		this.contractRefNoOptions = contractRefNoOptions;
	}

	public String getOtherRefNoName() {
		return otherRefNoName;
	}

	public void setOtherRefNoName(String otherRefNoName) {
		this.otherRefNoName = otherRefNoName;
	}

	public String getOtherRefNoValue() {
		return otherRefNoValue;
	}

	public void setOtherRefNoValue(String otherRefNoValue) {
		this.otherRefNoValue = otherRefNoValue;
	}

	public String getOtherRefNoOptions() {
		return otherRefNoOptions;
	}

	public void setOtherRefNoOptions(String otherRefNoOptions) {
		this.otherRefNoOptions = otherRefNoOptions;
	}

	public String getTfsLcNoName() {
		return tfsLcNoName;
	}

	public void setTfsLcNoName(String tfsLcNoName) {
		this.tfsLcNoName = tfsLcNoName;
	}

	public String getTfsLcfNoValue() {
		return tfsLcfNoValue;
	}

	public void setTfsLcfNoValue(String tfsLcfNoValue) {
		this.tfsLcfNoValue = tfsLcfNoValue;
	}

	public String getTfsLcNoOptions() {
		return tfsLcNoOptions;
	}

	public void setTfsLcNoOptions(String tfsLcNoOptions) {
		this.tfsLcNoOptions = tfsLcNoOptions;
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

	public String getBeneHOctrySysSeq() {
		return beneHOctrySysSeq;
	}

	public void setBeneHOctrySysSeq(String beneHOctrySysSeq) {
		this.beneHOctrySysSeq = beneHOctrySysSeq;
	}

	public String getBeneHOctryName() {
		return beneHOctryName;
	}

	public void setBeneHOctryName(String beneHOctryName) {
		this.beneHOctryName = beneHOctryName;
	}

	public String getDcrRegionName() {
		return dcrRegionName;
	}

	public void setDcrRegionName(String dcrRegionName) {
		this.dcrRegionName = dcrRegionName;
	}

	public long getDcrRegionValue() {
		return dcrRegionValue;
	}

	public void setDcrRegionValue(long dcrRegionValue) {
		this.dcrRegionValue = dcrRegionValue;
	}

	public String getDcrRegionOptions() {
		return dcrRegionOptions;
	}

	public void setDcrRegionOptions(String dcrRegionOptions) {
		this.dcrRegionOptions = dcrRegionOptions;
	}

	public String getIcrRegionName() {
		return icrRegionName;
	}

	public void setIcrRegionName(String icrRegionName) {
		this.icrRegionName = icrRegionName;
	}

	public long getIcrRegionValue() {
		return icrRegionValue;
	}

	public void setIcrRegionValue(long icrRegionValue) {
		this.icrRegionValue = icrRegionValue;
	}

	public String getIcrRegionOptions() {
		return icrRegionOptions;
	}

	public void setIcrRegionOptions(String icrRegionOptions) {
		this.icrRegionOptions = icrRegionOptions;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public long getSiteValue() {
		return siteValue;
	}

	public void setSiteValue(long siteValue) {
		this.siteValue = siteValue;
	}

	public String getSiteOptions() {
		return siteOptions;
	}

	public void setSiteOptions(String siteOptions) {
		this.siteOptions = siteOptions;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public long getSectorValue() {
		return sectorValue;
	}

	public void setSectorValue(long sectorValue) {
		this.sectorValue = sectorValue;
	}

	public String getSectorOptions() {
		return sectorOptions;
	}

	public void setSectorOptions(String sectorOptions) {
		this.sectorOptions = sectorOptions;
	}

	public String getCounterpartyName() {
		return counterpartyName;
	}

	public void setCounterpartyName(String counterpartyName) {
		this.counterpartyName = counterpartyName;
	}

	public long getCounterpartyValue() {
		return counterpartyValue;
	}

	public void setCounterpartyValue(long counterpartyValue) {
		this.counterpartyValue = counterpartyValue;
	}

	public String getCounterpartyOptions() {
		return counterpartyOptions;
	}

	public void setCounterpartyOptions(String counterpartyOptions) {
		this.counterpartyOptions = counterpartyOptions;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public long getCustomerValue() {
		return customerValue;
	}

	public void setCustomerValue(long customerValue) {
		this.customerValue = customerValue;
	}

	public String getCustomerOptions() {
		return customerOptions;
	}

	public void setCustomerOptions(String customerOptions) {
		this.customerOptions = customerOptions;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public long getProductValue() {
		return productValue;
	}

	public void setProductValue(long productValue) {
		this.productValue = productValue;
	}

	public String getProductOptions() {
		return productOptions;
	}

	public void setProductOptions(String productOptions) {
		this.productOptions = productOptions;
	}

	public String getValuedateName() {
		return valuedateName;
	}

	public void setValuedateName(String valuedateName) {
		this.valuedateName = valuedateName;
	}

	public String getValuedateValue1() {
		return valuedateValue1;
	}

	public void setValuedateValue1(String valuedateValue1) {
		this.valuedateValue1 = valuedateValue1;
	}

	public String getValuedateValue2() {
		return valuedateValue2;
	}

	public void setValuedateValue2(String valuedateValue2) {
		this.valuedateValue2 = valuedateValue2;
	}

	public String getValuedateOptions() {
		return valuedateOptions;
	}

	public void setValuedateOptions(String valuedateOptions) {
		this.valuedateOptions = valuedateOptions;
	}

	public String getProductTypeName() {
		return productTypeName;
	}

	public void setProductTypeName(String productTypeName) {
		this.productTypeName = productTypeName;
	}

	public long getProductTypeValue() {
		return productTypeValue;
	}

	public void setProductTypeValue(long productTypeValue) {
		this.productTypeValue = productTypeValue;
	}

	public String getProductTypeOptions() {
		return productTypeOptions;
	}

	public void setProductTypeOptions(String productTypeOptions) {
		this.productTypeOptions = productTypeOptions;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getLastShipmentdateName() {
		return lastShipmentdateName;
	}

	public void setLastShipmentdateName(String lastShipmentdateName) {
		this.lastShipmentdateName = lastShipmentdateName;
	}

	public String getLastShipmentdateValue1() {
		return lastShipmentdateValue1;
	}

	public void setLastShipmentdateValue1(String lastShipmentdateValue1) {
		this.lastShipmentdateValue1 = lastShipmentdateValue1;
	}

	public String getLastShipmentdateValue2() {
		return lastShipmentdateValue2;
	}

	public void setLastShipmentdateValue2(String lastShipmentdateValue2) {
		this.lastShipmentdateValue2 = lastShipmentdateValue2;
	}

	public String getLastShipmentdateOptions() {
		return lastShipmentdateOptions;
	}

	public void setLastShipmentdateOptions(String lastShipmentdateOptions) {
		this.lastShipmentdateOptions = lastShipmentdateOptions;
	}

	public String getCounterpartyTypeName() {
		return counterpartyTypeName;
	}

	public void setCounterpartyTypeName(String counterpartyTypeName) {
		this.counterpartyTypeName = counterpartyTypeName;
	}

	public long getCounterpartyTypeValue() {
		return counterpartyTypeValue;
	}

	public void setCounterpartyTypeValue(long counterpartyTypeValue) {
		this.counterpartyTypeValue = counterpartyTypeValue;
	}

	public String getCounterpartyTypeOptions() {
		return counterpartyTypeOptions;
	}

	public void setCounterpartyTypeOptions(String counterpartyTypeOptions) {
		this.counterpartyTypeOptions = counterpartyTypeOptions;
	}

	public String getExposuredateName() {
		return exposuredateName;
	}

	public void setExposuredateName(String exposuredateName) {
		this.exposuredateName = exposuredateName;
	}

	public String getExposuredateValue1() {
		return exposuredateValue1;
	}

	public void setExposuredateValue1(String exposuredateValue) {
		this.exposuredateValue1 = exposuredateValue;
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

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public long getCurrencyValue() {
		return currencyValue;
	}

	public void setCurrencyValue(long currencyValue) {
		this.currencyValue = currencyValue;
	}

	public String getCurrencyOptions() {
		return currencyOptions;
	}

	public void setCurrencyOptions(String currencyOptions) {
		this.currencyOptions = currencyOptions;
	}

	public String getAmountName() {
		return amountName;
	}

	public void setAmountName(String amountName) {
		this.amountName = amountName;
	}

	public BigDecimal getAmountValue1() {
		return amountValue1;
	}

	public void setAmountValue1(BigDecimal amountValue1) {
		this.amountValue1 = amountValue1;
	}

	public BigDecimal getAmountValue2() {
		return amountValue2;
	}

	public void setAmountValue2(BigDecimal amountValue2) {
		this.amountValue2 = amountValue2;
	}

	public String getAmountOptions() {
		return amountOptions;
	}

	public void setAmountOptions(String amountOptions) {
		this.amountOptions = amountOptions;
	}

	public String getDcrexposureName() {
		return dcrexposureName;
	}

	public void setDcrexposureName(String dcrexposureName) {
		this.dcrexposureName = dcrexposureName;
	}

	public BigDecimal getDcrexposureValue1() {
		return dcrexposureValue1;
	}

	public void setDcrexposureValue1(BigDecimal dcrexposureValue1) {
		this.dcrexposureValue1 = dcrexposureValue1;
	}

	public BigDecimal getDcrexposureValue2() {
		return dcrexposureValue2;
	}

	public void setDcrexposureValue2(BigDecimal dcrexposureValue2) {
		this.dcrexposureValue2 = dcrexposureValue2;
	}

	public String getDcrexposureOptions() {
		return dcrexposureOptions;
	}

	public void setDcrexposureOptions(String dcrexposureOptions) {
		this.dcrexposureOptions = dcrexposureOptions;
	}

	public String getCounterpartyexposureName() {
		return counterpartyexposureName;
	}

	public void setCounterpartyexposureName(String counterpartyexposureName) {
		this.counterpartyexposureName = counterpartyexposureName;
	}

	public BigDecimal getCounterpartyexposureValue1() {
		return counterpartyexposureValue1;
	}

	public void setCounterpartyexposureValue1(BigDecimal counterpartyexposureValue1) {
		this.counterpartyexposureValue1 = counterpartyexposureValue1;
	}

	public BigDecimal getCounterpartyexposureValue2() {
		return counterpartyexposureValue2;
	}

	public void setCounterpartyexposureValue2(BigDecimal counterpartyexposureValue2) {
		this.counterpartyexposureValue2 = counterpartyexposureValue2;
	}

	public String getCounterpartyexposureOptions() {
		return counterpartyexposureOptions;
	}

	public void setCounterpartyexposureOptions(String counterpartyexposureOptions) {
		this.counterpartyexposureOptions = counterpartyexposureOptions;
	}

	public String getIcrexposureName() {
		return icrexposureName;
	}

	public void setIcrexposureName(String icrexposureName) {
		this.icrexposureName = icrexposureName;
	}

	public BigDecimal getIcrexposureValue1() {
		return icrexposureValue1;
	}

	public void setIcrexposureValue1(BigDecimal icrexposureValue1) {
		this.icrexposureValue1 = icrexposureValue1;
	}

	public BigDecimal getIcrexposureValue2() {
		return icrexposureValue2;
	}

	public void setIcrexposureValue2(BigDecimal icrexposureValue2) {
		this.icrexposureValue2 = icrexposureValue2;
	}

	public String getIcrexposureOptions() {
		return icrexposureOptions;
	}

	public void setIcrexposureOptions(String icrexposureOptions) {
		this.icrexposureOptions = icrexposureOptions;
	}

	public String getTotalmarginName() {
		return totalmarginName;
	}

	public void setTotalmarginName(String totalmarginName) {
		this.totalmarginName = totalmarginName;
	}

	public BigDecimal getTotalmarginValue1() {
		return totalmarginValue1;
	}

	public void setTotalmarginValue1(BigDecimal totalmarginValue1) {
		this.totalmarginValue1 = totalmarginValue1;
	}

	public BigDecimal getTotalmarginValue2() {
		return totalmarginValue2;
	}

	public void setTotalmarginValue2(BigDecimal totalmarginValue2) {
		this.totalmarginValue2 = totalmarginValue2;
	}

	public String getTotalmarginOptions() {
		return totalmarginOptions;
	}

	public void setTotalmarginOptions(String totalmarginOptions) {
		this.totalmarginOptions = totalmarginOptions;
	}

	public String getMaturityscheduleCreated() {
		return maturityscheduleCreated;
	}

	public void setMaturityscheduleCreated(String maturityscheduleCreated) {
		this.maturityscheduleCreated = maturityscheduleCreated;
	}

	public String getCollateralTypeName() {
		return collateralTypeName;
	}

	public void setCollateralTypeName(String collateralTypeName) {
		this.collateralTypeName = collateralTypeName;
	}

	public long getCollateralTypeValue() {
		return collateralTypeValue;
	}

	public void setCollateralTypeValue(long collateralTypeValue) {
		this.collateralTypeValue = collateralTypeValue;
	}

	public String getCollateralTypeOptions() {
		return collateralTypeOptions;
	}

	public void setCollateralTypeOptions(String collateralTypeOptions) {
		this.collateralTypeOptions = collateralTypeOptions;
	}

	

	public long getReservationRequired() {
		return reservationRequired;
	}

	public void setReservationRequired(long reservationRequired) {
		this.reservationRequired = reservationRequired;
	}

	
	public String getReservationRequiredName() {
		return reservationRequiredName;
	}

	public void setReservationRequiredName(String reservationRequiredName) {
		this.reservationRequiredName = reservationRequiredName;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public long getBeneficiaryValue() {
		return beneficiaryValue;
	}

	public void setBeneficiaryValue(long beneficiaryValue) {
		this.beneficiaryValue = beneficiaryValue;
	}

	public String getBeneficiaryOptions() {
		return beneficiaryOptions;
	}

	public void setBeneficiaryOptions(String beneficiaryOptions) {
		this.beneficiaryOptions = beneficiaryOptions;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	

	public String getReportOutput() {
		return reportOutput;
	}

	public void setReportOutput(String reportOutput) {
		this.reportOutput = reportOutput;
	}

	public String getStatusValue() {
		return statusValue;
	}

	public void setStatusValue(String statusValue) {
		this.statusValue = statusValue;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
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

	public String getTransactionTypeName() {
		return transactionTypeName;
	}

	public void setTransactionTypeName(String transactionTypeName) {
		this.transactionTypeName = transactionTypeName;
	}
     
	
     
     

}
