/**
 * 
 */
package com.corrtec.core.limits.cblimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
public interface CBLimitDetailUVRepository extends LimitDetailBaseRepository<CBLimitDetailUVModel,Long> {

	
	List<CBLimitDetailUVModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	CBLimitDetailUVModel findBySysSeq(Long sysSeq);
	
	@Modifying
	@Query("DELETE FROM CBLimitDetailUVModel LD WHERE LD.masterLmtSysSeq = :MasterLmtSysSeq AND LD.lmtState = :LmtState ")
	void deleteMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	
	
	@Modifying
	@Query("DELETE FROM CBLimitDetailUVModel LD WHERE LD.masterLmtSysSeq = :pvsMasterLmtSysSeq AND LD.sysSeq NOT IN (:lstSysSeq) ")
	void deleteUnVerfiedRecords(Long pvsMasterLmtSysSeq,List<Long> lstSysSeq);
	
	
	@Modifying
	@Query(" UPDATE CBLimitDetailUVModel cbld "
			+ " SET cbld.cummAllocCV  = cbld.cummAlloc / :ccyRate, "
			+ "  cbld.nonCummAllocCV = cbld.nonCummAlloc / :ccyRate, "
			+ " cbld.totalAllocCV = cbld.totalAlloc / :ccyRate "
			//+ "  cbld.loanAmtCV =  ( cbld.loanAmtCV * cbld.cbLimitModel.ccyRate) / :ccyRate,"
			//+ " cbld.tempAllocCV = (cbld.tempAllocCV * cbld.cbLimitModel.ccyRate) / :ccyRate "
			+ " WHERE cbld.masterLmtSysSeq in (Select sysSeq FROM  cbld.cbLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updateCbLimitDetailUvByCcyReval(Long ccySysSeq,@Param("ccyRate") BigDecimal ccyRate);
	
	
	
}
