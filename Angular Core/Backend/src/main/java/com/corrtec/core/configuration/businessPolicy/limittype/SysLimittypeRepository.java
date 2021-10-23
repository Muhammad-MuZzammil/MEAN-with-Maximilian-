package com.corrtec.core.configuration.businessPolicy.limittype;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto;

@Repository
public interface SysLimittypeRepository extends BaseRepository<SysLimittypeModel,Long>,CustomizedBaseRepository<SysLimittypeModel, Long>{
	
	 Page<SysLimittypeModel> findAllByLmtCatSysSeq(Pageable pageable,Long pvlLmtCatSysSeq);
	 List<SysLimittypeModel> findAllByLmtCatSysSeqAndIsMandatoryLmt(Long pvlLmtCatSysSeq,byte pvlIsMandatoryLmt);
	 
	 
	 @Query("SELECT NEW com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeLookupDto "
				+ "(EXL.sysSeq, EXL.lmtTypeCode, EXL.lmtTypeName ) " 
				+ "FROM SysLimittypeModel AS EXL  " 
				+ "WHERE EXL.lmtCatSysSeq = 1010  ")
		public List<SysLimittypeLookupDto> getListCtry();

	 @Query("SELECT NEW com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeLookupDto "
				+ "(EXL.sysSeq, EXL.lmtTypeCode, EXL.lmtTypeName ) " 
				+ "FROM SysLimittypeModel AS EXL  " 
				+ "WHERE EXL.lmtCatSysSeq = 1020  ")
		public List<SysLimittypeLookupDto> getListCust();

	 List<SysLimittypeModel> findAll();
}
