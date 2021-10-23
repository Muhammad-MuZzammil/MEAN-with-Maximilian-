package com.corrtec.core.security.user;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.persistence.Version;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.security.user.Role;
import com.corrtec.core.security.site.SiteModel;

/**
 * This is the POJO / model class for security related entity named 'Users'
 * It has mandatory foreign key relationships with Booking Branch / Site entity. Furthermore, there
 * is another One-To-Many relationship with the Group User Cascade entity.
 * 
 * @author Shahid Siddiqui 
 * @see com.corrtec.core.security.site.SiteModel
 * @see com.corrtec.core.security.user.UserGroupCascadeModel
 */

// Unique constraints added
@Entity
@Table(name = "USERS", schema = "CRSETUPADMIN", 
uniqueConstraints = {
	@UniqueConstraint(
			columnNames = { "USERNAME", "SITE_SYS_SEQ"  },
			name = "USERS_UN"
			),
	@UniqueConstraint(
			columnNames = { "USERNAME" },
			name = "USERNAME_UK"
			)
	})
public class UserModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ID")
	private long sysSeq;

	@Column(name = "EMAIL", length = 200)
	private String email;

	 
	@Column(name = "NAME", length = 200)
	private String name;

	 
	@Column(name = "PASSWORD", length = 400)
	private String password;

	 
	@Column(name = "USERNAME", length = 200)
	private String username;

	@Column(name = "CODE", length = 50)
	private String code;

	//@ManyToMany(fetch = FetchType.EAGER)
	//@JoinTable(schema = "crsetupadmin", name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id", insertable = false, updatable = false))
	//private Set<Role> roles = new HashSet<>();

	@Column(name = "SITE_SYS_SEQ")
	private long siteSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SITE_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel siteModel;

	@Column(name = "CU_SYS_SEQ")
	private long cuSysSeq;

	@Column(name = "PIN")
	private long pin;

	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	private List<UserGroupCascadeModel> userGroupCascadeModel;

	 
	@Column(name = "USR_PWD", length = 400)
	private String confirmPassword;

	public List<UserGroupCascadeModel> getUserGroupModel() {
		return userGroupCascadeModel;
	}

	public void setUserGroupModel(List<UserGroupCascadeModel> userGroupCascadeModel) {
		this.userGroupCascadeModel = userGroupCascadeModel;
	}

	@Column(name = "ISFIRST_LGN", nullable = true)
	private Byte isFirstLogin;

	@Column(name = "ISLGN", nullable = true)
	private Byte isLogin;

	@Column(name = "IS_SYS_USR", nullable = true)
	private Byte isSysUser;

	@Column(name = "ACTIVE_FRM", nullable = true)
	private Date activeFrom;

	@Column(name = "ACTIVE_TO", nullable = true)
	private Date activeTo;

	@Column(name = "ACTIVE_NO_DAYS")
	private int activeNoDays;

	@Column(name = "INVD_ATMP_DUR")
	private long invalidAttempDuration;

	@Column(name = "INVD_ATMP_CTR")
	private long invalidAttempCrt;

	@Column(name = "LST_INVD_ATMP")
	private long lastInvalidAttemp;


	@Column(name = "PHN_NO1", nullable = true,  length = 20)
	private String phoneNo1;

	@Column(name = "PHN_NO2", nullable = true,  length = 20)
	private String phoneNo2;

	@Column(name = "MBL_NO", nullable = true,  length = 20)
	private String mobileNo;

	@Column(name = "FAX")
	private String fax;

	@Column(name = "IS_GBL_ADM", nullable = true)
	private Byte isGlobalAdmin;

	@Column(name = "CAN_ASN_GBL_ADM", nullable = true)
	private Byte canAssignGlobalAdmin;

	@Column(name = "OUT_OFC", nullable = true)
	private Byte outOfOffice;

	@Column(name = "RETRN_ON ", nullable = true)
	private Date returningOn;

	@ManyToOne(optional = true)
	@JoinColumn(name = "Status", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	 
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "APRV_AMT_CCY", columnDefinition = "char(3)")
	private String approveAmountCcy;

	@Column(name = "DEAL_APRV_AMT")
	private long dealApproveAmount;

	@Column(name = "IS_UNLMTED_USR", nullable = true)
	private Byte isUnlimitedUser;

	@Column(name = "LSTLOG_DATE", nullable = true)
	private Date lastLoginDate;

	@Column(name = "IS_LMT_ADMIN", nullable = true)
	private Byte isLimitAdmin;

	public UserModel()
	{
		
	}
	public UserModel(long sysSeq, String email, String name, String password, String username, String code,
			long siteSysSeq, SiteModel siteModel, long cuSysSeq, long pin,
			List<UserGroupCascadeModel> userGroupCascadeModel, String confirmPassword, Byte isFirstLogin, Byte isLogin,
			Byte isSysUser, Date activeFrom, Date activeTo, int activeNoDays, long invalidAttempDuration,
			long invalidAttempCrt, long lastInvalidAttemp, String phoneNo1, String phoneNo2, String mobileNo,
			String fax, Byte isGlobalAdmin, Byte canAssignGlobalAdmin, Byte outOfOffice, Date returningOn,
			StatusModel statusModel, int status, int versionNo, String approveAmountCcy, long dealApproveAmount,
			Byte isUnlimitedUser, Date lastLoginDate, Byte isLimitAdmin) {
		super();
		this.sysSeq = sysSeq;
		this.email = email;
		this.name = name;
		this.password = password;
		this.username = username;
		this.code = code;
		this.siteSysSeq = siteSysSeq;
		this.siteModel = siteModel;
		this.cuSysSeq = cuSysSeq;
		this.pin = pin;
		this.userGroupCascadeModel = userGroupCascadeModel;
		this.confirmPassword = confirmPassword;
		this.isFirstLogin = isFirstLogin;
		this.isLogin = isLogin;
		this.isSysUser = isSysUser;
		this.activeFrom = activeFrom;
		this.activeTo = activeTo;
		this.activeNoDays = activeNoDays;
		this.invalidAttempDuration = invalidAttempDuration;
		this.invalidAttempCrt = invalidAttempCrt;
		this.lastInvalidAttemp = lastInvalidAttemp;
		this.phoneNo1 = phoneNo1;
		this.phoneNo2 = phoneNo2;
		this.mobileNo = mobileNo;
		this.fax = fax;
		this.isGlobalAdmin = isGlobalAdmin;
		this.canAssignGlobalAdmin = canAssignGlobalAdmin;
		this.outOfOffice = outOfOffice;
		this.returningOn = returningOn;
		this.statusModel = statusModel;
		this.status = status;
		this.versionNo = versionNo;
		this.approveAmountCcy = approveAmountCcy;
		this.dealApproveAmount = dealApproveAmount;
		this.isUnlimitedUser = isUnlimitedUser;
		this.lastLoginDate = lastLoginDate;
		this.isLimitAdmin = isLimitAdmin;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	/*
	 * public CUModel getCuModel() { return cuModel; }
	 * 
	 * 
	 * public void setCuModel(CUModel cuModel) { this.cuModel = cuModel; }
	 */

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	/*
	 * public Set<Role> getRoles() { return roles; }
	 * 
	 * public void setRoles(Set<Role> roles) { this.roles = roles; }
	 */
	public SiteModel getSiteModel() {
		return siteModel;
	}

	public void setSiteModel(SiteModel siteModel) {
		this.siteModel = siteModel;
	}

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public long getPin() {
		return pin;
	}

	public void setPin(long pin) {
		this.pin = pin;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public Byte getIsFirstLogin() {
		return isFirstLogin;
	}

	public void setIsFirstLogin(Byte isFirstLogin) {
		this.isFirstLogin = isFirstLogin;
	}

	public Byte getIsLogin() {
		return isLogin;
	}

	public void setIsLogin(Byte isLogin) {
		this.isLogin = isLogin;
	}

	public Byte getIsSysUser() {
		return isSysUser;
	}

	public void setIsSysUser(Byte isSysUser) {
		this.isSysUser = isSysUser;
	}

	public Date getActiveFrom() {
		return activeFrom;
	}

	public void setActiveFrom(Date activeFrom) {
		this.activeFrom = activeFrom;
	}

	public Date getActiveTo() {
		return activeTo;
	}

	public void setActiveTo(Date activeTo) {
		this.activeTo = activeTo;
	}

	public int getActiveNoDays() {
		return activeNoDays;
	}

	public void setActiveNoDays(int activeNoDays) {
		this.activeNoDays = activeNoDays;
	}

	public long getInvalidAttempDuration() {
		return invalidAttempDuration;
	}

	public void setInvalidAttempDuration(long invalidAttempDuration) {
		this.invalidAttempDuration = invalidAttempDuration;
	}

	public long getInvalidAttempCrt() {
		return invalidAttempCrt;
	}

	public void setInvalidAttempCrt(long invalidAttempCrt) {
		this.invalidAttempCrt = invalidAttempCrt;
	}

	public long getLastInvalidAttemp() {
		return lastInvalidAttemp;
	}

	public void setLastInvalidAttemp(long lastInvalidAttemp) {
		this.lastInvalidAttemp = lastInvalidAttemp;
	}


	public String getPhoneNo1() {
		return phoneNo1;
	}

	public void setPhoneNo1(String phoneNo1) {
		this.phoneNo1 = phoneNo1;
	}

	public String getPhoneNo2() {
		return phoneNo2;
	}

	public void setPhoneNo2(String phoneNo2) {
		this.phoneNo2 = phoneNo2;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public Byte getIsGlobalAdmin() {
		return isGlobalAdmin;
	}

	public void setIsGlobalAdmin(Byte isGlobalAdmin) {
		this.isGlobalAdmin = isGlobalAdmin;
	}

	public Byte getCanAssignGlobalAdmin() {
		return canAssignGlobalAdmin;
	}

	public void setCanAssignGlobalAdmin(Byte canAssignGlobalAdmin) {
		this.canAssignGlobalAdmin = canAssignGlobalAdmin;
	}

	public Byte getOutOfOffice() {
		return outOfOffice;
	}

	public void setOutOfOffice(Byte outOfOffice) {
		this.outOfOffice = outOfOffice;
	}

	public Date getReturningOn() {
		return returningOn;
	}

	public void setReturningOn(Date returningOn) {
		this.returningOn = returningOn;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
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

	public String getApproveAmountCcy() {
		return approveAmountCcy;
	}

	public void setApproveAmountCcy(String approveAmountCcy) {
		this.approveAmountCcy = approveAmountCcy;
	}

	public long getDealApproveAmount() {
		return dealApproveAmount;
	}

	public void setDealApproveAmount(long dealApproveAmount) {
		this.dealApproveAmount = dealApproveAmount;
	}

	public Byte getIsUnlimitedUser() {
		return isUnlimitedUser;
	}

	public void setIsUnlimitedUser(Byte isUnlimitedUser) {
		this.isUnlimitedUser = isUnlimitedUser;
	}

	public Date getLastLoginDate() {
		return lastLoginDate;
	}

	public void setLastLoginDate(Date lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}

	public Byte getIsLimitAdmin() {
		return isLimitAdmin;
	}

	public void setIsLimitAdmin(Byte isLimitAdmin) {
		this.isLimitAdmin = isLimitAdmin;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<UserGroupCascadeModel> getUserGroupCascadeModel() {
		return userGroupCascadeModel;
	}

	public void setUserGroupCascadeModel(List<UserGroupCascadeModel> userGroupCascadeModel) {
		this.userGroupCascadeModel = userGroupCascadeModel;
	}


	@Override
	public String toString() {
		return "UserModel [sysSeq=" + sysSeq + ", email=" + email + ", name=" + name + ", password=" + password
				+ ", username=" + username + ", code=" + code + ", siteSysSeq=" + siteSysSeq + ", siteModel="
				+ siteModel + ", cuSysSeq=" + cuSysSeq + ", pin=" + pin + ", userGroupCascadeModel="
				+ userGroupCascadeModel + ", confirmPassword=" + confirmPassword + ", isFirstLogin=" + isFirstLogin
				+ ", isLogin=" + isLogin + ", isSysUser=" + isSysUser + ", activeFrom=" + activeFrom + ", activeTo="
				+ activeTo + ", activeNoDays=" + activeNoDays + ", invalidAttempDuration=" + invalidAttempDuration
				+ ", invalidAttempCrt=" + invalidAttempCrt + ", lastInvalidAttemp=" + lastInvalidAttemp + ", phoneNo1="
				+ phoneNo1 + ", phoneNo2=" + phoneNo2 + ", mobileNo=" + mobileNo + ", fax=" + fax + ", isGlobalAdmin="
				+ isGlobalAdmin + ", canAssignGlobalAdmin=" + canAssignGlobalAdmin + ", outOfOffice=" + outOfOffice
				+ ", returningOn=" + returningOn + ", statusModel=" + statusModel + ", status=" + status
				+ ", versionNo=" + versionNo + ", approveAmountCcy=" + approveAmountCcy + ", dealApproveAmount="
				+ dealApproveAmount + ", isUnlimitedUser=" + isUnlimitedUser + ", lastLoginDate=" + lastLoginDate
				+ ", isLimitAdmin=" + isLimitAdmin + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((activeFrom == null) ? 0 : activeFrom.hashCode());
		result = prime * result + activeNoDays;
		result = prime * result + ((activeTo == null) ? 0 : activeTo.hashCode());
		result = prime * result + ((approveAmountCcy == null) ? 0 : approveAmountCcy.hashCode());
		result = prime * result + ((canAssignGlobalAdmin == null) ? 0 : canAssignGlobalAdmin.hashCode());
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((confirmPassword == null) ? 0 : confirmPassword.hashCode());
		result = prime * result + (int) (cuSysSeq ^ (cuSysSeq >>> 32));
		result = prime * result + (int) (dealApproveAmount ^ (dealApproveAmount >>> 32));
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + (int) (invalidAttempCrt ^ (invalidAttempCrt >>> 32));
		result = prime * result + (int) (invalidAttempDuration ^ (invalidAttempDuration >>> 32));
		result = prime * result + ((isFirstLogin == null) ? 0 : isFirstLogin.hashCode());
		result = prime * result + ((isGlobalAdmin == null) ? 0 : isGlobalAdmin.hashCode());
		result = prime * result + ((isLimitAdmin == null) ? 0 : isLimitAdmin.hashCode());
		result = prime * result + ((isLogin == null) ? 0 : isLogin.hashCode());
		result = prime * result + ((isSysUser == null) ? 0 : isSysUser.hashCode());
		result = prime * result + ((isUnlimitedUser == null) ? 0 : isUnlimitedUser.hashCode());
		result = prime * result + (int) (lastInvalidAttemp ^ (lastInvalidAttemp >>> 32));
		result = prime * result + ((lastLoginDate == null) ? 0 : lastLoginDate.hashCode());
		result = prime * result + ((mobileNo == null) ? 0 : mobileNo.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((outOfOffice == null) ? 0 : outOfOffice.hashCode());
		result = prime * result + ((password == null) ? 0 : password.hashCode());
		result = prime * result + ((phoneNo1 == null) ? 0 : phoneNo1.hashCode());
		result = prime * result + ((phoneNo2 == null) ? 0 : phoneNo2.hashCode());
		result = prime * result + (int) (pin ^ (pin >>> 32));
		result = prime * result + ((returningOn == null) ? 0 : returningOn.hashCode());
		result = prime * result + ((siteModel == null) ? 0 : siteModel.hashCode());
		result = prime * result + (int) (siteSysSeq ^ (siteSysSeq >>> 32));
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((userGroupCascadeModel == null) ? 0 : userGroupCascadeModel.hashCode());
		result = prime * result + ((username == null) ? 0 : username.hashCode());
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
		UserModel other = (UserModel) obj;
		if (activeFrom == null) {
			if (other.activeFrom != null)
				return false;
		} else if (!activeFrom.equals(other.activeFrom))
			return false;
		if (activeNoDays != other.activeNoDays)
			return false;
		if (activeTo == null) {
			if (other.activeTo != null)
				return false;
		} else if (!activeTo.equals(other.activeTo))
			return false;
		if (approveAmountCcy == null) {
			if (other.approveAmountCcy != null)
				return false;
		} else if (!approveAmountCcy.equals(other.approveAmountCcy))
			return false;
		if (canAssignGlobalAdmin == null) {
			if (other.canAssignGlobalAdmin != null)
				return false;
		} else if (!canAssignGlobalAdmin.equals(other.canAssignGlobalAdmin))
			return false;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (confirmPassword == null) {
			if (other.confirmPassword != null)
				return false;
		} else if (!confirmPassword.equals(other.confirmPassword))
			return false;
		if (cuSysSeq != other.cuSysSeq)
			return false;
		if (dealApproveAmount != other.dealApproveAmount)
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (fax == null) {
			if (other.fax != null)
				return false;
		} else if (!fax.equals(other.fax))
			return false;
		if (invalidAttempCrt != other.invalidAttempCrt)
			return false;
		if (invalidAttempDuration != other.invalidAttempDuration)
			return false;
		if (isFirstLogin == null) {
			if (other.isFirstLogin != null)
				return false;
		} else if (!isFirstLogin.equals(other.isFirstLogin))
			return false;
		if (isGlobalAdmin == null) {
			if (other.isGlobalAdmin != null)
				return false;
		} else if (!isGlobalAdmin.equals(other.isGlobalAdmin))
			return false;
		if (isLimitAdmin == null) {
			if (other.isLimitAdmin != null)
				return false;
		} else if (!isLimitAdmin.equals(other.isLimitAdmin))
			return false;
		if (isLogin == null) {
			if (other.isLogin != null)
				return false;
		} else if (!isLogin.equals(other.isLogin))
			return false;
		if (isSysUser == null) {
			if (other.isSysUser != null)
				return false;
		} else if (!isSysUser.equals(other.isSysUser))
			return false;
		if (isUnlimitedUser == null) {
			if (other.isUnlimitedUser != null)
				return false;
		} else if (!isUnlimitedUser.equals(other.isUnlimitedUser))
			return false;
		if (lastInvalidAttemp != other.lastInvalidAttemp)
			return false;
		if (lastLoginDate == null) {
			if (other.lastLoginDate != null)
				return false;
		} else if (!lastLoginDate.equals(other.lastLoginDate))
			return false;
		if (mobileNo == null) {
			if (other.mobileNo != null)
				return false;
		} else if (!mobileNo.equals(other.mobileNo))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (outOfOffice == null) {
			if (other.outOfOffice != null)
				return false;
		} else if (!outOfOffice.equals(other.outOfOffice))
			return false;
		if (password == null) {
			if (other.password != null)
				return false;
		} else if (!password.equals(other.password))
			return false;
		if (phoneNo1 == null) {
			if (other.phoneNo1 != null)
				return false;
		} else if (!phoneNo1.equals(other.phoneNo1))
			return false;
		if (phoneNo2 == null) {
			if (other.phoneNo2 != null)
				return false;
		} else if (!phoneNo2.equals(other.phoneNo2))
			return false;
		if (pin != other.pin)
			return false;
		if (returningOn == null) {
			if (other.returningOn != null)
				return false;
		} else if (!returningOn.equals(other.returningOn))
			return false;
		if (siteModel == null) {
			if (other.siteModel != null)
				return false;
		} else if (!siteModel.equals(other.siteModel))
			return false;
		if (siteSysSeq != other.siteSysSeq)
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
		if (userGroupCascadeModel == null) {
			if (other.userGroupCascadeModel != null)
				return false;
		} else if (!userGroupCascadeModel.equals(other.userGroupCascadeModel))
			return false;
		if (username == null) {
			if (other.username != null)
				return false;
		} else if (!username.equals(other.username))
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

}
