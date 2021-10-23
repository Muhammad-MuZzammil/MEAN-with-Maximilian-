package com.corrtec.core.security.groupprivilege;

import java.util.List;

import javax.persistence.Column;



public class GroupPrivilegeDto {

	
	private Long sysSeq;
	private Long policySysSeq;
	private Long groupSysSeq;
	private Long tableId;
	private Long taskId;
	private long sysTableTaskSysSeq;
	

	// DISPLAY NEED
	private boolean expanded;
	private boolean selected;
	private String text;
	private String id;
	private String parentId;
	
	
	
	
	List<GroupPrivilegeDto> items;


	public GroupPrivilegeDto( String id, String descr, boolean isSelected) {
		super();
		this.sysSeq = null;
		this.policySysSeq = null;
		this.groupSysSeq = null;
		this.tableId = null;
		this.taskId = null;
		this.selected = isSelected;
		text = descr;
		this.id = id;
		this.parentId = null;
	}
	
	public GroupPrivilegeDto( String id, String parentId, String descr, boolean isSelected) {
		super();
		this.sysSeq = null;
		this.policySysSeq = null;
		this.groupSysSeq = null;
		this.tableId = null;
		this.taskId = null;
		this.selected = isSelected;
		text = descr;
		this.id = id;
		this.parentId = parentId;
	}
	

	public GroupPrivilegeDto(String id, String parentId, String descr, boolean isSelected, 
							long sysSeq, long policySysSeq, long groupSysSeq, long tableId, long taskId, long sysTableTaskSysSeq
			) {
		super();
		this.sysSeq = sysSeq;
		this.policySysSeq = policySysSeq;
		this.groupSysSeq = groupSysSeq;
		this.tableId = tableId;
		this.taskId = taskId;
		this.selected = isSelected;
		text = descr;
		this.id = id;
		this.parentId = parentId;
		this.sysTableTaskSysSeq = sysTableTaskSysSeq;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public Long getGroupSysSeq() {
		return groupSysSeq;
	}

	public void setGroupSysSeq(Long groupSysSeq) {
		this.groupSysSeq = groupSysSeq;
	}

	public Long getTableId() {
		return tableId;
	}

	public void setTableId(Long tableId) {
		this.tableId = tableId;
	}

	public Long getTaskId() {
		return taskId;
	}

	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}

	public boolean isExpanded() {
		return expanded;
	}

	public void setExpanded(boolean expanded) {
		this.expanded = expanded;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public List<GroupPrivilegeDto> getItems() {
		return items;
	}

	public void setItems(List<GroupPrivilegeDto> items) {
		this.items = items;
	}
	
	public long getSysTableTaskSysSeq() {
		return sysTableTaskSysSeq;
	}

	public void setSysTableTaskSysSeq(long sysTableTaskSysSeq) {
		this.sysTableTaskSysSeq = sysTableTaskSysSeq;
	}

	@Override
	public String toString() {
		return "GroupPrivilegeDto [sysSeq=" + sysSeq + ", policySysSeq=" + policySysSeq + ", groupSysSeq=" + groupSysSeq
				+ ", tableId=" + tableId + ", taskId=" + taskId + ", sysTableTaskSysSeq=" + sysTableTaskSysSeq
				+ ", expanded=" + expanded + ", selected=" + selected + ", text=" + text + ", id=" + id + ", parentId="
				+ parentId + ", items=" + items + "]";
	}




	
	


	
	
	
	
	
	
}
