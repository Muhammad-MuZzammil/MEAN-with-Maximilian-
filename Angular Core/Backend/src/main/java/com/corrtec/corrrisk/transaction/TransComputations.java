/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.security.site.SiteRepository;
import com.corrtec.core.setup.counterparty.CounterPartyRepository;
import com.corrtec.core.setup.country.CountryCURepository;
import com.corrtec.core.setup.country.CountryRepository;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.DealActionGeneric;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;

/**
 * Class for performing TRANSACTION RELATED computations. It extends
 * CommonComputations common class. Any extended functionality needs to be added
 * (in a new method) or should be overridden.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.corrrisk.common.CommonComputations
 */
@Component
public class TransComputations extends CommonComputations<TransactionModel> {

	private TransactionRepository transRepository;
	private CurrencyRepository currencyRepository;
	
	
	//Exposure Work
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private BlockTransExposure blockTransExposure;
	//

	@Autowired
	public TransComputations(CounterPartyRepository cpRepo, CountryRepository ctryRepo, SiteRepository siteRepo,
			CountryCURepository ctryCuRepo, CurrencyRepository currRepo, 
			TransactionRepository trxRepo,
			DAATransCtryExposureRepository daaTransCtryExposureRepository,
			DAATransCustExposureRepository daaTransCustExposureRepository,BlockTransExposure blockTransExposure,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo,
			DAATransPfExposureRepository daaTransPfExposureRepository){
		
		super(cpRepo, ctryRepo, siteRepo, ctryCuRepo, currRepo, ruleExecutorRepo);
		this.transRepository = trxRepo;
		this.currencyRepository = currRepo;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.blockTransExposure = blockTransExposure;
		this.daaTransPfExposureRepository = daaTransPfExposureRepository;
		
	}

	@Override
	public boolean CalculateExposureAmounts(TransactionModel modelObject) {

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
//		modelObject.setPrevBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getPrevBalAmount().doubleValue(), ccyRate.doubleValue())));
//		modelObject.setBidDetchAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBidDetchAmount().doubleValue(), ccyRate.doubleValue())));

		return true;
	}

	@Override
	public boolean CalculateDates(TransactionModel modelObject) {
		/*
		 * 1.1 - Calculate Tenor Days (using Exposure And Maturity dates) if set as
		 * zero. (Check UI as well) Also check the Auto Liquidate after days and
		 * consider the Open Ended flag.
		 */

		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public int updateParentDealVersionForChildUpdates(Long prntDealSysSeq, int prntDealCurVersionNo) {

		int iResult = transRepository.updatePrntDealVersionForChildUpates(prntDealSysSeq, prntDealCurVersionNo);
		return iResult;

	}
	
	public int updateComGuarantorAmt(Long prntDealSysSeq, BigDecimal cumGuarantorAmt, BigDecimal cumGuarantorAmtCv) {

		int iResult = transRepository.updatePrntCumGuarAmnt(prntDealSysSeq, cumGuarantorAmt, cumGuarantorAmtCv);
		return iResult;

	}
	
	public int updateComCollateralAmt(Long prntDealSysSeq, BigDecimal cumCollateralAmt, BigDecimal cumCollateralAmtCv) {

		int iResult = transRepository.updatePrntCumColAmnt(prntDealSysSeq, cumCollateralAmt, cumCollateralAmtCv);
		return iResult;

	}

	@Override
	public VersionCheckingDto fetchParentDealVersionForConcurrencyCheck(Long prntDealSysSeq) {

		VersionCheckingDto versionDto = transRepository.fetchPrntDealVersionForConcurrencyCheck(prntDealSysSeq);
		return versionDto;
	}
	
	public boolean blockExposureByGuarOrCollCommAmnt(DAADealInfoDto daaDealInfoDto)
	{
		System.out.println("INSIDE BLOCK EXP SYSSYQ" + daaDealInfoDto.getDealSysSeq());
		List<DAATransCustExposureModel> lstDAATransCustExposureModel = daaTransCustExposureRepository.getDAATransCustExposureModel(daaDealInfoDto.getDealSysSeq());
		System.out.println(lstDAATransCustExposureModel.size() + "SIZE 1");
		List<DAATransCtryExposureModel> lstDAATransCtryExposureModel = daaTransCtryExposureRepository.getDAATransCtryExposureModel(daaDealInfoDto.getDealSysSeq());
		System.out.println(lstDAATransCtryExposureModel.size() + "SIZE 2");
		
		List<DAATransPfExposureModel> lstDAATransPfExposureModel = daaTransPfExposureRepository.getDAATransPfExposureModel(daaDealInfoDto.getDealSysSeq());
		
//		System.out.println("ABDUL HADI CUST-> " + lstDAATransCustExposureModel.get(1).toString());
//		System.out.println("ABDUL HADI CTRY-> " + lstDAATransCtryExposureModel.get(0).toString());
		
		if(daaDealInfoDto != null)
		{
			System.out.println("INSIDE IF");
			lstDAATransCtryExposureModel = blockTransExposure.BlockCtryExposure(lstDAATransCtryExposureModel,daaDealInfoDto);
			lstDAATransCustExposureModel = blockTransExposure.BlockCustExposure(lstDAATransCustExposureModel,daaDealInfoDto);
			
			lstDAATransPfExposureModel = blockTransExposure.BlockPfExposure(lstDAATransPfExposureModel,daaDealInfoDto);
			
			daaTransCustExposureRepository.saveAll(lstDAATransCustExposureModel);
			daaTransCtryExposureRepository.saveAll(lstDAATransCtryExposureModel);
			daaTransPfExposureRepository.saveAll(lstDAATransPfExposureModel);
			
			
			return true;
		}
		return false;	
		
		
	}

	

}
