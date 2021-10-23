package com.corrtec.core.security.site;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Version;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.policy.PolicyModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * This is the Dto for the Detail Screen of the limit share screen.
 * 
 * @author SGD
 * @see com.corrtec.core.security.site.SiteModel
 */
public class SiteLookupFromLimitShareDto {
	
	private long sysSeq;

	private String siteCode;

	private String siteName;

	private Long status;
	
	private String statusDescr;

	
	public SiteLookupFromLimitShareDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SiteLookupFromLimitShareDto(long sysSeq, String siteCode, String siteName) {
		super();
		this.sysSeq = sysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
	}
	

	public SiteLookupFromLimitShareDto(long sysSeq, String siteCode, String siteName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
		this.status = status;
		this.statusDescr = statusDescr;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	
}
