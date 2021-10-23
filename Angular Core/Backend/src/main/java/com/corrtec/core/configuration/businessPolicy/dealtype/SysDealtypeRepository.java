package com.corrtec.core.configuration.businessPolicy.dealtype;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysDealtypeRepository extends BaseRepository<SysDealtypeModel,Long>,CustomizedBaseRepository<SysDealtypeModel, Long>{

	List<SysDealtypeModel> findAll();
}




