package com.corrtec.core.limits.cblimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitMasterRequirementForDAA;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryService;
import com.corrtec.core.setup.currency.CurrencyService;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.slac.OpSLACParamObject;
import com.corrtec.corrrisk.transaction.TransLACDto;

import com.corrtec.corrrisk.transaction.TransactionService;

/**
 * @author SGD
 *
 */

@Service
public class CBLimitService extends LimitBaseService<CBLimitUVModel, CBLimitModel> implements LimitMasterRequirementForDAA {

	CBLimitUVRepository cbLimitUVRepository;
	CBLimitRepository cbLimitRepository;
	CBLimitMapper cbLimitMapper;
	CBLimitTypeInfoService cbLimitTypeInfoService;
	CBLimitDetailUVService cbLimitDetailUVService;
	
	CounterPartyService counterPartyService;
	SysParamsService sysParamsService;
	CurrencyService currencyService; 
	
	TransactionService transService;

	



	
	@Autowired
	public CBLimitService(CounterPartyService counterPartyService, SysParamsService sysParamsService, CurrencyService currencyService, CBLimitUVRepository cbLimitUVRepository, CBLimitRepository cbLimitRepository, CBLimitDetailUVService cbLimitDetailUVService, 
		CBLimitMapper cbLimitMapper, CBLimitTypeInfoService cbLimitTypeInfoService,
		@Qualifier("limitLogService") ILoggerService logger) {
		super(cbLimitUVRepository, cbLimitRepository, logger);
		this.tableID = EnmSysTable.CB_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.cbLimitUVRepository = cbLimitUVRepository;
		this.cbLimitRepository = cbLimitRepository;
		this.cbLimitMapper = cbLimitMapper;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		
		this.counterPartyService = counterPartyService;
		this.sysParamsService = sysParamsService;
		this.currencyService = currencyService;
		this.cbLimitTypeInfoService = cbLimitTypeInfoService;
	}

	
 
	@Override
	public long getSysSeq(CBLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(CBLimitUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(CBLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(CBLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(CBLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(CBLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(CBLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(CBLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(CBLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public CBLimitModel mapUnverifiedModelToVerifiedModel(CBLimitUVModel unverifiedModel) {
		return cbLimitMapper.cbLimitUVModelToCBLimitModel(unverifiedModel);
	}

	@Override
	public CBLimitUVModel mapVerifiedModelToUnverifiedModel(CBLimitModel verifiedModel) {
		return cbLimitMapper.cbLimitModelToCBLimitUVModel(verifiedModel);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CBLimitGridDto> getCBLimitGrid(Pageable pageable) {

		Page<CBLimitGridDto> retObject = cbLimitRepository.getCBLimitGrid(pageable);
		
		//		CBLimitGridDto.forEach(t->{
		//this.setAvailableAmtCV(t, this.calculateAvailableAmtCV(t,this.getAvailabilityCalcFormula(t).intValue()));
	    //});
		return retObject;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		super.delete(pvlsysSeq, pviversionNo);
		
		if(cbLimitRepository.existsById(pvlsysSeq)) {
			cbLimitRepository.deleteById(pvlsysSeq);
		}


	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		cbLimitTypeInfoService.verifyAll(sysSeq);
		cbLimitDetailUVService.verify(sysSeq);
		return returnedSysSeq;
		
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CBLimitUVModel add(CBLimitUVModel cbLimitUVModel) {
		
		if(cbLimitUVRepository.findByCbSysSeqAndLeSysSeq(cbLimitUVModel.getCbSysSeq(), cbLimitUVModel.getLeSysSeq()) != null) {
			throw new CorrCustomException("cblimit.cblimitAlreadyExists", null);
		}
		
		return super.add(cbLimitUVModel);
		
	}
	
	public boolean isLimitMasterExists(long masterSysSeq, long leSysSeq) {

		return (cbLimitUVRepository.findByCbSysSeqAndLeSysSeq(masterSysSeq, leSysSeq) == null ? false : true); 
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public long autoCreateLimitMaster(long masterSysSeq, long leSysSeq, long cuSysSeq) {
		
		CounterPartyModel counterPartyModel = counterPartyService.getDetail(masterSysSeq);
		SysParamsModel sysParamModel = sysParamsService.getDetail(1);
		
		CBLimitUVModel cbLimitUVModel = new CBLimitUVModel();
		cbLimitUVModel.setCcySysSeq(sysParamModel.getSbc());
		cbLimitUVModel.setCcyRate(sysParamModel.getCurrencyModel().getAvgRate());
		cbLimitUVModel.setIsUnlmtd(counterPartyModel.getIsRiskCb().byteValue());
		cbLimitUVModel.setLeSysSeq(leSysSeq);
		cbLimitUVModel.setCuSysSeq(cuSysSeq);
		cbLimitUVModel.setCbSysSeq(masterSysSeq);
		cbLimitUVModel.setIsAutpLiqd(GlobalConstants.BYTE_FALSE);
		cbLimitUVModel.setIsAutoAppAllow(GlobalConstants.BYTE_FALSE);
		cbLimitUVModel.setIsRestrict(GlobalConstants.BYTE_FALSE);
		cbLimitUVModel.setCommittedLimitCcySysSeq(sysParamModel.getSbc().intValue());
		cbLimitUVModel.setCommittedLimitCcyRate(sysParamModel.getCurrencyModel().getAvgRate());
		cbLimitUVModel.setCommittedLimitAmt(BigDecimal.ZERO);
		cbLimitUVModel.setCommittedLimitAmtCV(BigDecimal.ZERO);
		cbLimitUVModel = super.add(cbLimitUVModel);
		
		if(cbLimitUVModel!=null) {
			return verifyWithRevertChangesConsideration(cbLimitUVModel.getSysSeq(), cbLimitUVModel.getVersionNo());
		} else {
			throw new CorrCustomException("ctrylimit.autocreationError", null);
		}
		
	}


	

		

}
