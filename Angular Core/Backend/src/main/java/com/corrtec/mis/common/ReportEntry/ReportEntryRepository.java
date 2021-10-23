package com.corrtec.mis.common.ReportEntry;

import java.util.List;
 
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


import io.lettuce.core.dynamic.annotation.Param;

@Repository
public interface ReportEntryRepository extends CrudRepository<ReportEntryModel, Long>{

	List<ReportEntryModel> findAllByUserSysSeq(Long userSysSeq);
	 
	List<ReportEntryModel> findAllByUserSysSeqAndRptSysSeq(@Param("userSysSeq") Long userSysSeq, @Param("rptSysSeq") Long rptSysSeq);

	ReportEntryModel findBySysSeq(Long sysSeq);

	ReportEntryModel deleteBySysSeq(long Id);
	
	boolean existsBySysSeq(long Id);
	
}