/**
 * 
 */
package com.corrtec.core.setup.region;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author SGD
 *
 */

@Repository
public interface RegionRepository extends BaseRepository<RegionModel, Long>, CustomizedBaseRepository<RegionModel, Long>  {

	List<RegionModel> findByCountriesSysSeq(long ctrySysSeq);
	
	Page<RegionModel> findAllByStatus(int status, Pageable pageable);
	
	Page<RegionModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<RegionModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
