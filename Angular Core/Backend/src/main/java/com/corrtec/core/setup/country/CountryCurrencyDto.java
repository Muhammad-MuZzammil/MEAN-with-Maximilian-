package com.corrtec.core.setup.country;

/**
 * This is the POJO / model class for the business entity 'Country Currency' (A
 * child entity of 'Country' entity)
 * 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryModel
 *
 */
public class CountryCurrencyDto {

	private long sysSeq;

	private String ccyCode;

	private String ccyName;

	public CountryCurrencyDto() {

	}

	public CountryCurrencyDto(long sysSeq, String ccyCode, String ccyName) {
		super();
		this.sysSeq = sysSeq;
		this.ccyCode = ccyCode;
		this.ccyName = ccyName;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

}
