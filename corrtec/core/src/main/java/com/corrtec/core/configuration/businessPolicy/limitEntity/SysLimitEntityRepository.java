package com.corrtec.core.configuration.businessPolicy.limitEntity;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;

@Repository
public interface SysLimitEntityRepository extends BaseRepository<SysLimitEntityModel,Long>,CustomizedBaseRepository<SysLimitEntityModel, Long>{
	
	SysLimitEntityModel findByLmtEntityCode(String pvsLmtEntityCode);
	List<SysLimitEntityModel> findAll();
}
