/**
 * 
 */
package com.corrtec.corrrisk.slac;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author M. Ali
 *
 */
public class OpSLACParamObject {

	long siteID;
	Integer actorType;// // 1010 / 1020
	long actorSysSeq; // // SysSeq - >> 123123 / 123213
	String limitTypeList; // // 'FACTLIMITGROSSSB,FACTLIMITNETSB,OVRALIMITGROSSSB' / NULL
	Integer isShowRelatedActors; //  // 1 / 0 / NULL
	long portfolioSysSeq; // // 23213/ NULL
	long isShowOnlyAvailable; //0 / 1
	double amount; // // 1,232.45 / NULL
	Date expectedMaturityDate; // // DATE /NULL
	long agreementSysSeq; // // Agr Sys Seq / NULL / 0
	String uwSysSeq;  // // Underwriter Sys Seq / NULL / 0
	
	public long getSiteID() {
		return siteID;
	}
	public void setSiteID(long siteID) {
		this.siteID = siteID;
	}
	public long getActorSysSeq() {
		return actorSysSeq;
	}
	public void setActorSysSeq(long actorSysSeq) {
		this.actorSysSeq = actorSysSeq;
	}
	public long getIsShowOnlyAvailable() {
		return isShowOnlyAvailable;
	}
	public void setIsShowOnlyAvailable(long isShowOnlyAvailable) {
		this.isShowOnlyAvailable = isShowOnlyAvailable;
	}
	public Integer getActorType() {
		return actorType;
	}
	public void setActorType(Integer actorType) {
		this.actorType = actorType;
	}
	public String getLimitTypeList() {
		return limitTypeList;
	}
	public void setLimitTypeList(String limitTypeList) {
		this.limitTypeList = limitTypeList;
	}
	public Integer getIsShowRelatedActors() {
		return isShowRelatedActors;
	}
	public void setIsShowRelatedActors(Integer isShowRelatedActors) {
		this.isShowRelatedActors = isShowRelatedActors;
	}
	public long getPortfolioSysSeq() {
		return portfolioSysSeq;
	}
	public void setPortfolioSysSeq(long portfolioSysSeq) {
		this.portfolioSysSeq = portfolioSysSeq;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public long getActorCode() {
		return actorSysSeq;
	}
	public void setActorCode(long actorCode) {
		actorSysSeq = actorCode;
	}
	public Date getExpectedMaturityDate() {
		return expectedMaturityDate;
	}
	public void setExpectedMaturityDate(Date expectedMaturityDate) {
		this.expectedMaturityDate = expectedMaturityDate;
	}
	public long getAgreementSysSeq() {
		return agreementSysSeq;
	}
	public void setAgreementSysSeq(long agreementSysSeq) {
		this.agreementSysSeq = agreementSysSeq;
	}
	public String getUwSysSeq() {
		return uwSysSeq;
	}
	public void setUwSysSeq(String uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	
	
}
