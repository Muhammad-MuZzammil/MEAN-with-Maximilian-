package com.corrtec.corrrisk.common.dealdualoprrule;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;

/**
 * @author Natesh Kumar
 *
 */

@Entity
@Table(schema = "CRLMTMETA", name = "DL_DUAL_OPR_RULE")
public class DealDualOprRuleModel  implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_DUAL_OPR_RULE_SYS_SEQ", unique = true, nullable = false, precision = 22)
	private long sysSeq;
	

	@Column(name = "DL_TYPE_SYS_SEQ",nullable = false, precision = 10)
	private long dlTypeSysSeq;

	//Join Column With SysDealTypeModel
	@ManyToOne(optional = false)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel dealTypeModel;
	
	@Column(name = "STATUS", nullable = false, precision = 10)
	private long status;
	
	//Join with Status Model
	@ManyToOne(optional = false)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@Column(name = "IS_DUAL", nullable = false, precision = 1)
	private Integer isDual;
	
	@Column(name = "IS_DUAL_OPR_BY_SAME_USER", nullable = false,precision = 1)
	private Integer isDualOprBySameUser;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}

	public void setDlTypeSysSeq(long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
	}

	public SysDealtypeModel getDealTypeModel() {
		return dealTypeModel;
	}

	public void setDealTypeModel(SysDealtypeModel dealTypeModel) {
		this.dealTypeModel = dealTypeModel;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public Integer getIsDual() {
		return isDual;
	}

	public void setIsDual(Integer isDual) {
		this.isDual = isDual;
	}

	public Integer getIsDualOprBySameUser() {
		return isDualOprBySameUser;
	}

	public void setIsDualOprBySameUser(Integer isDualOprBySameUser) {
		this.isDualOprBySameUser = isDualOprBySameUser;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	

}
