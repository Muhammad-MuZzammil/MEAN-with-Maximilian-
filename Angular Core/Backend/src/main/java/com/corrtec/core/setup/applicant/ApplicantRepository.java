package com.corrtec.core.setup.applicant;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.counterparty.CounterPartyGridDto;
import com.corrtec.core.setup.goods.GoodsModel;

/**
 * @author Asad
 * The repository interface for Applicant entity
 */
@Repository
public interface ApplicantRepository extends BaseRepository<ApplicantModel, Long>, CustomizedBaseRepository<ApplicantModel, Long>  {
		
	Page<ApplicantModel> findAllByStatus(int status, Pageable pageable);

	Page<ApplicantModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<ApplicantModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.setup.applicant.ApplicantGridDto( "
			+ "app.sysSeq, app.appCode, app.appName, app.statusModel.statusDescr, app.site.siteName ) "
			+ "FROM ApplicantModel app left join app.site" )
	Page<ApplicantGridDto> getAppGrid( Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.setup.applicant.ApplicantLookupDto "
			+ "(app.sysSeq, app.appCode, app.appName, app.status, app.statusModel.statusDescr) "
			+ "FROM ApplicantModel app WHERE ((app.siteSysSeq = :siteSysSeq AND app.appType = 0 ) OR app.appType = 1 ) AND app.status NOT IN :statusList ")
	public List<ApplicantLookupDto> findSiteBySiteSysSeqAndGlobal(@Param("siteSysSeq") Long siteSysSeq,@Param("statusList") List<Integer> statusList );
}
