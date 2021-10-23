package com.corrtec.core.setup.compliance.dsr;

import javax.persistence.Version;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * This is the Dto for the Detail Screen of the business entity 'Deal Shielding Restrictions' 
 * <br> It contains data attributes which are required on the UI Detail screen.
 * @author M. Asad Ghouri
 * @see com.corrtec.core.setup.compliance.dsr.DSRModel
 */
public class DSRDetailDto {
    
    // ------------------ private properties ------------------ //
    // sysSeq should not be null. 
    @NotNull
    private long sysSeq;
    


    @Pattern(regexp="^[A-Za-z0-9]*$", message="{dsr.dsrrestCode.pattern}")
    @Size(max=16, message="{dsr.restCode.size}")
    @NotBlank(message="{dsr.restCode.notBlank}")
    private String restCode;
    
//    @Pattern(regexp="^[A-Za-z0-9]*$", message="{dsr.dsrrestDesc.pattern}")
    @Size( max=35, message="{dsr.restDesc.size}")
    @NotBlank(message="{dsr.restDesc.notEmpty}")
    private String restDesc;
    
    // status should not be null.
    @NotNull(message="{dsr.status.notNull}")
    private int status;
    
    private String statusDescr;
    
    @Version
    @Valid
    @NotNull(message="{dsr.versionNo.notNull}")
    private int versionNo;
    
    // ------------------ constructor ------------------ //
    public DSRDetailDto() {
	super();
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

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getStatusDescr() {
        return statusDescr;
    }

    public void setStatusDescr(String statusDescr) {
        this.statusDescr = statusDescr;
    }
    
    public int getVersionNo() {
        return versionNo;
    }

    public void setVersionNo(int versionNo) {
        this.versionNo = versionNo;
    }

    @Override
    public int hashCode() {
	final int prime = 31;
	int result = 1;
	result = prime * result + ((restCode == null) ? 0 : restCode.hashCode());
	result = prime * result + ((restDesc == null) ? 0 : restDesc.hashCode());
	result = prime * result + status;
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
	DSRDetailDto other = (DSRDetailDto) obj;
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
	if (status != other.status)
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
	return "DSRDetailDto [sysSeq=" + sysSeq + ", restCode=" + restCode + ", restDesc=" + restDesc + ", status="
		+ status + ", statusDescr=" + statusDescr + "]";
    }
    
    
}
