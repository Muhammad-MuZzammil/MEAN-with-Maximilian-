package com.corrtec.core.common.IncidentalDealIndicator;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;




@Repository
public interface IncidentalDealIndicatorRepository extends BaseRepository<IncidentalDealIndicatorModel, Long>, CustomizedBaseRepository<IncidentalDealIndicatorModel, Long>{
	@Query("SELECT NEW com.corrtec.core.common.IncidentalDealIndicator.IncidentalDealIndicatorDto( idi.tblId, idi.feldId, idi.cmbId, idi.cmbDesc ) FROM IncidentalDealIndicatorModel idi WHERE idi.tblId = :tableid AND idi.feldId = :fieldid " )
	public Page<IncidentalDealIndicatorModel> getidiLookup(Pageable pageable, @Param("tableid") Long tableid,  @Param("fieldid") Long fieldid);
}
