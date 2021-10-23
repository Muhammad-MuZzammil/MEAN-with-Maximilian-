/**
 * 
 */
package com.corrtec.corrrisk.daa.common;

import java.math.BigDecimal;

/**
 * This Dto would provide the data for the exposure section of detail screens of
 * all deal types (Transaction, Distribution, Part. Bought etc)
 * 
 * @author Asad Sheikh
 * @see com.corrtec.corrrisk.transaction.TransactionModel
 * @see com.corrtec.corrrisk.distribution.DistributionModel
 *
 */

public class DAALimitExposureDto {

	private long dealSysSeq;
	private long dealDAASysSeq;

	private String dealDAActorTypeCode;
	private String dealDAActorTypeName;

	private String dealDAActorCode;
	private String dealDAActorName;

	private String limitTypeCode;
	private String limitTypeName;

	private Byte isGrossLmt;

	private BigDecimal exposureAmount;
	private BigDecimal exposureAmountCv;

	private BigDecimal exposureAmount2;
	private BigDecimal exposureAmountCv2;

	// This property should NOT be included in the Constructor (using the fields)
	// because
	// it cannot be returned from the DB / Repository, and it has to be calculated
	// from the service layer.
	private String gridHeader;
	public String ccyName;
	public String sysCcyName;
	public String countervalue;

	public Integer actorSort;
	public Integer sortGroupIndex;

	public DAALimitExposureDto() {

	}

	// a) Do not use the property "gridHeader" in this constructor.

	// b) The use of java.lang.Number (for Net and Gross exposures) is a must
	// because:
	// 1) The underlying JPQL uses CASE WHEN statements which returns double type
	// data.
	// 2) double cannot be directly translated to BigDecimal, it has to be the
	// parent
	// class (Number) from which both BigDecimal and Double inherit.
	public DAALimitExposureDto(long dealSysSeq, long dealDAASysSeq, String dealDAActorTypeCode,
			String dealDAActorTypeName, String dealDAActorCode, String dealDAActorName, String limitTypeCode,
			String limitTypeName, Byte isGrossLmt, Number exposureAmount, Number exposureAmountCv,
			Number exposureAmount2, Number exposureAmountCv2, Integer actorSort, Integer sortGroupIndex) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.dealDAASysSeq = dealDAASysSeq;
		this.dealDAActorTypeCode = dealDAActorTypeCode;
		this.dealDAActorTypeName = dealDAActorTypeName;
		this.dealDAActorCode = dealDAActorCode;
		this.dealDAActorName = dealDAActorName;
		this.limitTypeCode = limitTypeCode;
		this.limitTypeName = limitTypeName;
		this.isGrossLmt = isGrossLmt;
		this.exposureAmount = new BigDecimal(exposureAmount.toString());
		this.exposureAmountCv = new BigDecimal(exposureAmountCv.toString());
		this.exposureAmount2 = new BigDecimal(exposureAmount2.toString());
		this.exposureAmountCv2 = new BigDecimal(exposureAmountCv2.toString());
		this.actorSort = actorSort;
		this.sortGroupIndex = sortGroupIndex;
	}

	public Byte getIsGrossLmt() {
		return isGrossLmt;
	}

	public void setIsGrossLmt(Byte isGrossLmt) {
		this.isGrossLmt = isGrossLmt;
	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public long getDealDAASysSeq() {
		return dealDAASysSeq;
	}

	public void setDealDAASysSeq(long dealDAASysSeq) {
		this.dealDAASysSeq = dealDAASysSeq;
	}

	public String getDealDAActorTypeName() {
		return dealDAActorTypeName;
	}

	public void setDealDAActorTypeName(String dealDAActorTypeName) {
		this.dealDAActorTypeName = dealDAActorTypeName;
	}

	public String getLimitTypeCode() {
		return limitTypeCode;
	}

	public void setLimitTypeCode(String limitTypeCode) {
		this.limitTypeCode = limitTypeCode;
	}

	public String getLimitTypeName() {
		return limitTypeName;
	}

	public void setLimitTypeName(String limitTypeName) {
		this.limitTypeName = limitTypeName;
	}

	public BigDecimal getExposureAmount() {
		return exposureAmount;
	}

	public void setExposureAmount(BigDecimal exposureAmount) {
		this.exposureAmount = exposureAmount;
	}

	public BigDecimal getExposureAmountCv() {
		return exposureAmountCv;
	}

	public void setExposureAmountCv(BigDecimal exposureAmountCv) {
		this.exposureAmountCv = exposureAmountCv;
	}

	public String getDealDAActorName() {
		return dealDAActorName;
	}

	public void setDealDAActorName(String dealDAActorName) {
		this.dealDAActorName = dealDAActorName;
	}

	public String getDealDAActorTypeCode() {
		return dealDAActorTypeCode;
	}

	public void setDealDAActorTypeCode(String dealDAActorTypeCode) {
		this.dealDAActorTypeCode = dealDAActorTypeCode;
	}

	public String getDealDAActorCode() {
		return dealDAActorCode;
	}

	public void setDealDAActorCode(String dealDAActorCode) {
		this.dealDAActorCode = dealDAActorCode;
	}

	public BigDecimal getExposureAmount2() {
		return exposureAmount2;
	}

	public void setExposureAmount2(BigDecimal exposureAmount2) {
		this.exposureAmount2 = exposureAmount2;
	}

	public BigDecimal getExposureAmountCv2() {
		return exposureAmountCv2;
	}

	public void setExposureAmountCv2(BigDecimal exposureAmountCv2) {
		this.exposureAmountCv2 = exposureAmountCv2;
	}

	public String getGridHeader() {
		return gridHeader;
	}

	public void setGridHeader(String gridHeader) {
		this.gridHeader = gridHeader;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public String getCountervalue() {
		return countervalue;
	}

	public void setCountervalue(String countervalue) {
		this.countervalue = countervalue;
	}

	public String getSysCcyName() {
		return sysCcyName;
	}

	public void setSysCcyName(String sysCcyName) {
		this.sysCcyName = sysCcyName;
	}

	public Integer getActorSort() {
		return actorSort;
	}

	public void setActorSort(Integer actorSort) {
		this.actorSort = actorSort;
	}

	public Integer getSortGroupIndex() {
		return sortGroupIndex;
	}

	public void setSortGroupIndex(Integer sortGroupIndex) {
		this.sortGroupIndex = sortGroupIndex;
	}

}
