/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;

/**
 * @author SGD
 *
 */

@Repository
public interface CtryLimitUVRepository
		extends BaseRepository<CtryLimitUVModel, Long>, CustomizedBaseRepository<CtryLimitUVModel, Long> {

	List<CtryLimitUVModel> findAllByCtrySysSeqAndLeSysSeq(Long ctrySysSeq, Long legalEntitySysSeq);
	
	CtryLimitUVModel findByCtrySysSeqAndLeSysSeq(Long sysSeq, Long leSysSeq);
	
	@Modifying
	@Query(" UPDATE CtryLimitUVModel ctryl "
			+ "SET ctryl.committedLimitAmtCV  = ( ctryl.committedLimitAmt / cast( :ccyRate as double)), "
			+ "  ctryl.committedLimitCcyRate = :ccyRate "
			+ " WHERE ctryl.ccySysSeq = :ccySysSeq")
	public int updateCtryLimitUvByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
}
