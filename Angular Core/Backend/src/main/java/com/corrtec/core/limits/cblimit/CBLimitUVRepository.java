/**
 * 
 */
package com.corrtec.core.limits.cblimit;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author SGD
 *
 */

@Repository
public interface CBLimitUVRepository
		extends BaseRepository<CBLimitUVModel, Long>, CustomizedBaseRepository<CBLimitUVModel, Long> {

	CBLimitUVModel findByCbSysSeqAndLeSysSeq(Long sysSeq, Long legalEntitySysSeq);
	
	@Modifying
	@Query(" UPDATE CBLimitUVModel cbl SET "
			+ " cbl.committedLimitAmtCV  = cbl.committedLimitAmt / :ccyRate, "
			+ "  cbl.committedLimitCcyRate = :ccyRate "
			+ " WHERE cbl.ccySysSeq = :ccySysSeq")
	public int updateCbLimitUVByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	
	
	
	
	
	
}
