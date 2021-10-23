package com.corrtec.core.setup.compliance.dsr;

public class DSRCountryDto {
    
    // ------------------ Private Properties ------------------ //
    private long sysSeq;
    
    private String countryCode;
    
    private String countryName;
    
    // ------------------ constructors ------------------ //
    public DSRCountryDto() {
	
    }
    
    public DSRCountryDto(long sysSeq, String countryCode, String countryName) {
	super();
	this.sysSeq = sysSeq;
	this.countryCode = countryCode;
	this.countryName = countryName;
    }

    // ------------------ getters and setters ------------------ //
    public long getSysSeq() {
        return sysSeq;
    }

    public void setSysSeq(long sysSeq) {
        this.sysSeq = sysSeq;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
}
