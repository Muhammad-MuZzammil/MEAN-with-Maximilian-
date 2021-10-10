/**
 * 
 */
package com.corrtec.core.setup.producttype;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author natesh kumar
 *
 */

@Repository
public interface ProductTypeRepository extends BaseRepository<ProductTypeModel, Long>, CustomizedBaseRepository<ProductTypeModel, Long>  {


	Page<ProductTypeModel> findAllByStatus(int status, Pageable pageable);
	
	Page<ProductTypeModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<ProductTypeModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	
}
