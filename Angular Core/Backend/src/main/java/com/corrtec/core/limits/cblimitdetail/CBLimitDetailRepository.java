package com.corrtec.core.limits.cblimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.corrtec.core.limits.base.LimitDetailBaseRepository;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;

public interface CBLimitDetailRepository extends LimitDetailBaseRepository<CBLimitDetailModel,Long> { 
	
	List<CBLimitDetailModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	CBLimitDetailModel findBySysSeq(Long sysSeq);
	
	
	@Modifying
	@Query("DELETE FROM CBLimitDetailModel LD WHERE LD.masterLmtSysSeq = :MasterLmtSysSeq AND LD.lmtState = :LmtState ")
	void deleteMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	public List<CBLimitDetailModel> findAllByCbLimitModelCbSysSeqAndCbLimitModelLeSysSeq(long cbSysSeq, long leSysSeq);
	
	@Modifying
	@Query(" UPDATE CBLimitDetailModel cbld "
			+ " SET cbld.cummAllocCV  = cbld.cummAlloc / :ccyRate, "
			+ "  cbld.nonCummAllocCV = cbld.nonCummAllocCV / :ccyRate, "
			+ " cbld.totalAllocCV = cbld.totalAlloc / :ccyRate "
			//+ "  cbld.loanAmtCV =  ( cbld.loanAmtCV * cbld.cbLimitModel.ccyRate) / :ccyRate,"
			//+ " cbld.tempAllocCV = (cbld.tempAllocCV * cbld.cbLimitModel.ccyRate) / :ccyRate "
			+ " WHERE cbld.masterLmtSysSeq in (Select sysSeq FROM  cbld.cbLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updateCbLimitDetailByCcyReval(Long ccySysSeq, BigDecimal ccyRate);

}
