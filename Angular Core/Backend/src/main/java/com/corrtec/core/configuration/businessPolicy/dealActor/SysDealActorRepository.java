package com.corrtec.core.configuration.businessPolicy.dealActor;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysDealActorRepository extends BaseRepository<SysDealActorModel,Long>,CustomizedBaseRepository<SysDealActorModel, Long>{

	List<SysDealActorModel> findAll();
}




