/**
 * 
 */
package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;

/**
 * @author M. ALI
 *
 */

@Repository
public interface AgreementLimitUVRepository
		extends BaseRepository<AgreementLimitUVModel, Long>, CustomizedBaseRepository<AgreementLimitUVModel, Long> {

	//AgreementLimitUVModel findBySysSeq(Long sysSeq);
	AgreementLimitUVModel findBySysSeq(Long sysSeq);
	
	
	@Modifying
	@Query(" UPDATE AgreementLimitUVModel agr SET "
			+ " agr.agreementAmountCV  = agr.agreementAmount / :ccyRate, "
			+ " agr.agreementCcyRate = :ccyRate"
			+ " WHERE agr.agreementCcy = :ccySysSeq ")
	public int updateAgrLimitUvAmtByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	@Modifying
	@Query(" UPDATE AgreementLimitUVModel agr SET "
			+ " agr.minExposureAmtCV  = agr.minExposureAmt / :ccyRate "
			+ " WHERE agr.minExposureCcy = :ccySysSeq ")
	public int updateAgrLimitUvMinExpAmtByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	
	
}
