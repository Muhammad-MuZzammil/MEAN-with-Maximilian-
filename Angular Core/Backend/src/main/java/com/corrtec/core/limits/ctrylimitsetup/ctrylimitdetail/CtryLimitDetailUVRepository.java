/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.limits.base.LimitDetailBaseRepository;

/**
 * @author SHAHID ALI
 *
 */
@Repository
public interface CtryLimitDetailUVRepository extends LimitDetailBaseRepository<CtryLimitDetailUVModel,Long> {

	
	List<CtryLimitDetailUVModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	CtryLimitDetailUVModel findBySysSeq(Long sysSeq);
	
	//Long deleteByMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	
	@Modifying
	@Query("DELETE FROM CtryLimitDetailUVModel LD WHERE LD.masterLmtSysSeq = :pvsMasterLmtSysSeq AND LD.lmtState = :LmtState ")
	void deleteMasterLmtSysSeqAndLmtState(Long pvsMasterLmtSysSeq,Integer LmtState);
	
	
	@Modifying
	@Query("DELETE FROM CtryLimitDetailUVModel LD WHERE LD.masterLmtSysSeq = :pvsMasterLmtSysSeq AND LD.sysSeq NOT IN (:lstSysSeq) ")
	void deleteUnVerfiedRecords(Long pvsMasterLmtSysSeq,List<Long> lstSysSeq);
//	void deleteByMasterLmtSysSeqAndSysSeqNotIn(Long pvsMasterLmtSysSeq,List<Long> lstSysSeq);
	
	@Modifying
	@Query(" UPDATE CtryLimitDetailUVModel ctryld SET "
			+ " ctryld.cummAllocCV  = ctryld.cummAlloc / :ccyRate, "
			+ "  ctryld.nonCummAllocCV = ctryld.nonCummAllocCV / :ccyRate, "
			+ " ctryld.totalAllocCV = ctryld.totalAlloc / :ccyRate "
			//+ "  ctryld.loanAmtCV =  ( ctryld.loanAmtCV * ctryld.ctryLimitModel.ccyRate) / :ccyRate,"
			//+ " ctryld.tempAllocCV = (ctryld.tempAllocCV * ctryld.ctryLimitModel.ccyRate) / :ccyRate "
			//+ " WHERE ctryld.ctryLimitModel.ccySysSeq = :ccySysSeq ")
			+ " WHERE ctryld.masterLmtSysSeq in (Select sysSeq FROM  ctryld.ctryLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updateCtryLimitDetailUvByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
}
