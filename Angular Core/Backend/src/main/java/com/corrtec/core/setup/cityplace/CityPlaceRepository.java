/**
 * 
 */
package com.corrtec.core.setup.cityplace;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.region.RegionModel;

/**
 * @author SGD
 *
 */

@Repository
public interface CityPlaceRepository extends BaseRepository<CityPlaceModel, Long>, CustomizedBaseRepository<CityPlaceModel, Long>  {

	List<CityPlaceModel> findByCtrySysSeq(long ctrySysSeq);
	
	Page<CityPlaceModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CityPlaceModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CityPlaceModel> findAllByStatusNotIn(List<Integer> status,  Pageable pageable);
	Page<CityPlaceModel> findAllByStatusNotInAndCtrySysSeqEquals(List<Integer> status, Long ctrySysSeq, Pageable pageable);
}
