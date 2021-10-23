package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVModel;
import com.corrtec.core.security.site.SiteModel;

/**
 * @author m. ali
 *
 */
@Entity
@Table(name = "CTRY_LIMIT_RESERVE_UV", schema = "crlmtadmin")
public class CtryLimitReservationUVModel extends BaseModel{
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RESERVE_SYS_SEQ")
	private Long sysSeq;
	
	@Column(name = "IS_SHARE")
	private Integer isShare;
	
	/*Self Join*/
	@Column(name = "LMT_SHARE_SYS_SEQ")
	private Long lmtShareSysSeq;
	
	@Column(name = "IS_FOR_ALL_SITE")
	private Integer isForAllSite;
	
	/*Relationship with SITE*/
	@Column(name = "SITE_SYS_SEQ")
	private Long siteSysSeq;
	
	@Column(name = "IS_LMT_CAP")
	private Integer isLimitCap;
	
	/*Relationship with Ctry LIMIT DETAIL*/
	@Column(name = "Ctry_LIMIT_DETAIL_SYS_SEQ")
	private Long ctryLmtDetailSysSeq;
	
	@Column(name = "AMT")
	private BigDecimal resAmt;
	
	@Column(name = "AMT_CV")
	private BigDecimal resAmtCV;
	
	@Column(name = "RESERVE_EXPIRY")
	private Date resExpireOn;
	
	@Column(name = "SHORT_PURPOSE")
	private String shortPurpose;
	
	@Column(name = "LONG_PURPOSE")
	private String longPurpose;
	
	/*Restriction/Comments*/
	@Column(name = "RESTR_SYS_SEQ")
	private Long restrictionSysSeq;
	
	@Column(name = "STATUS")
	private int status;
	
	
	@Column(name = "EFFCTIV_DATE")
	private Date effectvDate;
	
	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utlzAmtCV;
	
	
	@Column(name = "BLCK_AMT_CV")
	private BigDecimal blkAmtCV;
	
	
	@Column(name = "TBD_MTG_AMT_CV")
	private BigDecimal mtgAmtCU;

	@Column (name ="VERSION_NO")
	private int versionNo;

	
	@ManyToOne(optional = true)
	@JoinColumn(name="Ctry_LIMIT_DETAIL_SYS_SEQ",referencedColumnName ="Ctry_LIMIT_DET_SYS_SEQ",insertable = false, updatable=false)
	private CtryLimitDetailUVModel ctryLimitDetailUVModel;
	
	@ManyToOne(optional = true)
	@JoinColumn(name="SITE_SYS_SEQ",referencedColumnName ="SITE_SYS_SEQ",insertable = false, updatable=false)
	private SiteModel siteModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", 	insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column (name ="MANUAL_RESTR")
	private String manualRestr;
	
	@Column (name ="RSRVTN_TYPE")
	private int reservationType;
	
	
	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Integer getIsShare() {
		return isShare;
	}


	public void setIsShare(Integer isShare) {
		this.isShare = isShare;
	}


	public Long getLmtShareSysSeq() {
		return lmtShareSysSeq;
	}


	public void setLmtShareSysSeq(Long lmtShareSysSeq) {
		this.lmtShareSysSeq = lmtShareSysSeq;
	}


	public Integer getIsForAllSite() {
		return isForAllSite;
	}


	public void setIsForAllSite(Integer isForAllSite) {
		this.isForAllSite = isForAllSite;
	}


	public Long getSiteSysSeq() {
		return siteSysSeq;
	}


	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}


	public Integer getIsLimitCap() {
		return isLimitCap;
	}


	public void setIsLimitCap(Integer isLimitCap) {
		this.isLimitCap = isLimitCap;
	}


	public Long getCtryLmtDetailSysSeq() {
		return ctryLmtDetailSysSeq;
	}


	public void setCtryLmtDetailSysSeq(Long ctryLmtDetailSysSeq) {
		this.ctryLmtDetailSysSeq = ctryLmtDetailSysSeq;
	}


	public BigDecimal getResAmt() {
		return resAmt;
	}


	public void setResAmt(BigDecimal resAmt) {
		this.resAmt = resAmt;
	}


	public BigDecimal getResAmtCV() {
		return resAmtCV;
	}


	public void setResAmtCV(BigDecimal resAmtCV) {
		this.resAmtCV = resAmtCV;
	}


	public Date getResExpireOn() {
		return resExpireOn;
	}


	public void setResExpireOn(Date resExpireOn) {
		this.resExpireOn = resExpireOn;
	}


	public String getShortPurpose() {
		return shortPurpose;
	}


	public void setShortPurpose(String shortPurpose) {
		this.shortPurpose = shortPurpose;
	}


	public String getLongPurpose() {
		return longPurpose;
	}


	public void setLongPurpose(String longPurpose) {
		this.longPurpose = longPurpose;
	}


	public Long getRestrictionSysSeq() {
		return restrictionSysSeq;
	}


	public void setRestrictionSysSeq(Long restrictionSysSeq) {
		this.restrictionSysSeq = restrictionSysSeq;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}


	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}


	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}


	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}


	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}


	public BigDecimal getMtgAmtCU() {
		return mtgAmtCU;
	}


	public void setMtgAmtCU(BigDecimal mtgAmtCU) {
		this.mtgAmtCU = mtgAmtCU;
	}


	public CtryLimitDetailUVModel getCtryLimitDetailUVModel() {
		return ctryLimitDetailUVModel;
	}


	public void setCtryLimitDetailUVModel(CtryLimitDetailUVModel ctryLimitDetailUVModel) {
		this.ctryLimitDetailUVModel = ctryLimitDetailUVModel;
	}


	public SiteModel getSiteModel() {
		return siteModel;
	}


	public void setSiteModel(SiteModel siteModel) {
		this.siteModel = siteModel;
	}


	public StatusModel getStatusModel() {
		return statusModel;
	}


	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}


	public String getManualRestr() {
		return manualRestr;
	}


	public void setManualRestr(String manualRestr) {
		this.manualRestr = manualRestr;
	}


	public int getReservationType() {
		return this.reservationType;
	}


	public void setReservationType(int reservationType) {
		this.reservationType = reservationType;
	}


	public Date getEffectvDate() {
		return effectvDate;
	}


	public void setEffectvDate(Date effectvDate) {
		this.effectvDate = effectvDate;
	}
	
	

}
