

package com.corrtec.core.configuration.ruleEngine.fieldpriority;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.configuration.ruleEngine.rulemodeappfor.RuleModeAppForModel;
import com.corrtec.core.configuration.ruleEngine.sysfield.SysFieldModel;

/**
* 
* @author m. ali
*
*/
@Entity
@Table(name = "FELD_PRORITY", schema = "crlmtmeta")
public class FieldPriorityModel extends BaseModel{

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "FELD_PRORITY_SYS_SEQ")
	private Long sysSeq;

	@Column(name = "IS_ENABLE")
	private Integer isEnabled;
	
	@Column(name = "RUL_MOD_AF_SYSSEQ")
	private Long ruleModeAFSysSeq;
	
	@Column(name = "TBL_ID")
	private Long tableID;
	
	@Column(name = "FELD_SYSSEQ")
	private Long fieldSysSeq;

	@Column(name = "PERNT")
	private String parent;


	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TBL_ID", referencedColumnName="TBL_ID", insertable = false, updatable = false)
	private SysTableModel sysTableModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "FELD_SYSSEQ", referencedColumnName="FELD_SYSSEQ", insertable = false, updatable = false)
	private SysFieldModel sysFieldModel;

	
	@ManyToOne(optional=true)
	@JoinColumn(name = "RUL_MOD_AF_SYSSEQ", referencedColumnName="RUL_MOD_AF_SYSSEQ", insertable = false, updatable = false)
	private RuleModeAppForModel ruleModeAppForModel;
}



