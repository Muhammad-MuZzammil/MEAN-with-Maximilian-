package com.corrtec.core.configuration.businessPolicy.actorlimittype;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysActorLimitTypeRepository
		extends BaseRepository<SysActorLimitTypeModel, Long>, CustomizedBaseRepository<SysActorLimitTypeModel, Long> {
	
		List<SysActorLimitTypeModel> findAll();
}
