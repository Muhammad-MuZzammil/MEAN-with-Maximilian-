/**
 * 
 */
package com.corrtec.core.setup.collateral;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author SGD
 *
 */

@Repository
public interface CollateralRepository extends BaseRepository<CollateralModel, Long>, CustomizedBaseRepository<CollateralModel, Long>  {

	Page<CollateralModel> findAllByStatusIn(List<Integer> lookupstatuses, Pageable pageable);
	Page<CollateralModel> findAllByStatusNotIn(List<Integer> lookupstatuses, Pageable pageable);

}
