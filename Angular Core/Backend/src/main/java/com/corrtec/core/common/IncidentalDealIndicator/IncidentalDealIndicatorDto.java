package com.corrtec.core.common.IncidentalDealIndicator;

public class IncidentalDealIndicatorDto {


	
	Long tblId;
	
	Long feldId;
	
	Long cmbId;
	
	String cmbDesc;
	
	public IncidentalDealIndicatorDto() {
		
	}

	public IncidentalDealIndicatorDto( Long tblId, Long feldId, Long cmbId, String cmbDesc) {
		super();
		
		this.tblId = tblId;
		this.feldId = feldId;
		this.cmbId = cmbId;
		this.cmbDesc = cmbDesc;
	}

	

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
	
	
	
}
