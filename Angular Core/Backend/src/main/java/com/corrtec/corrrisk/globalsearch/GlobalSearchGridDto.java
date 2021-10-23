package com.corrtec.corrrisk.globalsearch;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonFormat;

@SuppressWarnings("serial")
public class GlobalSearchGridDto implements Serializable{
	public Long sysSeq;
	public String cpCode;
	public String dealType;
	public BigDecimal amount;
	public String branchCode;
	public String tfsRefNo; 
	public String cpName;
	public String dcrName;
	public String icrName;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	public Date matDate;
//	public Integer status;
	public Long status;
	public String ccyCode;
	public String statusDescr;
	public Integer menuSysSeq;
	public String routerPath;
	public String actionUrl;
	public Integer fldrCod;	
	public String fldrKey;
	public String stsList;
	//FOR DEAL LOCKING MECHANISM BY NK
	private int islockByOtherUser;
	private int isLock;
	
	public GlobalSearchGridDto()
	{
		
	}
public GlobalSearchGridDto(Long sysSeq, String cpCode, String dealType, BigDecimal amount, String branchCode,
			String tfsRefNo, String cpName, String dcrName, String icrName, Date matDate, Long status, String ccyCode,
			String statusDescr, int islockByOtherUser, int isLock) {
		super();
		this.sysSeq = sysSeq;
		this.cpCode = cpCode;
		this.dealType = dealType;
		this.amount = amount;
		this.branchCode = branchCode;
		this.tfsRefNo = tfsRefNo;
		this.cpName = cpName;
		this.dcrName = dcrName;
		this.icrName = icrName;
		this.matDate = matDate;
		this.status = status;
		this.ccyCode = ccyCode;
		this.statusDescr = statusDescr;
		this.islockByOtherUser = islockByOtherUser;
		this.isLock = isLock;
	}
//	public GlobalSearchGridDto(Long sysSeq, String cpCode, String dealType, BigDecimal amount, String branchCode,
//			String tfsRefNo, String cpName, String dcrName, String icrName, Date matDate, Long status, String ccyCode, String statusDescr) {
//		super();
//		this.sysSeq = sysSeq;
//		this.cpCode = cpCode;
//		this.dealType = dealType;
//		this.amount = amount;
//		this.branchCode = branchCode;
//		this.tfsRefNo = tfsRefNo;
//		this.cpName = cpName;
//		this.dcrName = dcrName;
//		this.icrName = icrName;
//		this.matDate = matDate;
//		this.status = status;
//		this.ccyCode = ccyCode;
//		this.statusDescr = statusDescr;
//	}
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getCpCode() {
		return cpCode;
	}
	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}
	public String getcyCode() {
		return ccyCode;
	}
	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}
	public String getDealType() {
		return dealType;
	}
	public void setDealType(String dealType) {
		this.dealType = dealType;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getTfsRefNo() {
		return tfsRefNo;
	}
	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}
	public String getCpName() {
		return cpName;
	}
	public void setCpName(String cpName) {
		this.cpName = cpName;
	}
	public String getDcrName() {
		return dcrName;
	}
	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
	}
	public String getIcrName() {
		return icrName;
	}
	public void setIcrName(String icrName) {
		this.icrName = icrName;
	}
	public Date getMatDate() {
		return matDate;
	}
	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}
	public Long getStatus() {
		return status;
	}
	public void setStatus(Long status) {
		this.status = status;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public Integer getMenuSysSeq() {
		return menuSysSeq;
	}
	public void setMenuSysSeq(Integer menuSysSeq) {
		this.menuSysSeq = menuSysSeq;
	}
	public String getRouterPath() {
		return routerPath;
	}
	public void setRouterPath(String routerPath) {
		this.routerPath = routerPath;
	}
	public String getActionUrl() {
		return actionUrl;
	}
	public void setActionUrl(String actionUrl) {
		this.actionUrl = actionUrl;
	}
	public Integer getFldrCod() {
		return fldrCod;
	}
	public void setFldrCod(Integer fldrCod) {
		this.fldrCod = fldrCod;
	}
	public String getFldrKey() {
		return fldrKey;
	}
	public void setFldrKey(String fldrKey) {
		this.fldrKey = fldrKey;
	}
	public String getStsList() {
		return stsList;
	}
	public void setStsList(String stsList) {
		this.stsList = stsList;
	}
	public int getIslockByOtherUser() {
		return islockByOtherUser;
	}
	public void setIslockByOtherUser(int islockByOtherUser) {
		this.islockByOtherUser = islockByOtherUser;
	}
	public int getIsLock() {
		return isLock;
	}
	public void setIsLock(int isLock) {
		this.isLock = isLock;
	}
	public String getCcyCode() {
		return ccyCode;
	}		}
