package com.corrtec.core.setup.compliance.dsr;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotBlank;

/**
 * This is the Dto for the Grid Screen of the business entity 'Deal Shielding Restrictions' 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author M. Asad Ghouri
 * @see com.corrtec.core.setup.compliance.dsr.DSRModel
 */
public class DSRGridDto {
    
    // ------------------ private properties ------------------ //
    // sysSeq should not be null. 
    @NotNull
    private long sysSeq;
    
    // restCode has 2 validations, size & notBlank. 
    // -> if any 1 is violated it won't be validated.
    @Size(max=16, message="{dsr.restCode.size}")
    @NotBlank(message="{dsr.restCode.notBlank}")
    private String restCode;
    
    // restDesc has 2 validations, size & notBlank.
    // -> if any 1 is violated it won't be validated.
    @Size( max=50, message="{dsr.restDesc.size}")
    @NotBlank(message="{dsr.restDesc.notEmpty}")
    private String restDesc;
    
    private String statusDescr;
    
    // ------------------ constructors ------------------ //
    public DSRGridDto() {
	super();
    }
    
    public DSRGridDto(long sysSeq, String restCode, String restDesc, String statusDescr) {
	
	super();
	
	this.sysSeq = sysSeq;
	
	this.restCode = restCode;
	
	this.restDesc = restDesc;
	
	this.statusDescr = statusDescr;
    
    }
    
    
    // ------------------ getters and setters ------------------ //
    public long getSysSeq() {
        return sysSeq;
    }

    public void setSysSeq(long sysSeq) {
        this.sysSeq = sysSeq;
    }

    public String getRestCode() {
        return restCode;
    }

    public void setRestCode(String restCode) {
        this.restCode = restCode;
    }

    public String getRestDesc() {
        return restDesc;
    }

    public void setRestDesc(String restDesc) {
        this.restDesc = restDesc;
    }

    public String getStatusDescr() {
        return statusDescr;
    }

    public void setStatusDescr(String statusDescr) {
        this.statusDescr = statusDescr;
 }

    @Override
    public int hashCode() {
	final int prime = 31;
	int result = 1;
	result = prime * result + ((restCode == null) ? 0 : restCode.hashCode());
	result = prime * result + ((restDesc == null) ? 0 : restDesc.hashCode());
	result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
	result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
	DSRGridDto other = (DSRGridDto) obj;
	if (restCode == null) {
	    if (other.restCode != null)
		return false;
	} else if (!restCode.equals(other.restCode))
	    return false;
	if (restDesc == null) {
	    if (other.restDesc != null)
		return false;
	} else if (!restDesc.equals(other.restDesc))
	    return false;
	if (statusDescr == null) {
	    if (other.statusDescr != null)
		return false;
	} else if (!statusDescr.equals(other.statusDescr))
	    return false;
	if (sysSeq != other.sysSeq)
	    return false;
	return true;
    }

    @Override
    public String toString() {
	return "DSRGridDto [sysSeq=" + sysSeq + ", restCode=" + restCode + ", restDesc=" + restDesc + ", statusDescr="
		+ statusDescr + "]";
    }
    
    
}
