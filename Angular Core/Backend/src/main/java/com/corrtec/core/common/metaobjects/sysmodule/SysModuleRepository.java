package com.corrtec.core.common.metaobjects.sysmodule;



import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author .TS
 *
 */

@Repository
public interface SysModuleRepository extends BaseRepository<SysModuleModel, Long>, CustomizedBaseRepository<SysModuleModel, Long>  {

}
