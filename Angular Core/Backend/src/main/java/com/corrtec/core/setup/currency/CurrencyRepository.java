/**
 * 
 */
package com.corrtec.core.setup.currency;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author TAB
 *
 */

@Repository
public interface CurrencyRepository extends BaseRepository<CurrencyModel, Long>, CustomizedBaseRepository<CurrencyModel, Long>  {
		
	List<CurrencyModel> findByCountriesSysSeq(long ctrySysSeq);
	
	Page<CurrencyModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CurrencyModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CurrencyModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	CurrencyModel findBySysSeq(long ctrySysSeq);
	
//	@Query("Select cm "
//			+ " From CurrencyModel cm "
//			+ " Where (ABS((cm.avgRate - (CASE WHEN cm.lastProcessedRate is null then 0.00 ELSE cm.lastProcessedRate END)/cm.avgRate) * 100) >= :ccyRateTolerance)")
	@Query("Select cm "
	+ " From CurrencyModel cm "
	+ " Where (ABS((cm.avgRate - (CASE WHEN cm.lastProcessedRate is null then cm.avgRate ELSE cm.lastProcessedRate END))) >= cast(:ccyRateTolerance as double))")
	public List<CurrencyModel> fetchCurrencyForProcess(BigDecimal  ccyRateTolerance);
	
	@Modifying
	@Query("UPDATE CurrencyModel trx "
			+ "SET trx.lastProcessedRate = :avgRate "
			+ "WHERE trx.sysSeq = :ccySysSeq")
	public int updateLstProcessRate(long ccySysSeq, BigDecimal avgRate);

	
}
