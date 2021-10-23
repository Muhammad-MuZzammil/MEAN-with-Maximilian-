package com.corrtec.core.limits.cblimitdetail;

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
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;

/**
 * This class facilitate methods for CBLimitDetailModel i.e verified Customer limits records.
 * All unverified action methods are defined in  CBLimitDetailUVService class.
 * This class is inherited from LimitDetailBaseService that defines generalized methods
 * for customer and country Limit object. 
 * @author SHAHID ALI
 *
 */

@Service("CBLimitDetailService")
public class CBLimitDetailService extends  LimitDetailBaseService<CBLimitDetailModel> {
	
	@Autowired
	CBLimitDetailRepository cbLimitDetailRepository;
	CBLimitDetailMapper cbLimitDetailMapper;
	SysLimitEntityRepository sysLimitEntityRepository;
	LimitParamsService limitParamsService;
	
	
	
	public CBLimitDetailService(CBLimitDetailRepository cbLimitDetailRepository,SysLimitEntityRepository sysLimitEntityRepository,CBLimitDetailMapper cbLimitDetailMapper,
			LimitParamsService limitParamsService) {
		super(cbLimitDetailRepository,sysLimitEntityRepository,limitParamsService);
		this.tableID = EnmSysTable.CB_LIMIT;
		this.cbLimitDetailRepository = cbLimitDetailRepository;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.cbLimitDetailMapper = cbLimitDetailMapper;
		this.limitParamsService =  limitParamsService;
		
	}
	
	/**
	 * Set LimitState flag to 3(mark for deleted). If other tenor exits on this limit type then only this 
	 * record is marked, otherwise complete hierarchy will be set to 3.
	 * @param pvlSysSeq 	primary key of the record
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleted(Long pvlSysSeq)
	{
		CBLimitDetailModel cbModel = cbLimitDetailRepository.findBySysSeq(pvlSysSeq);
		
		List<CBLimitDetailModel> allLimitData = cbLimitDetailRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(cbModel.getMasterLmtSysSeq(),	cbModel.getCodeValue().substring(0,cbModel.getCodeValue().indexOf(',')));
		
		if( checkOtherVerifiedTenorsExists(pvlSysSeq,allLimitData)) 
		{
			markAsDeleted(cbModel);
		}
		else
		{
			markAsDeleted(allLimitData);
		}
	}
	
	/**
	 * Save the list of cbLimitDetailModel in database.
	 * @param List<CBLimitDetailModel> 	Multiple records to save in database.
	 */
	public void saveList(List<CBLimitDetailModel> cbLimitDetailModel){
		
		cbLimitDetailRepository.saveAll(cbLimitDetailModel);
		
	}
	
	/**
	 * Delete the records for customer those are marked for deleted for the given CBLimitSysSeq.
	 * @param pvlMasterLmtSysSeq 	Parent (CBLimitSysSeq) to be delete.
	 * @param pvlLmtState			LimitState to be delete always 3.
	 */
	public void deleteMarkDeleted(Long pvlMasterLmtSysSeq,Integer pvlLmtState ){
		
		cbLimitDetailRepository.deleteMasterLmtSysSeqAndLmtState(pvlMasterLmtSysSeq,pvlLmtState);
		
	}
	

//	/** NOT defined by shahid Ali
//	 * return verified limit detail records for giver customer and legal entity.
//	 * @param actorSysSeq		Customer primary key
//	 * @param legalEntitySysSeq	Legal entity primary key
//	 * @return List of verified customer limit details records based on given parameters.
//	 */
	
	public List<CBLimitDetailModel> getCBLimitDetailByCBSysSeqAndLeSysSeq(long actorSysSeq, long legalEntitySysSeq) {
		
		return cbLimitDetailRepository.findAllByCbLimitModelCbSysSeqAndCbLimitModelLeSysSeq(actorSysSeq, legalEntitySysSeq);

	}
	
	/**
	 * Override method of base class to get the availability formula sequence.
	 * @param  CBLimitDetailModel Database model class. 
	 */
	@Override
	public Long getAvailabilityCalcFormula(CBLimitDetailModel objModel) {
		return objModel.getCbLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula();
	}
	
	
	/**
	 * Return the tenor value of the given limitDetailSysSeq.
	 * @param List<CtryLimitDetailModel> Limitdetail tenor days returned 
	 */
	public Long	getTenorByLimitSysSeq(Long pvlLmtDetailSysSeq)
	{
		CBLimitDetailModel cbModel=	cbLimitDetailRepository.findBySysSeq(pvlLmtDetailSysSeq);
		if(cbModel != null && cbModel.getLmtEntitySysSeq().equals(Long.valueOf(100l)))
		{
			return Long.valueOf(cbModel.getLmtKey());
		}
		else
			return -1L;
				
	}
	
	

	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */
	
	@Override
	public long getSysSeq(CBLimitDetailModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CBLimitDetailModel objModel, int s) {
		
	}

	@Override
	public int getStatus(CBLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(CBLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(CBLimitDetailModel objModel, int v) {
		
	}

	@Override
	public CBLimitDetailModel getDetailObject()
	{
		return new CBLimitDetailModel();
	}

	@Override
	public Long getMasterLmtSysSeq(CBLimitDetailModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(CBLimitDetailModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(CBLimitDetailModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(CBLimitDetailModel objModel) {
		return objModel.getLmtKey();
		
	}
	
	@Override
	public String getLmtName(CBLimitDetailModel objModel) {
		return objModel.getLmtName();
		
	}

	@Override
	public BigDecimal getCummAlloc(CBLimitDetailModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(CBLimitDetailModel objModel) {
		return objModel.getCummAllocCV();
	}

	@Override
	public BigDecimal getLoanAmtCV(CBLimitDetailModel objModel) {
		return objModel.getLoanAmtCV();
	}

	@Override
	public BigDecimal getNonCummAlloc(CBLimitDetailModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(CBLimitDetailModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(CBLimitDetailModel objModel) {
		return objModel.getMtgAmtCv();
		
	}

	@Override
	public BigDecimal getBorrowAmtCV(CBLimitDetailModel objModel) {
		return objModel.getBorrowAmtCV();
	}

	@Override
	public BigDecimal getUtlzAmtCV(CBLimitDetailModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(CBLimitDetailModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(CBLimitDetailModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(CBLimitDetailModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(CBLimitDetailModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(CBLimitDetailModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public BigDecimal getTempAllocCV(CBLimitDetailModel objModel) {
		return objModel.getTempAllocCV();
	}

	@Override
	public Integer getIsAutoCreated(CBLimitDetailModel objModel) {
		return objModel.getIsAutoCreated();
	}

	@Override
	public Integer getIsTemp(CBLimitDetailModel objModel) {
		return objModel.getIsTemp();
	}

	@Override
	public String getCode(CBLimitDetailModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(CBLimitDetailModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(CBLimitDetailModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(CBLimitDetailModel objModel) {
		return objModel.getCodeValueSysSeq();
	}

	@Override
	public Integer getLmtState(CBLimitDetailModel objModel) {
		return objModel.getLmtState();
	}

	@Override
	public BigDecimal getMdlAmtCV(CBLimitDetailModel objModel) {
		return objModel.getMdlAmtCV();
	}

	@Override
	public Long getLmtKeyFrmTenor(CBLimitDetailModel objModel) {
		return objModel.getLmtKeyFrmTenor();
	}
	
	@Override
	public BigDecimal getAvailableReserveAmtCV(CBLimitDetailModel objModel) {
		return objModel.getAvailableReserveAmtCV();
	}
	
	@Override
	public String getTenorDate(CBLimitDetailModel objModel) {
		return objModel.getTenorDate();
	}
	
	@Override
	public char getTenorCalender(CBLimitDetailModel objModel) {
		return objModel.getTenorCalender();
	}
	
	@Override
	public int getTenorDigit(CBLimitDetailModel objModel) {
		return objModel.getTenorDigit();
	}
	
	@Override
	public String getHierarchyList(CBLimitDetailModel objModel) {
		return objModel.getHierarchyList();
	}
	
	@Override
	public void setSysSeq(CBLimitDetailModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	@Override
	public void setMasterLmtSysSeq(CBLimitDetailModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(CBLimitDetailModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(CBLimitDetailModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(CBLimitDetailModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}

	@Override
	public void setLmtName(CBLimitDetailModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setLoanAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setLoanAmtCV(objVale);		
	}

	@Override
	public void setNonCummAlloc(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setBorrowAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setBorrowAmtCV(objVale);
	}

	@Override
	public void setUtlzAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(CBLimitDetailModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setTempAllocCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTempAllocCV(objVale);
	}

	@Override
	public void setIsAutoCreated(CBLimitDetailModel objModel,Integer objVale) {
		objModel.setIsAutoCreated(objVale);
	}

	@Override
	public void setIsTemp(CBLimitDetailModel objModel,Integer objVale) {
		objModel.setIsTemp(objVale);
	}

	@Override
	public void setCode(CBLimitDetailModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(CBLimitDetailModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(CBLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(CBLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(CBLimitDetailModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setMdlAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setMdlAmtCV(objVale);
	}

	@Override
	public void setLmtKeyFrmTenor(CBLimitDetailModel objModel,Long objVale) {
		objModel.setLmtKeyFrmTenor(objVale);
	}
	
	
	@Override
	public void setTenorDate(CBLimitDetailModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	@Override
	public void setHierarchyList(CBLimitDetailModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	
	@Override
	public void setAvailableAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
	}
	
	@Override
	public void setAvailableReserveAmtCV(CBLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setAvailableReserveAmtCV(objVale);
	}

	@Override
	public CBLimitDetailModel clone(CBLimitDetailModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public CBLimitDetailModel Copy(CBLimitDetailModel objModel) {
		return objModel.Copy(objModel);
	}
	
	
	

	
	
	
}


