/**
 * 
 */
package com.corrtec.core.setup.customergroup;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author ZAC
 *
 */

@Repository
public interface CustomerGroupRepository extends BaseRepository<CustomerGroupModel, Long>, CustomizedBaseRepository<CustomerGroupModel, Long>  {
Page<CustomerGroupModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CustomerGroupModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CustomerGroupModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
