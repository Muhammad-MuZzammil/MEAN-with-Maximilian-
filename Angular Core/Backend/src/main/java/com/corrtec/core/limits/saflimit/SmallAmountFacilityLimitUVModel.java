package com.corrtec.core.limits.saflimit;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;

@Entity
@Table(name = "saf_limit_uv", schema = "crlmtadmin")
public class SmallAmountFacilityLimitUVModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SAF_SYS_SEQ")
	private Long sysSeq;

	@NotNull(message="{saflimit.leSysSeq.notBlank}")
	@Column(name = "LE_SYS_SEQ")
	private Long leSysSeq;

	@NotNull(message="{saflimit.ccySysSeq.notBlank}")
	@Column(name = "CCY_SYS_SEQ")
	private Long ccySysSeq;

	@NotNull(message="{saflimit.ccyRate.notBlank}")
	@Column(name = "CCY_RATE")
	private BigDecimal ccyRate;

	@NotNull(message="{saflimit.allocAmount.notBlank}")
	@Column(name = "ALLOC_AMT")
	private BigDecimal allocAmount;

	@NotNull(message="{saflimit.allocAmountCv.notBlank}")
	@Column(name = "ALLOC_AMT_CV")
	private BigDecimal allocAmountCv;

	@Column(name = "UTLZ_AMT")
	private BigDecimal utlzAmount;

	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utlzAmountCv;

	@Column(name = "MTGD_AMT")
	private BigDecimal mtgdAmount;

	@Column(name = "MTGD_AMT_CV")
	private BigDecimal mtgdAmountCv;

	@Column(name = "NET_MTGD_AMT")
	private BigDecimal netMtgdAmount;

	@Column(name = "NET_MTGD_AMT_CV")
	private BigDecimal netMtgdAmountCv;

	@Column(name = "BLKD_AMT")
	private BigDecimal blkdAmount;

	@Column(name = "BLKD_AMT_CV")
	private BigDecimal blkdAmountCv;

	@Column(name = "SBMT_AMT")
	private BigDecimal sbmtAmount;

	@Column(name = "SBMT_AMT_CV")
	private BigDecimal sbmtAmountCv;

	@Column(name = "MAX_DL_AMT")
	private BigDecimal maxDlAmount;

	@Column(name = "MAX_DL_AMT_CV")
	private BigDecimal maxDlAmountCv;

	@Column(name = "PER_CB_CAP_AMT")
	private BigDecimal perCbCapAmount;

	@Column(name = "PER_CB_CAP_AMT_CV")
	private BigDecimal perCbCapAmountCv;

	@NotNull
	@Column(name = "VERSION_NO")
	private int versionNo;

	@NotNull
	@Column(name = "STATUS")
	private int status;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
	private LegalEntityModel legalEntityModel;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModel;

	public SmallAmountFacilityLimitUVModel()
	{
		
	}

	public SmallAmountFacilityLimitUVModel(Long sysSeq, @NotNull Long leSysSeq, @NotNull Long ccySysSeq,
			@NotNull BigDecimal ccyRate, @NotNull BigDecimal allocAmount, @NotNull BigDecimal allocAmountCv,
			BigDecimal utlzAmount, BigDecimal utlzAmountCv, BigDecimal mtgdAmount, BigDecimal mtgdAmountCv,
			BigDecimal netMtgdAmount, BigDecimal netMtgdAmountCv, BigDecimal blkdAmount, BigDecimal blkdAmountCv,
			BigDecimal sbmtAmount, BigDecimal sbmtAmountCv, BigDecimal maxDlAmount, BigDecimal maxDlAmountCv,
			BigDecimal perCbCapAmount, BigDecimal perCbCapAmountCv, @NotNull int versionNo, @NotNull int status,
			StatusModel statusModel, LegalEntityModel legalEntityModel, CurrencyModel currencyModel) {
		super();
		this.sysSeq = sysSeq;
		this.leSysSeq = leSysSeq;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.allocAmount = allocAmount;
		this.allocAmountCv = allocAmountCv;
		this.utlzAmount = utlzAmount;
		this.utlzAmountCv = utlzAmountCv;
		this.mtgdAmount = mtgdAmount;
		this.mtgdAmountCv = mtgdAmountCv;
		this.netMtgdAmount = netMtgdAmount;
		this.netMtgdAmountCv = netMtgdAmountCv;
		this.blkdAmount = blkdAmount;
		this.blkdAmountCv = blkdAmountCv;
		this.sbmtAmount = sbmtAmount;
		this.sbmtAmountCv = sbmtAmountCv;
		this.maxDlAmount = maxDlAmount;
		this.maxDlAmountCv = maxDlAmountCv;
		this.perCbCapAmount = perCbCapAmount;
		this.perCbCapAmountCv = perCbCapAmountCv;
		this.versionNo = versionNo;
		this.status = status;
		this.statusModel = statusModel;
		this.legalEntityModel = legalEntityModel;
		this.currencyModel = currencyModel;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public BigDecimal getAllocAmount() {
		return allocAmount;
	}

	public void setAllocAmount(BigDecimal allocAmount) {
		this.allocAmount = allocAmount;
	}

	public BigDecimal getAllocAmountCv() {
		return allocAmountCv;
	}

	public void setAllocAmountCv(BigDecimal allocAmountCv) {
		this.allocAmountCv = allocAmountCv;
	}

	public BigDecimal getUtlzAmount() {
		return utlzAmount;
	}

	public void setUtlzAmount(BigDecimal utlzAmount) {
		this.utlzAmount = utlzAmount;
	}

	public BigDecimal getUtlzAmountCv() {
		return utlzAmountCv;
	}

	public void setUtlzAmountCv(BigDecimal utlzAmountCv) {
		this.utlzAmountCv = utlzAmountCv;
	}

	public BigDecimal getMtgdAmount() {
		return mtgdAmount;
	}

	public void setMtgdAmount(BigDecimal mtgdAmount) {
		this.mtgdAmount = mtgdAmount;
	}

	public BigDecimal getMtgdAmountCv() {
		return mtgdAmountCv;
	}

	public void setMtgdAmountCv(BigDecimal mtgdAmountCv) {
		this.mtgdAmountCv = mtgdAmountCv;
	}

	public BigDecimal getNetMtgdAmount() {
		return netMtgdAmount;
	}

	public void setNetMtgdAmount(BigDecimal netMtgdAmount) {
		this.netMtgdAmount = netMtgdAmount;
	}

	public BigDecimal getNetMtgdAmountCv() {
		return netMtgdAmountCv;
	}

	public void setNetMtgdAmountCv(BigDecimal netMtgdAmountCv) {
		this.netMtgdAmountCv = netMtgdAmountCv;
	}

	public BigDecimal getBlkdAmount() {
		return blkdAmount;
	}

	public void setBlkdAmount(BigDecimal blkdAmount) {
		this.blkdAmount = blkdAmount;
	}

	public BigDecimal getBlkdAmountCv() {
		return blkdAmountCv;
	}

	public void setBlkdAmountCv(BigDecimal blkdAmountCv) {
		this.blkdAmountCv = blkdAmountCv;
	}

	public BigDecimal getSbmtAmount() {
		return sbmtAmount;
	}

	public void setSbmtAmount(BigDecimal sbmtAmount) {
		this.sbmtAmount = sbmtAmount;
	}

	public BigDecimal getSbmtAmountCv() {
		return sbmtAmountCv;
	}

	public void setSbmtAmountCv(BigDecimal sbmtAmountCv) {
		this.sbmtAmountCv = sbmtAmountCv;
	}

	public BigDecimal getMaxDlAmount() {
		return maxDlAmount;
	}

	public void setMaxDlAmount(BigDecimal maxDlAmount) {
		this.maxDlAmount = maxDlAmount;
	}

	public BigDecimal getMaxDlAmountCv() {
		return maxDlAmountCv;
	}

	public void setMaxDlAmountCv(BigDecimal maxDlAmountCv) {
		this.maxDlAmountCv = maxDlAmountCv;
	}

	public BigDecimal getPerCbCapAmount() {
		return perCbCapAmount;
	}

	public void setPerCbCapAmount(BigDecimal perCbCapAmount) {
		this.perCbCapAmount = perCbCapAmount;
	}

	public BigDecimal getPerCbCapAmountCv() {
		return perCbCapAmountCv;
	}

	public void setPerCbCapAmountCv(BigDecimal perCbCapAmountCv) {
		this.perCbCapAmountCv = perCbCapAmountCv;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public LegalEntityModel getLegalEntityModel() {
		return legalEntityModel;
	}

	public void setLegalEntityModel(LegalEntityModel legalEntityModel) {
		this.legalEntityModel = legalEntityModel;
	}

	public CurrencyModel getCurrencyModel() {
		return currencyModel;
	}

	public void setCurrencyModel(CurrencyModel currencyModel) {
		this.currencyModel = currencyModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}