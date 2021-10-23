package com.corrtec.core.configuration.ruleEngine.sysfield;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;



@SuppressWarnings("serial")

public class SysFieldLookupDto  implements Serializable{
	
	private Long sysSeq;
	
	private Long tableID;
	
	private String tableName;
	
	private String fieldName;
	
	private String fieldCaption;
	
	private String fieldDataType;
	
	private Integer isEnabled;
	
	private Integer isAudit;
	
	private Long relColSysSeq;
	
	private Long relObjSysSeq;
	
	private Integer isRotine;
	
	private String pakgName;
	
	private Integer isLookup;
	
	private Integer isPK;
	
	private Integer isRoleField;
	
	private Integer isDealShieldingField;
	
	private Integer isDescription;
	
	private Integer displayOrder;
	
	private String schemaName;
	
	private String parent;
	
	
	public SysFieldLookupDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SysFieldLookupDto(Long sysSeq, Long tableID, String tableName, String fieldName, String fieldCaption,
			String fieldDataType, Integer isEnabled, Integer isAudit, Long relColSysSeq, Long relObjSysSeq,
			Integer isRotine, String pakgName, Integer isLookup, Integer isPK, Integer isRoleField,
			Integer isDealShieldingField, Integer isDescription, Integer displayOrder, String schemaName, String parent) {
		super();
		this.sysSeq = sysSeq;
		this.tableID = tableID;
		this.tableName = tableName;
		this.fieldName = fieldName;
		this.fieldCaption = fieldCaption;
		this.fieldDataType = fieldDataType;
		this.isEnabled = isEnabled;
		this.isAudit = isAudit;
		this.relColSysSeq = relColSysSeq;
		this.relObjSysSeq = relObjSysSeq;
		this.isRotine = isRotine;
		this.pakgName = pakgName;
		this.isLookup = isLookup;
		this.isPK = isPK;
		this.isRoleField = isRoleField;
		this.isDealShieldingField = isDealShieldingField;
		this.isDescription = isDescription;
		this.displayOrder = displayOrder;
		this.schemaName = schemaName;
		this.parent = parent;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getTableID() {
		return tableID;
	}

	public void setTableID(Long tableID) {
		this.tableID = tableID;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldCaption() {
		return fieldCaption;
	}

	public void setFieldCaption(String fieldCaption) {
		this.fieldCaption = fieldCaption;
	}

	public String getFieldDataType() {
		return fieldDataType;
	}

	public void setFieldDataType(String fieldDataType) {
		this.fieldDataType = fieldDataType;
	}

	public Integer getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(Integer isEnabled) {
		this.isEnabled = isEnabled;
	}

	public Integer getIsAudit() {
		return isAudit;
	}

	public void setIsAudit(Integer isAudit) {
		this.isAudit = isAudit;
	}

	public Long getRelColSysSeq() {
		return relColSysSeq;
	}

	public void setRelColSysSeq(Long relColSysSeq) {
		this.relColSysSeq = relColSysSeq;
	}

	public Long getRelObjSysSeq() {
		return relObjSysSeq;
	}

	public void setRelObjSysSeq(Long relObjSysSeq) {
		this.relObjSysSeq = relObjSysSeq;
	}

	public Integer getIsRotine() {
		return isRotine;
	}

	public void setIsRotine(Integer isRotine) {
		this.isRotine = isRotine;
	}

	public String getPakgName() {
		return pakgName;
	}

	public void setPakgName(String pakgName) {
		this.pakgName = pakgName;
	}

	public Integer getIsLookup() {
		return isLookup;
	}

	public void setIsLookup(Integer isLookup) {
		this.isLookup = isLookup;
	}

	public Integer getIsPK() {
		return isPK;
	}

	public void setIsPK(Integer isPK) {
		this.isPK = isPK;
	}

	public Integer getIsRoleField() {
		return isRoleField;
	}

	public void setIsRoleField(Integer isRoleField) {
		this.isRoleField = isRoleField;
	}

	public Integer getIsDealShieldingField() {
		return isDealShieldingField;
	}

	public void setIsDealShieldingField(Integer isDealShieldingField) {
		this.isDealShieldingField = isDealShieldingField;
	}

	public Integer getIsDescription() {
		return isDescription;
	}

	public void setIsDescription(Integer isDescription) {
		this.isDescription = isDescription;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getSchemaName() {
		return schemaName;
	}

	public void setSchemaName(String schemaName) {
		this.schemaName = schemaName;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}
	
	
	
	
}
