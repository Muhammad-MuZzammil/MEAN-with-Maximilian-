package com.corrtec.corrrisk.partboughtammendment.daa.pf;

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

import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_PBA_EXP_PF", schema = "CORRRISKADMIN")
public class DAAPartBoughtAmendPfExposureModel extends DAADealActorExposureModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PBA_EXP_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "PF_LIMIT_DET_SYS_SEQ")
	private Long pfLimitDetailSysSeq;

	@Column(name = "GROSS_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal grossExposureAmt;

	@Column(name = "GROSS_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal grossExposureAmtCV;

	@Column(name = "CUMU_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummulativeExposureAmt;

	@Column(name = "CUMU_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummulativeExposureAmtCV;

	@Column(name = "NET_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal netExposureAmt;

	@Column(name = "NET_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal netExposureAmtCV;

	@Column(name = "UNAPP_DIST_EFFECT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal unapprovedDistEffectsAmtCV;

	@Column(name = "APP_DIST_EFFECT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal approvedDistEffectsAmtCV;

	@Column(name = "SMT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal submittedAmtCV;

	@Column(name = "BLK_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal blockedAmtCV;

	@Column(name = "UTLZ_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal utilizedAmtCV;

	@Column(name = "MTGT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal mitigatedAmtCV;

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
	@JoinColumn(name = "PF_LIMIT_DET_SYS_SEQ", referencedColumnName = "PF_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private PortfolioLimitDetailModel pfLimitDetailModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_APP_PBA_PF_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DAAPartBoughtAmendPfModel daaPartBoughtAmendPfModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPfLimitDetailSysSeq() {
		return pfLimitDetailSysSeq;
	}

	public void setPfLimitDetailSysSeq(Long pfLimitDetailSysSeq) {
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
	}

	public BigDecimal getGrossExposureAmt() {
		return grossExposureAmt;
	}

	public void setGrossExposureAmt(BigDecimal grossExposureAmt) {
		this.grossExposureAmt = grossExposureAmt;
	}

	public BigDecimal getGrossExposureAmtCV() {
		return grossExposureAmtCV;
	}

	public void setGrossExposureAmtCV(BigDecimal grossExposureAmtCV) {
		this.grossExposureAmtCV = grossExposureAmtCV;
	}

	public BigDecimal getCummulativeExposureAmt() {
		return cummulativeExposureAmt;
	}

	public void setCummulativeExposureAmt(BigDecimal cummulativeExposureAmt) {
		this.cummulativeExposureAmt = cummulativeExposureAmt;
	}

	public BigDecimal getCummulativeExposureAmtCV() {
		return cummulativeExposureAmtCV;
	}

	public void setCummulativeExposureAmtCV(BigDecimal cummulativeExposureAmtCV) {
		this.cummulativeExposureAmtCV = cummulativeExposureAmtCV;
	}

	public BigDecimal getNetExposureAmt() {
		return netExposureAmt;
	}

	public void setNetExposureAmt(BigDecimal netExposureAmt) {
		this.netExposureAmt = netExposureAmt;
	}

	public BigDecimal getNetExposureAmtCV() {
		return netExposureAmtCV;
	}

	public void setNetExposureAmtCV(BigDecimal netExposureAmtCV) {
		this.netExposureAmtCV = netExposureAmtCV;
	}

	public BigDecimal getUnapprovedDistEffectsAmtCV() {
		return unapprovedDistEffectsAmtCV;
	}

	public void setUnapprovedDistEffectsAmtCV(BigDecimal unapprovedDistEffectsAmtCV) {
		this.unapprovedDistEffectsAmtCV = unapprovedDistEffectsAmtCV;
	}

	public BigDecimal getApprovedDistEffectsAmtCV() {
		return approvedDistEffectsAmtCV;
	}

	public void setApprovedDistEffectsAmtCV(BigDecimal approvedDistEffectsAmtCV) {
		this.approvedDistEffectsAmtCV = approvedDistEffectsAmtCV;
	}

	public BigDecimal getSubmittedAmtCV() {
		return submittedAmtCV;
	}

	public void setSubmittedAmtCV(BigDecimal submittedAmtCV) {
		this.submittedAmtCV = submittedAmtCV;
	}

	public BigDecimal getBlockedAmtCV() {
		return blockedAmtCV;
	}

	public void setBlockedAmtCV(BigDecimal blockedAmtCV) {
		this.blockedAmtCV = blockedAmtCV;
	}

	public BigDecimal getUtilizedAmtCV() {
		return utilizedAmtCV;
	}

	public void setUtilizedAmtCV(BigDecimal utilizedAmtCV) {
		this.utilizedAmtCV = utilizedAmtCV;
	}

	public BigDecimal getMitigatedAmtCV() {
		return mitigatedAmtCV;
	}

	public void setMitigatedAmtCV(BigDecimal mitigatedAmtCV) {
		this.mitigatedAmtCV = mitigatedAmtCV;
	}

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

	public PortfolioLimitDetailModel getPfLimitDetailModel() {
		return pfLimitDetailModel;
	}

	public void setPfLimitDetailModel(PortfolioLimitDetailModel pfLimitDetailModel) {
		this.pfLimitDetailModel = pfLimitDetailModel;
	}

	public DAAPartBoughtAmendPfModel getDaaPartBoughtAmendPfModel() {
		return daaPartBoughtAmendPfModel;
	}

	public void setDaaPartBoughtAmendPfModel(DAAPartBoughtAmendPfModel daaPartBoughtAmendPfModel) {
		this.daaPartBoughtAmendPfModel = daaPartBoughtAmendPfModel;
	}

	public DAAPartBoughtAmendPfExposureModel() {
		super();
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((appDistEffectAmt == null) ? 0 : appDistEffectAmt.hashCode());
		result = prime * result + ((approvedDistEffectsAmtCV == null) ? 0 : approvedDistEffectsAmtCV.hashCode());
		result = prime * result + ((blockedAmt == null) ? 0 : blockedAmt.hashCode());
		result = prime * result + ((blockedAmtCV == null) ? 0 : blockedAmtCV.hashCode());
		result = prime * result + ((cummulativeExposureAmt == null) ? 0 : cummulativeExposureAmt.hashCode());
		result = prime * result + ((cummulativeExposureAmtCV == null) ? 0 : cummulativeExposureAmtCV.hashCode());
		result = prime * result + ((daaPartBoughtAmendPfModel == null) ? 0 : daaPartBoughtAmendPfModel.hashCode());
		result = prime * result + ((grossExposureAmt == null) ? 0 : grossExposureAmt.hashCode());
		result = prime * result + ((grossExposureAmtCV == null) ? 0 : grossExposureAmtCV.hashCode());
		result = prime * result + ((isGross == null) ? 0 : isGross.hashCode());
		result = prime * result + ((limitTypeSysSeq == null) ? 0 : limitTypeSysSeq.hashCode());
		result = prime * result + ((mitigatedAmtCV == null) ? 0 : mitigatedAmtCV.hashCode());
		result = prime * result + ((mitigationAmt == null) ? 0 : mitigationAmt.hashCode());
		result = prime * result + ((netExposureAmt == null) ? 0 : netExposureAmt.hashCode());
		result = prime * result + ((netExposureAmtCV == null) ? 0 : netExposureAmtCV.hashCode());
		result = prime * result + ((pfLimitDetailModel == null) ? 0 : pfLimitDetailModel.hashCode());
		result = prime * result + ((pfLimitDetailSysSeq == null) ? 0 : pfLimitDetailSysSeq.hashCode());
		result = prime * result + ((submittedAmt == null) ? 0 : submittedAmt.hashCode());
		result = prime * result + ((submittedAmtCV == null) ? 0 : submittedAmtCV.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((unAppDistEffectAmt == null) ? 0 : unAppDistEffectAmt.hashCode());
		result = prime * result + ((unapprovedDistEffectsAmtCV == null) ? 0 : unapprovedDistEffectsAmtCV.hashCode());
		result = prime * result + ((utilizedAmt == null) ? 0 : utilizedAmt.hashCode());
		result = prime * result + ((utilizedAmtCV == null) ? 0 : utilizedAmtCV.hashCode());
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
		DAAPartBoughtAmendPfExposureModel other = (DAAPartBoughtAmendPfExposureModel) obj;
		if (appDistEffectAmt == null) {
			if (other.appDistEffectAmt != null)
				return false;
		} else if (!appDistEffectAmt.equals(other.appDistEffectAmt))
			return false;
		if (approvedDistEffectsAmtCV == null) {
			if (other.approvedDistEffectsAmtCV != null)
				return false;
		} else if (!approvedDistEffectsAmtCV.equals(other.approvedDistEffectsAmtCV))
			return false;
		if (blockedAmt == null) {
			if (other.blockedAmt != null)
				return false;
		} else if (!blockedAmt.equals(other.blockedAmt))
			return false;
		if (blockedAmtCV == null) {
			if (other.blockedAmtCV != null)
				return false;
		} else if (!blockedAmtCV.equals(other.blockedAmtCV))
			return false;
		if (cummulativeExposureAmt == null) {
			if (other.cummulativeExposureAmt != null)
				return false;
		} else if (!cummulativeExposureAmt.equals(other.cummulativeExposureAmt))
			return false;
		if (cummulativeExposureAmtCV == null) {
			if (other.cummulativeExposureAmtCV != null)
				return false;
		} else if (!cummulativeExposureAmtCV.equals(other.cummulativeExposureAmtCV))
			return false;
		if (daaPartBoughtAmendPfModel == null) {
			if (other.daaPartBoughtAmendPfModel != null)
				return false;
		} else if (!daaPartBoughtAmendPfModel.equals(other.daaPartBoughtAmendPfModel))
			return false;
		if (grossExposureAmt == null) {
			if (other.grossExposureAmt != null)
				return false;
		} else if (!grossExposureAmt.equals(other.grossExposureAmt))
			return false;
		if (grossExposureAmtCV == null) {
			if (other.grossExposureAmtCV != null)
				return false;
		} else if (!grossExposureAmtCV.equals(other.grossExposureAmtCV))
			return false;
		if (isGross == null) {
			if (other.isGross != null)
				return false;
		} else if (!isGross.equals(other.isGross))
			return false;
		if (limitTypeSysSeq == null) {
			if (other.limitTypeSysSeq != null)
				return false;
		} else if (!limitTypeSysSeq.equals(other.limitTypeSysSeq))
			return false;
		if (mitigatedAmtCV == null) {
			if (other.mitigatedAmtCV != null)
				return false;
		} else if (!mitigatedAmtCV.equals(other.mitigatedAmtCV))
			return false;
		if (mitigationAmt == null) {
			if (other.mitigationAmt != null)
				return false;
		} else if (!mitigationAmt.equals(other.mitigationAmt))
			return false;
		if (netExposureAmt == null) {
			if (other.netExposureAmt != null)
				return false;
		} else if (!netExposureAmt.equals(other.netExposureAmt))
			return false;
		if (netExposureAmtCV == null) {
			if (other.netExposureAmtCV != null)
				return false;
		} else if (!netExposureAmtCV.equals(other.netExposureAmtCV))
			return false;
		if (pfLimitDetailModel == null) {
			if (other.pfLimitDetailModel != null)
				return false;
		} else if (!pfLimitDetailModel.equals(other.pfLimitDetailModel))
			return false;
		if (pfLimitDetailSysSeq == null) {
			if (other.pfLimitDetailSysSeq != null)
				return false;
		} else if (!pfLimitDetailSysSeq.equals(other.pfLimitDetailSysSeq))
			return false;
		if (submittedAmt == null) {
			if (other.submittedAmt != null)
				return false;
		} else if (!submittedAmt.equals(other.submittedAmt))
			return false;
		if (submittedAmtCV == null) {
			if (other.submittedAmtCV != null)
				return false;
		} else if (!submittedAmtCV.equals(other.submittedAmtCV))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (unAppDistEffectAmt == null) {
			if (other.unAppDistEffectAmt != null)
				return false;
		} else if (!unAppDistEffectAmt.equals(other.unAppDistEffectAmt))
			return false;
		if (unapprovedDistEffectsAmtCV == null) {
			if (other.unapprovedDistEffectsAmtCV != null)
				return false;
		} else if (!unapprovedDistEffectsAmtCV.equals(other.unapprovedDistEffectsAmtCV))
			return false;
		if (utilizedAmt == null) {
			if (other.utilizedAmt != null)
				return false;
		} else if (!utilizedAmt.equals(other.utilizedAmt))
			return false;
		if (utilizedAmtCV == null) {
			if (other.utilizedAmtCV != null)
				return false;
		} else if (!utilizedAmtCV.equals(other.utilizedAmtCV))
			return false;
		return true;
	}

	public DAAPartBoughtAmendPfExposureModel(long sysSeq, Long pfLimitDetailSysSeq, BigDecimal grossExposureAmt,
			BigDecimal grossExposureAmtCV, BigDecimal cummulativeExposureAmt, BigDecimal cummulativeExposureAmtCV,
			BigDecimal netExposureAmt, BigDecimal netExposureAmtCV, BigDecimal unapprovedDistEffectsAmtCV,
			BigDecimal approvedDistEffectsAmtCV, BigDecimal submittedAmtCV, BigDecimal blockedAmtCV,
			BigDecimal utilizedAmtCV, BigDecimal mitigatedAmtCV, Long limitTypeSysSeq, Byte isGross,
			BigDecimal unAppDistEffectAmt, BigDecimal appDistEffectAmt, BigDecimal submittedAmt, BigDecimal blockedAmt,
			BigDecimal utilizedAmt, BigDecimal mitigationAmt, PortfolioLimitDetailModel pfLimitDetailModel,
			DAAPartBoughtAmendPfModel daaPartBoughtPfModel) {
		super();
		this.sysSeq = sysSeq;
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
		this.grossExposureAmt = grossExposureAmt;
		this.grossExposureAmtCV = grossExposureAmtCV;
		this.cummulativeExposureAmt = cummulativeExposureAmt;
		this.cummulativeExposureAmtCV = cummulativeExposureAmtCV;
		this.netExposureAmt = netExposureAmt;
		this.netExposureAmtCV = netExposureAmtCV;
		this.unapprovedDistEffectsAmtCV = unapprovedDistEffectsAmtCV;
		this.approvedDistEffectsAmtCV = approvedDistEffectsAmtCV;
		this.submittedAmtCV = submittedAmtCV;
		this.blockedAmtCV = blockedAmtCV;
		this.utilizedAmtCV = utilizedAmtCV;
		this.mitigatedAmtCV = mitigatedAmtCV;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.isGross = isGross;
		this.unAppDistEffectAmt = unAppDistEffectAmt;
		this.appDistEffectAmt = appDistEffectAmt;
		this.submittedAmt = submittedAmt;
		this.blockedAmt = blockedAmt;
		this.utilizedAmt = utilizedAmt;
		this.mitigationAmt = mitigationAmt;
		this.pfLimitDetailModel = pfLimitDetailModel;
		this.daaPartBoughtAmendPfModel = daaPartBoughtPfModel;
	}
	
	public DAAPartBoughtAmendPfExposureModel copy(DAAPartBoughtAmendPfExposureModel pvoModel)
	{
		DAAPartBoughtAmendPfExposureModel exposureModel = new DAAPartBoughtAmendPfExposureModel(
				pvoModel.getSysSeq() ,
				pvoModel.getPfLimitDetailSysSeq(),
				pvoModel.getGrossExposureAmt(),
				pvoModel.getGrossExposureAmtCV(),
				pvoModel.getCummulativeExposureAmt(),
				pvoModel.getCummulativeExposureAmtCV() ,
				pvoModel.getNetExposureAmt() ,
				pvoModel.getNetExposureAmtCV(),
				pvoModel.getUnapprovedDistEffectsAmtCV(),
				pvoModel.getApprovedDistEffectsAmtCV(),
				pvoModel.getSubmittedAmtCV(),
				pvoModel.getBlockedAmtCV(),
				pvoModel.getUtilizedAmtCV(),
				pvoModel.getMitigatedAmtCV(),
				pvoModel.getLimitTypeSysSeq(),
				pvoModel.getIsGross(),
				pvoModel.getUnAppDistEffectAmt(),
				pvoModel.getAppDistEffectAmt(),
				pvoModel.getSubmittedAmt(),
				pvoModel.getBlockedAmt(),
				pvoModel.getUtilizedAmt(),
				pvoModel.getMitigationAmt(),
				pvoModel.getPfLimitDetailModel(),
				pvoModel.getDaaPartBoughtAmendPfModel()
				);
		//System.out.println(" inside copy row " +exposureModel.getSysSeq());
		return exposureModel;
	}
	
	public List<DAAPartBoughtAmendPfExposureModel> copy(List<DAAPartBoughtAmendPfExposureModel> pvoModelLst){
		
		List<DAAPartBoughtAmendPfExposureModel> lstRetModel =new ArrayList<DAAPartBoughtAmendPfExposureModel>();
		
		pvoModelLst.forEach(t->{
			lstRetModel.add(t.copy(t));
			//System.out.println("insiede rows copied " + t.getSysSeq());
		});
		return lstRetModel;
	}
	
	
	
	

}