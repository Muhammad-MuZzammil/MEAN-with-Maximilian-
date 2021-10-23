/**
 * 
 */
package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Asad Sheikh 
 *
 */
@Repository
public interface ConditionRepository<T> extends PagingAndSortingRepository<T, Long> {
	//TODO: Add a ConditionModel (once table has been created) and change T to ConditionModel
}

