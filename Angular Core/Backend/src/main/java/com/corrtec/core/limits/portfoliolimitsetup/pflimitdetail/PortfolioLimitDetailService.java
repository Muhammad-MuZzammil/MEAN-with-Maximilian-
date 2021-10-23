package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;


@Service
public class PortfolioLimitDetailService extends PortfolioLimitDetailBaseService<PortfolioLimitDetailModel>{
	
	@Autowired
	PortfolioLimitDetailRepository portfolioLimitDetailRepository;
	PortfolioLimitDetailMapper portfolioLimitDetailMapper;
	SysLimitEntityRepository sysLimitEntityRepository;
	LimitParamsService limitParamsService;
	
	
	
	public PortfolioLimitDetailService(PortfolioLimitDetailRepository portfolioLimitDetailRepository,SysLimitEntityRepository sysLimitEntityRepository,
			PortfolioLimitDetailMapper portfolioLimitDetailMapper,
			LimitParamsService limitParamsService) {
		super(portfolioLimitDetailRepository,sysLimitEntityRepository,limitParamsService);
		this.tableID = EnmSysTable.PORTFOLIO_LIMIT;
		//this.cbLimitDetailUVRepository = cbLimitDetailUVRepository;
		this.portfolioLimitDetailRepository = portfolioLimitDetailRepository;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
		this.portfolioLimitDetailMapper = portfolioLimitDetailMapper;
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
		PortfolioLimitDetailModel portfolioModel = portfolioLimitDetailRepository.findBySysSeq(pvlSysSeq);
		
		List<PortfolioLimitDetailModel> allLimitData = portfolioLimitDetailRepository.findAllByMasterLmtSysSeqAndCodeValueStartsWith(portfolioModel.getMasterLmtSysSeq(),	portfolioModel.getCodeValue().substring(0,portfolioModel.getCodeValue().indexOf(',')));
		
		if( checkOtherVerifiedTenorsExists(pvlSysSeq,allLimitData)) 
		{
			markAsDeleted(portfolioModel);
		}
		else
		{
			markAsDeleted(allLimitData);
		}
	}
	
	
	
	
//	public boolean checkOtherVerifiedTenorsExists(long pvlSysSeq,List<PortfolioLimitDetailModel> pvoAllLimitData)
//	{
//		if (pvoAllLimitData.stream()
//			.filter(filtertenor -> filtertenor.getLmtEntitySysSeq() == 100 &&  filtertenor.getLmtState() != 3 &&  filtertenor.getSysSeq() != pvlSysSeq )
//			.collect(Collectors.toList()).size() > 0)
//			return true;
//		
//		return false;
//	}
	
	
	
//	public void markAsDeleted(PortfolioLimitDetailModel portfolioLimitDetailModel) {
//		portfolioLimitDetailModel.setLmtState(3);
//		portfolioLimitDetailModel = portfolioLimitDetailRepository.save(portfolioLimitDetailModel);
//		updateCumulativeAmt(portfolioLimitDetailModel.getMasterLmtSysSeq(),portfolioLimitDetailModel.getCodeValueDesc());
//	}
//	
//	public void markAsDeleted(List<PortfolioLimitDetailModel> portfolioLimitDetailModel) {
//		
//		portfolioLimitDetailModel.forEach(t->{
//			t.setLmtState(3);
//		});
//	
//		portfolioLimitDetailRepository.saveAll(portfolioLimitDetailModel);
//		
//	}
//	
	
	
	/**
	 * Save the list of cbLimitDetailModel in database.
	 * @param List<CBLimitDetailModel> 	Multiple records to save in database.
	 */
	public void saveList(List<PortfolioLimitDetailModel> portfolioLimitDetailModel){
		
		portfolioLimitDetailRepository.saveAll(portfolioLimitDetailModel);
		
	}
	
	/**
	 * Delete the records for customer those are marked for deleted for the given CBLimitSysSeq.
	 * @param pvlMasterLmtSysSeq 	Parent (CBLimitSysSeq) to be delete.
	 * @param pvlLmtState			LimitState to be delete always 3.
	 */
	public void deleteMarkDeleted(Long pvlMasterLmtSysSeq,Integer pvlLmtState ){
		
		portfolioLimitDetailRepository.deleteByMasterLmtSysSeqAndLmtState(pvlMasterLmtSysSeq,pvlLmtState);
		
	}
	
	
	public List<PortfolioLimitDetailModel> getCBLimitDetailByCBSysSeqAndLeSysSeq(long actorSysSeq, long legalEntitySysSeq) {
		
		return portfolioLimitDetailRepository.findAllByPortfolioLimitModelSysSeqAndPortfolioLimitModelLeSysSeq(actorSysSeq, legalEntitySysSeq);
		
		

	}

	/**
	 * Return the tenor value of the given limitDetailSysSeq.
	 * @param List<CtryLimitDetailModel> Limitdetail tenor days returned 
	 */
	public Long	getTenorByLimitSysSeq(Long pvlLmtDetailSysSeq)
	{
		PortfolioLimitDetailModel pfModel=	portfolioLimitDetailRepository.findBySysSeq(pvlLmtDetailSysSeq);
		if(pfModel != null && pfModel.getLmtEntitySysSeq().equals(Long.valueOf(100l)))
		{
			return Long.valueOf(pfModel.getLmtKey());
		}
		else
			return -1L;
				
	}
	
	

	/**
	 * Override properties of model defined abstract in base class.
	 * These properties definition helps in accessibility of model in base class. 
	 */

	@Override
	public long getSysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PortfolioLimitDetailModel objModel, int s) {
	}

	@Override
	public int getStatus(PortfolioLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(PortfolioLimitDetailModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(PortfolioLimitDetailModel objModel, int v) {
	}
	
	@Override
	public PortfolioLimitDetailModel getDetailObject()
	{
		return null;
	}
	
	@Override
	public Long getMasterLmtSysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getMasterLmtSysSeq();
	}

	@Override
	public Long getPrntDETSysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getPrntDETSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getLmtEntitySysSeq();
	}

	@Override
	public String getLmtKey(PortfolioLimitDetailModel objModel) {
		return objModel.getLmtKey();
	}
	
	@Override
	public String getLmtName(PortfolioLimitDetailModel objModel) {
		return objModel.getLmtName();
	}

	@Override
	public BigDecimal getCummAlloc(PortfolioLimitDetailModel objModel) {
		return objModel.getCummAlloc();
	}

	@Override
	public BigDecimal getCummAllocCV(PortfolioLimitDetailModel objModel) {
		return objModel.getCummAllocCV();
	}


	@Override
	public BigDecimal getNonCummAlloc(PortfolioLimitDetailModel objModel) {
		return objModel.getNonCummAlloc();
	}

	@Override
	public BigDecimal getNonCummAllocCV(PortfolioLimitDetailModel objModel) {
		return objModel.getNonCummAllocCV();
	}

	@Override
	public BigDecimal getMtgAmtCv(PortfolioLimitDetailModel objModel) {
		return objModel.getMtgAmtCv();
	}

	@Override
	public BigDecimal getUtlzAmtCV(PortfolioLimitDetailModel objModel) {
		return objModel.getUtlzAmtCV();
	}

	@Override
	public BigDecimal getBlkAmtCV(PortfolioLimitDetailModel objModel) {
		return objModel.getBlkAmtCV();
	}

	@Override
	public Long getHierarchy(PortfolioLimitDetailModel objModel) {
		return objModel.getHierarchy();
	}

	@Override
	public BigDecimal getSubmitAmtCV(PortfolioLimitDetailModel objModel) {
		return objModel.getSubmitAmtCV();
	}

	@Override
	public BigDecimal getTotalAlloc(PortfolioLimitDetailModel objModel) {
		return objModel.getTotalAlloc();
	}

	@Override
	public BigDecimal getTotalAllocCV(PortfolioLimitDetailModel objModel) {
		return objModel.getTotalAllocCV();
	}

	@Override
	public String getCode(PortfolioLimitDetailModel objModel) {
		return objModel.getCode();
	}

	@Override
	public String getCodeValue(PortfolioLimitDetailModel objModel) {
		return objModel.getCodeValue();
	}

	@Override
	public String getCodeValueDesc(PortfolioLimitDetailModel objModel) {
		return objModel.getCodeValueDesc();
	}
	
	@Override
	public String getCodeValueSysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getCodeValueSysSeq();
	}

	@Override
	public Integer getLmtState(PortfolioLimitDetailModel objModel) {
		return objModel.getLmtState();
	}

	
	@Override
	public String getTenorDate(PortfolioLimitDetailModel objModel) {
		return objModel.getTenorDate();
	}
	
	
	@Override
	public char getTenorCalender(PortfolioLimitDetailModel objModel) {
		return objModel.getTenorCalender();
	}

	@Override
	public int getTenorDigit(PortfolioLimitDetailModel objModel) {
		return objModel.getTenorDigit();
	}
	
	
	@Override
	public Long getLmtTypeSysSeq(PortfolioLimitDetailModel objModel) {
		return objModel.getLmtTypeSysSeq();
	}
	
	
	@Override
	public void setSysSeq(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setSysSeq(objVale);
	}
	
	@Override
	public void setMasterLmtSysSeq(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setMasterLmtSysSeq(objVale);
	}

	@Override
	public void setPrntDETSysSeq(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setPrntDETSysSeq(objVale);
	}

	@Override
	public void setLmtEntitySysSeq(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setLmtEntitySysSeq(objVale);
	}

	@Override
	public void setLmtKey(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setLmtKey(objVale);		
	}

	@Override
	public void setLmtName(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setLmtName(objVale);		
	}
	
	@Override
	public void setCummAlloc(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAlloc(objVale);
	}

	@Override
	public void setCummAllocCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setCummAllocCV(objVale);
	}

	@Override
	public void setNonCummAlloc(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAlloc(objVale);
	}

	@Override
	public void setNonCummAllocCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setNonCummAllocCV(objVale);
	}

	@Override
	public void setMtgAmtCv(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setMtgAmtCv(objVale);
	}

	@Override
	public void setUtlzAmtCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setUtlzAmtCV(objVale);
	}

	@Override
	public void setBlkAmtCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setBlkAmtCV(objVale);
	}

	@Override
	public void setHierarchy(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setHierarchy(objVale);
	}

	@Override
	public void setSubmitAmtCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setSubmitAmtCV(objVale);
	}

	@Override
	public void setTotalAlloc(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAlloc(objVale);
	}

	@Override
	public void setTotalAllocCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setTotalAllocCV(objVale);
	}

	@Override
	public void setCode(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setCode(objVale);
	}

	@Override
	public void setCodeValue(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setCodeValue(objVale);
	}

	@Override
	public void setCodeValueDesc(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueDesc(objVale);
	}
	
	@Override
	public void setCodeValueSysSeq(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setCodeValueSysSeq(objVale);
	}

	@Override
	public void setLmtState(PortfolioLimitDetailModel objModel,Integer objVale) {
		objModel.setLmtState(objVale);
	}

	@Override
	public void setTenorDate(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setTenorDate(objVale);
	}
	
	@Override
	public void setAvailableAmtCV(PortfolioLimitDetailModel objModel,BigDecimal objVale) {
		objModel.setAvailableAmtCV(objVale);
	}
	
	
	@Override
	public PortfolioLimitDetailModel Copy(PortfolioLimitDetailModel objModel) {
		return objModel.Copy(objModel);
	}
	
	@Override
	public String getHierarchyList(PortfolioLimitDetailModel objModel) {
		return objModel.getHierarchyList();
	}
	
	@Override
	public PortfolioLimitDetailModel clone(PortfolioLimitDetailModel objModel) {
		return objModel.clone();
	}
	
	@Override
	public void setHierarchyList(PortfolioLimitDetailModel objModel,String objVale) {
		objModel.setHierarchyList(objVale);
	}
	
	@Override
	public Long getAvailabilityCalcFormula(PortfolioLimitDetailModel objModel) {
		return   objModel.getSysLimittypeModel().getAvailabilityCalcFormula();
		
	}
	
	@Override
	public void setLmtTypeSysSeq(PortfolioLimitDetailModel objModel,Long objVale) {
		objModel.setLmtTypeSysSeq(objVale);
	}

//checking
	public Iterable<PortfolioLimitDetailModel> getPFLimitDetailByPFSysSeqAndLeSysSeq(long pfSysSeq,
			long legalEntitySysSeq) {
		// TODO Auto-generated method stub
//		return null;
		return portfolioLimitDetailRepository.findAllByPortfolioLimitModelSysSeqAndPortfolioLimitModelLeSysSeq(pfSysSeq,legalEntitySysSeq);
	}
	
}
