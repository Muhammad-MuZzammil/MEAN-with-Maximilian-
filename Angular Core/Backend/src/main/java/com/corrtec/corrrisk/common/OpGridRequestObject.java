/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.util.List;
import java.util.Map;

/**
 * @author Asad Sheikh
 *
 */
public class OpGridRequestObject {

	int page;

	int size;
	boolean requireTotalCount;

	Map<String, Object> lookupArgs;

	public Map<String, Object> getLookupArgs() {
		return lookupArgs;
	}

	public void setLookupArgs(Map<String, Object> lookupArgs) {
		this.lookupArgs = lookupArgs;
	}

	List<OpFilterRequest> filter;
	OpSortRequest sort;

	List<OpTotalSummaryRequest> totalSummary;

	long tableID;
	long recordID;
	long folderID;
	Integer menuSysSeq;
	Long userSysSeq;
	Long trxSysSeq;
	Long dealSysSeq;
	
	

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public Long getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(Long userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public boolean isRequireTotalCount() {
		return requireTotalCount;
	}

	public long getFolderID() {
		return folderID;
	}

	public void setFolderID(long folderID) {
		this.folderID = folderID;
	}

	public void setRequireTotalCount(boolean requireTotalCount) {
		this.requireTotalCount = requireTotalCount;
	}

	public List<OpFilterRequest> getFilter() {
		return filter;
	}

	public void setFilter(List<OpFilterRequest> filter) {
		this.filter = filter;
	}

	public List<OpTotalSummaryRequest> getTotalSummary() {
		return totalSummary;
	}

	public void setTotalSummary(List<OpTotalSummaryRequest> totalSummary) {
		this.totalSummary = totalSummary;
	}

	public long getTableID() {
		return tableID;
	}

	public void setTableID(long tableID) {
		this.tableID = tableID;
	}

	public long getRecordID() {
		return recordID;
	}

	public void setRecordID(long recordID) {
		this.recordID = recordID;
	}

	public OpSortRequest getSort() {
		return sort;
	}

	public void setSort(OpSortRequest sort) {
		this.sort = sort;
	}

	public Integer getMenuSysSeq() {
		return menuSysSeq;
	}

	public void setMenuSysSeq(Integer menuSysSeq) {
		this.menuSysSeq = menuSysSeq;
	}

}
