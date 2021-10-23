package com.corrtec.core.configuration.businessPolicy.actortype;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysActortypeRepository extends BaseRepository<SysActortypeModel,Long>,CustomizedBaseRepository<SysActortypeModel, Long>{

	List<SysActortypeModel> findAll();
}




