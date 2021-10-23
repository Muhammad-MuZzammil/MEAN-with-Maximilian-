/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;

/**
 * @author SGD
 *
 */

@Repository
public interface CtryLimitShareRepository extends BaseRepository<CtryLimitReservationModel, Long>, CustomizedBaseRepository<CtryLimitReservationModel, Long>  {
		
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare.LimitTypeFacilityLookupFromCtryLimitShareDto "
			+ "(CBLD.sysSeq, CBLD.codeValueDesc, CBLD.totalAlloc, CBLD.totalAllocCV, CCY.ccyCode, CCY.avgRate, LTDM.sortOrder, CBLD.lmtName) "
			+ "FROM CtryLimitDetailModel As CBLD JOIN CBLD.ctryLimitModel CBL JOIN CBLD.ctryLimitTypeInfoModel CBLTI JOIN CBLTI.currencyModel CCY JOIN CBLTI.sysLimittypeModel.limittypeDisplayModel LTDM "
			+ "WHERE CBL.sysSeq=:ctryLimitSysSeq AND CBLD.lmtEntitySysSeq=100 AND (CBLTI.shareLmtOptions = 1 OR CBLTI.shareLmtOptions = 2) Order by LTDM.sortOrder, FUNCTION('TO_NUMBER',CBLD.lmtKey) ASC ")
	public Page<LimitTypeFacilityLookupFromCtryLimitShareDto> findLimitTypeFacilityLookupFromCtryLimitShare(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq, Pageable pageable);
		


	

}

