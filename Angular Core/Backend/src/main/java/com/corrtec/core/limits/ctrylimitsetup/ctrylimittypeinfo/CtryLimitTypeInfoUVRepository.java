package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

@Repository
public interface CtryLimitTypeInfoUVRepository extends BaseRepository<CtryLimitTypeInfoUVModel,Long> {
	
	List<CtryLimitTypeInfoUVModel> findAllBySysSeq(Long pvlSysSeq);
	
	Page<CtryLimitTypeInfoUVModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq,Pageable pageable);
	
	
	List<CtryLimitTypeInfoUVModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq);
	
	//CBLimitTypeInfoUVModel save(CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	CtryLimitTypeInfoUVModel findBySysSeq(Long pvlSysSeq);
}
