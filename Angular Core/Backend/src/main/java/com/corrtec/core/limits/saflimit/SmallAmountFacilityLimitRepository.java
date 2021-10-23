package com.corrtec.core.limits.saflimit;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimit.CBLimitGridDto;

public interface SmallAmountFacilityLimitRepository extends BaseRepository<SmallAmountFacilityLimitModel, Long>, 
CustomizedBaseRepository<SmallAmountFacilityLimitUVModel, Long>{
	SmallAmountFacilityLimitModel findBySysSeq(Long sysSeq);
	
	
	@Modifying
	@Query(" UPDATE SmallAmountFacilityLimitModel saf SET "
			+ " saf.allocAmountCv  = saf.allocAmount / :ccyRate, "
			+ "  saf.maxDlAmountCv = saf.maxDlAmount / :ccyRate, "
			+ " saf.perCbCapAmountCv = saf.perCbCapAmount / :ccyRate, "
			+ " saf.ccyRate = :ccyRate"
			+ " WHERE saf.ccySysSeq = :ccySysSeq ")
	public int updateSAFLimitDetailByCcyReval(Long ccySysSeq, BigDecimal ccyRate);

}
