package com.corrtec.core.common;

import java.util.List;
import java.util.Map;

public class GridRequestObject {
	int page;

	int size;
	boolean requireTotalCount;
	
	Map<String,Object> lookupArgs ;
	
	
	public Map<String, Object> getLookupArgs() {
		return lookupArgs;
	}
	public void setLookupArgs(Map<String, Object> lookupArgs) {
		this.lookupArgs = lookupArgs;
	}

	List<FilterRequest> filter;
	SortRequest sort;

	List<TotalSummaryRequest> totalSummary;

	long tableID;
	long recordID;
	
	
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
	public void setRequireTotalCount(boolean requireTotalCount) {
		this.requireTotalCount = requireTotalCount;
	}
	
	
	public List<FilterRequest> getFilter() {
		return filter;
	}
	public void setFilter(List<FilterRequest> filter) {
		this.filter = filter;
	}
	

	public List<TotalSummaryRequest> getTotalSummary() {
		return totalSummary;
	}
	public void setTotalSummary(List<TotalSummaryRequest> totalSummary) {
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

	public SortRequest getSort() {
		return sort;
	}
	public void setSort(SortRequest sort) {
		this.sort = sort;
	}
	@Override
	public String toString() {
		return "GridRequestObject [page=" + page + ", size=" + size + ", requireTotalCount=" + requireTotalCount
				+ ", lookupArgs=" + lookupArgs + ", filter=" + filter + ", sort=" + sort + ", totalSummary="
				+ totalSummary + ", tableID=" + tableID + ", recordID=" + recordID + "]";
	}

//	@Override
//	public String toString() {
//		return "GridRequestObject [page=" + page + ", size=" + size + ", requireTotalCount=" + requireTotalCount
//				+ ", filter=" + filter + ", sort=" + sort + ", totalSummary=" + totalSummary + ", tableID=" + tableID
//				+ ", recordID=" + recordID + "]";
//	}
//	
//	
	
	



	
	
	


	
	
	
	
}




