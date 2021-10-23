package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@DynamicUpdate
@Table(name = "DL_APP_TA_EXP_CTRY", schema = "CORRRISKADMIN")
public class DAATransAmendCtryExposureModel extends DAADealActorExposureModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TA_EXP_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long ctryLimitDetailSysSeq;

	@Column(name = "GROSS_EXP")
	private BigDecimal grossExpAmt;

	@Column(name = "GROSS_EXP_CV")
	private BigDecimal grossExpAmtCV;

	@Column(name = "CUMU_EXP")
	private BigDecimal cumulativeExpAmt;

	@Column(name = "CUMU_EXP_CV")
	private BigDecimal cumulativeExpAmtCV;

	@Column(name = "NET_EXP")
	private BigDecimal netExpAmt;

	@Column(name = "NET_EXP_CV")
	private BigDecimal netExpAmtCV;

	@Column(name = "UNAPP_DIST_EFFECT_CV")
	private BigDecimal unAppDistEffectAmtCV;

	@Column(name = "APP_DIST_EFFECT_CV")
	private BigDecimal appDistEffectAmtCV;

	@Column(name = "SMT_AMT_CV")
	private BigDecimal submittedAmtCv;

	@Column(name = "BLK_AMT_CV")
	private BigDecimal blockedAmtCv;

	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utilizedAmtCv;

	@Column(name = "MTGT_AMT_CV")
	private BigDecimal mitigationAmtCv;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@Column(name = "IS_GROSS")
	private Byte isGross;

	@Column(name = "UNAPP_DIST_EFFECT")
	private BigDecimal unAppDistEffectAmt;

	@Column(name = "APP_DIST_EFFECT")
	private BigDecimal appDistEffectAmt;

	@Column(name = "SMT_AMT")
	private BigDecimal submittedAmt;

	@Column(name = "BLK_AMT")
	private BigDecimal blockedAmt;

	@Column(name = "UTLZ_AMT")
	private BigDecimal utilizedAmt;

	@Column(name = "MTGT_AMT")
	private BigDecimal mitigationAmt;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CtryLimitDetailModel ctryLimitDetailModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_TA_CTRY_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAATransAmendCtryModel daaTransAmendCtryModel;

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	public Byte getIsGross() {
		return isGross;
	}

	public void setIsGross(Byte isGross) {
		this.isGross = isGross;
	}

	public DAATransAmendCtryModel getDaaTransAmendCtryModel() {
		return daaTransAmendCtryModel;
	}

	public void setDaaTransAmendCtryModel(DAATransAmendCtryModel daaTransAmendCtryModel) {
		this.daaTransAmendCtryModel = daaTransAmendCtryModel;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getCtryLimitDetailSysSeq() {
		return ctryLimitDetailSysSeq;
	}

	public void setCtryLimitDetailSysSeq(Long ctryLimitDetailSysSeq) {
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
	}

	public BigDecimal getGrossExpAmt() {
		return grossExpAmt;
	}

	public void setGrossExpAmt(BigDecimal grossExpAmt) {
		this.grossExpAmt = grossExpAmt;
	}

	public BigDecimal getGrossExpAmtCV() {
		return grossExpAmtCV;
	}

	public void setGrossExpAmtCV(BigDecimal grossExpAmtCV) {
		this.grossExpAmtCV = grossExpAmtCV;
	}

	public BigDecimal getCumulativeExpAmt() {
		return cumulativeExpAmt;
	}

	public void setCumulativeExpAmt(BigDecimal cumulativeExpAmt) {
		this.cumulativeExpAmt = cumulativeExpAmt;
	}

	public BigDecimal getCumulativeExpAmtCV() {
		return cumulativeExpAmtCV;
	}

	public void setCumulativeExpAmtCV(BigDecimal cumulativeExpAmtCV) {
		this.cumulativeExpAmtCV = cumulativeExpAmtCV;
	}

	public BigDecimal getNetExpAmt() {
		return netExpAmt;
	}

	public void setNetExpAmt(BigDecimal netExpAmt) {
		this.netExpAmt = netExpAmt;
	}

	public BigDecimal getNetExpAmtCV() {
		return netExpAmtCV;
	}

	public void setNetExpAmtCV(BigDecimal netExpAmtCV) {
		this.netExpAmtCV = netExpAmtCV;
	}

	public BigDecimal getUnAppDistEffectAmtCV() {
		return unAppDistEffectAmtCV;
	}

	public void setUnAppDistEffectAmtCV(BigDecimal unAppDistEffectAmtCV) {
		this.unAppDistEffectAmtCV = unAppDistEffectAmtCV;
	}

	public BigDecimal getAppDistEffectAmtCV() {
		return appDistEffectAmtCV;
	}

	public void setAppDistEffectAmtCV(BigDecimal appDistEffectAmtCV) {
		this.appDistEffectAmtCV = appDistEffectAmtCV;
	}

	public BigDecimal getSubmittedAmtCv() {
		return submittedAmtCv;
	}

	public void setSubmittedAmtCv(BigDecimal submittedAmtCv) {
		this.submittedAmtCv = submittedAmtCv;
	}

	public BigDecimal getBlockedAmtCv() {
		return blockedAmtCv;
	}

	public void setBlockedAmtCv(BigDecimal blockedAmtCv) {
		this.blockedAmtCv = blockedAmtCv;
	}

	public BigDecimal getUtilizedAmtCv() {
		return utilizedAmtCv;
	}

	public void setUtilizedAmtCv(BigDecimal utilizedAmtCv) {
		this.utilizedAmtCv = utilizedAmtCv;
	}

	public BigDecimal getMitigationAmtCv() {
		return mitigationAmtCv;
	}

	public void setMitigationAmtCv(BigDecimal mitigationAmtCv) {
		this.mitigationAmtCv = mitigationAmtCv;
	}

	public BigDecimal getUnAppDistEffectAmt() {
		return unAppDistEffectAmt;
	}

	public void setUnAppDistEffectAmt(BigDecimal unAppDistEffectAmt) {
		this.unAppDistEffectAmt = unAppDistEffectAmt;
	}

	public BigDecimal getAppDistEffectAmt() {
		return appDistEffectAmt;
	}

	public void setAppDistEffectAmt(BigDecimal appDistEffectAmt) {
		this.appDistEffectAmt = appDistEffectAmt;
	}

	public BigDecimal getSubmittedAmt() {
		return submittedAmt;
	}

	public void setSubmittedAmt(BigDecimal submittedAmt) {
		this.submittedAmt = submittedAmt;
	}

	public BigDecimal getBlockedAmt() {
		return blockedAmt;
	}

	public void setBlockedAmt(BigDecimal blockedAmt) {
		this.blockedAmt = blockedAmt;
	}

	public BigDecimal getUtilizedAmt() {
		return utilizedAmt;
	}

	public void setUtilizedAmt(BigDecimal utilizedAmt) {
		this.utilizedAmt = utilizedAmt;
	}

	public BigDecimal getMitigationAmt() {
		return mitigationAmt;
	}

	public void setMitigationAmt(BigDecimal mitigationAmt) {
		this.mitigationAmt = mitigationAmt;
	}

	public DAATransAmendCtryExposureModel() {
		super();
	}
	
	public CtryLimitDetailModel getCtryLimitDetailModel() {
		return ctryLimitDetailModel;
	}

	public void setCtryLimitDetailModel(CtryLimitDetailModel ctryLimitDetailModel) {
		this.ctryLimitDetailModel = ctryLimitDetailModel;
	}

	public DAATransAmendCtryExposureModel(long sysSeq, Long ctryLimitDetailSysSeq, BigDecimal grossExpAmt,
			BigDecimal grossExpAmtCV, BigDecimal cumulativeExpAmt, BigDecimal cumulativeExpAmtCV, BigDecimal netExpAmt,
			BigDecimal netExpAmtCV, BigDecimal unAppDistEffectAmtCV, BigDecimal appDistEffectAmtCV,
			BigDecimal submittedAmtCv, BigDecimal blockedAmtCv, BigDecimal utilizedAmtCv, BigDecimal mitigationAmtCv,
			Long limitTypeSysSeq, Byte isGross, BigDecimal unAppDistEffectAmt, BigDecimal appDistEffectAmt,
			BigDecimal submittedAmt, BigDecimal blockedAmt, BigDecimal utilizedAmt, BigDecimal mitigationAmt,
			CtryLimitDetailModel ctryLimitDetailModel, DAATransAmendCtryModel daaTransCtryModel) {
		super();
		this.sysSeq = sysSeq;
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
		this.grossExpAmt = grossExpAmt;
		this.grossExpAmtCV = grossExpAmtCV;
		this.cumulativeExpAmt = cumulativeExpAmt;
		this.cumulativeExpAmtCV = cumulativeExpAmtCV;
		this.netExpAmt = netExpAmt;
		this.netExpAmtCV = netExpAmtCV;
		this.unAppDistEffectAmtCV = unAppDistEffectAmtCV;
		this.appDistEffectAmtCV = appDistEffectAmtCV;
		this.submittedAmtCv = submittedAmtCv;
		this.blockedAmtCv = blockedAmtCv;
		this.utilizedAmtCv = utilizedAmtCv;
		this.mitigationAmtCv = mitigationAmtCv;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.isGross = isGross;
		this.unAppDistEffectAmt = unAppDistEffectAmt;
		this.appDistEffectAmt = appDistEffectAmt;
		this.submittedAmt = submittedAmt;
		this.blockedAmt = blockedAmt;
		this.utilizedAmt = utilizedAmt;
		this.mitigationAmt = mitigationAmt;
		this.ctryLimitDetailModel = ctryLimitDetailModel;
		this.daaTransAmendCtryModel = daaTransCtryModel;
	}

	@Override
	public String toString() {
		return "DAATransCtryExposureModel [sysSeq=" + sysSeq + ", ctryLimitDetailSysSeq=" + ctryLimitDetailSysSeq
				+ ", grossExpAmt=" + grossExpAmt + ", grossExpAmtCV=" + grossExpAmtCV + ", cumulativeExpAmt="
				+ cumulativeExpAmt + ", cumulativeExpAmtCV=" + cumulativeExpAmtCV + ", netExpAmt=" + netExpAmt
				+ ", netExpAmtCV=" + netExpAmtCV + ", unAppDistEffectAmtCV=" + unAppDistEffectAmtCV
				+ ", appDistEffectAmtCV=" + appDistEffectAmtCV + ", submittedAmtCv=" + submittedAmtCv
				+ ", blockedAmtCv=" + blockedAmtCv + ", utilizedAmtCv=" + utilizedAmtCv + ", mitigationAmtCv="
				+ mitigationAmtCv + ", limitTypeSysSeq=" + limitTypeSysSeq + ", isGross=" + isGross
				+ ", unAppDistEffectAmt=" + unAppDistEffectAmt + ", appDistEffectAmt=" + appDistEffectAmt
				+ ", submittedAmt=" + submittedAmt + ", blockedAmt=" + blockedAmt + ", utilizedAmt=" + utilizedAmt
				+ ", mitigationAmt=" + mitigationAmt + ", ctryLimitDetailModel=" + ctryLimitDetailModel
				+ ", daaTransCtryModel=" + daaTransAmendCtryModel + "]";
	}
	
	
	public DAATransAmendCtryExposureModel copy(DAATransAmendCtryExposureModel pvoModel)
	{
		DAATransAmendCtryExposureModel exposureModel = new DAATransAmendCtryExposureModel(
				pvoModel.getSysSeq() ,
				pvoModel.getCtryLimitDetailSysSeq(),
				pvoModel.getGrossExpAmt(),
				pvoModel.getGrossExpAmtCV(),
				pvoModel.getCumulativeExpAmt(),
				pvoModel.getCumulativeExpAmtCV() ,
				pvoModel.getNetExpAmt() ,
				pvoModel.getNetExpAmtCV(),
				pvoModel.getUnAppDistEffectAmtCV(),
				pvoModel.getAppDistEffectAmtCV(),
				pvoModel.getSubmittedAmtCv(),
				pvoModel.getBlockedAmtCv(),
				pvoModel.getUtilizedAmtCv(),
				pvoModel.getMitigationAmtCv(),
				pvoModel.getLimitTypeSysSeq(),
				pvoModel.getIsGross(),
				pvoModel.getUnAppDistEffectAmt(),
				pvoModel.getAppDistEffectAmt(),
				pvoModel.getSubmittedAmt(),
				pvoModel.getBlockedAmt(),
				pvoModel.getUtilizedAmt(),
				pvoModel.getMitigationAmt(),
				pvoModel.getCtryLimitDetailModel(),
				pvoModel.getDaaTransAmendCtryModel()
				);
		System.out.println(" inside copy row " +exposureModel.getSysSeq());
		return exposureModel;
	}
	
	public List<DAATransAmendCtryExposureModel> copy(List<DAATransAmendCtryExposureModel> pvoModelLst){
		
		List<DAATransAmendCtryExposureModel> lstRetModel =new ArrayList<DAATransAmendCtryExposureModel>();
		
		pvoModelLst.forEach(t->{
			lstRetModel.add(t.copy(t));
			System.out.println("insiede rows copied " + t.getSysSeq());
		});
		return lstRetModel;
	}
		


}