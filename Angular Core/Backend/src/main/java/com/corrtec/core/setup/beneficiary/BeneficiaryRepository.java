package com.corrtec.core.setup.beneficiary;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.applicant.ApplicantGridDto;

/**
 * @author Asad The repository interface for Beneficiary entity
 */
@Repository
public interface BeneficiaryRepository
		extends BaseRepository<BeneficiaryModel, Long>, CustomizedBaseRepository<BeneficiaryModel, Long> {

	Page<BeneficiaryModel> findAllByStatus(int status, Pageable pageable);

	Page<BeneficiaryModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<BeneficiaryModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.setup.beneficiary.BeneficiaryGridDto( "
			+ "bene.sysSeq, bene.beneCode, bene.beneName, bene.statusModel.statusDescr, bene.site.siteName, bene.ctry.ctryName ) "
			+ "FROM BeneficiaryModel bene left join bene.site left join bene.ctry" )
	Page<BeneficiaryGridDto> getBeneGrid( Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.setup.beneficiary.BeneficiaryLookupDto "
			+ "(bene.sysSeq, bene.beneCode, bene.beneName, bene.status, bene.statusModel.statusDescr, bene.ctry.ctryName) "
			+ "FROM BeneficiaryModel bene WHERE (bene.siteSysSeq = :siteSysSeq OR bene.beneType = 1) AND bene.status NOT IN :statusList ")
	public List<BeneficiaryLookupDto> findSiteBySiteSysSeqAndGlobal(@Param("siteSysSeq") Long siteSysSeq,@Param("statusList") List<Integer> statusList );
}
