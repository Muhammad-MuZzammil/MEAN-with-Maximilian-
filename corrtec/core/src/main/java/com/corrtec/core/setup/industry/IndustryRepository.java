
/**
 * 
 */
package com.corrtec.core.setup.industry;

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
public interface IndustryRepository
		extends BaseRepository<IndustryModel, Long>, CustomizedBaseRepository<IndustryModel, Long> {
	Page<IndustryModel> findAllByStatus(int status, Pageable pageable);

	Page<IndustryModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<IndustryModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
