package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;

/**
 * This class facilitate methods for CtryLimitDetailModel i.e verified Customer limits records.
 * All unverified action methods are defined in  CtryLimitDetailService class.
 * This class is inherited from LimitDetailBaseService that defines generalized methods
 * for country and customer Limit object. 
 * @author SHAHID ALI
 *
 */
@Service("CtryLimitDetailService")
public class CtryLimitDetailService extends  LimitDetailBaseService<CtryLimitDetailModel> {
	
	
	@Autowired
	CtryLimitDetailRepository ctryLimitDetailRepository;
	CtryLimitDetailMapper ctryLimitDetailMapper;
	SysLimitEntityRepository sysLimitEntityRepository;
	LimitParamsService limitParamsService;
	
	public CtryLimitDetailService(CtryLimitDetailRepository ctryLimitDetailRepository,SysLimitEntityRepository sysLimitEntityRepository,CtryLimitDetailMapper ctryLimitDetailMapper,LimitParamsService limitParamsService) {
		super(ctryLimitDetailRepository,sysLimitEntityRepository,limitParamsService);
		this.tableID = EnmSysTable.CB_LIMIT;
		this.ctryLimitDetailRepository = ctryLimitDetailRepository;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.ctryLimitDetailMapper = ctryLimitDetailMapper;
		this.limitParamsService = limitParamsService;
	}
	
	
//	public List<CtryLimitDetailModel> getCtryLimitDetailByCtrySysSeqAndLeSysSeq(long pvlCtrySysSeq,long pvlLeSysSeq )
//	{
//		return ctryLimitDetailRepository.findAllByCtryLimitModelCtrySysSeqAndCtryLimitModelLeSysSeq(pvlCtrySysSeq,pvlLeSysSeq);
//	}
	

	/**
	 * Set LimitState flag to 3(mark for deleted). If other tenor exits on this limit type then only this 
	 * record is marked, otherwise complete hierarchy will be set to 3.
	 * @param pvlSysSeq 	primary key of the record
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleted(Long pvlSysSeq)
	{
		CtryLimitDetailModel ctryModel = ctryLimitDetailRepository.findBySysSeq(pvlSysSeq);
		
		List<CtryLimitDetailModel> allLimitData = ctryLimitDetailRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(ctryModel.getMasterLmtSysSeq(),	ctryModel.getCodeValue().substring(0,ctryModel.getCodeValue().indexOf(',')));
		
		if( checkOtherVerifiedTenorsExists(pvlSysSeq,allLimitData)) 
		{
			markAsDeleted(ctryModel);
		}
		else
		{
			//TODO: check limit binding with other modules other wise complete hierarchy delete
			markAsDeleted(allLimitData);
		}
	}
	
	/**
	 * Return the tenor value of the given limitDetailSysSeq.
	 * @param List<CtryLimitDetailModel> Limitdetail tenor days returned 
	 */
	public Long	getTenorByLimitSysSeq(Long pvlLmtDetailSysSeq)
	{
		CtryLimitDetailModel ctryModel=	ctryLimitDetailRepository.findBySysSeq(pvlLmtDetailSysSeq);
		if(ctryModel != null && ctryModel.getLmtEntitySysSeq().equals(Long.valueOf(100l)))
		{
			return Long.valueOf(ctryModel.getLmtKey());
		}
		else
			return -1L;
				
	}
	
	
	/**
	 * Save the list of CtryLimitDetailModel in database.
	 * @param List<CtryLimitDetailModel> 	Multiple limit records to save in database.
	 */
	public void saveList(List<CtryLimitDetailModel> ctryLimitDetailModel){
		
		ctryLimitDetailRepository.saveAll(ctryLimitDetailModel);
		
	}
	
	/**
	 * Delete the records for country those are marked for deleted for the given CtryLimitSysSeq.
	 * @param pvlMasterLmtSysSeq 	Parent (CtryLimitSysSeq) to be delete.
	 * @param pvlLmtState			LimitState to be delete always 3.
	 */
	public void deleteMarkDeleted(Long pvlMasterLmtSysSeq,Integer pvlLmtState ){
		
		ctryLimitDetailRepository.deleteMasterLmtSysSeqAndLmtState(pvlMasterLmtSysSeq,pvlLmtState);
		
	}
	/**
	 * Override method of base class to get the availability formula sequence.
	 * @param  CtryLimitDetailModel Database model class. 
	 */
	@Override
	public Long getAvailabilityCalcFormula(CtryLimitDetailModel objModel) {
		return objModel.getCtryLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula();
	}

	
	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */

	@Override
	public long getSysSeq(CtryLimitDetailModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CtryLimitDetailModel objModel, int s) {
	}

	@Override
	public int getStatus(CtryLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(CtryLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(CtryLimitDetailModel objModel, int v) {
	}

	@Override
	public CtryLimitDetailModel getDetailObject()
	{
		return new CtryLimitDetailModel();
	}

	@Override
	public Long getMasterLmtSysSeq(CtryLimitDetailModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(CtryLimitDetailModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(CtryLimitDetailModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(CtryLimitDetailModel objModel) {
		return objModel.getLmtKey();
	}
	
	@Override
	public String getLmtName(CtryLimitDetailModel objModel) {
		return objModel.getLmtName();
	}

	@Override
	public BigDecimal getCummAlloc(CtryLimitDetailModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(CtryLimitDetailModel objModel) {
		return objModel.getCummAllocCV();
	}

	@Override
	public BigDecimal getLoanAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getLoanAmtCV();
	}

	@Override
	public BigDecimal getNonCummAlloc(CtryLimitDetailModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(CtryLimitDetailModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(CtryLimitDetailModel objModel) {
		return objModel.getMtgAmtCv();
	}

	@Override
	public BigDecimal getBorrowAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getBorrowAmtCV();
	}

	@Override
	public BigDecimal getUtlzAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(CtryLimitDetailModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(CtryLimitDetailModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(CtryLimitDetailModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public BigDecimal getTempAllocCV(CtryLimitDetailModel objModel) {
		return objModel.getTempAllocCV();
	}

	@Override
	public Integer getIsAutoCreated(CtryLimitDetailModel objModel) {
		return objModel.getIsAutoCreated();
	}

	@Override
	public Integer getIsTemp(CtryLimitDetailModel objModel) {
		return objModel.getIsTemp();
	}

	@Override
	public String getCode(CtryLimitDetailModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(CtryLimitDetailModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(CtryLimitDetailModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(CtryLimitDetailModel objModel) {
		return objModel.getCodeValueSysSeq();
	}

	@Override
	public Integer getLmtState(CtryLimitDetailModel objModel) {
		return objModel.getLmtState();
	}

	@Override
	public BigDecimal getMdlAmtCV(CtryLimitDetailModel objModel) {
		return null;
	}

	@Override
	public Long getLmtKeyFrmTenor(CtryLimitDetailModel objModel) {
		return null;
	}
	
	@Override
	public BigDecimal getAvailableReserveAmtCV(CtryLimitDetailModel objModel) {
		return objModel.getAvailableReserveAmtCV();
	}
	
	@Override
	public String getTenorDate(CtryLimitDetailModel objModel) {
		return objModel.getTenorDate();
	}
	
	@Override
	public char getTenorCalender(CtryLimitDetailModel objModel) {
		return objModel.getTenorCalender();
	}

	@Override
	public int getTenorDigit(CtryLimitDetailModel objModel) {
		return objModel.getTenorDigit();
	}
	
	@Override
	public String getHierarchyList(CtryLimitDetailModel objModel) {
		return objModel.getHierarchyList();
	}
	
	
	@Override
	public void setSysSeq(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	
	@Override
	public void setMasterLmtSysSeq(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(CtryLimitDetailModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}
	
	@Override
	public void setLmtName(CtryLimitDetailModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setLoanAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setLoanAmtCV(objVale);		
	}

	@Override
	public void setNonCummAlloc(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setBorrowAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setBorrowAmtCV(objVale);
	}

	@Override
	public void setUtlzAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setTempAllocCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTempAllocCV(objVale);
		
	}

	@Override
	public void setIsAutoCreated(CtryLimitDetailModel objModel,Integer objVale) {
		objModel.setIsAutoCreated(objVale);
	}

	@Override
	public void setIsTemp(CtryLimitDetailModel objModel,Integer objVale) {
		objModel.setIsTemp(objVale);
		
	}

	@Override
	public void setCode(CtryLimitDetailModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(CtryLimitDetailModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(CtryLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(CtryLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(CtryLimitDetailModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setMdlAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setMdlAmtCV(objVale);
	}

	@Override
	public void setLmtKeyFrmTenor(CtryLimitDetailModel objModel,Long objVale) {
		objModel.setLmtKeyFrmTenor(objVale);
	}
	
	@Override
	public void setTenorDate(CtryLimitDetailModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	
	@Override
	public void setHierarchyList(CtryLimitDetailModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	
	
	@Override
	public void setAvailableAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
		
	}
	
	@Override
	public void setAvailableReserveAmtCV(CtryLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setAvailableReserveAmtCV(objVale);
	}

	@Override
	public CtryLimitDetailModel clone(CtryLimitDetailModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public CtryLimitDetailModel Copy(CtryLimitDetailModel objModel) {
		return objModel.Copy(objModel);
	}
	
	public List<CtryLimitDetailModel> getCtryLimitDetailByCtrySysSeqAndLeSysSeq(long actorSysSeq, long legalEntitySysSeq) {
		
		return ctryLimitDetailRepository.findAllByCtryLimitModelCtrySysSeqAndCtryLimitModelLeSysSeq(actorSysSeq, legalEntitySysSeq);

	}

}


