/**
 * 
 */
package com.corrtec.core.setup.counterpartytype;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author natesh kumar
 *
 */

@Repository
public interface CounterPartyTypeRepository extends BaseRepository<CounterPartyTypeModel, Long>, CustomizedBaseRepository<CounterPartyTypeModel, Long>  {
Page<CounterPartyTypeModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CounterPartyTypeModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CounterPartyTypeModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
