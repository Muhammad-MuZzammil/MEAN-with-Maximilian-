package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.corrtec.core.base.BaseRepository;

public interface PortfolioLimitDetailBaseRepository<T,ID extends Serializable>  extends BaseRepository<T,ID> { 
	
	Long deleteByMasterLmtSysSeq(Long masterLmtSysSeq);
	
	List<T> findAllByMasterLmtSysSeq(Long masterLmtSysSeq);
	
	
	Page<T> findAllByMasterLmtSysSeqAndLmtEntitySysSeqNot(long pvsMasterLmtSysSeq,Long pvlLmtEntitySysSeq,Pageable pageable);
	
	List<T> findAllByPrntDETSysSeqAndLmtEntitySysSeq(Long pvlPrntDETSysSeq,Long pvlLmtEntitySysSeq);
		
	//List<T> findAllByMasterLmtSysSeqNotEqualsInLmtState(Long masterLmtSysSeq,Integer LmtState);
	
	T findByMasterLmtSysSeqAndCodeValue(Long masterLmtSysSeq,String Code);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueStartsWithOrderByLmtKeyAsc(Long masterLmtSysSeq,String codeValue);
	
	List<T> findAllByMasterLmtSysSeqAndCodeValueDescStartsWithOrderByLmtKeyAsc(Long masterLmtSysSeq,String codeValueDesc);
	
	
}
