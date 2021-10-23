package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;



@Service
public class PortfolioLimitDetailUVService extends PortfolioLimitDetailBaseService<PortfolioLimitDetailUVModel>{
	
	PortfolioLimitDetailUVRepository portfolioLimitDetailUVRepository;
	PortfolioLimitDetailRepository portfolioLimitDetailRepository;
	PortfolioLimitDetailService portfolioLimitDetailService;
	SysLimitEntityRepository sysLimitEntityRepository;
	PortfolioLimitDetailMapper portfolioLimitDetailMapper;
	LimitParamsService limitParamsService;
	
	@Autowired
	public PortfolioLimitDetailUVService(PortfolioLimitDetailUVRepository portfolioLimitDetailUVRepository,
			SysLimitEntityRepository sysLimitEntityRepository,PortfolioLimitDetailMapper portfolioLimitDetailMapper,
			PortfolioLimitDetailService portfolioLimitDetailService,LimitParamsService limitParamsService
			) {
		super(portfolioLimitDetailUVRepository,sysLimitEntityRepository,limitParamsService);
		this.tableID = EnmSysTable.CB_LIMIT;
		this.portfolioLimitDetailUVRepository = portfolioLimitDetailUVRepository;
		this.portfolioLimitDetailMapper = portfolioLimitDetailMapper;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.portfolioLimitDetailService = portfolioLimitDetailService;
		this.limitParamsService = limitParamsService;
	}
	
	
	/**
	 * Set LimitState flag to 3(mark for deleted). If other tenors exits on this limit type then only this 
	 * record is marked, otherwise complete hierarchy will be set to 3.
	 * @param pvlSysSeq 	primary key of the record
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleted(Long pvlSysSeq)
	{
		PortfolioLimitDetailUVModel cbUV = portfolioLimitDetailUVRepository.findBySysSeq(pvlSysSeq);
		List<PortfolioLimitDetailUVModel> allLimitData = portfolioLimitDetailUVRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(cbUV.getMasterLmtSysSeq(),	cbUV.getCodeValue().substring(0,cbUV.getCodeValue().indexOf(',')));
		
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
	 *  PortfolioLimitDetailUVModel to verified CBLimitDetailModel. Also delete marked for deleted records.
	 * @param pvsMasterLmtSysSeq	Customer limit system sequence number of Limit detail.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void verify(Long pvlMasterLmtSysSeq) {
		List<PortfolioLimitDetailUVModel> portfolioLimitDetailUVModel = (List<PortfolioLimitDetailUVModel>) portfolioLimitDetailUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
		List<PortfolioLimitDetailModel> portfolioLimitDetailModel = portfolioLimitDetailMapper.PortfolioLimitDetailUVModelToPortfolioLimitDetailModels(portfolioLimitDetailUVModel);
		portfolioLimitDetailModel = portfolioLimitDetailService.updateUtlizationNewTenor(portfolioLimitDetailModel);

		portfolioLimitDetailService.saveList(portfolioLimitDetailModel);
		portfolioLimitDetailService.deleteMarkDeleted(pvlMasterLmtSysSeq,3);
		portfolioLimitDetailUVRepository.deleteByMasterLmtSysSeqAndLmtState(pvlMasterLmtSysSeq,3);
	}
	
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void revertChanges(Long pvsMasterLmtSysSeq) {
		
		List<PortfolioLimitDetailModel> portfolioLimitDetailModel = (List<PortfolioLimitDetailModel>) portfolioLimitDetailRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq);
		List<PortfolioLimitDetailUVModel> portfolioLimitDetailUVModel = portfolioLimitDetailMapper.PortfolioLimitDetailModelToPortfolioLimitDetailUVModels(portfolioLimitDetailModel);
		portfolioLimitDetailUVRepository.saveAll(portfolioLimitDetailUVModel);
	}
	
	/**
	 * Override method of base class to get the availability formula sequence.
	 * @param  PortfolioLimitDetailUVModel Database model class. 
	 */
	@Override
	public Long getAvailabilityCalcFormula(PortfolioLimitDetailUVModel objModel) {
		return   objModel.getSysLimittypeModel().getAvailabilityCalcFormula();
		
	}
	

	
	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */

	@Override
	public long getSysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PortfolioLimitDetailUVModel objModel, int s) {
	}

	@Override
	public int getStatus(PortfolioLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(PortfolioLimitDetailUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(PortfolioLimitDetailUVModel objModel, int v) {
	}
	
	@Override
	public PortfolioLimitDetailUVModel getDetailObject()
	{
		return null;
	}
	
	@Override
	public Long getMasterLmtSysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(PortfolioLimitDetailUVModel objModel) {
		return objModel.getLmtKey();
	}
	
	@Override
	public String getLmtName(PortfolioLimitDetailUVModel objModel) {
		return objModel.getLmtName();
	}

	@Override
	public BigDecimal getCummAlloc(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCummAllocCV();
	}


	@Override
	public BigDecimal getNonCummAlloc(PortfolioLimitDetailUVModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(PortfolioLimitDetailUVModel objModel) {
		return objModel.getMtgAmtCv();
	}

	@Override
	public BigDecimal getUtlzAmtCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(PortfolioLimitDetailUVModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(PortfolioLimitDetailUVModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(PortfolioLimitDetailUVModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public String getCode(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getCodeValueSysSeq();
	}

	@Override
	public Integer getLmtState(PortfolioLimitDetailUVModel objModel) {
		return objModel.getLmtState();
	}

	
	@Override
	public String getTenorDate(PortfolioLimitDetailUVModel objModel) {
		return objModel.getTenorDate();
	}
	
	
	@Override
	public char getTenorCalender(PortfolioLimitDetailUVModel objModel) {
		return objModel.getTenorCalender();
	}

	@Override
	public int getTenorDigit(PortfolioLimitDetailUVModel objModel) {
		return objModel.getTenorDigit();
	}
	
	@Override
	public Long getLmtTypeSysSeq(PortfolioLimitDetailUVModel objModel) {
		return objModel.getLmtTypeSysSeq();
	}
	
	
	@Override
	public void setSysSeq(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	@Override
	public void setMasterLmtSysSeq(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}

	@Override
	public void setLmtName(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setNonCummAlloc(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setUtlzAmtCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setCode(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(PortfolioLimitDetailUVModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setTenorDate(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	@Override
	public void setAvailableAmtCV(PortfolioLimitDetailUVModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
	}
	
	
	@Override
	public PortfolioLimitDetailUVModel Copy(PortfolioLimitDetailUVModel objModel) {
		return objModel.Copy(objModel);
	}
	
	
	@Override
	public String getHierarchyList(PortfolioLimitDetailUVModel objModel) {
		return objModel.getHierarchyList();
	}
	
	@Override
	public PortfolioLimitDetailUVModel clone(PortfolioLimitDetailUVModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public void setHierarchyList(PortfolioLimitDetailUVModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	
	@Override
	public void setLmtTypeSysSeq(PortfolioLimitDetailUVModel objModel,Long objVale) {
		objModel.setLmtTypeSysSeq(objVale);
	}
//	Checking

	public void autocreateLimit(long pfLimitMasterSysSeq) {
		// TODO Auto-generated method stub
		
		
	}
	
	
	
}
