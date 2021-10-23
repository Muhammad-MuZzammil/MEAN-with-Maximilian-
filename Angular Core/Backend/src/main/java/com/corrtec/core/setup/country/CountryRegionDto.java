package com.corrtec.core.setup.country;

/**
 * This is the POJO / model class for the business entity 'Country Region' (A child entity of 'Country' entity) 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryModel
 *
 */
public class CountryRegionDto {

	private long sysSeq;

	private String regionCode;

	private String regionName;

	public CountryRegionDto() {
		
	}

	public CountryRegionDto(long sysSeq, String regionCode, String regionName) {
		super();
		this.sysSeq = sysSeq;
		this.regionCode = regionCode;
		this.regionName = regionName;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}
	
	

	
	
}
