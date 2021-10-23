package com.corrtec.core.limits.cblimittypeinfo;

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
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;


@Service
public class CBLimitTypeInfoService extends BaseService<CBLimitTypeInfoModel> {
	
	@Autowired
	CBLimitTypeInfoUVRepository cbLimitTypeInfoUVRepository;
	CBLimitTypeInfoRepository cbLimitTypeInfoRepository;
	CBLimitTypeInfoUVService cbLimitTypeInfoUVService; 
	CBLimitTypeInfoMapper cbLimitTypeInfoMapper; 
	SysLimittypeService sysLimittypeService;
	SysParamsService sysParamService;
	SysLimitHierarchyService sysLimitHierarchyService;
	
	public CBLimitTypeInfoService(CBLimitTypeInfoUVRepository cbLimitTypeInfoUVRepository,CBLimitTypeInfoUVService cbLimitTypeInfoUVService,CBLimitTypeInfoRepository cbLimitTypeInfoRepository,
			CBLimitTypeInfoMapper cbLimitTypeInfoMapper,SysLimittypeService sysLimittypeService,
			SysParamsService sysParamService,SysLimitHierarchyService sysLimitHierarchyService){
		super(cbLimitTypeInfoRepository);

		this.tableID = EnmSysTable.NONE;

		this.cbLimitTypeInfoUVRepository = cbLimitTypeInfoUVRepository;
		this.cbLimitTypeInfoRepository = cbLimitTypeInfoRepository;
		this.cbLimitTypeInfoUVService = cbLimitTypeInfoUVService;
		this.cbLimitTypeInfoMapper = cbLimitTypeInfoMapper;
		this.sysLimittypeService = sysLimittypeService;
		this.sysParamService = sysParamService;
		this.sysLimitHierarchyService =sysLimitHierarchyService;
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitTypeInfoModel verify(Long pvlSysSeq) {

		CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel = cbLimitTypeInfoUVService.verifyUV(pvlSysSeq.longValue());
		CBLimitTypeInfoModel cbLimitTypeInfoModel = cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoModel(cbLimitTypeInfoUVModel);
		return   cbLimitTypeInfoRepository.save(cbLimitTypeInfoModel);
	}
	
	public List<CBLimitTypeInfoModel> verifyAll(Long pvlmasterLmtSysSeq) {
		
		List<CBLimitTypeInfoUVModel> lstCBLimitTypeInfoUVModel = cbLimitTypeInfoUVService.verifyAllUV(pvlmasterLmtSysSeq.longValue());
		List<CBLimitTypeInfoModel> lstCBLimitTypeInfoModel = cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoModels(lstCBLimitTypeInfoUVModel);
		return   (List<CBLimitTypeInfoModel>) cbLimitTypeInfoRepository.saveAll(lstCBLimitTypeInfoModel);
	}
	
	public void autoCreateLimitTypeInfo(Long pvsMasterLmtSysSeq){

		List<SysLimittypeModel> sysLimittypeModel = sysLimittypeService.getMandataryLimitsByCatagory(EnumLimitCategory.CustLimit.getEnumLimitCategory());
		List<SysLimitHierarchyModel> sysLimitHierarchyModel = (List<SysLimitHierarchyModel>) sysLimitHierarchyService.getAll();
		
		CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel = new CBLimitTypeInfoUVModel();
		List<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModelList = new ArrayList<CBLimitTypeInfoUVModel>(); 
		
		SysParamsModel sysParams =  sysParamService.getDetail(1);
		cbLimitTypeInfoUVModel.setMasterLmtSysSeq(pvsMasterLmtSysSeq);
		cbLimitTypeInfoUVModel.setCcySysSeq(sysParams.getSbc());
		cbLimitTypeInfoUVModel.setIsLmtShared((byte)0);
		cbLimitTypeInfoUVModel.setLmtKey("1");
		cbLimitTypeInfoUVModel.setCode("LT,TN");
		cbLimitTypeInfoUVModel.setStatus(EnmSysStatus.Entered.getStatusIdInt());
		cbLimitTypeInfoUVModel.setShareLmtOptions((byte)0);
		sysLimittypeModel.forEach(t->{
			List<SysLimitHierarchyModel> sysLmtHiraryFiltered = sysLimitHierarchyModel.stream()
					.filter(h-> h.getLmtTypeSysSeq() == t.getSysSeq() )
					.collect(Collectors.toList());
			cbLimitTypeInfoUVModel.setHierarchy(Long.valueOf(sysLmtHiraryFiltered.get(0).getSysSeq()));
			cbLimitTypeInfoUVModel.setHierarchyList(String.valueOf(sysLmtHiraryFiltered.get(0).getSysSeq()) +"," + String.valueOf(sysLmtHiraryFiltered.get(1).getSysSeq()));
			cbLimitTypeInfoUVModel.setLmtEntitySysSeq(Long.valueOf(sysLmtHiraryFiltered.get(0).getLmtEntitySysSeq()));
			cbLimitTypeInfoUVModel.setLmtTypeSysSeq(t.getSysSeq());
			cbLimitTypeInfoUVModel.setCodeValue(t.getLmtTypeCode());
			cbLimitTypeInfoUVModel.setCodeValueDesc(t.getLmtTypeName());
			cbLimitTypeInfoUVModel.setCodeValueSysSeq(String.valueOf(t.getSysSeq()) /* +"," + String.valueOf(sysParams.getMaxTenor())*/ );
			cbLimitTypeInfoUVModelList.add(cbLimitTypeInfoUVModel.copy(cbLimitTypeInfoUVModel));
			sysLmtHiraryFiltered= null;
			});

		cbLimitTypeInfoUVService.saveAll(cbLimitTypeInfoUVModelList);
		this.verifyAll(pvsMasterLmtSysSeq);
		sysLimittypeModel = null;
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public List<CBLimitTypeInfoUVModel> revertChanges(Long pvlSysSeq) {
		
		List<CBLimitTypeInfoModel> cbLimitTypeInfoModel = (List<CBLimitTypeInfoModel>) cbLimitTypeInfoRepository.findAllBySysSeq(pvlSysSeq);
		List<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel = cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoUVModels(cbLimitTypeInfoModel);
		return (List<CBLimitTypeInfoUVModel>) cbLimitTypeInfoUVService.saveAll(cbLimitTypeInfoUVModel);
	}
	
	
	public List<CBLimitTypeInfoModel> getDetailGrid(Long pvlMasterLmtSysSeq)
	{
		return cbLimitTypeInfoRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
	}
	
	public Page<CBLimitTypeInfoModel> getLookup(Long pvlMasterLmtSysSeq,Pageable pageable)
	{
		return cbLimitTypeInfoRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq,pageable);
	}

	public void delete(long pvlSysSeq)
	{
		CBLimitTypeInfoModel  cbLimitTypeInfoModel = null ;
		
		try {
			cbLimitTypeInfoModel = getDetail(pvlSysSeq);
		}
		catch(Exception e)
		{
			
		}
		
		if (cbLimitTypeInfoModel == null)
		{
				return ;
		}
		else
		{
			super.delete(pvlSysSeq);
		}
		return ;		
	}

	@Override
	public long getSysSeq(CBLimitTypeInfoModel objModel) {
		return objModel.getSysSeq().longValue();
	}

	@Override
	public void setStatus(CBLimitTypeInfoModel objModel, int s) {
		 objModel.setStatus(s);
	}

	@Override
	public int getStatus(CBLimitTypeInfoModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CBLimitTypeInfoModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CBLimitTypeInfoModel objModel, int v) {

	}

}
