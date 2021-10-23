/**
 * 
 */
package com.corrtec.core.common.metaobjects.systable;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author Asad
 *
 */

@Repository
public interface SysTableRepository extends BaseRepository<SysTableModel, Long>, CustomizedBaseRepository<SysTableModel, Long>  {

}
