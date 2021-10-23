/**
 * 
 */
package com.corrtec.core.base;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.setup.lgd.LGDModel;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 * @author asad
 * 
 */
@Repository
@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable> extends PagingAndSortingRepository<T, ID>{

//	Page<T> findAllByStatus(int status, Pageable pageable);
//	Page<T> findAllByStatusIn(List<Integer> status, Pageable pageable);
//	Page<T> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
}
