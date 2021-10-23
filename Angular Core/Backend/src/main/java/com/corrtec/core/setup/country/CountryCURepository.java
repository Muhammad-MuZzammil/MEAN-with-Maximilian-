/**
 * 
 */
package com.corrtec.core.setup.country;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author SGD
 *
 */

@Repository
public interface CountryCURepository extends BaseRepository<CountryCUModel, Long>, CustomizedBaseRepository<CountryCUModel, Long>  {

	Long deleteByCtrySysSeq(long ctrySysSeq);
	
	// This is used to fetch CtryCU table's record (the exact CU) as per a Country sys seq and Legal Entity sys Seq
	// This would be used to determine a deal's Controlling unit based on DCR
	Optional<CountryCUModel> findByCtrySysSeqEqualsAndCuLeSysSeqEquals(long ctrySysSeq, long leSysSeq);
	
}

