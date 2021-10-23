package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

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
import javax.persistence.Transient;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;

@Entity
@Table(name = "PF_LIMIT_DETAIL_UV", schema = "crlmtadmin")
public class PortfolioLimitDetailUVModel extends BaseModel{
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PF_LIMIT_DET_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "PF_LMT_SYS_SEQ")
	private Long   masterLmtSysSeq   /*sysSeqUV*/;
	
	
	@Column(name = "PRNT_PF_LIMIT_DET_SYS_SEQ")
	private Long prntDETSysSeq;
	
	
	@Column(name ="LMT_TYPE_SYS_SEQ")
	private Long lmtTypeSysSeq;
	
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
	
	@Column(name = "NON_CUMM_ALLOC_AMT")
	private BigDecimal nonCummAlloc;
	
	
	@Column(name = "NON_CUMM_ALLOC_AMT_CV")
	private BigDecimal nonCummAllocCV;
	
	
	@Column(name = "MTGT_AMT_CV")
	private BigDecimal mtgAmtCv;
	
	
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
	
	@Column(name = "HIERARCHY_LIST")
	private String hierarchyList;
	
	 @OneToOne(optional=true, fetch = FetchType.LAZY)
	 @JoinColumn(name = "PF_LIMIT_DET_SYS_SEQ", referencedColumnName = "PF_LIMIT_DET_SYS_SEQ")
	 private PortfolioLimitDetailModel portfolioLimitDetailModel;
	
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="LMT_TYPE_SYS_SEQ", referencedColumnName="LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
	private SysLimittypeModel sysLimittypeModel;
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="LMT_ENTY_SYS_SEQ", referencedColumnName="LMT_ENTY_SYS_SEQ", insertable=false, updatable=false)
	private SysLimitEntityModel sysLimitEntityModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name="PF_LMT_SYS_SEQ",referencedColumnName ="PF_LMT_SYS_SEQ",insertable = false, updatable=false)
	private PortfolioLimitModel portfolioLimitModel;
	
	
		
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
	
	@Column (name="UNSOLD_AMT_CV")
	private Long unsoldAmtCv;
	

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getMasterLmtSysSeq() {
		return masterLmtSysSeq;
	}

	public void setMasterLmtSysSeq(Long masterLmtSysSeq) {
		this.masterLmtSysSeq = masterLmtSysSeq;
	}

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

	public String getLmtKey() {
		return lmtKey;
	}

	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}

	public Long getUnsoldAmtCv() {
		return unsoldAmtCv;
	}

	public void setUnsoldAmtCv(Long unsoldAmtCv) {
		this.unsoldAmtCv = unsoldAmtCv;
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
	
	

	public SysLimitEntityModel getSysLimitEntityModel() {
		return sysLimitEntityModel;
	}

	public void setSysLimitEntityModel(SysLimitEntityModel sysLimitEntityModel) {
		this.sysLimitEntityModel = sysLimitEntityModel;
	}
	
	
	

	public PortfolioLimitModel getPortfolioLimitModel() {
		return portfolioLimitModel;
	}

	public void setPortfolioLimitModel(PortfolioLimitModel portfolioLimitModel) {
		this.portfolioLimitModel = portfolioLimitModel;
	}
	
	

	
	
	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}

	public SysLimittypeModel getSysLimittypeModel() {
		return sysLimittypeModel;
	}

	public void setSysLimittypeModel(SysLimittypeModel sysLimittypeModel) {
		this.sysLimittypeModel = sysLimittypeModel;
	}
	
	
	

	public PortfolioLimitDetailModel getPortfolioLimitDetailModel() {
		return portfolioLimitDetailModel;
	}

	public void setPortfolioLimitDetailModel(PortfolioLimitDetailModel portfolioLimitDetailModel) {
		this.portfolioLimitDetailModel = portfolioLimitDetailModel;
	}

	public PortfolioLimitDetailUVModel(){
		super();
	}
	
	
	public PortfolioLimitDetailUVModel(Long masterLmtSysSeq, Long prntDETSysSeq, Long lmtEntitySysSeq,
			String lmtKey, String lmtName,BigDecimal cummAlloc, BigDecimal cummAllocCV,  BigDecimal nonCummAlloc,
			BigDecimal nonCummAllocCV, BigDecimal mtgAmtCv, BigDecimal utlzAmtCV,BigDecimal blkAmtCV, Long hierarchy,
			BigDecimal submitAmtCV, BigDecimal totalAlloc, BigDecimal totalAllocCV,
			String code, String codeValue,String codeValueDesc,String codeValueSysSeq , Integer lmtState,
			String tenorDate,char tenorCalender,int tenorDigit,String hierarchyList,Long lmtTypeSysSeq) {
		super();
		this.masterLmtSysSeq = masterLmtSysSeq;
		this.prntDETSysSeq = prntDETSysSeq;
		this.lmtEntitySysSeq = lmtEntitySysSeq;
		this.lmtKey = lmtKey;
		this.lmtName = lmtName;
		this.cummAlloc = cummAlloc;
		this.cummAllocCV = cummAllocCV;
		this.nonCummAlloc = nonCummAlloc;
		this.nonCummAllocCV = nonCummAllocCV;
		this.mtgAmtCv = mtgAmtCv;
		this.utlzAmtCV = utlzAmtCV;
		this.blkAmtCV = blkAmtCV;
		this.hierarchy = hierarchy;
		this.submitAmtCV = submitAmtCV;
		this.totalAlloc = totalAlloc;
		this.totalAllocCV = totalAllocCV;
		this.code = code;
		this.codeValue = codeValue;
		this.codeValueDesc = codeValueDesc;
		this.codeValueSysSeq = codeValueSysSeq;
		this.lmtState = lmtState;
		this.tenorDate = tenorDate;
		this.tenorCalender = tenorCalender;
		this.tenorDigit = tenorDigit;
		this.hierarchyList = hierarchyList;
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}


	@Override
	public PortfolioLimitDetailUVModel clone() {
		PortfolioLimitDetailUVModel portfolioLimitDetailUVModel= null;
		try {
			portfolioLimitDetailUVModel =(PortfolioLimitDetailUVModel) super.clone();
	        //return (CBLimitDetailUVModel) super.clone();
	    } catch (CloneNotSupportedException e) {
	    	portfolioLimitDetailUVModel = new PortfolioLimitDetailUVModel(
	           		this.getMasterLmtSysSeq(),
	        		this.getPrntDETSysSeq(),
	        		this.getLmtEntitySysSeq(),
	        		this.getLmtKey(),
	        		this.getLmtName(),
	        		this.getCummAlloc(),
	    			this.getCummAllocCV(),
	    			this.getNonCummAlloc(),
	    			this.getNonCummAllocCV(),
	    			this.getMtgAmtCv(),
	    			this.getUtlzAmtCV(),
	    			this.getBlkAmtCV(),
	    			this.getHierarchy(),
	    			this.getSubmitAmtCV(),
	    			this.getTotalAlloc(),
	    			this.getTotalAllocCV(),
	    			this.getCode(),
	    			this.getCodeValue(),
	    			this.getCodeValueDesc(),
	    			this.getCodeValueSysSeq(),
	    			this.getLmtState(),
	    			this.getTenorDate(),
	    			this.getTenorCalender(),
	    			this.getTenorDigit(),
	    			this.getHierarchyList(),
	    			this.getLmtTypeSysSeq()
	    			);
	    	
	    }
		this.setSysSeq(0);
		return portfolioLimitDetailUVModel;
	}
	
	
	public PortfolioLimitDetailUVModel Copy(PortfolioLimitDetailUVModel pvoModel)
	{
		PortfolioLimitDetailUVModel portfolioLimitDetailUVModel= new PortfolioLimitDetailUVModel(
				pvoModel.getMasterLmtSysSeq(),
				pvoModel.getPrntDETSysSeq(),
				pvoModel.getLmtEntitySysSeq(),
				pvoModel.getLmtKey(),
				pvoModel.getLmtName(),
				pvoModel.getCummAlloc(),
				pvoModel.getCummAllocCV(),
				pvoModel.getNonCummAlloc(),
				pvoModel.getNonCummAllocCV(),
				pvoModel.getMtgAmtCv(),
				pvoModel.getUtlzAmtCV(),
				pvoModel.getBlkAmtCV(),
				pvoModel.getHierarchy(),
				pvoModel.getSubmitAmtCV(),
				pvoModel.getTotalAlloc(),
				pvoModel.getTotalAllocCV(),
				pvoModel.getCode(),
				pvoModel.getCodeValue(),
				pvoModel.getCodeValueDesc(),
				pvoModel.getCodeValueSysSeq(),
				pvoModel.getLmtState(),
				pvoModel.getTenorDate(),
				pvoModel.getTenorCalender(),
    			pvoModel.getTenorDigit(),
    			pvoModel.getHierarchyList(),
    			pvoModel.getLmtTypeSysSeq()
				);
				
				return portfolioLimitDetailUVModel;
    }
	

}
