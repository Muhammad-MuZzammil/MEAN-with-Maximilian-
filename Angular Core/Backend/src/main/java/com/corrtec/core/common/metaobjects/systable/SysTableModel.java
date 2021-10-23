/**
 * 
 */
package com.corrtec.core.common.metaobjects.systable;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.corrtec.core.common.metaobjects.sysmodule.SysModuleModel;


/**
 * @author .TS
 *
 */


@Entity
@Table(name="Systbl", schema="crsetupadmin")
public class SysTableModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="TBL_ID")
	private long tableId;

	@Column(name="MOD_SYS_SEQ")
	private long moduleSysSeq;

	@Column(name="TBL_DESC")
	private String tableDesc;

	@Column(name="TBL_NAME")
	private String tableName;

	@Column(name = "FEE_APP_AT")
	private boolean feeApplicableAt;
	
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "MOD_SYS_SEQ", referencedColumnName="MOD_SYS_SEQ", insertable = false, updatable = false)
	private SysModuleModel moduleModel;
	
	public SysTableModel() {
	}

	public long getTableId() {
		return tableId;
	}

	public void setTableId(long tableId) {
		this.tableId = tableId;
	}

	public long getModuleSysSeq() {
		return moduleSysSeq;
	}

	public void setModuleSysSeq(long moduleSysSeq) {
		this.moduleSysSeq = moduleSysSeq;
	}

	public String getTableDesc() {
		return tableDesc;
	}

	public void setTableDesc(String tableDesc) {
		this.tableDesc = tableDesc;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public boolean isFeeApplicableAt() {
		return feeApplicableAt;
	}

	public void setFeeApplicableAt(boolean feeApplicableAt) {
		this.feeApplicableAt = feeApplicableAt;
	}

	public SysModuleModel getModuleModel() {
		return moduleModel;
	}

	public void setModuleModel(SysModuleModel moduleModel) {
		this.moduleModel = moduleModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "SysTableModel [tableId=" + tableId + ", moduleSysSeq=" + moduleSysSeq + ", tableDesc=" + tableDesc
				+ ", tableName=" + tableName + ", feeApplicableAt=" + feeApplicableAt + ", moduleModel=" + moduleModel
				+ "]";
	}

	

	
}

