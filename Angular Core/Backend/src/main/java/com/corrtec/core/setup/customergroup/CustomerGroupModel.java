/**
 * 
 */
package com.corrtec.core.setup.customergroup;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Customer Group'.
 * @author Taimoor Adil
 *
 */

@Entity
@Table(name = "CUSTGRP", schema = "crsetupadmin")
public class CustomerGroupModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CUSTGRP_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified
	@Pattern(regexp="^[A-Za-z0-9]*$", message="{customergroup.customerGroupCode.pattern}")
	@Size(max=16, message="{customergroup.customerGroupCode.size}")
	@NotBlank(message="{customergroup.customerGroupCode.notBlank}")
	@Column(name = "CUSTGRP_CODE", columnDefinition = "VARCHAR2(16)", unique = true) // unique constraint added
	private String customerGroupCode;

	@Size(max=35, message="{customergroup.customerGroupName.size}")
	@NotBlank(message="{customergroup.customerGroupName.notBlank}")
	@Column(name = "CUSTGRP_NAME", length = 35)
	private String customerGroupName;

	@NotNull(message="{customergroup.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CustomerGroupModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCustomerGroupCode() {
		return customerGroupCode;
	}

	public void setCustomerGroupCode(String customerGroupCode) {
		this.customerGroupCode = customerGroupCode;
	}

	public String getCustomerGroupName() {
		return customerGroupName;
	}

	public void setCustomerGroupName(String customerGroupName) {
		this.customerGroupName = customerGroupName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}
	@Override
	public String toString() {
	    return "CustomerGroupModel [sysSeq=" + sysSeq + ", customerGroupCode=" + customerGroupCode
		    + ", customerGroupName=" + customerGroupName + ", status=" + status + ", versionNo=" + versionNo
		    + ", statusModel=" + statusModel + "]";
	}

	@Override
	public int hashCode() {
	    final int prime = 31;
	    int result = super.hashCode();
	    result = prime * result + ((customerGroupCode == null) ? 0 : customerGroupCode.hashCode());
	    result = prime * result + ((customerGroupName == null) ? 0 : customerGroupName.hashCode());
	    result = prime * result + status;
	    result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
	    result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
	    result = prime * result + versionNo;
	    return result;
	}

	@Override
	public boolean equals(Object obj) {
	    if (this == obj)
		return true;
	    if (!super.equals(obj))
		return false;
	    if (getClass() != obj.getClass())
		return false;
	    CustomerGroupModel other = (CustomerGroupModel) obj;
	    if (customerGroupCode == null) {
		if (other.customerGroupCode != null)
		    return false;
	    } else if (!customerGroupCode.equals(other.customerGroupCode))
		return false;
	    if (customerGroupName == null) {
		if (other.customerGroupName != null)
		    return false;
	    } else if (!customerGroupName.equals(other.customerGroupName))
		return false;
	    if (status != other.status)
		return false;
	    if (statusModel == null) {
		if (other.statusModel != null)
		    return false;
	    } else if (!statusModel.equals(other.statusModel))
		return false;
	    if (sysSeq != other.sysSeq)
		return false;
	    if (versionNo != other.versionNo)
		return false;
	    return true;
	}

	

	

}