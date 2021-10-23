package com.corrtec.corrrisk.distribution;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.security.site.SiteRepository;
import com.corrtec.core.setup.counterparty.CounterPartyRepository;
import com.corrtec.core.setup.country.CountryCURepository;
import com.corrtec.core.setup.country.CountryRepository;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;

@Component
public class DistributionComputations extends CommonComputations<DistributionModel>{

	private DistributionRepository distributionRepository;
	
	@Autowired
	public DistributionComputations(CounterPartyRepository cpRepo, CountryRepository ctryRepo, 
			SiteRepository siteRepo, CountryCURepository ctryCuRepo, CurrencyRepository currRepo, 
			DistributionRepository distributionRepository, 
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo) { 
	
		super(cpRepo, ctryRepo, siteRepo, ctryCuRepo, currRepo, ruleExecutorRepo);
		this.distributionRepository = distributionRepository;
	}

	@Override
	public boolean CalculateExposureAmounts(DistributionModel modelObject) {
		
		/*
		 * Calculate the Deal balance, Max. Trans Amount, and all counter values here
		 * CVs should be calculated using the base.CalculateCounterValue() method
		 */
		// TODO Auto-generated method stub
//		CurrencyRepository currencyRepository = null;
//		Optional<CurrencyModel> currencyModel = new CurrencyModel();
//		currencyModel = currencyRepository.findById(modelObject.getCcySysSeq())
//		modelObject.setCcyRate();
		

		modelObject.setAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getAmount().doubleValue(), modelObject.getCcySysSeq())));
		modelObject.setBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBalAmount().doubleValue(), modelObject.getCcySysSeq())));
		//SMH modelObject.setMaxTrxAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getMaxTrxAmount().doubleValue(), modelObject.getCcySysSeq())));
		

		
//		modelObject.setPrevBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getPrevBalAmount().doubleValue(), modelObject.getCcySysSeq())));
//		modelObject.setBidDetchAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBidDetchAmount().doubleValue(), modelObject.getCcySysSeq())));
		
		
//		modelObject.setAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getAmount().doubleValue(), modelObject.getCcyRate().doubleValue())));
//		modelObject.setBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBalAmount().doubleValue(), modelObject.getCcyRate().doubleValue())));
//		modelObject.setMaxTrxAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getMaxTrxAmount().doubleValue(), modelObject.getCcyRate().doubleValue())));
//		modelObject.setPrevBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getPrevBalAmount().doubleValue(), modelObject.getCcyRate().doubleValue())));
//		modelObject.setBidDetchAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBidDetchAmount().doubleValue(), modelObject.getCcyRate().doubleValue())));
		
		return true;
	}

	@Override
	public boolean CalculateDates(DistributionModel modelObject) {
		/*
		 *	1.1 - Calculate Tenor Days (using Exposure And Maturity dates) if set as zero. (Check UI as well)
		 *	Also check the Auto Liquidate after days and consider the Open Ended flag.
		 */
		
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public int updateParentDealVersionForChildUpdates(Long prntDealSysSeq, int prntDealCurVersionNo) {
		int iResult = distributionRepository.updatePrntDealVersionForChildUpates(prntDealSysSeq, prntDealCurVersionNo);
		return iResult;
	}

	@Override
	public VersionCheckingDto fetchParentDealVersionForConcurrencyCheck(Long prntDealSysSeq) {
		VersionCheckingDto versionDto = distributionRepository.fetchPrntDealVersionForConcurrencyCheck(prntDealSysSeq);
		return versionDto;
	}

	
		
		
		
		
		
	
	


	

}
