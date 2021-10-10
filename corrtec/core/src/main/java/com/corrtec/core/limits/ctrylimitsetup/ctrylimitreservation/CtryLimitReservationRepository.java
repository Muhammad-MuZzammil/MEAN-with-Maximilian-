package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

@Repository
public interface CtryLimitReservationRepository extends BaseRepository<CtryLimitReservationModel,Long> {

	public List<CtryLimitReservationModel> getCtryLimitReservationBySysSeq(Long reservationSysSeq);
	
	
	@Modifying
	@Query(" UPDATE CtryLimitReservationModel ctryresv SET "
			+ " ctryresv.resAmtCV  = ctryresv.resAmt / :ccyRate "
			+ " WHERE ctryresv.ctryLimitDetailModel.ctryLimitModel.ccySysSeq = :ccySysSeq ")
	public int updateCtryLimitReservationByCcyReval(Long ccySysSeq, double ccyRate);
		
}

