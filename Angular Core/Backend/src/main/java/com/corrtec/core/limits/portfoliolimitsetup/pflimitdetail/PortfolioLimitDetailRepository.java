package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;

@Repository
public interface PortfolioLimitDetailRepository extends PortfolioLimitDetailBaseRepository<PortfolioLimitDetailModel,Long>{

	
	List<PortfolioLimitDetailModel> findAllByMasterLmtSysSeqAndCodeValueStartsWith(Long masterLmtSysSeq,String codeValue);
	
	PortfolioLimitDetailModel findBySysSeq(Long sysSeq);
	
	Long deleteByMasterLmtSysSeqAndLmtState(Long MasterLmtSysSeq,Integer LmtState);
	
	List<PortfolioLimitDetailModel> findAllByMasterLmtSysSeq(Long masterLmtSysSeq);
//checking
	//public List<PortfolioLimitDetailModel> findAllByPortfolioLimitModelportfolioSysSeqAndPortfolioLimitModelLeSysSeq(long cbSysSeq, long leSysSeq);
	
	public List<PortfolioLimitDetailModel> findAllByPortfolioLimitModelSysSeqAndPortfolioLimitModelLeSysSeq(long sysSeq, long leSysSeq);
	
	@Modifying
	@Query(" UPDATE PortfolioLimitDetailModel pfld SET "
			+ " pfld.cummAllocCV  = pfld.cummAlloc / :ccyRate, "
			+ "  pfld.nonCummAllocCV = pfld.nonCummAllocCV / :ccyRate, "
			+ " pfld.totalAllocCV = pfld.totalAlloc / :ccyRate "
			//+ " WHERE pfld.portfolioLimitModel.ccySysSeq = :ccySysSeq ")
			+ " WHERE pfld.masterLmtSysSeq in (Select sysSeq FROM  pfld.portfolioLimitModel Where ccySysSeq = :ccySysSeq) ")
	public int updatePortfolioLimitDetailByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
}
