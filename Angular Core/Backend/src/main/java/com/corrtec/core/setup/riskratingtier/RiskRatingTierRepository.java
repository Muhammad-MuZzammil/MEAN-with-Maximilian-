/**
 * 
 */
package com.corrtec.core.setup.riskratingtier;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author shahid Siddique
 *
 */

@Repository
public interface RiskRatingTierRepository extends BaseRepository<RiskRatingTierModel, Long>, CustomizedBaseRepository<RiskRatingTierModel, Long>  {
	 

	static void dissociateRiskRating(long rrtSysSeq) {
		// TODO Auto-generated method stub
		
	}
}
