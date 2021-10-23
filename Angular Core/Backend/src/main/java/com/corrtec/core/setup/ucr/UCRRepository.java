/**
 * 
 */
package com.corrtec.core.setup.ucr;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author shahid Siddique
 *
 */

@Repository
public interface UCRRepository extends BaseRepository<UCRModel, Long>, CustomizedBaseRepository<UCRModel, Long>  {
	Page<UCRModel> findAllByStatus(int status, Pageable pageable);
	
	Page<UCRModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	Iterable<UCRModel> findAllBySysSeqIn(List<Long> ucrs);
//	Page<UCRModel> findbyrrtSysSeq(List<Integer> status, Pageable pageable);
	
	Page<UCRModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);

//	List<UCRModel> findAllBySysSeqIn(long i);

//	Iterable<UCRModel> findAllByrrtSysSeq(long id);
}
