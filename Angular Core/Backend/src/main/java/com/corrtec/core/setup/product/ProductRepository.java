package com.corrtec.core.setup.product;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface ProductRepository extends BaseRepository<ProductModel, Long>, CustomizedBaseRepository<ProductModel, Long> {
	
	
	Page<ProductModel> findAllByStatus(int status, Pageable pageable);
	
	Page<ProductModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<ProductModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("select p.productTypeSysSeq from ProductModel p where p.sysSeq=:prodSysSeq")
	public Long getProductTypeSysSeq(@Param("prodSysSeq") Long prodSysSeq);
}
