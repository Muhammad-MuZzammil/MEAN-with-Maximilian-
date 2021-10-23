package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

import java.util.List;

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
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoUVModel;
@Service
public class CtryLimitTypeInfoUVService  extends BaseService<CtryLimitTypeInfoUVModel> {
	
	@Autowired
	CtryLimitTypeInfoUVRepository ctryLimitTypeInfoUVRepository;
	CtryLimitTypeInfoRepository ctryLimitTypeInfoRepository;
	CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper; 
	
	public CtryLimitTypeInfoUVService(CtryLimitTypeInfoUVRepository ctryLimitTypeInfoUVRepository,CtryLimitTypeInfoRepository ctryLimitTypeInfoRepository,
			CtryLimitTypeInfoMapper ctryLimitTypeInfoMapper){
		super(ctryLimitTypeInfoUVRepository);

		//tableID = EnmSysTable.NONE;
		this.tableID = EnmSysTable.NONE;
		this.ctryLimitTypeInfoUVRepository = ctryLimitTypeInfoUVRepository;
		this.ctryLimitTypeInfoRepository = ctryLimitTypeInfoRepository;
		this.ctryLimitTypeInfoMapper = ctryLimitTypeInfoMapper;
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
	public List<CtryLimitTypeInfoUVModel> revertChanges(Long pvlSysSeq) {
		
		List<CtryLimitTypeInfoModel> ctryLimitTypeInfoModel = (List<CtryLimitTypeInfoModel>) ctryLimitTypeInfoRepository.findAllBySysSeq(pvlSysSeq);
		List<CtryLimitTypeInfoUVModel> ctryLimitTypeInfoUVModel = ctryLimitTypeInfoMapper.CtryLimitTypeInfoModelToCtryLimitTypeInfoUVModels(ctryLimitTypeInfoModel);
		return   (List<CtryLimitTypeInfoUVModel>) ctryLimitTypeInfoUVRepository.saveAll(ctryLimitTypeInfoUVModel);
		
	}
	
	
	public CtryLimitTypeInfoUVModel save(CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel)
	{
		return ctryLimitTypeInfoUVRepository.save(ctryLimitTypeInfoUVModel);
		
	}
	
	public Iterable<CtryLimitTypeInfoUVModel> saveAll(List<CtryLimitTypeInfoUVModel> CtryLimitTypeInfoUVModel)
	{
		return  ctryLimitTypeInfoUVRepository.saveAll(CtryLimitTypeInfoUVModel);
		
	}
	
	public void delete(long pvlSysSeq)
	{
		

		CtryLimitTypeInfoUVModel  ctryLimitTypeInfoUVModel = null ;
		try {
		
			 ctryLimitTypeInfoUVModel = getDetail(pvlSysSeq);
		}
		catch(Exception e)
		{
			
		}
		if (ctryLimitTypeInfoUVModel == null)
		{
			return ;
		}
		else
		{

			super.delete(pvlSysSeq);
		}
		return ;		
	}
	
	
	public CtryLimitTypeInfoUVModel verifyUV(Long pvlSysSeq) {
		CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel = getDetail(pvlSysSeq.longValue());
		ctryLimitTypeInfoUVModel.setStatus(EnmSysStatus.Verified.getStatusIdInt());
		ctryLimitTypeInfoUVModel.setVersionNo(ctryLimitTypeInfoUVModel.getVersionNo() + 1);
		return save(ctryLimitTypeInfoUVModel);
	}
	
	public List<CtryLimitTypeInfoUVModel> verifyAllUV(Long pvsMasterLmtSysSeq) {
		List<CtryLimitTypeInfoUVModel> lstCtryLimitTypeInfoUVModel = ctryLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq.longValue());
		
		lstCtryLimitTypeInfoUVModel.forEach(t->{
			t.setStatus(EnmSysStatus.Verified.getStatusIdInt());
			t.setVersionNo(t.getVersionNo() + 1);
		});

		return (List<CtryLimitTypeInfoUVModel>) saveAll(lstCtryLimitTypeInfoUVModel);
	
	}	

	
	
	public List<CtryLimitTypeInfoUVModel> getDetailGrid(Long pvlMasterLmtSysSeq)
	{
		return ctryLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq);
		
	}
	
	public Page<CtryLimitTypeInfoUVModel> getLookup(Long pvlMasterLmtSysSeq,Pageable pageable)
	{
		return ctryLimitTypeInfoUVRepository.findAllByMasterLmtSysSeq(pvlMasterLmtSysSeq,pageable);
		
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
	public long getSysSeq(CtryLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		System.out.println("get sys seq from model " + objModel.getSysSeq().longValue() );
		return objModel.getSysSeq().longValue();
	}



	@Override
	public void setStatus(CtryLimitTypeInfoUVModel objModel, int s) {
		 objModel.setStatus(s);
		
	}



	@Override
	public int getStatus(CtryLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getStatus();
	}



	@Override
	public int getVersionNo(CtryLimitTypeInfoUVModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getVersionNo();
	}



	@Override
	public void setVersionNo(CtryLimitTypeInfoUVModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}
	
	

}
