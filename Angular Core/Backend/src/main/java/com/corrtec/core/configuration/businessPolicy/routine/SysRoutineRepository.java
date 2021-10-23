package com.corrtec.core.configuration.businessPolicy.routine;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;

@Repository
public interface SysRoutineRepository extends BaseRepository<SysRoutineModel,Long>,CustomizedBaseRepository<SysRoutineModel, Long>{
	
	//SysRoutineModel findByLmtEntityCode(String pvsLmtEntityCode);
}
