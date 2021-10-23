package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface CtryLimitTypeInfoRepository extends BaseRepository<CtryLimitTypeInfoModel,Long>, CustomizedBaseRepository<CtryLimitTypeInfoModel,Long>  {
	List<CtryLimitTypeInfoModel> findAllBySysSeq(Long pvlSysSeq);
	
	Page<CtryLimitTypeInfoModel> findAllByMasterLmtSysSeq(Long pvlMasterSysSeq,Pageable pageable);
	
	List<CtryLimitTypeInfoModel> findAllByMasterLmtSysSeq(Long pvlMasterLmtSysSeq);
	
	//CBLimitTypeInfoUVModel save(CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	CtryLimitTypeInfoUVModel findBySysSeq(Long pvlSysSeq);
	
}
