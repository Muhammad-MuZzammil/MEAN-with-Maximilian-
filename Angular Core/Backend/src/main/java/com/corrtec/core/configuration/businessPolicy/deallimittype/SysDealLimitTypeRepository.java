package com.corrtec.core.configuration.businessPolicy.deallimittype;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;

@Repository
public interface SysDealLimitTypeRepository extends BaseRepository<SysDealLimitTypeModel,Long>,CustomizedBaseRepository<SysDealLimitTypeModel, Long>{
	
	List<SysDealLimitTypeModel> findAll();
}
