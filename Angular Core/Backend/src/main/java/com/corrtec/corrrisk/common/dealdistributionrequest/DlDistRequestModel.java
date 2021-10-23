package com.corrtec.corrrisk.common.dealdistributionrequest;

import java.io.Serializable;
import java.math.BigDecimal;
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
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;

/**
 * @author Natesh Kumar
 *
 */
@Entity
@Table(name = "DL_DIST_REQUEST", schema = "CORRRISKADMIN")
public class DlDistRequestModel implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_DIST_REQUEST_SYS_SEQ", unique = true, nullable = false, precision = 22)
	private long sysSeq;
	
	
	@Column(name = "TRX_SYS_SEQ" , nullable = true, precision = 10)
	private Long trxSysSeq;

	//relationship with transaction Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;
	
	
	
	@Column(name = "TRX_PB_SYS_SEQ" , nullable = true, precision = 10)
	private Long trxPbSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
		
		
	@Column(name = "TRX_AMD_SYS_SEQ" , nullable = true, precision = 10)
	private Long trxAmdSysSeq;
	
	//relationship with transaction amendment Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_AMD_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionAmendmentModel transAmdModel;
	
	
	@Column(name = "TRX_PB_AMD_SYS_SEQ" , nullable = true, precision = 10)
	private Long trxPbAmdSysSeq;
	
	//relationship with PartBought amendment Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_AMD_SYS_SEQ", referencedColumnName = "TRX_PB_AMD_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtAmmendmentModel partBoughtAmdModel;
	
	@Column(name = "USR_SYS_SEQ" , nullable = false)
	private Long usrSysSeq;
	
	//relationship with User  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "USR_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel userModel;
	
	@Column(name = "RQST_DATE", nullable = false)
	private Date rqstDate;
	
	
	@Column(name = "RQST_TYPE" , nullable = false, precision = 2)
	private int rqstType;
	
	
	@Column(name = "NOMINAL_PCNT" , nullable = false, precision = 30)
	private BigDecimal nominalPcnt;
	
	@Column(name = "COVER_TYPE" , nullable = false, precision = 2)
	private int coverType;	
	
	@Column(name = "IS_PULLED_BACK" , nullable = true, precision = 1)
	private int isPulledBack;
	
	@Column(name = "IS_CMPTD" , nullable = true, precision = 1)
	private int isCmptd;
	
	
	@Column(name = "REMARKS" , nullable = true)
	private String remarks;
	
	
	@Column(name="DL_TYPE_SYS_SEQ", nullable = false)
	private Long dlTypeSysSeq;

	//relationship with transaction Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)	
	
	
	
	private SysDealtypeModel dealtypeModel;
	
	public DlDistRequestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public DlDistRequestModel(long sysSeq, Long trxSysSeq, Long trxPbSysSeq,
			 Long trxAmdSysSeq, Long trxPbAmdSysSeq, Long usrSysSeq,
			 Date rqstDate, int rqstType, BigDecimal nominalPcnt, int coverType, int isPulledBack,
			int isCmptd, String remarks, Long dlTypeSysSeq) {
		super();
		this.sysSeq = sysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.usrSysSeq = usrSysSeq;
		this.rqstDate = rqstDate;
		this.rqstType = rqstType;
		this.nominalPcnt = nominalPcnt;
		this.coverType = coverType;
		this.isPulledBack = isPulledBack;
		this.isCmptd = isCmptd;
		this.remarks = remarks;
		this.dlTypeSysSeq = dlTypeSysSeq;
	}



	public SysDealtypeModel getDealtypeModel() {
		return dealtypeModel;
	}

	public void setDealtypeModel(SysDealtypeModel dealtypeModel) {
		this.dealtypeModel = dealtypeModel;
	}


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


	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}


	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}


	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}


	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}


	public Long getUsrSysSeq() {
		return usrSysSeq;
	}


	public void setUsrSysSeq(Long usrSysSeq) {
		this.usrSysSeq = usrSysSeq;
	}


	public UserModel getUserModel() {
		return userModel;
	}


	public void setUserModel(UserModel userModel) {
		this.userModel = userModel;
	}


	public Date getRqstDate() {
		return rqstDate;
	}


	public void setRqstDate(Date rqstDate) {
		this.rqstDate = rqstDate;
	}


	public int getRqstType() {
		return rqstType;
	}


	public void setRqstType(int rqstType) {
		this.rqstType = rqstType;
	}


	public BigDecimal getNominalPcnt() {
		return nominalPcnt;
	}


	public void setNominalPcnt(BigDecimal nominalPcnt) {
		this.nominalPcnt = nominalPcnt;
	}


	public int getCoverType() {
		return coverType;
	}


	public void setCoverType(int coverType) {
		this.coverType = coverType;
	}


	public int getIsPulledBack() {
		return isPulledBack;
	}


	public void setIsPulledBack(int isPulledBack) {
		this.isPulledBack = isPulledBack;
	}


	public int getIsCmptd() {
		return isCmptd;
	}


	public void setIsCmptd(int isCmptd) {
		this.isCmptd = isCmptd;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public Long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}


	public void setDlTypeSysSeq(Long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + coverType;
		result = prime * result + ((dealtypeModel == null) ? 0 : dealtypeModel.hashCode());
		result = prime * result + ((dlTypeSysSeq == null) ? 0 : dlTypeSysSeq.hashCode());
		result = prime * result + isCmptd;
		result = prime * result + isPulledBack;
		result = prime * result + ((nominalPcnt == null) ? 0 : nominalPcnt.hashCode());
		result = prime * result + ((partBoughtModel == null) ? 0 : partBoughtModel.hashCode());
		result = prime * result + ((remarks == null) ? 0 : remarks.hashCode());
		result = prime * result + ((rqstDate == null) ? 0 : rqstDate.hashCode());
		result = prime * result + rqstType;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((transactionModel == null) ? 0 : transactionModel.hashCode());
		result = prime * result + ((trxAmdSysSeq == null) ? 0 : trxAmdSysSeq.hashCode());
		result = prime * result + ((trxPbAmdSysSeq == null) ? 0 : trxPbAmdSysSeq.hashCode());
		result = prime * result + ((trxPbSysSeq == null) ? 0 : trxPbSysSeq.hashCode());
		result = prime * result + ((trxSysSeq == null) ? 0 : trxSysSeq.hashCode());
		result = prime * result + ((userModel == null) ? 0 : userModel.hashCode());
		result = prime * result + ((usrSysSeq == null) ? 0 : usrSysSeq.hashCode());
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
		DlDistRequestModel other = (DlDistRequestModel) obj;
		if (coverType != other.coverType)
			return false;
		if (dealtypeModel == null) {
			if (other.dealtypeModel != null)
				return false;
		} else if (!dealtypeModel.equals(other.dealtypeModel))
			return false;
		if (dlTypeSysSeq == null) {
			if (other.dlTypeSysSeq != null)
				return false;
		} else if (!dlTypeSysSeq.equals(other.dlTypeSysSeq))
			return false;
		if (isCmptd != other.isCmptd)
			return false;
		if (isPulledBack != other.isPulledBack)
			return false;
		if (nominalPcnt == null) {
			if (other.nominalPcnt != null)
				return false;
		} else if (!nominalPcnt.equals(other.nominalPcnt))
			return false;
		if (partBoughtModel == null) {
			if (other.partBoughtModel != null)
				return false;
		} else if (!partBoughtModel.equals(other.partBoughtModel))
			return false;
		if (remarks == null) {
			if (other.remarks != null)
				return false;
		} else if (!remarks.equals(other.remarks))
			return false;
		if (rqstDate == null) {
			if (other.rqstDate != null)
				return false;
		} else if (!rqstDate.equals(other.rqstDate))
			return false;
		if (rqstType != other.rqstType)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (transactionModel == null) {
			if (other.transactionModel != null)
				return false;
		} else if (!transactionModel.equals(other.transactionModel))
			return false;
		if (trxAmdSysSeq == null) {
			if (other.trxAmdSysSeq != null)
				return false;
		} else if (!trxAmdSysSeq.equals(other.trxAmdSysSeq))
			return false;
		if (trxPbAmdSysSeq == null) {
			if (other.trxPbAmdSysSeq != null)
				return false;
		} else if (!trxPbAmdSysSeq.equals(other.trxPbAmdSysSeq))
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
		if (usrSysSeq == null) {
			if (other.usrSysSeq != null)
				return false;
		} else if (!usrSysSeq.equals(other.usrSysSeq))
			return false;
		return true;
	}


	
}
