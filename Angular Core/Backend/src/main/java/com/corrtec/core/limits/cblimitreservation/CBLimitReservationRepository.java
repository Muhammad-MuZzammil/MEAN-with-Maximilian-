package com.corrtec.core.limits.cblimitreservation;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
@Repository
public interface CBLimitReservationRepository extends BaseRepository<CBLimitReservationModel,Long> {
	
	List<CBLimitReservationModel> findAllByCbLmtDetailSysSeq(Long CbLmtDetailSysSeq);

	List<CBLimitReservationModel> getCBLimitReservationBySysSeq(Long reservationSysSeq);
	
	
	
	@Modifying
	@Query(" UPDATE CBLimitReservationModel cbresv SET "
			+ " cbresv.resAmtCV  = cbresv.resAmt / :ccyRate "
			+ " WHERE cbresv.cbLimitDetailModel.cbLimitModel.ccySysSeq = :ccySysSeq ")
	public int updateCBLimitReservationByCcyReval(Long ccySysSeq, double ccyRate);
		
}

