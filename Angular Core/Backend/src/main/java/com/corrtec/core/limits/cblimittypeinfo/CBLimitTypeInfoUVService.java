package com.corrtec.core.limits.cblimittypeinfo;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.mapping.Array;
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
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
@Service
public class CBLimitTypeInfoUVService  extends BaseService<CBLimitTypeInfoUVModel> {
	
	
	CBLimitTypeInfoUVRepository cbLimitTypeInfoUVRepository;
	CBLimitTypeInfoRepository cbLimitTypeInfoRepository;
	CBLimitTypeInfoMapper cbLimitTypeInfoMapper;
	//CBLimitTypeInfoService cbLimitTypeInfoService;
	

	
	@Autowired
	public CBLimitTypeInfoUVService(CBLimitTypeInfoUVRepository cbLimitTypeInfoUVRepository,CBLimitTypeInfoRepository cbLimitTypeInfoRepository,
			CBLimitTypeInfoMapper cbLimitTypeInfoMapper
			//,CBLimitTypeInfoService cbLimitTypeInfoService
			){
		super(cbLimitTypeInfoUVRepository);

		//tableID = EnmSysTable.NONE;
		this.tableID = EnmSysTable.NONE;
		this.cbLimitTypeInfoUVRepository = cbLimitTypeInfoUVRepository;
		this.cbLimitTypeInfoRepository = cbLimitTypeInfoRepository;
		//this.cbLimitTypeInfoService = cbLimitTypeInfoService;
		this.cbLimitTypeInfoMapper = cbLimitTypeInfoMapper;
	}
	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public CBLimitTypeInfoModel verify(Long pvlSysSeq) {
//
//		CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel = (CBLimitTypeInfoUVModel) cbLimitTypeInfoUVRepository.findAllBySysSeq(pvlSysSeq);
//		cbLimitTypeInfoUVModel.setStatus(EnmSysStatus.Verified.getStatusId());
//		cbLimitTypeInfoUVRepository.save(cbLimitTypeInfoUVModel);
//		CBLimitTypeInfoModel cbLimitTypeInfoModel = cbLimitTypeInfoMapper.CBLimitTypeInfoUVModelToCBLimitTypeInfoModel(cbLimitTypeInfoUVModel);
//		return cbLimitTypeInfoRepository.save(cbLimitTypeInfoModel);
//	
//		
//		
//	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public List<CBLimitTypeInfoUVModel> revertChanges(Long pvlSysSeq) {
		
		List<CBLimitTypeInfoModel> cbLimitTypeInfoModel = (List<CBLimitTypeInfoModel>) cbLimitTypeInfoRepository.findAllBySysSeq(pvlSysSeq);
		List<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel = cbLimitTypeInfoMapper.CBLimitTypeInfoModelToCBLimitTypeInfoUVModels(cbLimitTypeInfoModel);
		return   (List<CBLimitTypeInfoUVModel>) cbLimitTypeInfoUVRepository.saveAll(cbLimitTypeInfoUVModel);
		
	}
	
	
	public CBLimitTypeInfoUVModel save(CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel)
	{
		CBLimitTypeInfoUVModel s = cbLimitTypeInfoUVRepository.save(cbLimitTypeInfoUVModel);
		return s;
		
	}
	
	
	public Iterable<CBLimitTypeInfoUVModel> saveAll(List<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel)
	{
		return  cbLimitTypeInfoUVRepository.saveAll(cbLimitTypeInfoUVModel);
		
	}
	
	
	public List<CBLimitTypeInfoUVModel> getDetailGrid(Long pvlMasterLmtSysSeq)
	{
		return cbLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
		
	}
	
	public Page<CBLimitTypeInfoUVModel> getLookup(Long pvlMasterLmtSysSeq,Pageable pageable)
	{
		return cbLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq,pageable);
		
	}
	
	
	public void delete(long pvlSysSeq)
	{
		

		CBLimitTypeInfoUVModel  cbLimitTypeInfoUVModel = null ;
		try {
		
			 cbLimitTypeInfoUVModel = getDetail(pvlSysSeq);
		}
		catch(Exception e)
		{
			
		}
		if (cbLimitTypeInfoUVModel == null)
		{
			return ;
		}
		else
		{

			super.delete(pvlSysSeq);
		}
		return ;		
	}
	
	public CBLimitTypeInfoUVModel verifyUV(Long pvlSysSeq) {
			CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel = getDetail(pvlSysSeq.longValue());
			cbLimitTypeInfoUVModel.setStatus(EnmSysStatus.Verified.getStatusIdInt());
			return save(cbLimitTypeInfoUVModel);
		
	}
	
	public List<CBLimitTypeInfoUVModel> verifyAllUV(Long pvsMasterLmtSysSeq) {
		List<CBLimitTypeInfoUVModel> lstCBLimitTypeInfoUVModel = cbLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq.longValue());
		
		lstCBLimitTypeInfoUVModel.forEach(t->{
			t.setStatus(EnmSysStatus.Verified.getStatusIdInt());
			t.setVersionNo(t.getVersionNo() + 1);
		});

		return (List<CBLimitTypeInfoUVModel>) saveAll(lstCBLimitTypeInfoUVModel);
	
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
	public long getSysSeq(CBLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		System.out.println("get sys seq from model " + objModel.getSysSeq().longValue() );
		return objModel.getSysSeq().longValue();
	}



	@Override
	public void setStatus(CBLimitTypeInfoUVModel objModel, int s) {
		 objModel.setStatus(s);
		
	}



	@Override
	public int getStatus(CBLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getStatus();
	}



	@Override
	public int getVersionNo(CBLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getVersionNo();
	}



	@Override
	public void setVersionNo(CBLimitTypeInfoUVModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}
	
	

}
