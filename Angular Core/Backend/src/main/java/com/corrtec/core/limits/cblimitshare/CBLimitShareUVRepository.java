package com.corrtec.core.limits.cblimitshare;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;

@Repository
public interface CBLimitShareUVRepository extends BaseRepository<CBLimitReservationUVModel, Long> {

	List<CBLimitReservationUVModel> findAllByCbLmtDetailSysSeq(Long cbLmtDetailSysSeq);
}
