/**
 * 
 */
package com.corrtec.core.setup.country;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
/**
 * @author TAB
 *
 */

@Repository
public interface CountryRepository extends BaseRepository<CountryModel, Long>, CustomizedBaseRepository<CountryModel, Long>  {
    
    List<CountryModel> findByCtrydsrDsrModelSysSeq(long dSRSysSeq);

	List<CountryModel> findByRegionSysSeq(long regionId);

	Page<CountryModel> findAllByStatus(int status, Pageable pageable);
	
	Page<CountryModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<CountryModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	List<CountryModel> findAllByStatusInAndCtrycusCuLegalEntitySysSeqEquals(List<Integer> status, Long legalEntitySysSeq, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.setup.country.CountryLookupForCtryLimitDto(CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, LE.sysSeq, LE.leCode, CUS.sysSeq, CUS.cuCode, CUS.cuName, STS.sysSeq, STS.statusDescr) "
			+ "FROM CountryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CTRY.statusModel STS "
			+ "WHERE STS.sysSeq IN :status AND LE.sysSeq =:legalEntitySysSeq AND NOT EXISTS (SELECT 'exists' FROM CtryLimitModel CTL WHERE CTL.leSysSeq =:legalEntitySysSeq AND CTL.ctrySysSeq = CTRY.sysSeq)")
	List<CountryLookupForCtryLimitDto> findCountriesForLookupFromCtryLimits(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.core.setup.country.CountryLookupForCtryLimitDto(CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, LE.sysSeq, LE.leCode, CUS.sysSeq, CUS.cuCode, CUS.cuName, STS.sysSeq, STS.statusDescr) "
			+ "FROM CountryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CTRY.statusModel STS "
			+ "WHERE STS.sysSeq IN :status AND LE.sysSeq =:legalEntitySysSeq ")
	List<CountryLookupForCtryLimitDto> findCountriesForLookup(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, Pageable pageable);
	
	@Query("SELECT c.ctryCode " 
			+ "FROM CountryModel c Where c.sysSeq=:ctrySysSeq" )
	public String getCtryName(@Param("ctrySysSeq") Long ctrySysSeq);

	
}

