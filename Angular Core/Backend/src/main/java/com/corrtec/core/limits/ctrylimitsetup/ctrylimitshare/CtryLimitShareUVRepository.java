package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;

@Repository
public interface CtryLimitShareUVRepository extends BaseRepository<CtryLimitReservationUVModel, Long> {

	List<CtryLimitReservationUVModel> findAllByCtryLmtDetailSysSeq(Long ctryLmtDetailSysSeq);
}
