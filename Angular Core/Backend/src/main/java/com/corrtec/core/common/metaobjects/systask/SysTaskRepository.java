/**
 * 
 */
package com.corrtec.core.common.metaobjects.systask;

import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author Asad
 *
 */

@Repository
public interface SysTaskRepository extends BaseRepository<SysTaskModel, Long>, CustomizedBaseRepository<SysTaskModel, Long>  {

}
