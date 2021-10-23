package com.corrtec.core.limits.cblimitreservation;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimit.CBLimitRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailRepository;
import com.corrtec.corrrisk.slac.OpSLACParamObject;
import com.corrtec.corrrisk.transaction.TransLACDto;


@Service
public class CBLimitReservationService extends LimitBaseService<CBLimitReservationUVModel, CBLimitReservationModel> {

	@Autowired
	CBLimitReservationUVRepository cbLimitReservationUVRepository;
	CBLimitReservationRepository cbLimitReservationRepository;
	CBLimitReservationMapper cbLimitReservationMapper;

	@Autowired
	CBLimitDetailRepository cBLimitDetailRepository;
	@Autowired
	CBLimitRepository cBLimitRepository;

	@Autowired
	public CBLimitReservationService(CBLimitReservationUVRepository cbLimitReservationUVRepository,
			CBLimitReservationRepository cbLimitReservationRepository,
			CBLimitReservationMapper cbLimitReservationMapper, @Qualifier("limitLogService") ILoggerService logger) {
		super(cbLimitReservationUVRepository, cbLimitReservationRepository, logger);
		this.tableID = EnmSysTable.CB_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.cbLimitReservationUVRepository = cbLimitReservationUVRepository;
		this.cbLimitReservationRepository = cbLimitReservationRepository;
		this.cbLimitReservationMapper = cbLimitReservationMapper;

	}

	public List<CBLimitReservationModel> getCBLimitReservationByRsrvSysSeq(Long reservationSysSeq) {
		
		return cbLimitReservationRepository.getCBLimitReservationBySysSeq(reservationSysSeq);
	}
	

	

	@Override
	public long getSysSeq(CBLimitReservationUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CBLimitReservationUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(CBLimitReservationUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CBLimitReservationUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CBLimitReservationUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(CBLimitReservationUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(CBLimitReservationModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(CBLimitReservationModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(CBLimitReservationModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public CBLimitReservationModel mapUnverifiedModelToVerifiedModel(CBLimitReservationUVModel unverifiedModel) {
		return cbLimitReservationMapper.cbLimitReservationUVModelToCBLimitReservationModel(unverifiedModel);
	}

	@Override
	public CBLimitReservationUVModel mapVerifiedModelToUnverifiedModel(CBLimitReservationModel verifiedModel) {
		return cbLimitReservationMapper.cbLimitReservationModelToCBLimitReservationUVModel(verifiedModel);
	}

	public void saveList(List<CBLimitReservationModel> lstCBLimitReservationModel) {
		
		cbLimitReservationRepository.saveAll(lstCBLimitReservationModel);
		
	}

}
