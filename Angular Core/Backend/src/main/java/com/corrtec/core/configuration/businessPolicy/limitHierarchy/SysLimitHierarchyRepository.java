package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysLimitHierarchyRepository extends BaseRepository<SysLimitHierarchyModel,Long>,CustomizedBaseRepository<SysLimitHierarchyModel, Long>{

	
	
	//List<SysLimitHierarchyModel> getDetailByLimitTypeSysSeq(Long pvsLmtTypeSysseq);
	List<SysLimitHierarchyModel> findAll();
	List<SysLimitHierarchyModel> findByLmtTypeSysSeqOrderByLmtHrchyOrderAsc(Long pvsLmtTypeSysseq);
}
