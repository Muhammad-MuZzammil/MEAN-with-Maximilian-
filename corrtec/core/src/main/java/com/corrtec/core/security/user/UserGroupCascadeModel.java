package com.corrtec.core.security.user;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.security.usergroup.UserGroupModel;

/**
 * This is the POJO / model class for storing a many-to-many cascade link between User and User Group entities. <br>
 * It has mandatory (Many-To-One) relationships with both the User and User Group entities. 
 * 
 * @author Shahid Siddiqui 
 * @see com.corrtec.core.security.user.UserModel
 * @see com.corrtec.core.security.usergroup.UserGroupModel
 */
@Entity
@Table(name = "GRP_USR", schema = "CRSETUPADMIN")
public class UserGroupCascadeModel implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "GRP_USR_SYS_SEQ")
	private long sysSeq;

	@Column(name = "GRP_SYS_SEQ")
	private long groupSysSeq;

	@Column(name = "USR_ID")
	private long userSysSeq;

	@ManyToOne()
	@JoinColumn(name = "USR_ID", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel user;

	@ManyToOne()
	@JoinColumn(name = "GRP_SYS_SEQ", referencedColumnName = "GRP_SYS_SEQ", insertable = false, updatable = false)
	private UserGroupModel userGroupModelPrnt;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getGroupSysSeq() {
		return groupSysSeq;
	}

	public void setGroupSysSeq(long groupSysSeq) {
		this.groupSysSeq = groupSysSeq;
	}

	public long getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(long userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public UserModel getUser() {
		return user;
	}

	public void setUser(UserModel user) {
		this.user = user;
	}

	public UserGroupModel getUserGroupModelPrnt() {
		return userGroupModelPrnt;
	}

	public void setUserGroupModelPrnt(UserGroupModel userGroupModelPrnt) {
		this.userGroupModelPrnt = userGroupModelPrnt;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (groupSysSeq ^ (groupSysSeq >>> 32));
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((user == null) ? 0 : user.hashCode());
		result = prime * result + ((userGroupModelPrnt == null) ? 0 : userGroupModelPrnt.hashCode());
		result = prime * result + (int) (userSysSeq ^ (userSysSeq >>> 32));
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
		UserGroupCascadeModel other = (UserGroupCascadeModel) obj;
		if (groupSysSeq != other.groupSysSeq)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (user == null) {
			if (other.user != null)
				return false;
		} else if (!user.equals(other.user))
			return false;
		if (userGroupModelPrnt == null) {
			if (other.userGroupModelPrnt != null)
				return false;
		} else if (!userGroupModelPrnt.equals(other.userGroupModelPrnt))
			return false;
		if (userSysSeq != other.userSysSeq)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "UserGroupCascadeModel [sysSeq=" + sysSeq + ", groupSysSeq=" + groupSysSeq + ", userSysSeq=" + userSysSeq
				+ ", user=" + user + ", userGroupModelPrnt=" + userGroupModelPrnt + "]";
	}

	

}
