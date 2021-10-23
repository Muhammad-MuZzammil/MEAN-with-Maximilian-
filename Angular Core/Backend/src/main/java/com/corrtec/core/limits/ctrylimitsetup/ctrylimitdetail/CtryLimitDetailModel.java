package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DynamicUpdate;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;

/**
 * @author asad
 *
 */
@DynamicUpdate
@Entity
@Table(name = "CTRY_LIMIT_DETAIL", schema = "crlmtadmin")
public class CtryLimitDetailModel extends BaseModel implements Cloneable{

	
	
	@Id
	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long sysSeq;
	
	
	
	@Column(name = "CTRY_LIMIT_SYS_SEQ")
	private Long masterLmtSysSeq;
	
	
	@Column(name = "PRNT_CTRY_LIMIT_DET_SYS_SEQ")
	private Long prntDETSysSeq;
	
	
	@Column(name = "LMT_ENTY_SYS_SEQ")
	private Long lmtEntitySysSeq;
	
		
	
	@Column(name = "LMT_KEY")
	private String lmtKey;
	
	
	@Column(name = "LMT_NAME")
	private String lmtName;
	
	
	@Column(name = "CUMM_ALLOC_AMT")
	private BigDecimal cummAlloc;
	
	
	@Column(name = "CUMM_ALLOC_AMT_CV")
	private BigDecimal cummAllocCV;
	
	
	@Column(name = "TBD_LOAN_AMT_CV")
	private BigDecimal loanAmtCV;
	
	
	@Column(name = "NON_CUMM_ALLOC_AMT")
	private BigDecimal nonCummAlloc;
	
	
	@Column(name = "NON_CUMM_ALLOC_AMT_CV")
	private BigDecimal nonCummAllocCV;
	
	
	@Column(name = "MTGT_AMT_CV")
	private BigDecimal mtgAmtCv;
	
	
	@Column(name = "TBD_BORR_AMT_CV")
	private BigDecimal borrowAmtCV;
	
	
	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utlzAmtCV;
	
	
	@Column(name = "BLK_AMT_CV")
	private BigDecimal blkAmtCV;
	
	
	@Column(name = "HIERARCHY")
	private Long hierarchy;
	
	
	@Column(name = "SMT_AMT_CV")
	private BigDecimal submitAmtCV;
	
	
	@Column(name = "TOTAL_ALLOC")
	private BigDecimal totalAlloc;
	
	
	@Column(name = "TOTAL_ALLOC_CV")
	private BigDecimal totalAllocCV;
	
	
	@Column(name = "TMP_ALLOC_CV")
	private BigDecimal tempAllocCV;
	
	
	@Column(name = "IS_AUTO_CREATED")
	private Integer isAutoCreated;
	
	
	@Column(name = "IS_TMP")
	private Integer isTemp;
	
	
	@Column(name = "CODE")
	private String code;
	
	
	@Column(name = "CODE_VALUE")
	private String codeValue;
	
	
	@Column(name = "CODE_VALUE_DESC")
	private String codeValueDesc;
	
	@Column(name = "CODE_VALUE_SYS_SEQ")
	private String codeValueSysSeq;
	
	
	@Column(name = "LMT_STATE")
	private Integer lmtState;
	
	
	@Column(name = "IS_TWO_HNDR_PCNT")
	private Long isTwoHndrdPrcnt;
	
	
	@Column(name = "MDL_AMT_CV")
	private BigDecimal mdlAmtCV;
	
	
	@Column(name = "LMT_KEY_FROM_TNR")
	private Long lmtKeyFrmTenor;
	
	
	@Column(name = "AVLBL_RESERV_AMT_CV")
	private BigDecimal availableReserveAmtCV;
	
	@Column(name = "Ctry_LIMIT_TYPE_INFO_SYS_SEQ")
	private Long ctryLmtTypeInfoSysSeq;
	
	
	 @Transient
	 private BigDecimal availableAmt;
	 
	 @Transient
	 private BigDecimal availableAmtCV;
	 
	 @Transient
	 private String tenorDate;
	 
	 @Transient
	 private char tenorCalender;
		
	@Transient
	private int tenorDigit;
	
	@Transient
	private String hierarchyList;
	 
	@OneToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ")
	private CtryLimitDetailUVModel ctryLimitDetailUVModel;

	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="PRNT_CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName="CTRY_LIMIT_DET_SYS_SEQ", insertable=false, updatable=false)
	private CtryLimitDetailModel prntCtryLimitDetailModel;
	
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="LMT_ENTY_SYS_SEQ", referencedColumnName="LMT_ENTY_SYS_SEQ", insertable=false, updatable=false)
	private SysLimitEntityModel sysLimitEntityModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name="CTRY_LIMIT_SYS_SEQ",referencedColumnName ="CTRY_LIMIT_SYS_SEQ",insertable = false, updatable=false)
	private CtryLimitModel ctryLimitModel;
	
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name="CTRY_LIMIT_TYPE_INFO_SYS_SEQ",referencedColumnName ="CTRY_LIMIT_TYPE_INFO_SYS_SEQ",insertable = false, updatable=false)
	private CtryLimitTypeInfoModel ctryLimitTypeInfoModel;
//	
//
//	@OneToMany(mappedBy = "cbLimitDetailModel", cascade = CascadeType.ALL)
//	private List<CBLimitReservationModel> cbLimitReservationModel;
//	

	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getTenorDate() {
		return tenorDate;
	}


	public void setTenorDate(String tenorDate) {
		this.tenorDate = tenorDate;
	}


	public char getTenorCalender() {
		return tenorCalender;
	}


	public void setTenorCalender(char tenorCalender) {
		this.tenorCalender = tenorCalender;
	}


	public int getTenorDigit() {
		return tenorDigit;
	}


	public void setTenorDigit(int tenorDigit) {
		this.tenorDigit = tenorDigit;
	}
	
	public String getHierarchyList() {
		return hierarchyList;
	}


	public void setHierarchyList(String hierarchyList) {
		this.hierarchyList = hierarchyList;
	}


	public Long getMasterLmtSysSeq() {
		return masterLmtSysSeq;
	}


	public void setMasterLmtSysSeq(Long masterLmtSysSeq) {
		this.masterLmtSysSeq = masterLmtSysSeq;
	}


//	public CBLimitModel getCbLimitModel() {
//		return cbLimitModel;
//	}
//
//
//	public void setCbLimitModel(CBLimitModel cbLimitModel) {
//		this.cbLimitModel = cbLimitModel;
//	}


	public Long getPrntDETSysSeq() {
		return prntDETSysSeq;
	}


	public void setPrntDETSysSeq(Long prntDETSysSeq) {
		this.prntDETSysSeq = prntDETSysSeq;
	}


	public Long getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}


	public void setLmtEntitySysSeq(Long lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}


	public SysLimitEntityModel getSysLimitEntityModel() {
		return sysLimitEntityModel;
	}


	public void setSysLimitEntityModel(SysLimitEntityModel sysLimitEntityModel) {
		this.sysLimitEntityModel = sysLimitEntityModel;
	}


	public String getLmtKey() {
		return lmtKey;
	}


	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}


	public String getLmtName() {
		return lmtName;
	}


	public void setLmtName(String lmtName) {
		this.lmtName = lmtName;
	}


	public BigDecimal getCummAlloc() {
		return cummAlloc;
	}


	public void setCummAlloc(BigDecimal cummAlloc) {
		this.cummAlloc = cummAlloc;
	}


	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}


	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}


	public BigDecimal getLoanAmtCV() {
		return loanAmtCV;
	}


	public void setLoanAmtCV(BigDecimal loanAmtCV) {
		this.loanAmtCV = loanAmtCV;
	}


	public BigDecimal getNonCummAlloc() {
		return nonCummAlloc;
	}


	public void setNonCummAlloc(BigDecimal nonCummAlloc) {
		this.nonCummAlloc = nonCummAlloc;
	}


	public BigDecimal getNonCummAllocCV() {
		return nonCummAllocCV;
	}


	public void setNonCummAllocCV(BigDecimal nonCummAllocCV) {
		this.nonCummAllocCV = nonCummAllocCV;
	}


	public BigDecimal getMtgAmtCv() {
		return mtgAmtCv;
	}


	public void setMtgAmtCv(BigDecimal mtgAmtCv) {
		this.mtgAmtCv = mtgAmtCv;
	}


	public BigDecimal getBorrowAmtCV() {
		return borrowAmtCV;
	}


	public void setBorrowAmtCV(BigDecimal borrowAmtCV) {
		this.borrowAmtCV = borrowAmtCV;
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


	public Long getHierarchy() {
		return hierarchy;
	}


	public void setHierarchy(Long hierarchy) {
		this.hierarchy = hierarchy;
	}


	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}


	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
	}


	public BigDecimal getTotalAlloc() {
		return totalAlloc;
	}


	public void setTotalAlloc(BigDecimal totalAlloc) {
		this.totalAlloc = totalAlloc;
	}


	public BigDecimal getTotalAllocCV() {
		return totalAllocCV;
	}


	public void setTotalAllocCV(BigDecimal totalAllocCV) {
		this.totalAllocCV = totalAllocCV;
	}


	public BigDecimal getTempAllocCV() {
		return tempAllocCV;
	}


	public void setTempAllocCV(BigDecimal tempAllocCV) {
		this.tempAllocCV = tempAllocCV;
	}


	public Integer getIsAutoCreated() {
		return isAutoCreated;
	}


	public void setIsAutoCreated(Integer isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}


	public Integer getIsTemp() {
		return isTemp;
	}


	public void setIsTemp(Integer isTemp) {
		this.isTemp = isTemp;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getCodeValue() {
		return codeValue;
	}


	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}


	public String getCodeValueDesc() {
		return codeValueDesc;
	}


	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}
	
	


	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}


	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}


	public Integer getLmtState() {
		return lmtState;
	}


	public void setLmtState(Integer lmtState) {
		this.lmtState = lmtState;
	}


	public Long getIsTwoHndrdPrcnt() {
		return isTwoHndrdPrcnt;
	}


	public void setIsTwoHndrdPrcnt(Long isTwoHndrdPrcnt) {
		this.isTwoHndrdPrcnt = isTwoHndrdPrcnt;
	}


	public BigDecimal getMdlAmtCV() {
		return mdlAmtCV;
	}


	public void setMdlAmtCV(BigDecimal mdlAmtCV) {
		this.mdlAmtCV = mdlAmtCV;
	}


	public Long getLmtKeyFrmTenor() {
		return lmtKeyFrmTenor;
	}


	public void setLmtKeyFrmTenor(Long lmtKeyFrmTenor) {
		this.lmtKeyFrmTenor = lmtKeyFrmTenor;
	}
	
	


	public BigDecimal getAvailableAmt() {
		return availableAmt;
	}


	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}


	public BigDecimal getAvailableAmtCV() {
		return availableAmtCV;
	}


	public void setAvailableAmtCV(BigDecimal availableAmtCV) {
		this.availableAmtCV = availableAmtCV;
	}


	public BigDecimal getAvailableReserveAmtCV() {
		return availableReserveAmtCV;
	}


	public void setAvailableReserveAmtCV(BigDecimal availableReserveAmtCV) {
		this.availableReserveAmtCV = availableReserveAmtCV;
	}


	public CtryLimitDetailUVModel getCtryLimitDetailUVModel() {
		return ctryLimitDetailUVModel;
	}
	
//	public BigDecimal getResAmtSum() {
//		return getCbLimitReservationModel().stream().filter(k -> k.getReservationType()==3 || k.getReservationType()==4).map(n -> n.getResAmt()).reduce(new BigDecimal(0), (a,b)-> a.add(b));
//	}
//
//	public BigDecimal getResAmtCVSum() {
//		return getCbLimitReservationModel().stream().filter(k -> k.getReservationType()==3 || k.getReservationType()==4).map(n -> n.getResAmtCV()).reduce(new BigDecimal(0), (a,b)-> a.add(b));
//	}


	public void setCtryLimitDetailUVModel(CtryLimitDetailUVModel ctryLimitDetailUVModel) {
		this.ctryLimitDetailUVModel = ctryLimitDetailUVModel;
	}


	public Long getCtryLmtTypeInfoSysSeq() {
		return ctryLmtTypeInfoSysSeq;
	}


	public void setCtryLmtTypeInfoSysSeq(Long ctryLmtTypeInfoSysSeq) {
		this.ctryLmtTypeInfoSysSeq = ctryLmtTypeInfoSysSeq;
	}


//	public CBLimitTypeInfoModel getCbLimitTypeInfoModel() {
//		return cbLimitTypeInfoModel;
//	}
//
//
//	public void setCbLimitTypeInfoModel(CBLimitTypeInfoModel cbLimitTypeInfoModel) {
//		this.cbLimitTypeInfoModel = cbLimitTypeInfoModel;
//	}


	public CtryLimitDetailModel() {
		super();
		
	}

	

//	public CBLimitDetailUVModel getCbLimitDetailUVModel() {
//		return cbLimitDetailUVModel;
//	}
//
//
//	public void setCbLimitDetailUVModel(CBLimitDetailUVModel cbLimitDetailUVModel) {
//		this.cbLimitDetailUVModel = cbLimitDetailUVModel;
//	}

//	public List<CBLimitReservationModel> getCbLimitReservationModel() {
//		return cbLimitReservationModel;
//	}
//
//
//	public void setCbLimitReservationModel(List<CBLimitReservationModel> cbLimitReservationModel) {
//		this.cbLimitReservationModel = cbLimitReservationModel;
//	}



	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public CtryLimitModel getCtryLimitModel() {
		return ctryLimitModel;
	}


	public void setCtryLimitModel(CtryLimitModel ctryLimitModel) {
		this.ctryLimitModel = ctryLimitModel;
	}


	public CtryLimitTypeInfoModel getCtryLimitTypeInfoModel() {
		return ctryLimitTypeInfoModel;
	}


	public void setCtryLimitTypeInfoModel(CtryLimitTypeInfoModel ctryLimitTypeInfoModel) {
		this.ctryLimitTypeInfoModel = ctryLimitTypeInfoModel;
	}


	public CtryLimitDetailModel(Long masterLmtSysSeq, Long prntDETSysSeq, Long lmtEntitySysSeq, String lmtKey, String lmtName,
			BigDecimal cummAlloc, BigDecimal cummAllocCV, BigDecimal loanAmtCV, BigDecimal nonCummAlloc,
			BigDecimal nonCummAllocCV, BigDecimal mtgAmtCv, BigDecimal borrowAmtCV, BigDecimal utlzAmtCV,
			BigDecimal blkAmtCV, Long hierarchy, BigDecimal submitAmtCV, BigDecimal totalAlloc, BigDecimal totalAllocCV,
			BigDecimal tempAllocCV, Integer isAutoCreated, Integer isTemp, String code, String codeValue,
			String codeValueDesc,String codeValueSysSeq, Integer lmtState, Long isTwoHndrdPrcnt, BigDecimal mdlAmtCV,
			Long lmtKeyFrmTenor,Long ctryLmtTypeInfoSysSeq,BigDecimal availableReserveAmtCV,String tenorDate,
			char tenorCalender,int tenorDigit,String hierarchyList) {
		super();
		this.masterLmtSysSeq = masterLmtSysSeq;
		this.prntDETSysSeq = prntDETSysSeq;
		this.lmtEntitySysSeq = lmtEntitySysSeq;
		this.lmtKey = lmtKey;
		this.lmtName = lmtName;
		this.cummAlloc = cummAlloc;
		this.cummAllocCV = cummAllocCV;
		this.loanAmtCV = loanAmtCV;
		this.nonCummAlloc = nonCummAlloc;
		this.nonCummAllocCV = nonCummAllocCV;
		this.mtgAmtCv = mtgAmtCv;
		this.borrowAmtCV = borrowAmtCV;
		this.utlzAmtCV = utlzAmtCV;
		this.blkAmtCV = blkAmtCV;
		this.hierarchy = hierarchy;
		this.submitAmtCV = submitAmtCV;
		this.totalAlloc = totalAlloc;
		this.totalAllocCV = totalAllocCV;
		this.tempAllocCV = tempAllocCV;
		this.isAutoCreated = isAutoCreated;
		this.isTemp = isTemp;
		this.code = code;
		this.codeValue = codeValue;
		this.codeValueDesc = codeValueDesc;
		this.codeValueSysSeq = codeValueSysSeq;
		this.lmtState = lmtState;
		this.isTwoHndrdPrcnt = isTwoHndrdPrcnt;
		this.mdlAmtCV = mdlAmtCV;
		this.lmtKeyFrmTenor = lmtKeyFrmTenor;
		this.ctryLmtTypeInfoSysSeq = ctryLmtTypeInfoSysSeq;
		this.tenorCalender = tenorCalender;
		this.tenorDigit = tenorDigit;
		this.hierarchyList = hierarchyList;
	}


	@Override
	public CtryLimitDetailModel clone() {
	    try {
	        return (CtryLimitDetailModel) super.clone();
	    } catch (CloneNotSupportedException e) {
	        return new CtryLimitDetailModel(
	        		this.getMasterLmtSysSeq(),
	        		this.getPrntDETSysSeq(),
	        		this.getLmtEntitySysSeq(),
	        		this.getLmtKey(),
	        		this.getLmtName(),
	        		this.getCummAlloc(),
	    			this.getCummAllocCV(),
	    			this.getLoanAmtCV(),
	    			this.getNonCummAlloc(),
	    			this.getNonCummAllocCV(),
	    			this.getMtgAmtCv(),
	    			this.getBorrowAmtCV(),
	    			this.getUtlzAmtCV(),
	    			this.getBlkAmtCV(),
	    			this.getHierarchy(),
	    			this.getSubmitAmtCV(),
	    			this.getTotalAlloc(),
	    			this.getTotalAllocCV(),
	    			this.getTempAllocCV(),
	    			this.getIsAutoCreated(),
	    			this.getIsTemp(),
	    			this.getCode(),
	    			this.getCodeValue(),
	    			this.getCodeValueDesc(),
	    			this.getCodeValueSysSeq(),
	    			this.getLmtState(),
	    			this.getIsTwoHndrdPrcnt(),
	    			this.getMdlAmtCV(),
	    			this.getLmtKeyFrmTenor(),
	        		this.getCtryLmtTypeInfoSysSeq(),
	        		this.getAvailableReserveAmtCV(),
	    			this.getTenorDate(),
	    			this.getTenorCalender(),
	    			this.getTenorDigit(),
	    			this.getHierarchyList()
	        		);
	    	
	    }
	}
	public CtryLimitDetailModel Copy(CtryLimitDetailModel pvoModel)
	{
		CtryLimitDetailModel ctryLimitDetailModel= new CtryLimitDetailModel(
				pvoModel.getMasterLmtSysSeq(),
				pvoModel.getPrntDETSysSeq(),
				pvoModel.getLmtEntitySysSeq(),
				pvoModel.getLmtKey(),
				pvoModel.getLmtName(),
				pvoModel.getCummAlloc(),
				pvoModel.getCummAllocCV(),
				pvoModel.getLoanAmtCV(),
				pvoModel.getNonCummAlloc(),
				pvoModel.getNonCummAllocCV(),
				pvoModel.getMtgAmtCv(),
				pvoModel.getBorrowAmtCV(),
				pvoModel.getUtlzAmtCV(),
				pvoModel.getBlkAmtCV(),
				pvoModel.getHierarchy(),
				pvoModel.getSubmitAmtCV(),
				pvoModel.getTotalAlloc(),
				pvoModel.getTotalAllocCV(),
				pvoModel.getTempAllocCV(),
				pvoModel.getIsAutoCreated(),
				pvoModel.getIsTemp(),
				pvoModel.getCode(),
				pvoModel.getCodeValue(),
				pvoModel.getCodeValueDesc(),
				pvoModel.getCodeValueSysSeq(),
				pvoModel.getLmtState(),
				pvoModel.getIsTwoHndrdPrcnt(),
				pvoModel.getMdlAmtCV(),
				pvoModel.getLmtKeyFrmTenor(),
				pvoModel.getCtryLmtTypeInfoSysSeq(),
				pvoModel.getAvailableReserveAmtCV(),
    			pvoModel.getTenorDate(),
    			pvoModel.getTenorCalender(),
    			pvoModel.getTenorDigit(),
    			pvoModel.getHierarchyList()
				);
				
				return ctryLimitDetailModel;

    	
    }

	
	
}
