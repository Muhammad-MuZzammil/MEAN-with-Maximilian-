package com.corrtec.corrrisk.violations.common.dealviolation;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DealViolationRepository
		extends BaseRepository<DealViolationModel, Long>, CustomizedBaseRepository<DealViolationModel, Long> {

	@Query("SELECT MAX(V.sysSeq) FROM DealViolationModel V WHERE V.trxSysSeq=:trxSysSeq")
	public Long findLatestViolationByTrxSysSeq(@Param("trxSysSeq") Long trxSysSeq);

	@Query("SELECT MAX(V.sysSeq) FROM DealViolationModel V WHERE V.trxAmendSysSeq=:trxAmendSysSeq")
	public Long findLatestViolationByTrxAmendSysSeq(@Param("trxAmendSysSeq") Long trxAmendSysSeq);

	@Query("SELECT MAX(V.sysSeq) FROM DealViolationModel V WHERE V.trxPbSysSeq=:trxPbSysSeq")
	public Long findLatestViolationByTrxPbSysSeq(@Param("trxPbSysSeq") Long trxPbSysSeq);

	@Query("SELECT MAX(V.sysSeq) FROM DealViolationModel V WHERE V.trxPbAmendSysSeq=:trxPbAmendSysSeq")
	public Long findLatestViolationByTrxPbAmendSysSeq(@Param("trxPbAmendSysSeq") Long trxPbAmendSysSeq);

	@Query("SELECT MAX(V.sysSeq) FROM DealViolationModel V WHERE V.trxDistSysSeq=:trxDistSysSeq")
	public Long findLatestViolationByTrxDistSysSeq(@Param("trxDistSysSeq") Long trxDistSysSeq);
	
	


	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto "
			+ "(LV.sysSeq, LV.trxSysSeq, LV.dealContrRefNo, S.statusDescr, U.name, LV.actionDate, "
			+ "LV.apprComments, LV.isExtAppr, LV.extApprComments) "
			+ "FROM DealViolationModel LV "
			+ "INNER JOIN LV.userModel U "
			+ "INNER JOIN LV.statusModel S "
			+ "WHERE LV.trxSysSeq=:dealSysSeq AND LV.isOverride=1 "
			+ "ORDER BY LV.sysSeq DESC")
	public List<AppViolationsDto> getTransAppViolations(@Param("dealSysSeq") long dealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto "
			+ "(LV.sysSeq, LV.trxAmendSysSeq, LV.dealContrRefNo, S.statusDescr, U.name, LV.actionDate, "
			+ "LV.apprComments, LV.isExtAppr, LV.extApprComments) "
			+ "FROM DealViolationModel LV "
			+ "INNER JOIN LV.userModel U "
			+ "INNER JOIN LV.statusModel S "
			+ "WHERE LV.trxAmendSysSeq=:dealSysSeq AND LV.isOverride=1 "
			+ "ORDER BY LV.sysSeq DESC")
	public List<AppViolationsDto> getTransAmendAppViolations(@Param("dealSysSeq") long dealSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto "
			+ "(LV.sysSeq, LV.trxSysSeq, LV.dealContrRefNo, S.statusDescr, U.name, LV.actionDate, "
			+ "LV.apprComments, LV.isExtAppr, LV.extApprComments) "
			+ "FROM DealViolationModel LV "
			+ "INNER JOIN LV.userModel U "
			+ "INNER JOIN LV.statusModel S "
			+ "WHERE LV.trxPbSysSeq=:dealSysSeq AND LV.isOverride=1 "
			+ "ORDER BY LV.sysSeq DESC")
	public List<AppViolationsDto> getPartBoughtAppViolations(@Param("dealSysSeq") long dealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto "
			+ "(LV.sysSeq, LV.trxSysSeq, LV.dealContrRefNo, S.statusDescr, U.name, LV.actionDate, "
			+ "LV.apprComments, LV.isExtAppr, LV.extApprComments) "
			+ "FROM DealViolationModel LV "
			+ "INNER JOIN LV.userModel U "
			+ "INNER JOIN LV.statusModel S "
			+ "WHERE LV.trxPbAmendSysSeq=:dealSysSeq AND LV.isOverride=1 "
			+ "ORDER BY LV.sysSeq DESC")
	public List<AppViolationsDto> getPartBoughtAmendAppViolations(@Param("dealSysSeq") long dealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto "
			+ "(LV.sysSeq, LV.trxSysSeq, LV.dealContrRefNo, S.statusDescr, U.name, LV.actionDate, "
			+ "LV.apprComments, LV.isExtAppr, LV.extApprComments) "
			+ "FROM DealViolationModel LV "
			+ "INNER JOIN LV.userModel U "
			+ "INNER JOIN LV.statusModel S "
			+ "WHERE LV.trxDistSysSeq=:dealSysSeq AND LV.isOverride=1 "
			+ "ORDER BY LV.sysSeq DESC")
	public List<AppViolationsDto> getDistAppViolations(@Param("dealSysSeq") long dealSysSeq);

}
