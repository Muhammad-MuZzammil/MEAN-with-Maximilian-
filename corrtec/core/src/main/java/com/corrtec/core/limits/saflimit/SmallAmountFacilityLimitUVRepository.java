package com.corrtec.core.limits.saflimit;

import java.io.Serializable;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

public interface SmallAmountFacilityLimitUVRepository extends BaseRepository<SmallAmountFacilityLimitUVModel, Long>, 
CustomizedBaseRepository<SmallAmountFacilityLimitUVModel, Long>{
	
	
	@Modifying
	@Query(" UPDATE SmallAmountFacilityLimitUVModel saf SET "
			+ " saf.allocAmountCv  = saf.allocAmount / :ccyRate, "
			+ "  saf.maxDlAmountCv = saf.maxDlAmount / :ccyRate, "
			+ " saf.perCbCapAmountCv = saf.perCbCapAmount / :ccyRate, "
			+ " saf.ccyRate = :ccyRate"
			+ " WHERE saf.ccySysSeq = :ccySysSeq ")
	public int updateSAFLimitDetailUvByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	

}
