package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

@Repository
public interface ContingentConditionUVRepository extends BaseRepository<ContingentConditionUVModel,Long> {

	List<ContingentConditionUVModel> findAllByCondSetSysSeq(long condSetSysSeq);

}
