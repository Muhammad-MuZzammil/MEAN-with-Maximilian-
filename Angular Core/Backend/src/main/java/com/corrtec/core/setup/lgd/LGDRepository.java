/**
 * 
 */
package com.corrtec.core.setup.lgd;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author asad
 *
 */

@Repository
public interface LGDRepository extends BaseRepository<LGDModel, Long>, CustomizedBaseRepository<LGDModel, Long>  {

	Page<LGDModel> findAllByStatus(int status, Pageable pageable);
	
	Page<LGDModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<LGDModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
}