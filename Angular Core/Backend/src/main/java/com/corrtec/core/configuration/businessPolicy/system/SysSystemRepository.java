package com.corrtec.core.configuration.businessPolicy.system;


import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysSystemRepository extends BaseRepository<SysSystemModel,Long>,CustomizedBaseRepository<SysSystemModel, Long>{

}




