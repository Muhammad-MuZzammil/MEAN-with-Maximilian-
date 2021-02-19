/**
 * 
 */
package com.corrtec.core.setup.legalentity;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.common.auditlog.SetupLogDto;
import com.corrtec.core.setup.cityplace.CityPlaceModel;

/**
 * @author asad
 *
 */

@Repository
public interface LegalEntityRepository
		extends BaseRepository<LegalEntityModel, Long>, CustomizedBaseRepository<LegalEntityModel, Long> {

	Page<LegalEntityModel> findAllByStatus(int status, Pageable pageable);

	Page<LegalEntityModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<LegalEntityModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);

	Page<LegalEntityModel> findAllByStatusInAndCu_Ctrycus_CtrySysSeqEquals(List<Integer> status, Long ctrySysSeq,
			Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.setup.legalentity.LegalEntityForLimitDto "
			+ "(l.sysSeq, l.leCode, l.leName, cu1.sysSeq, cu1.cuCode, cu1.cuName, status1.sysSeq, status1.statusDescr) "
			+ "FROM LegalEntityModel As l JOIN l.cu cu1 JOIN cu1.ctrycus ctrycus1 JOIN ctrycus1.ctry ctry1 JOIN l.statusModel status1 "
			+ "WHERE ctry1.sysSeq=:ctrySysSeq AND status1.sysSeq IN :status ")
	Page<LegalEntityForLimitDto> findLegalEntitiesForLookupFromLimit(@Param("status") List<Long> status,
			@Param("ctrySysSeq") Long ctrySysSeq, Pageable pageable);

}
