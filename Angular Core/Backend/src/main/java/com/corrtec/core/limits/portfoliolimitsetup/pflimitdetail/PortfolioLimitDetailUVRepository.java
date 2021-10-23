package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;
@Repository
public interface PortfolioLimitDetailUVRepository extends PortfolioLimitDetailBaseRepository<PortfolioLimitDetailUVModel,Long> {

	
	List<PortfolioLimitDetailUVModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	PortfolioLimitDetailUVModel findBySysSeq(Long sysSeq);
	
	Long deleteByMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	List<PortfolioLimitDetailUVModel> findAllByMasterLmtSysSeq(Long masterLmtSysSeq);
	
	
	
	@Modifying
	@Query(" UPDATE PortfolioLimitDetailUVModel pfld SET "
			+ " pfld.cummAllocCV  = pfld.cummAlloc / :ccyRate, "
			+ "  pfld.nonCummAllocCV = pfld.nonCummAllocCV / :ccyRate, "
			+ " pfld.totalAllocCV = pfld.totalAlloc / :ccyRate "
			//+ " WHERE pfld.portfolioLimitModel.ccySysSeq = :ccySysSeq ")
			+ " WHERE pfld.masterLmtSysSeq in (Select sysSeq FROM  pfld.portfolioLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updatePortfolioLimitDetailUvByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
}
