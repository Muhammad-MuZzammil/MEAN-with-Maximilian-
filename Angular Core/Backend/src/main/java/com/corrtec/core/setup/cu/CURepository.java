/**
 * 
 */
package com.corrtec.core.setup.cu;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.counterparty.CounterPartyLookupCtryLeDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;

/**
 * @author SGD
 *
 */

@Repository
public interface CURepository extends BaseRepository<CUModel, Long>, CustomizedBaseRepository<CUModel, Long>  {
Page<CUModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CUModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CUModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT cu.sysSeq "
			+ "FROM UserModel As user "
			+ "INNER JOIN user.siteModel site "
			+ "INNER JOIN site.country ctry "
			+ "INNER JOIN ctry.ctrycus ctrycu "
			+ "INNER JOIN ctrycu.cu cu "
			+ "WHERE cu.leSysSeq=site.leSysSeq and user.sysSeq=:userSysSeq")
	public Long getCUSysSeqForUser(@Param("userSysSeq") Long userSysSeq);

//	@Query("SELECT cu " + 
//			"FROM CUModel cu JOIN CountryCUModel ctrycu on cu.sysSeq = ctrycu.cuSysSeq "
//			+ "join CounterPartyModel cb on cb.ctrySysSeq = ctrycu.ctrySysSeq "
////			+ "where ctrycu.ctry.sysSeq = :ctryCuSysSeq AND cu.leSysSeq = :legalEntitySysSeq AND cb.sysSeq = :cbSysSeq " )
//			+ "where cu.leSysSeq = :legalEntitySysSeq " )
//	public List<CUModel> getCounterPartyForCtryLeDto
//	(@Param("legalEntitySysSeq") Long legalEntitySysSeq);
	
}
