/**
 * 
 */
package com.corrtec.core.setup.sector;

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
public interface SectorRepository
		extends BaseRepository<SectorModel, Long>, CustomizedBaseRepository<SectorModel, Long> {
	Page<SectorModel> findAllByStatus(int status, Pageable pageable);

	Page<SectorModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<SectorModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
