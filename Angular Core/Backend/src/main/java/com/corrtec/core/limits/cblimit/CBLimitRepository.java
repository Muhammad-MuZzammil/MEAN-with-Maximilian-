/**
 * 
 */
package com.corrtec.core.limits.cblimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.common.auditlog.SetupLogDto;
import com.corrtec.corrrisk.transaction.TransLACDto;

/**
 * @author SGD
 *
 */

@Repository
public interface CBLimitRepository extends BaseRepository<CBLimitModel, Long>, CustomizedBaseRepository<CBLimitUVModel, Long>  {

	@Query("SELECT NEW com.corrtec.core.limits.cblimit.CBLimitGridDto "
			+ "(cbl.sysSeq,	cp.cbcode, cp.cbname, cbldUV.cummAllocCV, cbldUV.nonCummAllocCV, cbld.tempAllocCV, cbld.blkAmtCV, cbld.utlzAmtCV, cbld.mtgAmtCv, cbld.submitAmtCV, st.sysSeq,st.statusDescr, cbldUV.codeValueDesc,cbld.availableReserveAmtCV, "
			+ "  cbldUV.tempAllocCV + cbldUV.cummAllocCV,  cbldUV.totalAllocCV + cbld.mtgAmtCv -  cbld.utlzAmtCV - cbld.blkAmtCV - cbld.availableReserveAmtCV  , cp.cbcode || ' - ' ||  cp.cbname || ' - ' || le.leCode, cbl.isUnlmtd ,  ltM.isDisplayInGrid, le.leCode  ) " 
			+ "FROM CBLimitUVModel cbl LEFT OUTER JOIN cbl.cbLimitDetailModel cbldUV JOIN cbl.counterPartyModel cp JOIN cbl.statusModel st  LEFT OUTER JOIN cbldUV.cbLimitDetailModel cbld LEFT OUTER JOIN cbldUV.cbLimitTypeInfoModel cblT  LEFT OUTER JOIN cblT.sysLimittypeModel ltM LEFT OUTER JOIN ltM.limittypeDisplayModel ltDM  JOIN cbl.legalEntityModel le Where cbldUV.prntDETSysSeq IS NULL AND (ltM.isDisplayInGrid  is NULL OR  ltM.isDisplayInGrid = 1) ORDER BY ltDM.sortOrder " )
	public Page<CBLimitGridDto> getCBLimitGrid(Pageable pageable);
	
	
	
	@Modifying
	@Query(" UPDATE CBLimitModel cbl SET "
			+ " cbl.committedLimitAmtCV  = cbl.committedLimitAmt / :ccyRate, "
			+ "  cbl.committedLimitCcyRate = :ccyRate "
			+ " WHERE cbl.ccySysSeq = :ccySysSeq")
	public int updateCbLimitByCcyReval(Long ccySysSeq, BigDecimal ccyRate);

}
// AND ltM.isDisplayInGrid <> 0
//INNER JOIN cblT.sysLimittypeModel ltM
// AND ltm.isDisplayInGrid = 1  
//Where cbldUV.prntDETSysSeq IS NULL
//SUBSTRING(cbld.codeValueDesc, 1, Case When LOCATE(   ',',cbld.codeValueDesc, 1) is 0 then length(cbld.codeValueDesc)  else  LOCATE(   ',',cbld.codeValueDesc, 1)    end)

