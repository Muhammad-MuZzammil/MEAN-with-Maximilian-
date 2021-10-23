/**
 * 
 */
package com.corrtec.core.setup.goods;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.product.ProductModel;

/**
 * @author SGD
 *
 */

@Repository
public interface GoodsRepository extends BaseRepository<GoodsModel, Long>, CustomizedBaseRepository<GoodsModel, Long> {

	Page<GoodsModel> findAllByStatus(int status, Pageable pageable);

	Page<GoodsModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<GoodsModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);

}
