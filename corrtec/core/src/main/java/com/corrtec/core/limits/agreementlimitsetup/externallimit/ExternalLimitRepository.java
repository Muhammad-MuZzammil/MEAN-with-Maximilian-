package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
@Repository
public interface ExternalLimitRepository extends BaseRepository<ExternalLimitModel,Long> {
	
	
	
	List<ExternalLimitModel> findAllByUwSysSeq(long UwSysSeq);
	
	List<ExternalLimitModel> findAllByAgreementSysSeq(long AgreementSysSeq);
	
	
	@Modifying
	@Query(" UPDATE ExternalLimitModel agr SET "
			+ " agr.allocationAmtCV  = ( CASE When agr.allocationAmt is Null THEN 0.00 ELSE agr.allocationAmt  END) / :ccyRate "
			//+ " WHERE agr.agreementLimit.agreementCcy = :ccySysSeq ")
			+ " WHERE agr.agreementSysSeq in (Select sysSeq FROM  agr.agreementLimit Where agreementCcy = :ccySysSeq) ")
	public int updateAgrExtLimitByCcyReval(Long ccySysSeq, double ccyRate);
}

