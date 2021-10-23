package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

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

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoUVModel;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;


@Service
public class CtryLimitTypeInfoService extends BaseService<CtryLimitTypeInfoModel> {
	
	
	CtryLimitTypeInfoUVRepository ctryLimitTypeInfoUVRepository;
	CtryLimitTypeInfoRepository ctryLimitTypeInfoRepository;
	CtryLimitTypeInfoUVService ctryLimitTypeInfoUVService; 
	CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper; 
	SysLimittypeService sysLimittypeService;
	SysParamsService sysParamService;
	SysLimitHierarchyService sysLimitHierarchyService;
	
	@Autowired
	public CtryLimitTypeInfoService(CtryLimitTypeInfoUVRepository ctryLimitTypeInfoUVRepository,CtryLimitTypeInfoUVService ctryLimitTypeInfoUVService,CtryLimitTypeInfoRepository ctryLimitTypeInfoRepository,
			CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper,SysLimittypeService sysLimittypeService,SysParamsService sysParamService,
			SysLimitHierarchyService sysLimitHierarchyService){
		super(ctryLimitTypeInfoRepository);

		this.tableID = EnmSysTable.NONE;

		this.ctryLimitTypeInfoUVRepository = ctryLimitTypeInfoUVRepository;
		this.ctryLimitTypeInfoRepository = ctryLimitTypeInfoRepository;
		this.ctryLimitTypeInfoUVService = ctryLimitTypeInfoUVService;
		this.ctryLimitTypeInfoMapper = ctryLimitTypeInfoMapper;
		this.sysLimittypeService = sysLimittypeService;
		this.sysParamService = sysParamService;
		this.sysLimitHierarchyService =sysLimitHierarchyService;
	}
	
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CtryLimitTypeInfoModel verify(Long pvlSysSeq) {
//		CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel = ctryLimitTypeInfoUVService.getDetail(pvlSysSeq.longValue());
//		ctryLimitTypeInfoUVModel.setStatus(EnmSysStatus.Verified.getStatusId());
//		ctryLimitTypeInfoUVModel.setVersionNo(ctryLimitTypeInfoUVModel.getVersionNo() + 1);
//		ctryLimitTypeInfoUVService.save(ctryLimitTypeInfoUVModel);
//		CtryLimitTypeInfoModel ctryLimitTypeInfoModel = ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModel(ctryLimitTypeInfoUVModel);
//		return   ctryLimitTypeInfoRepository.save(ctryLimitTypeInfoModel);
	
		CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel = ctryLimitTypeInfoUVService.verifyUV(pvlSysSeq.longValue());
		CtryLimitTypeInfoModel ctryLimitTypeInfoModel = ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModel(ctryLimitTypeInfoUVModel);
		return   ctryLimitTypeInfoRepository.save(ctryLimitTypeInfoModel);
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public List<CtryLimitTypeInfoUVModel> revertChanges(Long pvlSysSeq) {
		
		List<CtryLimitTypeInfoModel> ctryLimitTypeInfoModel = (List<CtryLimitTypeInfoModel>) ctryLimitTypeInfoRepository.findAllBySysSeq(pvlSysSeq);
		List<CtryLimitTypeInfoUVModel> ctryLimitTypeInfoUVModel = ctryLimitTypeInfoMapper.CtryLimitTypeInfoModelToCtryLimitTypeInfoUVModels(ctryLimitTypeInfoModel);
		return (List<CtryLimitTypeInfoUVModel>) ctryLimitTypeInfoUVService.saveAll(ctryLimitTypeInfoUVModel);
		//return   (List<CtryLimitTypeInfoUVModel>) ctryLimitTypeInfoUVRepository.saveAll(ctryLimitTypeInfoUVModel);
		
	}
	
public List<CtryLimitTypeInfoModel> verifyAll(Long pvlmasterLmtSysSeq) {
		List<CtryLimitTypeInfoUVModel> lstCtryLimitTypeInfoUVModel = ctryLimitTypeInfoUVService.verifyAllUV(pvlmasterLmtSysSeq.longValue());
		List<CtryLimitTypeInfoModel> lstCtryLimitTypeInfoModel = ctryLimitTypeInfoMapper.CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModels(lstCtryLimitTypeInfoUVModel);
		return   (List<CtryLimitTypeInfoModel>) ctryLimitTypeInfoRepository.saveAll(lstCtryLimitTypeInfoModel);
	}
	
	
	public void autoCreateLimitTypeInfo(Long pvsMasterLmtSysSeq){

		List<SysLimittypeModel> sysLimittypeModel = sysLimittypeService.getMandataryLimitsByCatagory(EnumLimitCategory.CtryLimit.getEnumLimitCategory());
		List<SysLimitHierarchyModel> sysLimitHierarchyModel = (List<SysLimitHierarchyModel>) sysLimitHierarchyService.getAll();
		
		CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel = new CtryLimitTypeInfoUVModel();
		List<CtryLimitTypeInfoUVModel> ctryLimitTypeInfoUVModelList = new ArrayList<CtryLimitTypeInfoUVModel>(); 
		
		SysParamsModel sysParams =  sysParamService.getDetail(1);
		ctryLimitTypeInfoUVModel.setMasterLmtSysSeq(pvsMasterLmtSysSeq);
		ctryLimitTypeInfoUVModel.setCcySysSeq(sysParams.getSbc());
		ctryLimitTypeInfoUVModel.setIsLmtShared((byte)0);
		ctryLimitTypeInfoUVModel.setLmtKey("1");
		// TODO : to be filled by sysLimitTypeHierarchy
		//ctryLimitTypeInfoUVModel.setHierarchy(Long.valueOf("1"));
		ctryLimitTypeInfoUVModel.setCode("LT,TN");
		//ctryLimitTypeInfoUVModel.setLmtEntitySysSeq(Long.valueOf("1"));
		ctryLimitTypeInfoUVModel.setStatus(EnmSysStatus.Entered.getStatusIdInt());
		ctryLimitTypeInfoUVModel.setShareLmtOptions((byte)0); 

		//System.out.println("limit type records =" + sysLimittypeModel.size());
		sysLimittypeModel.forEach(t->{
			List<SysLimitHierarchyModel> sysLmtHiraryFiltered = sysLimitHierarchyModel.stream()
					.filter(h-> h.getLmtTypeSysSeq() == t.getSysSeq() )
					.collect(Collectors.toList());
			
			ctryLimitTypeInfoUVModel.setHierarchy(Long.valueOf(sysLmtHiraryFiltered.get(0).getSysSeq()));
			ctryLimitTypeInfoUVModel.setHierarchyList(String.valueOf(sysLmtHiraryFiltered.get(0).getSysSeq()) +"," + String.valueOf(sysLmtHiraryFiltered.get(1).getSysSeq()));
			ctryLimitTypeInfoUVModel.setLmtEntitySysSeq(Long.valueOf(sysLmtHiraryFiltered.get(0).getLmtEntitySysSeq()));
			ctryLimitTypeInfoUVModel.setLmtTypeSysSeq(t.getSysSeq());
			ctryLimitTypeInfoUVModel.setCodeValue(t.getLmtTypeCode());
			ctryLimitTypeInfoUVModel.setCodeValueDesc(t.getLmtTypeName());
			ctryLimitTypeInfoUVModel.setCodeValueSysSeq(String.valueOf(t.getSysSeq()) +"," + String.valueOf(sysParams.getMaxTenor()) );
			//ctryLimitTypeInfoUVModel.setHierarchyList("1,100");
			ctryLimitTypeInfoUVModelList.add(ctryLimitTypeInfoUVModel.copy(ctryLimitTypeInfoUVModel));
			sysLmtHiraryFiltered= null;
		});
		//System.out.println("number of records =" + ctryLimitTypeInfoUVModelList.size());
		//ctryLimitTypeInfoUVModelList.forEach(t->{
			//System.out.println(t.getCodeValueDesc());
			
	//	});
		ctryLimitTypeInfoUVService.saveAll(ctryLimitTypeInfoUVModelList);
		this.verifyAll(pvsMasterLmtSysSeq);
	}

	
	
	
	
	public List<CtryLimitTypeInfoModel> getDetailGrid(Long pvlMasterLmtSysSeq)
	{
		return ctryLimitTypeInfoRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
		
	}
	
	
	public Page<CtryLimitTypeInfoModel> getLookup(Long pvlMasterLmtSysSeq,Pageable pageable)
	{
		return ctryLimitTypeInfoRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq,pageable);
		
	}
	
	
	public void delete(long pvlSysSeq)
	
	{
		CtryLimitTypeInfoModel  ctryLimitTypeInfoModel = null ;
		
		try {
			ctryLimitTypeInfoModel = getDetail(pvlSysSeq);
		}
		catch(Exception e)
		{
			
		}
		
		if (ctryLimitTypeInfoModel == null)
		{
				return ;
		}
		else
		{
			super.delete(pvlSysSeq);
		}
		return ;		
	}
	
	
	
//	public CBLimitTypeInfoUVModel add( CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel)
//	{
//		return cbLimitTypeInfoUVRepository.save(cbLimitTypeInfoUVModel);
//		
//	}
	
	
//	public CBLimitTypeInfoUVModel getDetail( Long pvlCbLmtSysSeq)
//	{
//		return cbLimitTypeInfoUVRepository.findBySysSeq(pvlCbLmtSysSeq);
//		
//	}
//	


//	@Override
//	public long getSysSeq(CBLimitTypeInfoModel objModel) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//
//
//	@Override
//	public void setStatus(CBLimitTypeInfoModel objModel, int s) {
//		// TODO Auto-generated method stub
//		
//	}
//
//
//	@Override
//	public int getStatus(CBLimitTypeInfoModel objModel) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//
//
//	@Override
//	public int getVersionNo(CBLimitTypeInfoModel objModel) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//
//
//	@Override
//	public void setVersionNo(CBLimitTypeInfoModel objModel, int v) {
//		// TODO Auto-generated method stub
//		
//	}



	@Override
	public long getSysSeq(CtryLimitTypeInfoModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getSysSeq().longValue();
	}



	@Override
	public void setStatus(CtryLimitTypeInfoModel objModel, int s) {
		 objModel.setStatus(s);
		
	}



	@Override
	public int getStatus(CtryLimitTypeInfoModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getStatus();
	}



	@Override
	public int getVersionNo(CtryLimitTypeInfoModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getVersionNo();
	}



	@Override
	public void setVersionNo(CtryLimitTypeInfoModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}

}
