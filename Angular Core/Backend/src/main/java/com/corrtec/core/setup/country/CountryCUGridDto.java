package com.corrtec.core.setup.country;


/**
 * This is the Dto for the Grid Screen of the business entity 'Country CU' 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryCUModel
 */
public class CountryCUGridDto {

	private long sysSeq;

	private String cuCode;
	
	private String cuName;
	
	private boolean selected;
	
	private String leSysSeq;
	
	private String leCode;
	
	private String leName;

	
	
	public CountryCUGridDto() {
		
	}


	public CountryCUGridDto(long sysSeq, String cuCode, String cuName, boolean selected, String leCode, String leName) {
		super();
		this.sysSeq = sysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.selected = selected;
		this.leCode = leCode;
		this.leName = leName;
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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


	public boolean isSelected() {
		return selected;
	}


	public void setSelected(boolean selected) {
		this.selected = selected;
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


	@Override
	public String toString() {
		return "CountryCUGridDto [sysSeq=" + sysSeq + ", cuCode=" + cuCode + ", cuName=" + cuName + ", selected="
				+ selected + ", leSysSeq=" + leSysSeq + ", leCode=" + leCode + ", leName=" + leName + "]";
	}

	
}
