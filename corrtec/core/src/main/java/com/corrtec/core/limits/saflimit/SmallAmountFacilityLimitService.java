package com.corrtec.core.limits.saflimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.base.LimitMasterRequirementForDAA;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoUVModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.core.setup.currency.CurrencyService;

@Service
public class SmallAmountFacilityLimitService
		extends LimitBaseService<SmallAmountFacilityLimitUVModel, SmallAmountFacilityLimitModel>
		implements LimitMasterRequirementForDAA {

	SmallAmountFacilityLimitUVRepository smallAmountFacilityLimitUVRepository;
	SmallAmountFacilityLimitRepository smallAmountFacilityLimitRepository;
	SmallAmountFacilityLimitMapper smallAmountFacilityLimitMapper;
//	SmallAmountFacilityLimitDetailUVService smallAmountFacilityLimitDetailUVService;

	CounterPartyService counterPartyService;
	SysParamsService sysParamsService;
	CurrencyService currencyService;

	@Autowired
	public SmallAmountFacilityLimitService(CounterPartyService counterPartyService, SysParamsService sysParamsService,
			CurrencyService currencyService, SmallAmountFacilityLimitUVRepository smallAmountFacilityLimitUVRepository,
			SmallAmountFacilityLimitRepository smallAmountFacilityLimitRepository,
//			SmallAmountFacilityLimitDetailUVService smallAmountFacilityLimitDetailUVService, 
			SmallAmountFacilityLimitMapper smallAmountFacilityLimitMapper,
			@Qualifier("limitLogService") ILoggerService logger) {
		super(smallAmountFacilityLimitUVRepository, smallAmountFacilityLimitRepository, logger);
		this.tableID = EnmSysTable.SMALL_AMOUNT_FACILITY; // Setting base class's TableID / ModuleID for audit logging
		this.smallAmountFacilityLimitUVRepository = smallAmountFacilityLimitUVRepository;
		this.smallAmountFacilityLimitRepository = smallAmountFacilityLimitRepository;
		this.smallAmountFacilityLimitMapper = smallAmountFacilityLimitMapper;
//		this.smallAmountFacilityLimitDetailUVService = smallAmountFacilityLimitDetailUVService;

		this.counterPartyService = counterPartyService;
		this.sysParamsService = sysParamsService;
		this.currencyService = currencyService;
	}

	@Override
	public long getSysSeq(SmallAmountFacilityLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(SmallAmountFacilityLimitUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(SmallAmountFacilityLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(SmallAmountFacilityLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(SmallAmountFacilityLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(SmallAmountFacilityLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(SmallAmountFacilityLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(SmallAmountFacilityLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(SmallAmountFacilityLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public SmallAmountFacilityLimitModel mapUnverifiedModelToVerifiedModel(
			SmallAmountFacilityLimitUVModel unverifiedModel) {
		return smallAmountFacilityLimitMapper
				.smallAmountFacilityLimitUVModelToSmallAmountFacilityLimitModel(unverifiedModel);
	}

	@Override
	public SmallAmountFacilityLimitUVModel mapVerifiedModelToUnverifiedModel(
			SmallAmountFacilityLimitModel verifiedModel) {
		return smallAmountFacilityLimitMapper
				.smallAmountFacilityLimitModelToSmallAmountFacilityLimitUVModel(verifiedModel);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SmallAmountFacilityLimitUVModel revertChanges(Long sysSeq) {
		SmallAmountFacilityLimitUVModel retModel = null;
		SmallAmountFacilityLimitModel smallAmountFacilityLimitModel = smallAmountFacilityLimitRepository
				.findBySysSeq(sysSeq);
		SmallAmountFacilityLimitUVModel smallAmountFacilityLimitUVModel = smallAmountFacilityLimitMapper
				.smallAmountFacilityLimitModelToSmallAmountFacilityLimitUVModel(smallAmountFacilityLimitModel);
		retModel = smallAmountFacilityLimitUVRepository.save(smallAmountFacilityLimitUVModel);
		return retModel;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		super.delete(pvlsysSeq, pviversionNo);

		if (smallAmountFacilityLimitRepository.existsById(pvlsysSeq)) {
			smallAmountFacilityLimitRepository.deleteById(pvlsysSeq);
		}

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SmallAmountFacilityLimitModel verify(Long sysSeq) {

		SmallAmountFacilityLimitUVModel smallAmountFacilityLimitUVModel = verifyUV(sysSeq.longValue());
		SmallAmountFacilityLimitModel smallAmountFacilityLimitModel = smallAmountFacilityLimitMapper
				.smallAmountFacilityLimitUVModelToSmallAmountFacilityLimitModel(smallAmountFacilityLimitUVModel);
		return smallAmountFacilityLimitRepository.save(smallAmountFacilityLimitModel);

	}

	public SmallAmountFacilityLimitUVModel verifyUV(Long pvlSysSeq) {
		SmallAmountFacilityLimitUVModel smallAmountFacilityLimitUVModel = getDetail(pvlSysSeq.longValue());
		smallAmountFacilityLimitUVModel.setStatus(EnmSysStatus.Verified.getStatusIdInt());
//		smallAmountFacilityLimitUVModel.setVersionNo(smallAmountFacilityLimitUVModel.getVersionNo() + 1);
		return smallAmountFacilityLimitUVRepository.save(smallAmountFacilityLimitUVModel);
	}

	@Override
	public boolean isLimitMasterExists(long masterSysSeq, long leSysSeq) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public long autoCreateLimitMaster(long masterSysSeq, long leSysSeq, long cuSysSeq) {
		// TODO Auto-generated method stub
		return 0;
	}

	public boolean calculateAmountsCv(SmallAmountFacilityLimitUVModel modelObject, Long ccySysSeq) {
		double ccyRate = getCurrencyRate(ccySysSeq);
		if (modelObject.getAllocAmount() != null)
			modelObject.setAllocAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getAllocAmount().doubleValue(), ccyRate)));
		if (modelObject.getUtlzAmount() != null)
			modelObject.setUtlzAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getUtlzAmount().doubleValue(), ccyRate)));
		if (modelObject.getBlkdAmount() != null)
			modelObject.setBlkdAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getBlkdAmount().doubleValue(), ccyRate)));
		if (modelObject.getMtgdAmount() != null)
			modelObject.setMtgdAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getMtgdAmount().doubleValue(), ccyRate)));
		if (modelObject.getNetMtgdAmount() != null)
			modelObject.setNetMtgdAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getNetMtgdAmount().doubleValue(), ccyRate)));
		if (modelObject.getMaxDlAmount() != null)
			modelObject.setMaxDlAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getMaxDlAmount().doubleValue(), ccyRate)));
		if (modelObject.getPerCbCapAmount() != null)
			modelObject.setPerCbCapAmountCv(
					BigDecimal.valueOf(calculateCounterValue(modelObject.getPerCbCapAmount().doubleValue(), ccyRate)));
		return true;
	}

}
