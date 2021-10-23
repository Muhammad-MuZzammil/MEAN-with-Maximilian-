package com.corrtec.core.configuration.limitparams;

import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


/**
 * @author asad
 *
 */

@Repository
public interface LimitParamsRepository extends BaseRepository<LimitParamsModel, Long>, CustomizedBaseRepository<LimitParamsModel, Long>  {
	
}
