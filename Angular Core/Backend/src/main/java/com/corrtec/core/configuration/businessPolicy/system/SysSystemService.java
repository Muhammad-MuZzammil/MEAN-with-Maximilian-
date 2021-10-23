package com.corrtec.core.configuration.businessPolicy.system;

import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeRepository;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;


@Service
public class SysSystemService extends BaseService<SysSystemModel>{
	
	SysSystemRepository sysSystemRepository;
	
	public SysSystemService(SysSystemRepository sysSystemRepository) {
		super(sysSystemRepository);
		tableID = EnmSysTable.NONE; // Setting base class's TableID / ModuleID for audit logging
		this.sysSystemRepository = sysSystemRepository;
	
		
	}
	
	
	
	@Override
	public long getSysSeq(SysSystemModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysSystemModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysSystemModel objModel, int version) {}
	@Override
	public void setStatus(SysSystemModel objModel, int status) {}
	@Override
	public  int getStatus(SysSystemModel objModel)	{return -1;	};
}