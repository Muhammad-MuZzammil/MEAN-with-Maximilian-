package com.corrtec.core.setup.relucr;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;



/**
 * @author Osama
 *
 */


@Repository
public interface RelUCRRepository extends BaseRepository<RelUCRModel, Long>, CustomizedBaseRepository<RelUCRModel, Long> {
	List<RelUCRModel> findAllByrecSeq(long id);

	void deleteByUcrSysSeq(long id);
}
