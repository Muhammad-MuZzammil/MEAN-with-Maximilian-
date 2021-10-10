package com.corrtec.corrrisk.common.excessapprovalrequest;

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
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;

/**
 * @author Natesh Kumar
 *
 */
@Entity
@Table(name = "EXCESS_APP_RQST", schema = "CORRRISKADMIN")
public class ExcessApprovalRequestModel implements Cloneable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "EXCESS_APP_RQST_SYSSEQ", unique = true, nullable = false, precision = 22)
	private long sysSeq;
	
	@Column(name="DL_TYPE_SYS_SEQ", nullable = false)
	private Long dlTypeSysSeq;
	
	//relationship with DealType Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)	
	private SysDealtypeModel dealtypeModel;
			
	
	@Column(name = "TRX_SYS_SEQ" , nullable = true, precision = 22)
	private Long trxSysSeq;
	
	//relationship with transaction Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;
	
	
	
	@Column(name = "TRX_PB_SYS_SEQ" , nullable = true, precision = 22)
	private Long trxPbSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
		
	
	@Column(name = "TRX_DIST_SYS_SEQ" , nullable = true, precision = 22)
	private Long trxDistSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_DIST_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distModel;	
	
	@Column(name = "TRX_AMD_SYS_SEQ" , nullable = true, precision = 22)
	private Long trxAmdSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_AMD_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionAmendmentModel trxAmdModel;	
	
	@Column(name = "TRX_PB_AMD_SYS_SEQ" , nullable = true, precision = 22)
	private Long trxPbAmdSysSeq;
	
	//relationship with PartBought  Model
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_AMD_SYS_SEQ", referencedColumnName = "TRX_PB_AMD_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtAmmendmentModel trxPbAmdModel;
			
	
	@Column(name = "COMMENT_TEXT" , nullable = true)
	private String commentText;
	
	@Column(name="STATUS",nullable = false, precision = 10)
	private int status;
	
	@Column(name = "RQST_DATE", nullable = true)
	private Date rqstDate;
	
	@Column(name = "EXCESS_FOR" , precision = 22, nullable = false)
	private int excessFor;
	
	@Column(name = "EXCESS_RQST_TYPE" , precision = 22, nullable = false)
	private int  excessRqstType;

	
	

	
	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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


	public String getCommentText() {
		return commentText;
	}


	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public Date getRqstDate() {
		return rqstDate;
	}


	public void setRqstDate(Date rqstDate) {
		this.rqstDate = rqstDate;
	}




	public int getExcessRqstType() {
		return excessRqstType;
	}


	public void setExcessRqstType(int excessRqstType) {
		this.excessRqstType = excessRqstType;
	}


	public int getExcessFor() {
		return excessFor;
	}


	public void setExcessFor(int excessFor) {
		this.excessFor = excessFor;
	}


	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}


	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}


	public TransactionAmendmentModel getTrxAmdModel() {
		return trxAmdModel;
	}


	public void setTrxAmdModel(TransactionAmendmentModel trxAmdModel) {
		this.trxAmdModel = trxAmdModel;
	}


	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}


	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}


	public PartBoughtAmmendmentModel getTrxPbAmdModel() {
		return trxPbAmdModel;
	}


	public void setTrxPbAmdModel(PartBoughtAmmendmentModel trxPbAmdModel) {
		this.trxPbAmdModel = trxPbAmdModel;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((commentText == null) ? 0 : commentText.hashCode());
		result = prime * result + ((dealtypeModel == null) ? 0 : dealtypeModel.hashCode());
		result = prime * result + ((distModel == null) ? 0 : distModel.hashCode());
		result = prime * result + ((dlTypeSysSeq == null) ? 0 : dlTypeSysSeq.hashCode());
		result = prime * result + excessFor;
		result = prime * result + excessRqstType;
		result = prime * result + ((partBoughtModel == null) ? 0 : partBoughtModel.hashCode());
		result = prime * result + ((rqstDate == null) ? 0 : rqstDate.hashCode());
		result = prime * result + status;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((transactionModel == null) ? 0 : transactionModel.hashCode());
		result = prime * result + ((trxDistSysSeq == null) ? 0 : trxDistSysSeq.hashCode());
		result = prime * result + ((trxPbSysSeq == null) ? 0 : trxPbSysSeq.hashCode());
		result = prime * result + ((trxSysSeq == null) ? 0 : trxSysSeq.hashCode());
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
		ExcessApprovalRequestModel other = (ExcessApprovalRequestModel) obj;
		if (commentText == null) {
			if (other.commentText != null)
				return false;
		} else if (!commentText.equals(other.commentText))
			return false;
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
		if (excessFor != other.excessFor)
			return false;
		if (excessRqstType != other.excessRqstType)
			return false;
		if (partBoughtModel == null) {
			if (other.partBoughtModel != null)
				return false;
		} else if (!partBoughtModel.equals(other.partBoughtModel))
			return false;
		if (rqstDate == null) {
			if (other.rqstDate != null)
				return false;
		} else if (!rqstDate.equals(other.rqstDate))
			return false;
		if (status != other.status)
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
		return true;
	}


	@Override
	 public ExcessApprovalRequestModel clone() 
	 { 
		 ExcessApprovalRequestModel excessRequestModel=null;
		 	try {
		 		excessRequestModel = (ExcessApprovalRequestModel) super.clone();
		 	} catch (CloneNotSupportedException e) {
		 			// TODO Auto-generated catch block
		 			e.printStackTrace();
		 	} 
		 	this.setSysSeq(0);
		 	return excessRequestModel;
	 }




	
	
	
}
