package com.corrtec.core.security.user;

import java.util.Date;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

/**
 * This is the Dto for the Detail Screen of the security entity 'User' <br>
 * It contains data attributes which are required on the UI Detail screen.
 * 
 * @author Shahid Siddiqui
 * @see com.corrtec.core.security.user.UserModel
 */
public class UserDetailDto {
	
	private long sysSeq;

	private String name;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.username.pattern}")
//	@Size( max=35, message="{user.username.size}")
//	@NotBlank(message="{user.username.notBlank}")
	private String username;
	
	private Date lastLoginDate;

//	@Email(message="{user.email.email}")
//	@Size( max=50, message="{user.email.size}")
//	@NotBlank(message="{user.email.notBlank}")
	private String email;
	
	private String password;	
	
	private int cuSysSeq;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.cuCode.pattern}")
//	@Size( max=16, message="{user.cuCode.size}")
	private String cuCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.cuName.pattern}")
//	@Size( max=50, message="{user.cuName.size}")
//	@NotBlank(message="{user.cuName.notBlank}")
	private String cuName;
	
	private String confirmPassword;

//	@Pattern(regexp="^\\d{4}$", message="{user.pin.pattern}")
//	@Size(, max=4, message="{user.pin.size}")
//	@Length(, max = 4, message="{user.pin.size}")
	@Range(min = 0000, max = 9999)
	private long pin;
	
	private Byte isLogin;
	
	private Byte isFirstLogin;
	
	private long isSysUser;
	
	private Date activeFrom;
    
	private Date activeTo;
    
	private long activeNoDays;
	
	private long invalidAttempDuration;
	
	private long invalidAttempCrt;
	
	private long lastInvalidAttemp;

//	@Pattern(regexp="^(\\+){0,1}\\d{11,14}$", message="{user.phoneNo1.pattern}")
//	@Size( max=15, message="{user.phoneNo1.size}")
	// @NotBlank(message="{user.phoneNo1.notBlank}")
	private String phoneNo1;

//	@Pattern(regexp="^(\\+){0,1}\\d{11,14}$", message="{user.phoneNo2.pattern}")
//	@Size( max=15, message="{user.phoneNo2.size}")
//	@NotBlank(message="{user.phoneNo2.notBlank}")
	private String phoneNo2;

//	@Pattern(regexp="^(\\+){0,1}\\d{11,14}$", message="{user.mobileNo.pattern}")
//	@Size( max=15, message="{user.mobileNo.size}")
//	@NotBlank(message="{user.mobileNo.notBlank}")
	private String mobileNo;

//	@Pattern(regexp="^(\\+?\\d{1,}(\\s?|\\-?)\\d*(\\s?|\\-?)\\(?\\d{2,}\\)?(\\s?|\\-?)\\d{3,}\\s?\\d{3,})$", message="{user.fax.pattern}")
//	@Size( max=16, message="{user.fax.size}")
//	@NotBlank(message="{user.fax.notBlank}")
	private String fax;
	
//	@Pattern(regexp="^\\d*$", message="{user.isGlobalAdmin.pattern}")	
//	@Range(min=0, max=1, message="{user.isGlobalAdmin.zeroOrOne}")
//	@NotNull(message="{user.isGlobalAdmin.notNull}")
	private Byte isGlobalAdmin;
	
	private Byte canAssignGlobalAdmin;

//	@Pattern(regexp="^\\d*$", message="{user.outOfOffice.pattern}")	
//	@Range(min=0, max=1, message="{user.outOfOffice.zeroOrOne}")
//	@NotNull(message="{user.outOfOffice.notNull}")
	private Byte outOfOffice;	
	
	private String approveAmountCcy;
	
	private long dealApproveAmount;
	
	private Byte isUnlimitedUser;		   
	
	private int siteSysSeq;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.siteCode.pattern}")
//	@Size( max=16, message="{user.siteCode.size}")
//	@NotBlank(message="{user.siteCode.notBlank}")
	private String siteCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.siteName.pattern}")
//	@Size( max=35, message="{user.siteName.size}")
//	@NotBlank(message="{user.siteName.notBlank}")
	private String siteName;

	private long leSysSeq;
	private String leCode;
	private String leName;
	


	//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.city.pattern}")
	private String city;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.address.pattern}")
	private String address;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{user.country.pattern}")
	private String country;
	
//	@NotBlank(message="{user.returningOn.notBlank}")
	private Date returningOn;	
	
	private int isLimitAdmin;	

	private String statusDescr;

//	@NotNull(message="{user.status.notNull}")
	private int status;
	
	private int versionNo;

	
	
	public UserDetailDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public UserDetailDto(long sysSeq, String name, String username, Date lastLoginDate, String email, String password,
			int cuSysSeq, String cuCode, String cuName, String confirmPassword, @Range(min = 0, max = 9999) long pin,
			Byte isLogin, Byte isFirstLogin, long isSysUser, Date activeFrom, Date activeTo, long activeNoDays,
			long invalidAttempDuration, long invalidAttempCrt, long lastInvalidAttemp, String phoneNo1, String phoneNo2,
			String mobileNo, String fax, Byte isGlobalAdmin, Byte canAssignGlobalAdmin, Byte outOfOffice,
			String approveAmountCcy, long dealApproveAmount, Byte isUnlimitedUser, int siteSysSeq, String siteCode,
			String siteName, long leSysSeq, String leCode, String leName, String city, String address, String country,
			Date returningOn, int isLimitAdmin, String statusDescr, int status, int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.name = name;
		this.username = username;
		this.lastLoginDate = lastLoginDate;
		this.email = email;
		this.password = password;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.confirmPassword = confirmPassword;
		this.pin = pin;
		this.isLogin = isLogin;
		this.isFirstLogin = isFirstLogin;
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
		this.approveAmountCcy = approveAmountCcy;
		this.dealApproveAmount = dealApproveAmount;
		this.isUnlimitedUser = isUnlimitedUser;
		this.siteSysSeq = siteSysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.city = city;
		this.address = address;
		this.country = country;
		this.returningOn = returningOn;
		this.isLimitAdmin = isLimitAdmin;
		this.statusDescr = statusDescr;
		this.status = status;
		this.versionNo = versionNo;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Date getLastLoginDate() {
		return lastLoginDate;
	}

	public void setLastLoginDate(Date lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(int cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public long getPin() {
		return pin;
	}

	public void setPin(long pin) {
		this.pin = pin;
	}

	public Byte getIsLogin() {
		return isLogin;
	}

	public void setIsLogin(Byte isLogin) {
		this.isLogin = isLogin;
	}

	public Byte getIsFirstLogin() {
		return isFirstLogin;
	}

	public void setIsFirstLogin(Byte isFirstLogin) {
		this.isFirstLogin = isFirstLogin;
	}

	public long getIsSysUser() {
		return isSysUser;
	}

	public void setIsSysUser(long isSysUser) {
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

	public long getActiveNoDays() {
		return activeNoDays;
	}

	public void setActiveNoDays(long activeNoDays) {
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

	
	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getFax() {
		return fax;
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

	public int getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(int siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	
	public long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Date getReturningOn() {
		return returningOn;
	}

	public void setReturningOn(Date returningOn) {
		this.returningOn = returningOn;
	}

	public int getIsLimitAdmin() {
		return isLimitAdmin;
	}

	public void setIsLimitAdmin(int isLimitAdmin) {
		this.isLimitAdmin = isLimitAdmin;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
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

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	@Override
	public String toString() {
		return "UserDetailDto [sysSeq=" + sysSeq + ", name=" + name + ", username=" + username + ", lastLoginDate="
				+ lastLoginDate + ", email=" + email + ", password=" + password + ", cuSysSeq=" + cuSysSeq + ", cuCode="
				+ cuCode + ", cuName=" + cuName + ", confirmPassword=" + confirmPassword + ", pin=" + pin + ", isLogin="
				+ isLogin + ", isFirstLogin=" + isFirstLogin + ", isSysUser=" + isSysUser + ", activeFrom=" + activeFrom
				+ ", activeTo=" + activeTo + ", activeNoDays=" + activeNoDays + ", invalidAttempDuration="
				+ invalidAttempDuration + ", invalidAttempCrt=" + invalidAttempCrt + ", lastInvalidAttemp="
				+ lastInvalidAttemp + ", phoneNo1=" + phoneNo1 + ", phoneNo2=" + phoneNo2 + ", mobileNo=" + mobileNo
				+ ", fax=" + fax + ", isGlobalAdmin=" + isGlobalAdmin + ", canAssignGlobalAdmin=" + canAssignGlobalAdmin
				+ ", outOfOffice=" + outOfOffice + ", approveAmountCcy=" + approveAmountCcy + ", dealApproveAmount="
				+ dealApproveAmount + ", isUnlimitedUser=" + isUnlimitedUser + ", siteSysSeq=" + siteSysSeq
				+ ", siteCode=" + siteCode + ", siteName=" + siteName + ", leSysSeq=" + leSysSeq + ", leCode=" + leCode
				+ ", leName=" + leName + ", city=" + city + ", address=" + address + ", country=" + country
				+ ", returningOn=" + returningOn + ", isLimitAdmin=" + isLimitAdmin + ", statusDescr=" + statusDescr
				+ ", status=" + status + ", versionNo=" + versionNo + ", getSysSeq()=" + getSysSeq() + ", getName()="
				+ getName() + ", getUsername()=" + getUsername() + ", getLastLoginDate()=" + getLastLoginDate()
				+ ", getEmail()=" + getEmail() + ", getPassword()=" + getPassword() + ", getCuSysSeq()=" + getCuSysSeq()
				+ ", getCuCode()=" + getCuCode() + ", getCuName()=" + getCuName() + ", getPin()=" + getPin()
				+ ", getIsLogin()=" + getIsLogin() + ", getIsFirstLogin()=" + getIsFirstLogin() + ", getIsSysUser()="
				+ getIsSysUser() + ", getActiveFrom()=" + getActiveFrom() + ", getActiveTo()=" + getActiveTo()
				+ ", getActiveNoDays()=" + getActiveNoDays() + ", getInvalidAttempDuration()="
				+ getInvalidAttempDuration() + ", getInvalidAttempCrt()=" + getInvalidAttempCrt()
				+ ", getLastInvalidAttemp()=" + getLastInvalidAttemp() + ", getFax()=" + getFax()
				+ ", getIsGlobalAdmin()=" + getIsGlobalAdmin() + ", getCanAssignGlobalAdmin()="
				+ getCanAssignGlobalAdmin() + ", getOutOfOffice()=" + getOutOfOffice() + ", getApproveAmountCcy()="
				+ getApproveAmountCcy() + ", getDealApproveAmount()=" + getDealApproveAmount()
				+ ", getIsUnlimitedUser()=" + getIsUnlimitedUser() + ", getSiteSysSeq()=" + getSiteSysSeq()
				+ ", getSiteCode()=" + getSiteCode() + ", getSiteName()=" + getSiteName() + ", getLeSysSeq()="
				+ getLeSysSeq() + ", getLeCode()=" + getLeCode() + ", getLeName()=" + getLeName() + ", getCity()="
				+ getCity() + ", getAddress()=" + getAddress() + ", getCountry()=" + getCountry()
				+ ", getReturningOn()=" + getReturningOn() + ", getIsLimitAdmin()=" + getIsLimitAdmin()
				+ ", getStatusDescr()=" + getStatusDescr() + ", getStatus()=" + getStatus() + ", getVersionNo()="
				+ getVersionNo() + ", getPhoneNo1()=" + getPhoneNo1() + ", getPhoneNo2()=" + getPhoneNo2()
				+ ", getMobileNo()=" + getMobileNo() + ", getConfirmPassword()=" + getConfirmPassword()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((activeFrom == null) ? 0 : activeFrom.hashCode());
		result = prime * result + (int) (activeNoDays ^ (activeNoDays >>> 32));
		result = prime * result + ((activeTo == null) ? 0 : activeTo.hashCode());
		result = prime * result + ((address == null) ? 0 : address.hashCode());
		result = prime * result + ((approveAmountCcy == null) ? 0 : approveAmountCcy.hashCode());
		result = prime * result + ((canAssignGlobalAdmin == null) ? 0 : canAssignGlobalAdmin.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((confirmPassword == null) ? 0 : confirmPassword.hashCode());
		result = prime * result + ((country == null) ? 0 : country.hashCode());
		result = prime * result + ((cuCode == null) ? 0 : cuCode.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + cuSysSeq;
		result = prime * result + (int) (dealApproveAmount ^ (dealApproveAmount >>> 32));
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + (int) (invalidAttempCrt ^ (invalidAttempCrt >>> 32));
		result = prime * result + (int) (invalidAttempDuration ^ (invalidAttempDuration >>> 32));
		result = prime * result + ((isFirstLogin == null) ? 0 : isFirstLogin.hashCode());
		result = prime * result + ((isGlobalAdmin == null) ? 0 : isGlobalAdmin.hashCode());
		result = prime * result + isLimitAdmin;
		result = prime * result + ((isLogin == null) ? 0 : isLogin.hashCode());
		result = prime * result + (int) (isSysUser ^ (isSysUser >>> 32));
		result = prime * result + ((isUnlimitedUser == null) ? 0 : isUnlimitedUser.hashCode());
		result = prime * result + (int) (lastInvalidAttemp ^ (lastInvalidAttemp >>> 32));
		result = prime * result + ((lastLoginDate == null) ? 0 : lastLoginDate.hashCode());
		result = prime * result + ((leCode == null) ? 0 : leCode.hashCode());
		result = prime * result + ((leName == null) ? 0 : leName.hashCode());
		result = prime * result + (int) (leSysSeq ^ (leSysSeq >>> 32));
		result = prime * result + ((mobileNo == null) ? 0 : mobileNo.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((outOfOffice == null) ? 0 : outOfOffice.hashCode());
		result = prime * result + ((password == null) ? 0 : password.hashCode());
		result = prime * result + ((phoneNo1 == null) ? 0 : phoneNo1.hashCode());
		result = prime * result + ((phoneNo2 == null) ? 0 : phoneNo2.hashCode());
		result = prime * result + (int) (pin ^ (pin >>> 32));
		result = prime * result + ((returningOn == null) ? 0 : returningOn.hashCode());
		result = prime * result + ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result + ((siteName == null) ? 0 : siteName.hashCode());
		result = prime * result + siteSysSeq;
		result = prime * result + status;
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((username == null) ? 0 : username.hashCode());
		result = prime * result + versionNo;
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
		UserDetailDto other = (UserDetailDto) obj;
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
		if (address == null) {
			if (other.address != null)
				return false;
		} else if (!address.equals(other.address))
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
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;
		if (confirmPassword == null) {
			if (other.confirmPassword != null)
				return false;
		} else if (!confirmPassword.equals(other.confirmPassword))
			return false;
		if (country == null) {
			if (other.country != null)
				return false;
		} else if (!country.equals(other.country))
			return false;
		if (cuCode == null) {
			if (other.cuCode != null)
				return false;
		} else if (!cuCode.equals(other.cuCode))
			return false;
		if (cuName == null) {
			if (other.cuName != null)
				return false;
		} else if (!cuName.equals(other.cuName))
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
		if (isLimitAdmin != other.isLimitAdmin)
			return false;
		if (isLogin == null) {
			if (other.isLogin != null)
				return false;
		} else if (!isLogin.equals(other.isLogin))
			return false;
		if (isSysUser != other.isSysUser)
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
		if (leCode == null) {
			if (other.leCode != null)
				return false;
		} else if (!leCode.equals(other.leCode))
			return false;
		if (leName == null) {
			if (other.leName != null)
				return false;
		} else if (!leName.equals(other.leName))
			return false;
		if (leSysSeq != other.leSysSeq)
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
		if (siteCode == null) {
			if (other.siteCode != null)
				return false;
		} else if (!siteCode.equals(other.siteCode))
			return false;
		if (siteName == null) {
			if (other.siteName != null)
				return false;
		} else if (!siteName.equals(other.siteName))
			return false;
		if (siteSysSeq != other.siteSysSeq)
			return false;
		if (status != other.status)
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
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
