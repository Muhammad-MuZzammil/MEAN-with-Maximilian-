/**
 * 
 */
package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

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

