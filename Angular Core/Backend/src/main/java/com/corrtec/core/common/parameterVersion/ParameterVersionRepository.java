package com.corrtec.core.common.parameterVersion;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParameterVersionRepository extends CrudRepository<ParameterVersionModel, Long>{
	ParameterVersionModel findBySysSeq(Long sysSeq);
}
