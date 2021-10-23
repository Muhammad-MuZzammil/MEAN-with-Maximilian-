package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.base.LimitMasterRequirementForDAA;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoService;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryService;
import com.corrtec.core.setup.currency.CurrencyService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;

/**
 * @author SGD
 *
 */

@Service
public class CtryLimitService extends LimitBaseService<CtryLimitUVModel, CtryLimitModel> implements LimitMasterRequirementForDAA {

	CtryLimitUVRepository ctryLimitUVRepository;
	CtryLimitRepository ctryLimitRepository;
	CtryLimitMapper ctryLimitMapper;
	CtryLimitTypeInfoService ctryLimitTypeInfoService;
	CtryLimitDetailUVService ctryLimitDetailUVService;
	
	CountryService countryService;
	SysParamsService sysParamsService;
	CurrencyService currencyService; 
	

	@Autowired
	public CtryLimitService(CountryService countryService, SysParamsService sysParamsService, CurrencyService currencyService, CtryLimitUVRepository ctryLimitUVRepository, CtryLimitRepository ctryLimitRepository,
			CtryLimitDetailUVService ctryLimitDetailUVService, CtryLimitMapper ctryLimitMapper,
			CtryLimitTypeInfoService ctryLimitTypeInfoService,
			@Qualifier("limitLogService") ILoggerService logger) {
		super(ctryLimitUVRepository, ctryLimitRepository, logger);
		this.tableID = EnmSysTable.CTRY_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.ctryLimitUVRepository = ctryLimitUVRepository;
		this.ctryLimitRepository = ctryLimitRepository;
		this.ctryLimitMapper = ctryLimitMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.countryService = countryService;
		this.sysParamsService = sysParamsService;
		this.currencyService = currencyService;
		this.ctryLimitTypeInfoService = ctryLimitTypeInfoService;

	}

	@Override
	public long getSysSeq(CtryLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CtryLimitUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(CtryLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CtryLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CtryLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(CtryLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(CtryLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(CtryLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(CtryLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public CtryLimitModel mapUnverifiedModelToVerifiedModel(CtryLimitUVModel unverifiedModel) {
		return ctryLimitMapper.ctryLimitUVModelToCtryLimitModel(unverifiedModel);
	}

	@Override
	public CtryLimitUVModel mapVerifiedModelToUnverifiedModel(CtryLimitModel verifiedModel) {
		return ctryLimitMapper.ctryLimitModelToCtryLimitUVModel(verifiedModel);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CtryLimitGridDto> getCtryLimitGrid(Pageable pageable) {

		Page<CtryLimitGridDto> retObject = ctryLimitRepository.getCtryLimitGrid(pageable);
		return retObject;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		super.delete(pvlsysSeq, pviversionNo);

		if (ctryLimitRepository.existsById(pvlsysSeq)) {
			ctryLimitRepository.deleteById(pvlsysSeq);
		}

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		ctryLimitTypeInfoService.verifyAll(sysSeq);
		ctryLimitDetailUVService.verify(sysSeq);
		return returnedSysSeq;

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CtryLimitUVModel add(CtryLimitUVModel ctryLimitUVModel) {

		if (!ctryLimitUVRepository
				.findAllByCtrySysSeqAndLeSysSeq(ctryLimitUVModel.getCtrySysSeq(), ctryLimitUVModel.getLeSysSeq())
				.isEmpty()) {
			throw new CorrCustomException("ctrylimit.ctrylimitAlreadyExists", null);
		}

		return super.add(ctryLimitUVModel);

	}
	
	public boolean isLimitMasterExists(long masterSysSeq, long leSysSeq) {
		
		return (ctryLimitUVRepository.findByCtrySysSeqAndLeSysSeq(masterSysSeq, leSysSeq) == null ? false : true);
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public long autoCreateLimitMaster(long masterSysSeq, long leSysSeq, long cuSysSeq) {

		CountryModel countryModel = countryService.getDetail(masterSysSeq);
		SysParamsModel sysParamModel = sysParamsService.getDetail(1);
		
		CtryLimitUVModel ctryLimitUVModel = new CtryLimitUVModel();
		ctryLimitUVModel.setCcySysSeq(sysParamModel.getSbc());
		ctryLimitUVModel.setCcyRate(sysParamModel.getCurrencyModel().getAvgRate());
		ctryLimitUVModel.setIsUnlmtd(countryModel.getIsRiskCountry());
		ctryLimitUVModel.setLeSysSeq(leSysSeq);
		ctryLimitUVModel.setCuSysSeq(cuSysSeq);
		ctryLimitUVModel.setCtrySysSeq(masterSysSeq);
		ctryLimitUVModel.setIsAutpLiqd(GlobalConstants.BYTE_FALSE);
		ctryLimitUVModel.setIsAutoAppAllow(GlobalConstants.BYTE_FALSE);
		ctryLimitUVModel.setIsRestrict(GlobalConstants.BYTE_FALSE);
		ctryLimitUVModel.setCommittedLimitCcySysSeq(sysParamModel.getSbc().intValue());
		ctryLimitUVModel.setCommittedLimitCcyRate(sysParamModel.getCurrencyModel().getAvgRate());
		ctryLimitUVModel.setCommittedLimitAmt(BigDecimal.ZERO);
		ctryLimitUVModel.setCommittedLimitAmtCV(BigDecimal.ZERO);

		
		ctryLimitUVModel = super.add(ctryLimitUVModel);
		
		if(ctryLimitUVModel!=null) {
			return verifyWithRevertChangesConsideration(ctryLimitUVModel.getSysSeq(), ctryLimitUVModel.getVersionNo());

		} else {
			throw new CorrCustomException("ctrylimit.autocreationError", null);
		}
	}


}
