/**
 * 
 */
package com.corrtec.core.setup.standardcomment;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author asad
 *
 */

@Repository
public interface StandardCommentRepository extends BaseRepository<StandardCommentModel, Long>, CustomizedBaseRepository<StandardCommentModel, Long>  {

}
