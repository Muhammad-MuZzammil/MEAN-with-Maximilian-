package com.corrtec.core.setup.relucr;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;


/**
 * @author Osama
 *
 */
@Entity
@Table(name = "RELUCR", schema = "CRSETUPADMIN")
public class RelUCRModel extends BaseModel implements Serializable{
	
	public RelUCRModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="RELUCR_SYSSEQ")
	private long sysSeq;
	
	@Column(name = "TBL_ID")
	private int tblID;

	@Column(name = "UCR_SYS_SEQ")
	private long ucrSysSeq;
	
	@Column(name = "REC_SYSSEQ")
	private long recSeq;
	
	@ManyToOne(optional=true)
	@JoinColumn(name="REC_SYSSEQ", referencedColumnName="RRT_SYS_SEQ", insertable=false, updatable=false)
	private RiskRatingTierModel rskrtngter;

	public RelUCRModel(long sysSeq, int tblID, long ucrSysSeq, long recSeq) {
		super();
		this.sysSeq = sysSeq;
		this.tblID = tblID;
		this.ucrSysSeq = ucrSysSeq;
		this.recSeq = recSeq;
	}

	public long getRecSeq() {
		return recSeq;
	}

	public void setRecSeq(long recSeq) {
		this.recSeq = recSeq;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public int getTblID() {
		return tblID;
	}

	public void setTblID(int tblID) {
		this.tblID = tblID;
	}

	public long getUcrSysSeq() {
		return ucrSysSeq;
	}

	public void setUcrSysSeq(long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	
}


