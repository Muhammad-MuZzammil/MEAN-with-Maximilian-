package com.corrtec.core.setup.compliance.dsr;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface DSRCtryRepository extends BaseRepository<DSRCtryModel, Long>, CustomizedBaseRepository<DSRCtryModel, Long> {

    Long deleteByCtrySysSeq(long ctrySysSeq);	 

}
