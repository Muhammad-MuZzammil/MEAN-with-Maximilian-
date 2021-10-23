package com.corrtec.core.limits.base;


import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;

@Repository
public interface LimitDetailBaseRepository<T,ID extends Serializable>  extends BaseRepository<T,ID> { 
	
	Long deleteByMasterLmtSysSeq(Long masterLmtSysSeq);
	
	List<T> findAllByMasterLmtSysSeq(Long masterLmtSysSeq);
	
	
	Page<T> findAllByMasterLmtSysSeqAndLmtEntitySysSeqNot(long pvsMasterLmtSysSeq,Long pvlLmtEntitySysSeq,Pageable pageable);
	
	List<T> findAllByPrntDETSysSeqAndLmtEntitySysSeq(Long pvlPrntDETSysSeq,Long pvlLmtEntitySysSeq);
		
	//List<T> findAllByMasterLmtSysSeqNotEqualsInLmtState(Long masterLmtSysSeq,Integer LmtState);
	
	T findByMasterLmtSysSeqAndCodeValue(Long masterLmtSysSeq,String Code);
	
	List<T> findByMasterLmtSysSeqAndCodeValueSysSeq(Long masterLmtSysSeq,String CodeValueSysSeq);
	
	T findByMasterLmtSysSeqAndCodeValueDesc(Long masterLmtSysSeq,String CodeValueDesc);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueSysSeqStartsWith(Long masterLmtSysSeq,String codeValueSysSeq);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueStartsWithOrderByLmtKeyAsc(Long masterLmtSysSeq,String codeValue);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueDescStartsWithOrderByIsTempDescLmtKeyAsc(Long masterLmtSysSeq,String codeValueDesc);
	
	
}
