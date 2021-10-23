package com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineModel;

@Service
public class WfLimitCheckRoutineService extends BaseService<WfLimitCheckRoutineModel> {

	
	WfLimitCheckRoutineRepository wfLimitCheckRoutineRepository;
	
	public WfLimitCheckRoutineService(WfLimitCheckRoutineRepository wfLimitCheckRoutineRepository) {
		super(wfLimitCheckRoutineRepository);
		tableID = EnmSysTable.NONE;
		this.wfLimitCheckRoutineRepository = wfLimitCheckRoutineRepository;
	
		
	}
	
	
	
	
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<WfLimitCheckRoutineModel> getLookupExclude(List<Integer> name, Pageable pageable) {

		return wfLimitCheckRoutineRepository.findAll(pageable);
	}



	@Override
	public long getSysSeq(WfLimitCheckRoutineModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public void setStatus(WfLimitCheckRoutineModel objModel, int s) {
		// TODO Auto-generated method stub
		
	}






	@Override
	public int getStatus(WfLimitCheckRoutineModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}






	@Override
	public int getVersionNo(WfLimitCheckRoutineModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}






	@Override
	public void setVersionNo(WfLimitCheckRoutineModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}



	

}
