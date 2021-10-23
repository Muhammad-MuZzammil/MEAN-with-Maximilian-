/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author SGD
 *
 */

//CASE WHEN LOCATE(   'GROSS',ctryldUV.codeValue, 1) > 0 THEN 'Gross Limit' WHEN LOCATE(   'NET',ctryldUV.codeValue, 1) > 0 THEN 'Net Limit' ELSE '' END
@Repository
public interface CtryLimitRepository
		extends BaseRepository<CtryLimitModel, Long>, CustomizedBaseRepository<CtryLimitModel, Long> {

	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitGridDto "
			+ "(ctryl.sysSeq,	ctry.ctryCode, ctry.ctryName, ctryldUV.cummAllocCV, ctryldUV.nonCummAllocCV, ctryld.tempAllocCV, ctryld.blkAmtCV, ctryld.utlzAmtCV, ctryld.mtgAmtCv, ctryld.submitAmtCV, st.sysSeq,st.statusDescr, ctryldUV.codeValueDesc,ctryld.availableReserveAmtCV, "
			+ "  ctryldUV.tempAllocCV + ctryldUV.cummAllocCV,  ctryldUV.totalAllocCV + ctryld.mtgAmtCv -  ctryld.utlzAmtCV - ctryld.blkAmtCV - ctryld.availableReserveAmtCV , ctry.ctryCode || ' - ' ||  ctry.ctryName , ctryl.isUnlmtd ,  ltM.isDisplayInGrid  ) "
			+ " FROM CtryLimitUVModel ctryl LEFT OUTER JOIN ctryl.ctryLimitDetailModel ctryldUV JOIN ctryl.countryModel ctry JOIN ctryl.statusModel st  LEFT OUTER JOIN ctryldUV.ctryLimitDetailModel ctryld LEFT JOIN ctryldUV.ctryLimitTypeInfoModel ctrylT  LEFT JOIN ctrylT.sysLimittypeModel ltM LEFT OUTER JOIN ltM.limittypeDisplayModel ltDM Where ctryldUV.prntDETSysSeq IS NULL AND (ltM.isDisplayInGrid  is NULL OR  ltM.isDisplayInGrid = 1) ORDER BY ltDM.sortOrder  ")
	public Page<CtryLimitGridDto> getCtryLimitGrid(Pageable pageable);
	
	@Modifying
	@Query(" UPDATE CtryLimitModel ctryl "
			+ "SET ctryl.committedLimitAmtCV  = (ctryl.committedLimitAmt / cast(:ccyRate as double)), "
			+ "  ctryl.committedLimitCcyRate = :ccyRate "
			+ " WHERE ctryl.ccySysSeq = :ccySysSeq")
	public int updateCtryLimitByCcyReval(Long ccySysSeq, BigDecimal ccyRate);

}
