package com.corrtec.core.setup.ucr;

public class UCRappForDto {
	
	private long sysSeq;
	private int tblID;
	
	private int isChecked;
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

	
	public int getIsChecked() {
		return isChecked;
	}
	public void setIsChecked(int isChecked) {
		this.isChecked = isChecked;
	}
	
	public UCRappForDto() {
		
	}
	public UCRappForDto(long sysSeq, int tblID,  int isChecked) {
		super();
		this.sysSeq = sysSeq;
		this.tblID = tblID;
		
		this.isChecked = isChecked;
	}
	
	
}
