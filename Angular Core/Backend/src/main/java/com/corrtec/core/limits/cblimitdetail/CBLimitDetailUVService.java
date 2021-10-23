/**
 * 
 */
package com.corrtec.core.limits.cblimitdetail;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeRepository;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.cblimit.CBLimitMapper;
import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationRepository;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoService;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoUVModel;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoUVService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVModel;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;

/**
 * This class facilitate methods for  CBLimitDetailUVModel i.e verified Customer limits records.
 * All verified action/methods are defined in  CBLimitDetailService class.
 * This class is inherited from LimitDetailBaseService that defines generalized methods
 * for customer and country Limit object. 
 * @author SHAHID ALI
 *
 */
@Service
public class CBLimitDetailUVService extends LimitDetailBaseService<CBLimitDetailUVModel> {
	
	
	
	CBLimitDetailUVRepository cbLimitDetailUVRepository;
	CBLimitDetailRepository cbLimitDetailRepository;
	CBLimitDetailService cbLimitDetailService;
	SysLimitEntityRepository sysLimitEntityRepository;
	CBLimitDetailMapper cbLimitDetailMapper;
	LimitParamsService limitParamsService;
	CBLimitTypeInfoService cbLimitTypeInfoService;
	CBLimitReservationRepository cbLimitReservationRepository;
	//SysLimittypeService sysLimittypeService;
	 
	
	
	@Autowired
	public CBLimitDetailUVService(CBLimitDetailUVRepository cbLimitDetailUVRepository,
			SysLimitEntityRepository sysLimitEntityRepository,CBLimitDetailMapper cbLimitDetailMapper,
			CBLimitDetailService cbLimitDetailService,LimitParamsService limitParamsService,
			//SysLimittypeService sysLimittypeService,
			CBLimitTypeInfoService cbLimitTypeInfoService,
			CBLimitReservationRepository cbLimitReservationRepository,
			CBLimitDetailRepository cbLimitDetailRepository
			
			) {
		super(cbLimitDetailUVRepository,sysLimitEntityRepository,limitParamsService);
		this.tableID = EnmSysTable.CB_LIMIT;
		this.cbLimitDetailUVRepository = cbLimitDetailUVRepository;
		this.cbLimitDetailMapper = cbLimitDetailMapper;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.cbLimitDetailService = cbLimitDetailService;
		this.limitParamsService = limitParamsService;
		this.cbLimitTypeInfoService = cbLimitTypeInfoService;
		this.cbLimitReservationRepository = cbLimitReservationRepository;
		this.cbLimitDetailRepository = cbLimitDetailRepository;
		//this.sysLimittypeService = sysLimittypeService;
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void autocreateLimit(Long pvlMasterLmtSysSeq)
	{
		cbLimitTypeInfoService.autoCreateLimitTypeInfo(pvlMasterLmtSysSeq);
		LimitParamsModel limitParamsModel = limitParamsService.getDetail(1);
		List<CBLimitTypeInfoModel> cbLimitTypeInfoModel = cbLimitTypeInfoService.getDetailGrid(pvlMasterLmtSysSeq);
		
		cbLimitTypeInfoModel.forEach(t->{
			CBLimitDetailUVModel cbLimitDetailUVModel = new CBLimitDetailUVModel();
			cbLimitDetailUVModel.setCbLmtTypeInfoSysSeq(t.getSysSeq());
			cbLimitDetailUVModel.setCode(t.getCode());
			cbLimitDetailUVModel.setCodeValue(t.getCodeValue());
			cbLimitDetailUVModel.setCodeValueDesc(t.getCodeValueDesc());
			cbLimitDetailUVModel.setMasterLmtSysSeq(t.getMasterLmtSysSeq());
			cbLimitDetailUVModel.setCummAlloc(limitParamsModel.getMaxTenorAmtForCust());
			cbLimitDetailUVModel.setCummAllocCV(limitParamsModel.getMaxTenorAmtForCust());
			cbLimitDetailUVModel.setHierarchy(t.getHierarchy());
			cbLimitDetailUVModel.setLmtEntitySysSeq(t.getLmtEntitySysSeq());
			cbLimitDetailUVModel.setIsAutoCreated(1);
			cbLimitDetailUVModel.setTenorDigit(limitParamsModel.getMaxTenor().intValue());
			cbLimitDetailUVModel.setTenorCalender('D');/*Always defined in days*/
			cbLimitDetailUVModel.setLmtKey(t.getLmtKey());
			cbLimitDetailUVModel.setLmtName(t.getCodeValue());
			cbLimitDetailUVModel.setIsTemp(0);
			cbLimitDetailUVModel.setLmtState(0);
			cbLimitDetailUVModel.setCodeValueSysSeq(t.getCodeValueSysSeq());
			cbLimitDetailUVModel.setHierarchyList(t.getHierarchyList());
			
			prepareLimitDetailModel(cbLimitDetailUVModel);
			cbLimitDetailUVModel = null;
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
	
		CBLimitDetailUVModel cbUV = cbLimitDetailUVRepository.findBySysSeq(pvlSysSeq);
		
		
		List<CBLimitDetailUVModel> allLimitData = cbLimitDetailUVRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(cbUV.getMasterLmtSysSeq(),	cbUV.getCodeValue().substring(0,cbUV.getCodeValue().indexOf(',')));
		
		if( checkOtherVerifiedTenorsExists(pvlSysSeq,allLimitData)) 
		{
			markAsDeleted(cbUV);
		}
		else
		{
			markAsDeleted(allLimitData);
		}
	}
	
	/**
	 * Verify the customer limit detail records for the given customer. Copy customer limit details from
	 *  CBLimitDetailUVModel to verified CBLimitDetailModel. Also delete marked for deleted records.
	 * @param pvsMasterLmtSysSeq	Customer limit system sequence number of Limit detail.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void verify(Long pvlMasterLmtSysSeq) {
		List<CBLimitDetailUVModel> cbLimitDetailUVModel = (List<CBLimitDetailUVModel>) cbLimitDetailUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
		List<CBLimitDetailModel> cbLimitDetailModel = cbLimitDetailMapper.CBLimitDetailUVModelToCBLimitDetailModels(cbLimitDetailUVModel);
		cbLimitDetailModel = cbLimitDetailService.updateUtlizationNewTenor(cbLimitDetailModel);

		cbLimitDetailService.saveList(cbLimitDetailModel);
		System.out.println("Delete by master limit sysseq = " + pvlMasterLmtSysSeq);
		cbLimitDetailService.deleteMarkDeleted(pvlMasterLmtSysSeq,Integer.valueOf(3));
		cbLimitDetailUVRepository.deleteMasterLmtSysSeqAndLmtState(pvlMasterLmtSysSeq,Integer.valueOf(3));
	}
	
	
	
	/**
	 * Restore the CBLimitDetailUVModel to the last verified state of limit.
	 *  Copy all records from verified CBLimitDetailModel to CBLimitDetailUVModel.
	 * @param pvsMasterLmtSysSeq	Customer limit system sequence number of Limit detail.
	 */
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void revertChanges(Long pvsMasterLmtSysSeq) {
		
		//System.out.println("In Limit detail mastLmtSysSeq = " +pvsMasterLmtSysSeq);
		List<CBLimitDetailModel> cbLimitDetailModel = (List<CBLimitDetailModel>) cbLimitDetailRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq);
		//System.out.println("MasterLmt fetched Size = " +cbLimitDetailModel.size());
		if(cbLimitDetailModel.isEmpty()) {
			return;
		}
		
		List<CBLimitDetailUVModel> cbLimitDetailUVModel = cbLimitDetailMapper.CBLimitDetailModelToCBLimitDetailUVModels(cbLimitDetailModel);
		cbLimitDetailUVRepository.saveAll(cbLimitDetailUVModel);
		List<Long> lstSysSeq = new ArrayList<Long>();
		cbLimitDetailModel.forEach(t->{
			lstSysSeq.add(t.getSysSeq());
		});	
		
//		cbLimitDetailUVRepository.deleteByMasterLmtSysSeqAndSysSeqNotIn(pvsMasterLmtSysSeq,lstSysSeq);
		
		cbLimitDetailUVRepository.deleteUnVerfiedRecords(pvsMasterLmtSysSeq,lstSysSeq);
		
	}
	
	
	public List<CBLimitDetailUVModel> getDetailGrid(Long pvsMasterLmtSysSeq){
		
		List<CBLimitDetailUVModel> retModel = super.getDetailGrid(pvsMasterLmtSysSeq);
		retModel.forEach(t->{
			t.setSubmitAmtCV (t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getSubmitAmtCV());
			t.setUtlzAmtCV(t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getUtlzAmtCV());
			t.setBlkAmtCV(t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getBlkAmtCV());
			t.setMtgAmtCv(t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getMtgAmtCv() );
			t.setAvailableReserveAmtCV(t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getAvailableReserveAmtCV());
			t.setBorrowAmtCV(t.getCbLimitDetailModel() == null ? BigDecimal.ZERO : t.getCbLimitDetailModel().getBorrowAmtCV());
			t.setAvailableAmtCV( super.calculateAvailableAmtCV(t, t.getCbLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula().intValue()));
		});
		return retModel;
	}
	
	
	/**
	 * Override method of base class to get the availability formula sequence.
	 * @param  CBLimitDetailUVModel Database model class. 
	 */
	@Override
	public Long getAvailabilityCalcFormula(CBLimitDetailUVModel objModel) {
		return objModel.getCbLimitTypeInfoModel().getSysLimittypeModel().getAvailabilityCalcFormula();
		
	}
	
	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */

	@Override
	public long getSysSeq(CBLimitDetailUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CBLimitDetailUVModel objModel, int s) {
	}

	@Override
	public int getStatus(CBLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(CBLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(CBLimitDetailUVModel objModel, int v) {
	}
	
	@Override
	public CBLimitDetailUVModel getDetailObject()
	{
		return new CBLimitDetailUVModel();
	}
	
	@Override
	public Long getMasterLmtSysSeq(CBLimitDetailUVModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(CBLimitDetailUVModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(CBLimitDetailUVModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(CBLimitDetailUVModel objModel) {
		return objModel.getLmtKey();
	}
	
	@Override
	public String getLmtName(CBLimitDetailUVModel objModel) {
		return objModel.getLmtName();
	}

	@Override
	public BigDecimal getCummAlloc(CBLimitDetailUVModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(CBLimitDetailUVModel objModel) {
		return objModel.getCummAllocCV();
	}

	@Override
	public BigDecimal getLoanAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getLoanAmtCV();
	}

	@Override
	public BigDecimal getNonCummAlloc(CBLimitDetailUVModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(CBLimitDetailUVModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(CBLimitDetailUVModel objModel) {
		return objModel.getMtgAmtCv();
	}

	@Override
	public BigDecimal getBorrowAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getBorrowAmtCV();
	}

	@Override
	public BigDecimal getUtlzAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(CBLimitDetailUVModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(CBLimitDetailUVModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(CBLimitDetailUVModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public BigDecimal getTempAllocCV(CBLimitDetailUVModel objModel) {
		return objModel.getTempAllocCV();
	}

	@Override
	public Integer getIsAutoCreated(CBLimitDetailUVModel objModel) {
		return objModel.getIsAutoCreated();
	}

	@Override
	public Integer getIsTemp(CBLimitDetailUVModel objModel) {
		return objModel.getIsTemp();
	}

	@Override
	public String getCode(CBLimitDetailUVModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(CBLimitDetailUVModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(CBLimitDetailUVModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(CBLimitDetailUVModel objModel) {
		return objModel.getCodeValueSysSeq();
	}

	@Override
	public Integer getLmtState(CBLimitDetailUVModel objModel) {
		return objModel.getLmtState();
	}

	@Override
	public BigDecimal getMdlAmtCV(CBLimitDetailUVModel objModel) {
		return null;
	}

	@Override
	public Long getLmtKeyFrmTenor(CBLimitDetailUVModel objModel) {
		return null;
	}

	@Override
	public BigDecimal getAvailableReserveAmtCV(CBLimitDetailUVModel objModel) {
		return objModel.getAvailableReserveAmtCV();
	}
	
	@Override
	public String getTenorDate(CBLimitDetailUVModel objModel) {
		return objModel.getTenorDate();
	}
	
	@Override
	public String getHierarchyList(CBLimitDetailUVModel objModel) {
		return objModel.getHierarchyList();
	}
	
	
	@Override
	public char getTenorCalender(CBLimitDetailUVModel objModel) {
		return objModel.getTenorCalender();
	}

	@Override
	public int getTenorDigit(CBLimitDetailUVModel objModel) {
		return objModel.getTenorDigit();
	}
	
	@Override
	public void setSysSeq(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	@Override
	public void setMasterLmtSysSeq(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}

	@Override
	public void setLmtName(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setLoanAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setLoanAmtCV(objVale);		
	}

	@Override
	public void setNonCummAlloc(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setBorrowAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setBorrowAmtCV(objVale);
	}

	@Override
	public void setUtlzAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setTempAllocCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTempAllocCV(objVale);
	}

	@Override
	public void setIsAutoCreated(CBLimitDetailUVModel objModel,Integer objVale) {
		objModel.setIsAutoCreated(objVale);
	}

	@Override
	public void setIsTemp(CBLimitDetailUVModel objModel,Integer objVale) {
		objModel.setIsTemp(objVale);
	}

	@Override
	public void setCode(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(CBLimitDetailUVModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setMdlAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setMdlAmtCV(objVale);
	}

	@Override
	public void setLmtKeyFrmTenor(CBLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtKeyFrmTenor(objVale);
	}
	
	@Override
	public void setTenorDate(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	@Override
	public void setAvailableAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
	}
	
	@Override
	public void setAvailableReserveAmtCV(CBLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setAvailableReserveAmtCV(objVale);
	}
	
	@Override
	public void setHierarchyList(CBLimitDetailUVModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	

	@Override
	public CBLimitDetailUVModel clone(CBLimitDetailUVModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public CBLimitDetailUVModel Copy(CBLimitDetailUVModel objModel) {
		return objModel.Copy(objModel);
	}
}
