/**
 * 
 */
package com.corrtec.core.common.metaobjects.systabletask;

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
import com.fasterxml.jackson.annotation.JsonIgnore;


/**
 * @author SGD
 *
 */


@Entity
@Table(name="SYSTBLTSK", schema="crsetupadmin")
public class SysTableTaskModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="SYSTBLETSK_SYS_SEQ")
	@JsonIgnore
	private long tblTskId;

	@Column(name="TBL_ID")
	private long tblId;
	
	@Column(name="TBL_ID2")
	private long tblId2;


	@Column(name="TSK_ID")
	private long tskId;

	@Column(name="APP_STS")
	private String appStatus;

	
	public SysTableTaskModel() {
	}


	public long getTblTskId() {
		return tblTskId;
	}


	public void setTblTskId(long tblTskId) {
		this.tblTskId = tblTskId;
	}


	public long getTblId() {
		return tblId;
	}


	public void setTblId(long tblId) {
		this.tblId = tblId;
	}


	public long getTskId() {
		return tskId;
	}


	public void setTskId(long tskId) {
		this.tskId = tskId;
	}


	public String getAppStatus() {
		return appStatus;
	}


	public void setAppStatus(String appStatus) {
		this.appStatus = appStatus;
	}


	public long getTblId2() {
		return tblId2;
	}


	public void setTblId2(long tblId2) {
		this.tblId2 = tblId2;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((appStatus == null) ? 0 : appStatus.hashCode());
		result = prime * result + (int) (tblId ^ (tblId >>> 32));
		result = prime * result + (int) (tblId2 ^ (tblId2 >>> 32));
		result = prime * result + (int) (tblTskId ^ (tblTskId >>> 32));
		result = prime * result + (int) (tskId ^ (tskId >>> 32));
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SysTableTaskModel other = (SysTableTaskModel) obj;
		if (appStatus == null) {
			if (other.appStatus != null)
				return false;
		} else if (!appStatus.equals(other.appStatus))
			return false;
		if (tblId != other.tblId)
			return false;
		if (tblId2 != other.tblId2)
			return false;
		if (tblTskId != other.tblTskId)
			return false;
		if (tskId != other.tskId)
			return false;
		return true;
	}

	
}

