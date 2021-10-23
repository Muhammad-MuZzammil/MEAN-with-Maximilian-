package com.corrtec.corrrisk.common.dealappstatus;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

@Entity
@Table(name = "DL_APP_STATUS", schema = "CRLMTMETA")
public class DealAppStatusModel implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_STS_ID", unique = true, nullable = false, precision = 22)
	private long sysSeq;
	
	@Column(name = "STATUS", nullable = true)
	private Long status;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel recStatus;
	
	@Column(name = "APP_SEC_STATUS", nullable = true)
	public Long appSecStatus;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "APP_SEC_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel recAppSecStatus;
	
	@Column(name = "CHANGE_LST_ACTION_STATUS", nullable = true)
	public Long changeLstActnStatus;
	
	@Column(name = "EXEC_WF", nullable = true)
	public Long callRollBack;
	
	
	
}
