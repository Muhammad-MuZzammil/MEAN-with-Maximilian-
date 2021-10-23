package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.site.SiteRepository;
import com.corrtec.core.setup.counterparty.CounterPartyRepository;
import com.corrtec.core.setup.country.CountryCURepository;
import com.corrtec.core.setup.country.CountryRepository;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.partbought.blockexposure.BlockPartBoughtExposure;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;

/**
 * @author ammar
 *
 */
@Component
public class PartBoughtAmmendmentComputations extends CommonComputations<PartBoughtAmmendmentModel> {

	private PartBoughtAmmendmentRepository partBoughtAmmendmentRepository;
	private CurrencyRepository currencyRepository;
	private BlockPartBoughtExposure blockPartBoughtExposure;
	private DAATransPartBoughtCtryExposureRepository daaPBCtryExpRepo;
	private DAATransPartBoughtCustExposureRepository daaPBCustExpRepo;
	private DAAPartBoughtPfExposureRepository daaPBPfExpRepo;

	@Autowired
	public PartBoughtAmmendmentComputations(CounterPartyRepository cpRepo, CountryRepository ctryRepo, SiteRepository siteRepo,
			CountryCURepository ctrycuRepo, CurrencyRepository curRepo, 
			PartBoughtAmmendmentRepository partBoughtAmmendmentRepository, 
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo,
			DAATransPartBoughtCtryExposureRepository daaPBCtryExpRepo,
			DAATransPartBoughtCustExposureRepository daaPBCustExpRepo,
			BlockPartBoughtExposure blockPartBoughtExposure,
			DAAPartBoughtPfExposureRepository daaPBPfExpRepo) {
		
		super(cpRepo, ctryRepo, siteRepo, ctrycuRepo, curRepo, ruleExecutorRepo);
		this.partBoughtAmmendmentRepository = partBoughtAmmendmentRepository;
		this.currencyRepository = curRepo;
		this.daaPBCtryExpRepo = daaPBCtryExpRepo;
		this.daaPBCustExpRepo = daaPBCustExpRepo;
		this.blockPartBoughtExposure = blockPartBoughtExposure;
		this.daaPBPfExpRepo = daaPBPfExpRepo;
		
	}

	@Override
	public boolean CalculateExposureAmounts(PartBoughtAmmendmentModel modelObject) {
		/*
		 * Calculate the Deal balance, Max. Trans Amount, and all counter values here
		 * CVs should be calculated using the base.CalculateCounterValue() method
		 */
		// TODO Auto-generated method stub

		BigDecimal ccyRate = currencyRepository.findBySysSeq(modelObject.getCcySysSeq()).getAvgRate();
		modelObject.setAmountCv(BigDecimal
				.valueOf(CalculateCounterValue(modelObject.getAmount().doubleValue(), ccyRate.doubleValue())));
		modelObject.setBalAmountCv(BigDecimal
				.valueOf(CalculateCounterValue(modelObject.getBalAmount().doubleValue(), ccyRate.doubleValue())));
		modelObject.setMaxTrxAmountCv(BigDecimal
				.valueOf(CalculateCounterValue(modelObject.getMaxTrxAmount().doubleValue(), ccyRate.doubleValue())));
		modelObject.setPurchaseAmountCv(BigDecimal
				.valueOf(CalculateCounterValue(modelObject.getPurchaseAmount().doubleValue(), ccyRate.doubleValue())));
//		modelObject.setPrevBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getPrevBalAmount().doubleValue(), ccyRate.doubleValue())));
//		modelObject.setBidDetchAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBidDetchAmount().doubleValue(), ccyRate.doubleValue())));

		return true;
	}

	@Override
	public boolean CalculateDates(PartBoughtAmmendmentModel modelObject) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public int updateParentDealVersionForChildUpdates(Long prntDealSysSeq, int prntDealCurVersionNo) {
		// TODO Auto-generated method stub
		int iResult = partBoughtAmmendmentRepository.updatePrntDealVersionForChildUpates(prntDealSysSeq, prntDealCurVersionNo);
		return iResult;
	}

	@Override
	public VersionCheckingDto fetchParentDealVersionForConcurrencyCheck(Long prntDealSysSeq) {
		VersionCheckingDto versionDto = partBoughtAmmendmentRepository.fetchPrntDealVersionForConcurrencyCheck(prntDealSysSeq);
		return versionDto;
	}
	
	public boolean blockExposureAmnt(DAADealInfoDto daaDealInfoDto)
	{
		//System.out.println("INSIDE BLOCK EXP SYSSYQ" + daaDealInfoDto.getDealSysSeq());
		
		List<DAATransPartBoughtCustExposureModel> lstDAATransPartBoughtCustExposureModel = daaPBCustExpRepo.getDAAPBCustExposureModel(daaDealInfoDto.getDealSysSeq());
		
		List<DAATransPartBoughtCtryExposureModel> lstDAATransPartBoughtCtryExposureModel = daaPBCtryExpRepo.getDAAPBCtryExposureModel(daaDealInfoDto.getDealSysSeq());
		
		List<DAAPartBoughtPfExposureModel> lstDAAPartBoughtPfExposureModel = daaPBPfExpRepo.getDAAPBPfExposureModel(daaDealInfoDto.getDealSysSeq());
		
		
		//System.out.println(lstDAATransCtryExposureModel.size() + "SIZE 2");
		
		//System.out.println("ABDUL HADI CUST-> " + lstDAATransCustExposureModel.get(1).toString());
		//System.out.println("ABDUL HADI CTRY-> " + lstDAATransCtryExposureModel.get(0).toString());
		
		if(daaDealInfoDto != null)
		{
			System.out.println("INSIDE IF");
			lstDAATransPartBoughtCtryExposureModel = blockPartBoughtExposure.BlockCtryExposure(lstDAATransPartBoughtCtryExposureModel,daaDealInfoDto);
			lstDAATransPartBoughtCustExposureModel = blockPartBoughtExposure.BlockCustExposure(lstDAATransPartBoughtCustExposureModel,daaDealInfoDto);
			lstDAAPartBoughtPfExposureModel = blockPartBoughtExposure.BlockPfExposure(lstDAAPartBoughtPfExposureModel, daaDealInfoDto);
			daaPBCustExpRepo.saveAll(lstDAATransPartBoughtCustExposureModel);
			daaPBCtryExpRepo.saveAll(lstDAATransPartBoughtCtryExposureModel);
			
			return true;
		}
		return false;	
		
		
	}
	
	
	

}
