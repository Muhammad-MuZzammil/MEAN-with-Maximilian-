package com.corrtec.core.limits.agreementlimitsetup.internallimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
@Repository
public interface InternalLimitRepository extends BaseRepository<InternalLimitModel,Long> { 
		
	List<InternalLimitModel> findAllByUwSysSeq(Long uwSysSeq);
	
	List<InternalLimitModel> findAllByAgreementSysSeq(Long AgreementSysSeq);
	
	@Modifying
	@Query(" UPDATE InternalLimitModel agr SET "
			+ " agr.allocationAmtCV  = agr.allocationAmt / :ccyRate "
			//+ " WHERE agr.agreementLimit.agreementCcy = :ccySysSeq ")
			+ " WHERE agr.agreementSysSeq in (Select sysSeq FROM  agr.agreementLimit Where agreementCcy = :ccySysSeq) ")
	public int updateAgrIntLimitByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
}

