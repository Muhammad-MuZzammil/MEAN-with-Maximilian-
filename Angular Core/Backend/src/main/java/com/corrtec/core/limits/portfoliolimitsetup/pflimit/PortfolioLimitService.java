/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailUVService;
import com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

/**
 * Portfolio Limit - Service class for performing CRUD operations as well as invoking 
 * rule engine classes.
 * @author Asad Sheikh
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel
 * @see com.corrtec.core.limits.base.LimitBaseService
 */
@Service
public class PortfolioLimitService extends LimitBaseService<PortfolioLimitUVModel, PortfolioLimitModel> {

	private PortfolioLimitRepository portfolioLimitRepository;
	private PortfolioLimitUVRepository portfolioLimitUVRepository;
	private PortfolioLimitMapper portfolioLimitMapper;
	
	private PortfolioLimitDetailUVService portfolioLimitDetailUVService;
	private RuleEngineExecutorRepository ruleEngineExecutorRepository;
	
	@Autowired
	public PortfolioLimitService(PortfolioLimitUVRepository portfolioLimitUVRepository, PortfolioLimitRepository portfolioLimitRepository,
			PortfolioLimitMapper portfolioLimitMapper, PortfolioLimitDetailUVService portfolioLimitDetailUVService, 
			@Qualifier("limitLogService") ILoggerService logger,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo) {
		
		super(portfolioLimitUVRepository, portfolioLimitRepository, logger);	
		this.portfolioLimitRepository = portfolioLimitRepository;
		this.portfolioLimitUVRepository = portfolioLimitUVRepository;
		this.portfolioLimitMapper = portfolioLimitMapper;
		this.portfolioLimitDetailUVService = portfolioLimitDetailUVService;
		this.ruleEngineExecutorRepository = ruleExecutorRepo;
		
		this.tableID = EnmSysTable.PORTFOLIO_LIMIT; // Setting base class's TableID / ModuleID for audit logging
	}

	
	public Iterable<PortfolioLimitUVModel> MatchPorfolio(Long transID, String transType) {
		
		//Iterable<PortfolioLimitUVModel> pfLimits = portfolioRepository.SearchApplicableCapsForTransaction(transID, transType);
		//return pfLimits;
		return null;
	}
	
	/////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<PortfolioLimitLookupDto> getPortfolioLimitLookup(Pageable pageable) {

	
		return portfolioLimitRepository.portfolioLimitLookup( pageable);
	}
	////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////////
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<PortfolioLimitGridDto> getPortfolioLimitGrid() { //Pageable pageable) {

		List<PortfolioLimitGridDto> retObject = portfolioLimitRepository.getPortfolioLimitGrid();
		return retObject;
	}
	
	@Override
	public void incrementVersionOfVerifiedModel(PortfolioLimitModel verifiedModel) {
		
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
		
	}

	@Override
	public void incrementVersionOfUnverifiedModel(PortfolioLimitUVModel unverifiedModel) {
		// TODO Auto-generated method stub
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(PortfolioLimitModel objModel, int status) {
		objModel.setStatus(status);
		
	}

	@Override
	public Long getSysSeqOfVerifiedModel(PortfolioLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public PortfolioLimitModel mapUnverifiedModelToVerifiedModel(PortfolioLimitUVModel unverifiedModel) {
		return portfolioLimitMapper.portfolioLimitUVModelToportfolioLimitModel(unverifiedModel);
		//return null;
	}

	@Override
	public PortfolioLimitUVModel mapVerifiedModelToUnverifiedModel(PortfolioLimitModel verifiedModel) {
		return portfolioLimitMapper.portfolioLimitModelToportfolioLimitUVModel(verifiedModel);
	}

	@Override
	public long getSysSeq(PortfolioLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PortfolioLimitUVModel objModel, int s) {
		objModel.setStatus(s);		
	}

	@Override
	public int getStatus(PortfolioLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(PortfolioLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(PortfolioLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
		
	}
	
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		
		//A private method call to generate and update Portfolio Where Clause through, Rule Engine DB procedures
		GenerateAndUpdatePortfolioWhereClause(sysSeq);
		
		//Finally, VERIFY the pf record.
		portfolioLimitDetailUVService.verify(sysSeq);
		
		return returnedSysSeq;
		
	}
//	Checking

//	Checking
	public boolean isLimitMasterExists(long masterSysSeq, long legalEntitySysSeq) {
		// TODO Auto-generated method stub
		return (portfolioLimitUVRepository.findBySysSeqAndLeSysSeq(masterSysSeq, legalEntitySysSeq) == null ? false : true);
	}
		

	private void GenerateAndUpdatePortfolioWhereClause(long portfolioSysSeq) {
		
		String whereClause = ruleEngineExecutorRepository.GeneratePortfolioCapsWhereClause(portfolioSysSeq);
		
		@SuppressWarnings("unused")
		int retUV =  portfolioLimitUVRepository.updatePortfolioUVWhereClause(portfolioSysSeq, whereClause);
		@SuppressWarnings("unused")
		int ret =  portfolioLimitRepository.updatePortfolioWhereClause(portfolioSysSeq, whereClause);
		
	}
	
	public String getPfName(Long pfSysSeq) {
		return portfolioLimitUVRepository.getPfName(pfSysSeq);
	}

	
}
