package com.corrtec.corrrisk.daa.common;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAADealActorRepository
		extends BaseRepository<DAATransCustModel, Long>, CustomizedBaseRepository<DAATransCustModel, Long> {

}
