package com.corrtec.core.limits.cblimittypeinfo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.distribution.DistributionGridDto;


@Repository
public interface CBLimitTypeInfoRepository extends BaseRepository<CBLimitTypeInfoModel,Long>, CustomizedBaseRepository<CBLimitTypeInfoModel,Long>  {
	
	

	List<CBLimitTypeInfoModel> findAllBySysSeq(Long pvlSysSeq);
	
	Page<CBLimitTypeInfoModel> findAllByMasterLmtSysSeq(Long pvlMasterSysSeq,Pageable pageable);
	
	List<CBLimitTypeInfoModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq);
	
}
