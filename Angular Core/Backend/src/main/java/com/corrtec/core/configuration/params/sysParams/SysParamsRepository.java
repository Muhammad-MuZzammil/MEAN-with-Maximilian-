package com.corrtec.core.configuration.params.sysParams;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


/**
 * @author asad
 *
 */

@Repository
public interface SysParamsRepository extends BaseRepository<SysParamsModel, Long>, CustomizedBaseRepository<SysParamsModel, Long>  {

	@Query("SELECT dueOverDuePrPymnt FROM SysParamsModel")
	long getDueOverDuePrPymnt();
	
}
