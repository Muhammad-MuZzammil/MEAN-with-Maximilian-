/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
/**
 * Repository for PortfolioLimitUVModel
 * @author Asad Sheikh
 *
 */

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;

@Repository
//public interface PortfolioLimitUVRepository extends PagingAndSortingRepository<PortfolioLimitUVModel, Long> , RuleEngineExecutorRepository {
public interface PortfolioLimitUVRepository extends BaseRepository<PortfolioLimitUVModel, Long>, CustomizedBaseRepository<PortfolioLimitUVModel, Long> , RuleEngineExecutorRepository{

	/**
	 * This method updates the Where Clause (SQL based) of a record in PortfolioModelUV model.
	 * It should be invoked after the Rule Engine stored procedure has successfully generated and returned
	 * the portfolio limit where clause.
	 * @param portfolioSysSeq The sequence of the portfolio row to be updated.
	 * @param whereClause The generated Where clause by the rule engine.
	 * @return Number of records / rows updated.
	 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel
	 */
	
	PortfolioLimitUVModel findBySysSeqAndLeSysSeq(Long sysSeq, Long leSysSeq);
	@Modifying
	@Query("UPDATE PortfolioLimitUVModel pfUV SET pfUV.whereClause =:whereClause "
			+ "WHERE pfUV.sysSeq = :portfolioSysSeq")
	public int updatePortfolioUVWhereClause(@Param("portfolioSysSeq") Long portfolioSysSeq,
			@Param("whereClause") String whereClause);
	
	@Query("SELECT pf.portfolioCode " 
			+ "FROM PortfolioLimitUVModel pf Where pf.sysSeq=:pfSysSeq" )
	public String getPfName(@Param("pfSysSeq") Long pfSysSeq);
	
	
	@Modifying
	@Query(" UPDATE PortfolioLimitUVModel pfl "
			+ "SET  pfl.ccyRate  =  :ccyRate "
			+ " WHERE pfl.ccySysSeq = :ccySysSeq")
	public int updatePortfolioLimitUvByCcyReval(Long ccySysSeq,@Param("ccyRate") BigDecimal ccyRate);
	
	

}
