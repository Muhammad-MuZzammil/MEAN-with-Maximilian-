/**
 * 
 */
package com.corrtec.core.setup.counterpartytier;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author natesh kumar
 *
 */

@Repository
public interface CounterPartyTierRepository extends BaseRepository<CounterPartyTierModel, Long>, CustomizedBaseRepository<CounterPartyTierModel, Long>  {
Page<CounterPartyTierModel> findAllByStatus(int status, Pageable pageable);
	
	List<CounterPartyTierModel> findBycbModelSysSeq(long cbId);

	Page<CounterPartyTierModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CounterPartyTierModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
