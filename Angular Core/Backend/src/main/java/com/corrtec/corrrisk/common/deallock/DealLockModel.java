package com.corrtec.corrrisk.common.deallock;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author Natesh Kumar
 *
 */
@Entity
@Table(name = "DEAL_LOCK", schema = "CORRRISKADMIN")
public class DealLockModel {

private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DEAL_LOCK_SYSSEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;
	
	@Column(name = "TRX_SYSSEQ" , nullable = true, precision = 10)
	private Long trxSysSeq;
	
	//relationship with transaction Model
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "TRX_SYSSEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;
		
		
	
	@Column(name = "PB_SYSSEQ" , nullable = true, precision = 10)
	private Long trxPbSysSeq;
	

	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "PB_SYSSEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
		

	@Column(name = "DST_SYSSEQ" , nullable = true, precision = 10)
	private Long trxDistSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "DST_SYSSEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distModel;

	@Column(name="DL_SYSSEQ", nullable = false, precision = 10)
	private Long dlTypeSysSeq;
	
	
	//relationship with DealType Model
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "DL_SYSSEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)	
	private SysDealtypeModel dealtypeModel;
				
	
	@Column(name="LOCK_BY_SYSSEQ", nullable = false, precision = 10)
	private Long lockBySysSeq;
	
	//relationship with User  Model
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "LOCK_BY_SYSSEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel userModel;
	
	@Column(name="LOCKID", nullable = false, precision = 10)
	private int lockId;
	
	@Column(name = "LOCK_ON", nullable = false)
	private Date lockOn;
	
	@Column(name = "EXPR_ON", nullable = false)
	private Date expireOn;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public TransactionModel getTransactionModel() {
		return transactionModel;
	}

	public void setTransactionModel(TransactionModel transactionModel) {
		this.transactionModel = transactionModel;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public PartBoughtModel getPartBoughtModel() {
		return partBoughtModel;
	}

	public void setPartBoughtModel(PartBoughtModel partBoughtModel) {
		this.partBoughtModel = partBoughtModel;
	}

	public Long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(Long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public DistributionModel getDistModel() {
		return distModel;
	}

	public void setDistModel(DistributionModel distModel) {
		this.distModel = distModel;
	}

	public Long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}

	public void setDlTypeSysSeq(Long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
	}

	public SysDealtypeModel getDealtypeModel() {
		return dealtypeModel;
	}

	public void setDealtypeModel(SysDealtypeModel dealtypeModel) {
		this.dealtypeModel = dealtypeModel;
	}

	public Long getLockBySysSeq() {
		return lockBySysSeq;
	}

	public void setLockBySysSeq(Long lockBySysSeq) {
		this.lockBySysSeq = lockBySysSeq;
	}

	public UserModel getUserModel() {
		return userModel;
	}

	public void setUserModel(UserModel userModel) {
		this.userModel = userModel;
	}

	public int getLockId() {
		return lockId;
	}

	public void setLockId(int lockId) {
		this.lockId = lockId;
	}

	public Date getLockOn() {
		return lockOn;
	}

	public void setLockOn(Date lockOn) {
		this.lockOn = lockOn;
	}

	public Date getExpireOn() {
		return expireOn;
	}

	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((dealtypeModel == null) ? 0 : dealtypeModel.hashCode());
		result = prime * result + ((distModel == null) ? 0 : distModel.hashCode());
		result = prime * result + ((dlTypeSysSeq == null) ? 0 : dlTypeSysSeq.hashCode());
		result = prime * result + ((expireOn == null) ? 0 : expireOn.hashCode());
		result = prime * result + ((lockBySysSeq == null) ? 0 : lockBySysSeq.hashCode());
		result = prime * result + lockId;
		result = prime * result + ((lockOn == null) ? 0 : lockOn.hashCode());
		result = prime * result + ((partBoughtModel == null) ? 0 : partBoughtModel.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((transactionModel == null) ? 0 : transactionModel.hashCode());
		result = prime * result + ((trxDistSysSeq == null) ? 0 : trxDistSysSeq.hashCode());
		result = prime * result + ((trxPbSysSeq == null) ? 0 : trxPbSysSeq.hashCode());
		result = prime * result + ((trxSysSeq == null) ? 0 : trxSysSeq.hashCode());
		result = prime * result + ((userModel == null) ? 0 : userModel.hashCode());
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
		DealLockModel other = (DealLockModel) obj;
		if (dealtypeModel == null) {
			if (other.dealtypeModel != null)
				return false;
		} else if (!dealtypeModel.equals(other.dealtypeModel))
			return false;
		if (distModel == null) {
			if (other.distModel != null)
				return false;
		} else if (!distModel.equals(other.distModel))
			return false;
		if (dlTypeSysSeq == null) {
			if (other.dlTypeSysSeq != null)
				return false;
		} else if (!dlTypeSysSeq.equals(other.dlTypeSysSeq))
			return false;
		if (expireOn == null) {
			if (other.expireOn != null)
				return false;
		} else if (!expireOn.equals(other.expireOn))
			return false;
		if (lockBySysSeq == null) {
			if (other.lockBySysSeq != null)
				return false;
		} else if (!lockBySysSeq.equals(other.lockBySysSeq))
			return false;
		if (lockId != other.lockId)
			return false;
		if (lockOn == null) {
			if (other.lockOn != null)
				return false;
		} else if (!lockOn.equals(other.lockOn))
			return false;
		if (partBoughtModel == null) {
			if (other.partBoughtModel != null)
				return false;
		} else if (!partBoughtModel.equals(other.partBoughtModel))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (transactionModel == null) {
			if (other.transactionModel != null)
				return false;
		} else if (!transactionModel.equals(other.transactionModel))
			return false;
		if (trxDistSysSeq == null) {
			if (other.trxDistSysSeq != null)
				return false;
		} else if (!trxDistSysSeq.equals(other.trxDistSysSeq))
			return false;
		if (trxPbSysSeq == null) {
			if (other.trxPbSysSeq != null)
				return false;
		} else if (!trxPbSysSeq.equals(other.trxPbSysSeq))
			return false;
		if (trxSysSeq == null) {
			if (other.trxSysSeq != null)
				return false;
		} else if (!trxSysSeq.equals(other.trxSysSeq))
			return false;
		if (userModel == null) {
			if (other.userModel != null)
				return false;
		} else if (!userModel.equals(other.userModel))
			return false;
		return true;
	}
	
	
	
	
}
