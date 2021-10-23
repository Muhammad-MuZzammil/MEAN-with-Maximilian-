/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto;
import com.corrtec.corrrisk.partbought.PartBoughtModel;


/**
 * Repository for PortfolioLimitModel.
 * @author Asad Sheikh
 *
 */
@Repository
public interface PortfolioLimitRepository extends BaseRepository<PortfolioLimitModel, Long>, CustomizedBaseRepository<PortfolioLimitModel, Long> {//, RuleEngineExecutorRepository  {

	/////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////
	@Query("SELECT NEW com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitLookupDto( "
			+ "CPM.sysSeq, CPM.portfolioCode, CPM.portfolioName, "
			+ "STS.sysSeq, STS.statusDescr) "
			+ "FROM PortfolioLimitModel CPM  JOIN CPM.statusModel STS  "
			+ "WHERE STS.sysSeq IN (20,30) " )
	List<PortfolioLimitLookupDto> portfolioLimitLookup(Pageable pageable);
	/////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////	
		/* @Query("SELECT NEW com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitGridDto "
				+ "(pfl.sysSeq,	pfl.portfolioCode, pfl.portfolioName, 0d, 0d, 0d, 0d, 0d, 0d, 0d, st.sysSeq, st.statusDescr, 'LT' , 0d, "
				+ "0d,  0d , pfl.portfolioCode || ' - ' ||  pfl.portfolioName , 0 , 1) "
				+ " FROM PortfolioLimitUVModel pfl LEFT OUTER JOIN "
				+ " JOIN pfl.statusModel st")
		*/
	
		@Query(nativeQuery = true)
		public List<PortfolioLimitGridDto> getPortfolioLimitGrid();
		
		/**
		 * This method updates the Where Clause (SQL based) of a record in PortfolioLimitModel model.
		 * It should be invoked after the Rule Engine stored procedure has successfully generated and returned
		 * the portfolio limit where clause.
		 * @param portfolioSysSeq The sequence of the portfolio row to be updated.
		 * @param whereClause The generated Where clause by the rule engine.
		 * @return Number of records / rows updated.
		 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel
		 */
		
		@Modifying
		@Query("UPDATE PortfolioLimitModel pf SET pf.whereClause =:whereClause "
				+ "WHERE pf.sysSeq = :portfolioSysSeq")
		public int updatePortfolioWhereClause(@Param("portfolioSysSeq") Long portfolioSysSeq,
				@Param("whereClause") String whereClause);

		public List<PortfolioLimitModel> findAllBySysSeq(Long valueOf);
		
		
		@Modifying
		@Query(" UPDATE PortfolioLimitModel pfl "
				+ "SET  pfl.ccyRate  =  :ccyRate "
				+ " WHERE pfl.ccySysSeq = :ccySysSeq")
		public int updatePortfolioLimitByCcyReval(Long ccySysSeq,@Param("ccyRate") BigDecimal ccyRate);
		

}
