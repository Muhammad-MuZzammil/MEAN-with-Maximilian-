package com.corrtec.core.configuration.businessPolicy.routine;

import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;

@Service
public class SysRoutineService extends BaseService<SysRoutineModel> {

	SysRoutineRepository sysRoutineRepository;

	public SysRoutineService(SysRoutineRepository sysRoutineRepository) {
		super(sysRoutineRepository);
		tableID = EnmSysTable.NONE;
		this.sysRoutineRepository = sysRoutineRepository;

	}

	@Override
	public long getSysSeq(SysRoutineModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(SysRoutineModel objModel) {
		return -1;
	}

	@Override
	public void setVersionNo(SysRoutineModel objModel, int version) {
	}

	@Override
	public void setStatus(SysRoutineModel objModel, int status) {
	}

	@Override
	public int getStatus(SysRoutineModel objModel) {
		return -1;
	};
}
