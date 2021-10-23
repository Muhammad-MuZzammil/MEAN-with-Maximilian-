/**
 * 
 */
package com.corrtec.core.security.site;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.legalentity.LegalEntityForLimitDto;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author Natesh Kumar
 *
 */

@Repository
public interface SiteRepository extends BaseRepository<SiteModel, Long>, CustomizedBaseRepository<SiteModel, Long>  {
	
	Page<SiteModel> findAllByStatus(int status, Pageable pageable);
	
	Page<SiteModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<SiteModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.security.site.SiteLookupFromLimitShareDto "
			+ "(s.sysSeq, s.siteCode, s.siteName, st.sysSeq, st.statusDescr) "
			+ "FROM SiteModel As s JOIN s.leModel le JOIN le.cu cu1 JOIN cu1.ctrycus ctrycus1 JOIN ctrycus1.ctry ctry1 JOIN s.statusModel st "
			+ "WHERE ctry1.sysSeq=s.ctrySysSeq AND st.sysSeq IN :status AND le.sysSeq=:leSysSeq AND cu1.sysSeq=:cuSysSeq")

	Page<SiteLookupFromLimitShareDto> findSitesForLookupFromLimitShare(@Param("status") List<Long> status,
			@Param("cuSysSeq") Long cuSysSeq, @Param("leSysSeq") Long leSysSeq, Pageable pageable);

	//+ "WHERE ctry1.sysSeq=:s.ctrySysSeq AND status1.sysSeq IN :status AND le.sysSeq=:leSysSeq AND cu1.sysSeq=:cuSysSeq")
}
