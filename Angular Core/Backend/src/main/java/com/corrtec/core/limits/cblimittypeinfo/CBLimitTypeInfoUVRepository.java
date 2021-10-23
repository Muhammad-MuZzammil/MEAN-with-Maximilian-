package com.corrtec.core.limits.cblimittypeinfo;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

@Repository
public interface CBLimitTypeInfoUVRepository extends BaseRepository<CBLimitTypeInfoUVModel,Long> {
	
	List<CBLimitTypeInfoUVModel> findAllBySysSeq(Long pvlSysSeq);
	
	Page<CBLimitTypeInfoUVModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq,Pageable pageable);
	
	
	List<CBLimitTypeInfoUVModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq);
	
	//CBLimitTypeInfoUVModel save(CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	CBLimitTypeInfoUVModel findBySysSeq(Long pvlSysSeq);
}
