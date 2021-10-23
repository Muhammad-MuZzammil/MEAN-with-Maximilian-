package com.corrtec.core.configuration.ruleEngine.sysfield;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.configuration.ruleEngine.fieldpriority.FieldPriorityModel;


/**
* 
* @author m. ali
*
*/
@Entity
@Table(name = "SYS_FIELD", schema = "crlmtmeta")


public class SysFieldModel  extends BaseModel{

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "FELD_SYSSEQ")
	private Long sysSeq;
	/*systable Join*/
	@Column(name = "TBL_ID")
	private Long tableID;
	
	@Column(name = "TBL_NAME")
	private String tableName;
	
	@Column(name = "FELD_NAME")
	private String fieldName;
	
	@Column(name = "FELD_CAPSN")
	private String fieldCaption;

	@Column(name = "FELD_DATATYP")
	private String fieldDataType;

	@Column(name = "ISENBL")
	private Integer isEnabled;

	@Column(name = "ISAUDIT")
	private Integer isAudit;
	/*self join*/
	@Column(name = "REL_COL_SYSSEQ")
	private Long relColSysSeq;
	/*systable join*/
	@Column(name = "REL_OBJ_SYSSEQ")
	private Long relObjSysSeq;
	
	@Column(name = "IS_ROT")
	private Integer isRotine;
	
	@Column(name = "PKG_NAME")
	private String pakgName;
	
	@Column(name = "ISLOKUP")
	private Integer isLookup;	
	
	@Column(name = "ISPK")
	private Integer isPK;	
	
	@Column(name = "ISROLEFELD")
	private Integer isRoleField;	
	
	@Column(name = "ISDELSHELDFELD")
	private Integer isDealShieldingField;	
	
	@Column(name = "ISDESC")
	private Integer isDescription;

	@Column(name = "DSPLY_ORDR")
	private Integer displayOrder;
	
	@Column(name = "SCHEMA_NAME")
	private String schemaName;	
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TBL_ID", referencedColumnName="TBL_ID", insertable = false, updatable = false)
	private SysTableModel tableModel;

	@OneToMany(mappedBy = "sysFieldModel", cascade = CascadeType.ALL)
	private List<FieldPriorityModel> fieldPriorityModel;

	
	public List<FieldPriorityModel> getFieldPriorityModel() {
		return fieldPriorityModel;
	}

	public void setFieldPriorityModel(List<FieldPriorityModel> fieldPriorityModel) {
		this.fieldPriorityModel = fieldPriorityModel;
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

	public SysTableModel getTableModel() {
		return tableModel;
	}

	public void setTableModel(SysTableModel tableModel) {
		this.tableModel = tableModel;
	}	
	

	
}
