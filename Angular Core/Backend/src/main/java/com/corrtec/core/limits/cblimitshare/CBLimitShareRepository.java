/**
 * 
 */
package com.corrtec.core.limits.cblimitshare;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.setup.legalentity.LegalEntityForLimitDto;

/**
 * @author SGD
 *
 */

@Repository
public interface CBLimitShareRepository extends BaseRepository<CBLimitReservationModel, Long>, CustomizedBaseRepository<CBLimitReservationModel, Long>  {
		
	@Query("SELECT NEW com.corrtec.core.limits.cblimitshare.LimitTypeFacilityLookupFromCBLimitShareDto "
			+ "(CBLD.sysSeq, CBLD.codeValueDesc, CBLD.totalAlloc, CBLD.totalAllocCV, CCY.ccyCode, CCY.avgRate, CBLD.lmtName) "
			+ "FROM CBLimitDetailModel As CBLD JOIN CBLD.cbLimitModel CBL JOIN CBLD.cbLimitTypeInfoModel CBLTI JOIN CBLTI.currencyModel CCY  JOIN CBLTI.sysLimittypeModel.limittypeDisplayModel LTDM "
			+ "WHERE CBL.sysSeq=:cblimitSysSeq AND CBLD.lmtEntitySysSeq=100 AND (CBLTI.shareLmtOptions = 1 OR CBLTI.shareLmtOptions = 2) Order by LTDM.sortOrder,FUNCTION('TO_NUMBER',CBLD.lmtKey) ASC")
	public Page<LimitTypeFacilityLookupFromCBLimitShareDto> findLimitTypeFacilityLookupFromCBLimitShare(@Param("cblimitSysSeq") Long cblimitSysSeq, Pageable pageable);
		




}

