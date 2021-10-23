package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.base.LimitDetailBaseRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;

public interface CtryLimitDetailRepository extends LimitDetailBaseRepository<CtryLimitDetailModel,Long> { 
	
	//Long deleteBySysSeqUV(Long sysSeqUV);
	
	//List<CBLimitDetailModel> findAllBySysSeqUV(Long sysSeqUV);
	
	List<CtryLimitDetailModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	CtryLimitDetailModel findBySysSeq(Long sysSeq);
	
	//Long deleteByMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	@Modifying
	@Query("DELETE FROM CtryLimitDetailModel LD WHERE LD.masterLmtSysSeq = :pvsMasterLmtSysSeq AND LD.lmtState = :LmtState ")
	void deleteMasterLmtSysSeqAndLmtState(Long pvsMasterLmtSysSeq,Integer LmtState);
	
	
	
	public List<CtryLimitDetailModel> findAllByCtryLimitModelCtrySysSeqAndCtryLimitModelLeSysSeq(long ctrySysSeq, long leSysSeq);
	
	@Modifying
	@Query(" UPDATE CtryLimitDetailModel ctryld SET "
			+ " ctryld.cummAllocCV  = ctryld.cummAlloc / :ccyRate, "
			+ "  ctryld.nonCummAllocCV = ctryld.nonCummAllocCV / :ccyRate, "
			+ " ctryld.totalAllocCV = ctryld.totalAlloc / :ccyRate "
			//+ "  ctryld.loanAmtCV =  ( ctryld.loanAmtCV * ctryld.ctryLimitModel.ccyRate) / :ccyRate,"
			//+ " ctryld.tempAllocCV = (ctryld.tempAllocCV * ctryld.ctryLimitModel.ccyRate) / :ccyRate "
			//+ " WHERE ctryld.ctryLimitModel.ccySysSeq = :ccySysSeq ")
			+ " WHERE ctryld.masterLmtSysSeq in (Select sysSeq FROM  ctryld.ctryLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updateCtryLimitDetailByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	
}
