/**
 * 
 */
package com.corrtec.core.setup.standardrestriction;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author asad
 *
 */

@Repository
public interface StandardRestrictionRepository extends BaseRepository<StandardRestrictionModel, Long>, CustomizedBaseRepository<StandardRestrictionModel, Long>  {

}
