package com.corrtec.core.common.IncidentalDealIndicator;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


import com.corrtec.core.base.BaseModel;

@Entity
@Table(name = "SYSCOMBO", schema = "CRLMTMETA")
public class IncidentalDealIndicatorModel  extends BaseModel {
	
	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "SYSSEQ")
	private long sysSeq;
	
	@Column(name = "TBL_ID")
	private Long tblId;
	
	@Column(name = "FELD_ID")
	private Long feldId;
	
	@Column(name = "CMB_ID")
	private Long cmbId;

	@Column(name = "CMB_DESC")
	private String cmbDesc;

	public Long getTblId() {
		return tblId;
	}

	public void setTblId(Long tblId) {
		this.tblId = tblId;
	}

	public Long getFeldId() {
		return feldId;
	}

	public void setFeldId(Long feldId) {
		this.feldId = feldId;
	}

	public Long getCmbId() {
		return cmbId;
	}

	public void setCmbId(Long cmbId) {
		this.cmbId = cmbId;
	}

	public String getCmbDesc() {
		return cmbDesc;
	}

	public void setCmbDesc(String cmbDesc) {
		this.cmbDesc = cmbDesc;
	}

	public IncidentalDealIndicatorModel() {
		}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	
	
}
