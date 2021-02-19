package com.corrtec.core.security.policy;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author TAB
 *
 */

@Repository
public interface PolicyRepository extends BaseRepository<PolicyModel, Long>, CustomizedBaseRepository<PolicyModel, Long>  {

	Page<PolicyModel> findAllByStatus(int status, Pageable pageable);
	
	Page<PolicyModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<PolicyModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
		
}