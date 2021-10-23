package com.corrtec.core.configuration.businessPolicy.limitCategory;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysLimitCategoryRepository extends BaseRepository<SysLimitCategoryModel,Long>,CustomizedBaseRepository<SysLimitCategoryModel, Long>{
	List<SysLimitCategoryModel> findAll();
}
