/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationRepository;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoService;


/**
 * This class facilitate methods for  CtryLimitDetailModel i.e verified country 
 * limits records.
 * All unverified action methods are defined in  CtryLimitDetailUVService class.
 * This class is inherited from LimitDetailBaseService that defines generalized methods
 * for country and customer Limit object. 
 * @author SHAHID ALI
 *
 */
@Service
public class CtryLimitDetailUVService extends LimitDetailBaseService<CtryLimitDetailUVModel> {
	
	
	@Autowired
	CtryLimitDetailUVRepository ctryLimitDetailUVRepository;
	CtryLimitDetailRepository ctryLimitDetailRepository;
	CtryLimitDetailService ctryLimitDetailService;
	SysLimitEntityRepository sysLimitEntityRepository;
	CtryLimitDetailMapper ctryLimitDetailMapper;
	LimitParamsService limitParamsService;
	CtryLimitTypeInfoService ctryLimitTypeInfoService;
	CBLimitReservationRepository cbLimitReservationRepository;
	
		
	public CtryLimitDetailUVService(CtryLimitDetailUVRepository ctryLimitDetailUVRepository,SysLimitEntityRepository sysLimitEntityRepository,CtryLimitDetailMapper ctryLimitDetailMapper,
			CtryLimitDetailService ctryLimitDetailService,LimitParamsService limitParamsService,CtryLimitTypeInfoService ctryLimitTypeInfoService,
			CBLimitReservationRepository cbLimitReservationRepository,
			CtryLimitDetailRepository ctryLimitDetailRepository) {
		super(ctryLimitDetailUVRepository,sysLimitEntityRepository,limitParamsService);
		//this.tableID = EnmSysTable.Ctry_LIMIT;
		this.ctryLimitDetailUVRepository = ctryLimitDetailUVRepository;
		this.ctryLimitDetailMapper = ctryLimitDetailMapper;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.limitParamsService = limitParamsService;
		this.ctryLimitTypeInfoService = ctryLimitTypeInfoService;
		this.cbLimitReservationRepository = cbLimitReservationRepository;
		this.ctryLimitDetailRepository = ctryLimitDetailRepository;
	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void autocreateLimit(Long pvlMasterLmtSysSeq)
	{
		
		//CBLimitDetailUVModel cbLimitDetailUVModel = new CBLimitDetailUVModel();
		ctryLimitTypeInfoService.autoCreateLimitTypeInfo(pvlMasterLmtSysSeq);
		LimitParamsModel limitParamsModel = limitParamsService.getDetail(1);
		List<CtryLimitTypeInfoModel> ctryLimitTypeInfoModel = ctryLimitTypeInfoService.getDetailGrid(pvlMasterLmtSysSeq);
		
		ctryLimitTypeInfoModel.forEach(t->{
			CtryLimitDetailUVModel ctryLimitDetailUVModel = new CtryLimitDetailUVModel();
			ctryLimitDetailUVModel.setCtryLmtTypeInfoSysSeq(t.getSysSeq());
			ctryLimitDetailUVModel.setCode(t.getCode());
			ctryLimitDetailUVModel.setCodeValue(t.getCodeValue());
			ctryLimitDetailUVModel.setCodeValueDesc(t.getCodeValueDesc());
			ctryLimitDetailUVModel.setMasterLmtSysSeq(t.getMasterLmtSysSeq());
			ctryLimitDetailUVModel.setCummAlloc(limitParamsModel.getMaxTenorAmtForCust());
			ctryLimitDetailUVModel.setCummAllocCV(limitParamsModel.getMaxTenorAmtForCust());
			ctryLimitDetailUVModel.setHierarchy(t.getHierarchy());
			ctryLimitDetailUVModel.setHierarchyList(t.getHierarchyList());
			ctryLimitDetailUVModel.setLmtEntitySysSeq(t.getLmtEntitySysSeq());
			ctryLimitDetailUVModel.setIsAutoCreated(1);
			ctryLimitDetailUVModel.setTenorDigit(limitParamsModel.getMaxTenor().intValue());
			ctryLimitDetailUVModel.setTenorCalender('D');
			ctryLimitDetailUVModel.setLmtKey(t.getLmtKey());
			ctryLimitDetailUVModel.setLmtName(t.getCodeValue());
			ctryLimitDetailUVModel.setIsTemp(0);
			ctryLimitDetailUVModel.setLmtState(0);
			ctryLimitDetailUVModel.setCodeValueSysSeq(t.getCodeValueSysSeq());
			
			prepareLimitDetailModel(ctryLimitDetailUVModel);
			ctryLimitDetailUVModel = null;
		});
		this.verify(pvlMasterLmtSysSeq);
	}
	
	/**
	 * Set LimitState flag to 3(mark for deleted). If other tenors exits on this limit type then only this 
	 * record is marked, otherwise complete hierarchy will be set to 3.
	 * @param pvlSysSeq 	primary key of the record
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleted(Long pvlSysSeq)
	{
		List<CBLimitReservationModel> reserModel =  cbLimitReservationRepository.findAllByCbLmtDetailSysSeq(pvlSysSeq);
		if(reserModel.size() > 0)
		{
			throw new CorrCustomException("limit.lmtGeneralPurposeReservationExists", null);
		}
		CtryLimitDetailUVModel ctryUV = ctryLimitDetailUVRepository.findBySysSeq(pvlSysSeq);
		
		List<CtryLimitDetailUVModel> allLimitData = ctryLimitDetailUVRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(ctryUV.getMasterLmtSysSeq(),	ctryUV.getCodeValue().substring(0,ctryUV.getCodeValue().indexOf(',')));
		
		if( checkOtherVerifiedTenorsExists(pvlSysSeq,allLimitData)) 
		{
			markAsDeleted(ctryUV);
		}
		else
		{
			//TODO: check limit binding with other modules other wise complete hierarchy delete
			markAsDeleted(allLimitData);
		}
	}
	
	
	/**
	 * Verify the customer limit detail records for the given country. Copy country limit details from
	 *  CtryLimitDetailUVModel to verified CtryLimitDetailModel. Also delete marked for deleted records.
	 * @param pvsMasterLmtSysSeq	Country limit system sequence number of Limit detail.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void verify(Long pvsMasterLmtSysSeq) {
	
		List<CtryLimitDetailUVModel> ctryLimitDetailUVModel = (List<CtryLimitDetailUVModel>) ctryLimitDetailUVRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq);
		List<CtryLimitDetailModel> ctryLimitDetailModel = ctryLimitDetailMapper.CtryLimitDetailUVModelToCtryLimitDetailModels(ctryLimitDetailUVModel);
		ctryLimitDetailModel = ctryLimitDetailService.updateUtlizationNewTenor(ctryLimitDetailModel);
	
		ctryLimitDetailService.saveList(ctryLimitDetailModel);
		ctryLimitDetailService.deleteMarkDeleted(pvsMasterLmtSysSeq,Integer.valueOf(3));
		ctryLimitDetailUVRepository.deleteMasterLmtSysSeqAndLmtState(pvsMasterLmtSysSeq,Integer.valueOf(3));
	}
	
	/**
	 * Restore the CtryLimitDetailUVModel to the last verified state of limit.
	 *  Copy all records from verified CtryLimitDetailModel to CtryLimitDetailUVModel.
	 * @param pvsMasterLmtSysSeq	Country limit system sequence number of Limit detail.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void revertChanges(Long pvsMasterLmtSysSeq) {
		
		List<CtryLimitDetailModel> ctryLimitDetailModel = (List<CtryLimitDetailModel>) ctryLimitDetailRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq);
		if(ctryLimitDetailModel.isEmpty()) {
			return;
		}
			
		List<CtryLimitDetailUVModel> ctryLimitDetailUVModel = ctryLimitDetailMapper.CtryLimitDetailModelToCtryLimitDetailUVModels(ctryLimitDetailModel);
		ctryLimitDetailUVRepository.saveAll(ctryLimitDetailUVModel);
		List<Long> lstSysSeq = new ArrayList<Long>();
		ctryLimitDetailUVModel.forEach(t->{
			lstSysSeq.add(t.getSysSeq());
		});	
		
		ctryLimitDetailUVRepository.deleteUnVerfiedRecords(pvsMasterLmtSysSeq, lstSysSeq);
//		ctryLimitDetailUVRepository.deleteByMasterLmtSysSeqAndSysSeqNotIn(pvsMasterLmtSysSeq,lstSysSeq);
		
	}
	
	
	public List<CtryLimitDetailUVModel> getDetailGrid(Long pvsMasterLmtSysSeq){
		
		List<CtryLimitDetailUVModel> retModel= super.getDetailGrid(pvsMasterLmtSysSeq);
		retModel.forEach(t->{
			t.setSubmitAmtCV (t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getSubmitAmtCV());
			t.setUtlzAmtCV(t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getUtlzAmtCV());
			t.setBlkAmtCV(t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getBlkAmtCV());
			t.setMtgAmtCv(t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getMtgAmtCv() );
			t.setAvailableReserveAmtCV(t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getAvailableReserveAmtCV());
			t.setBorrowAmtCV(t.getCtryLimitDetailModel() == null ? BigDecimal.ZERO : t.getCtryLimitDetailModel().getBorrowAmtCV());
			t.setAvailableAmtCV( super.calculateAvailableAmtCV(t, t.getCtryLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula().intValue()));
		});
		return retModel;
	}
	
	/**
	 * Override method of base class to get the availability formula sequence.
	 * @param  CBLimitDetailUVModel Database model class. 
	 */
	@Override
	public Long getAvailabilityCalcFormula(CtryLimitDetailUVModel objModel) {
		return objModel.getCtryLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula();
	}
	
	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */

	@Override
	public long getSysSeq(CtryLimitDetailUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CtryLimitDetailUVModel objModel, int s) {
	}

	@Override
	public int getStatus(CtryLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(CtryLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(CtryLimitDetailUVModel objModel, int v) {
	
	}
	
	@Override
	public CtryLimitDetailUVModel getDetailObject()
	{
		return new CtryLimitDetailUVModel();
	}
	
	@Override
	public Long getMasterLmtSysSeq(CtryLimitDetailUVModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(CtryLimitDetailUVModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(CtryLimitDetailUVModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(CtryLimitDetailUVModel objModel) {
		return objModel.getLmtKey();
		
	}
	
	@Override
	public String getLmtName(CtryLimitDetailUVModel objModel) {
		return objModel.getLmtName();
		
	}

	@Override
	public BigDecimal getCummAlloc(CtryLimitDetailUVModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(CtryLimitDetailUVModel objModel) {
		return objModel.getCummAllocCV();
	}

	@Override
	public BigDecimal getLoanAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getLoanAmtCV();
	}

	@Override
	public BigDecimal getNonCummAlloc(CtryLimitDetailUVModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(CtryLimitDetailUVModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(CtryLimitDetailUVModel objModel) {
		return objModel.getMtgAmtCv();
		
	}

	@Override
	public BigDecimal getBorrowAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getBorrowAmtCV();
	}

	@Override
	public BigDecimal getUtlzAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(CtryLimitDetailUVModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(CtryLimitDetailUVModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(CtryLimitDetailUVModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public BigDecimal getTempAllocCV(CtryLimitDetailUVModel objModel) {
		return objModel.getTempAllocCV();
	}

	@Override
	public Integer getIsAutoCreated(CtryLimitDetailUVModel objModel) {
		return objModel.getIsAutoCreated();
	}

	@Override
	public Integer getIsTemp(CtryLimitDetailUVModel objModel) {
		return objModel.getIsTemp();
	}

	@Override
	public String getCode(CtryLimitDetailUVModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(CtryLimitDetailUVModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(CtryLimitDetailUVModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(CtryLimitDetailUVModel objModel) {
		return objModel.getCodeValueSysSeq();
	}
	

	@Override
	public Integer getLmtState(CtryLimitDetailUVModel objModel) {
		return objModel.getLmtState();
	}

	@Override
	public BigDecimal getMdlAmtCV(CtryLimitDetailUVModel objModel) {
		return null;
	}

	@Override
	public Long getLmtKeyFrmTenor(CtryLimitDetailUVModel objModel) {
		return null;
	}

	@Override
	public BigDecimal getAvailableReserveAmtCV(CtryLimitDetailUVModel objModel) {
		return objModel.getAvailableReserveAmtCV();
	}
		
	@Override
	public String getTenorDate(CtryLimitDetailUVModel objModel) {
		return objModel.getTenorDate();
	}

	@Override
	public char getTenorCalender(CtryLimitDetailUVModel objModel) {
		return objModel.getTenorCalender();
	}
	
	@Override
	public int getTenorDigit(CtryLimitDetailUVModel objModel) {
		return objModel.getTenorDigit();
	}
	
	@Override
	public String getHierarchyList(CtryLimitDetailUVModel objModel) {
		return objModel.getHierarchyList();
	}
	
	@Override
	public void setSysSeq(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	@Override
	public void setMasterLmtSysSeq(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}
	
	@Override
	public void setLmtName(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setLoanAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setLoanAmtCV(objVale);		
	}

	@Override
	public void setNonCummAlloc(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setBorrowAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setBorrowAmtCV(objVale);
	}

	@Override
	public void setUtlzAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setTempAllocCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTempAllocCV(objVale);
	}

	@Override
	public void setIsAutoCreated(CtryLimitDetailUVModel objModel,Integer objVale) {
		objModel.setIsAutoCreated(objVale);
	}

	@Override
	public void setIsTemp(CtryLimitDetailUVModel objModel,Integer objVale) {
		objModel.setIsTemp(objVale);
	}

	@Override
	public void setCode(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(CtryLimitDetailUVModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setMdlAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setMdlAmtCV(objVale);
	}

	@Override
	public void setLmtKeyFrmTenor(CtryLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtKeyFrmTenor(objVale);
	}
	
	@Override
	public void setTenorDate(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	@Override
	public void setHierarchyList(CtryLimitDetailUVModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	
	@Override
	public void setAvailableAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
	}
	
	@Override
	public void setAvailableReserveAmtCV(CtryLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setAvailableReserveAmtCV(objVale);
		
	}
	@Override
	public CtryLimitDetailUVModel clone(CtryLimitDetailUVModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public CtryLimitDetailUVModel Copy(CtryLimitDetailUVModel objModel) {
		return objModel.Copy(objModel);
	}
	
	

}
