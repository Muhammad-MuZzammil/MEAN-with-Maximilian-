package com.corrtec.corrrisk.transactionamendment;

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
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;

@Component
public class TransAmendComputations extends CommonComputations<TransactionAmendmentModel> {

	private TransactionAmendmentRepository transactionAmendmentRepository;
	private CurrencyRepository currencyRepository;

	// Exposure Work
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private BlockTransExposure blockTransExposure;
	//

	@Autowired
	public TransAmendComputations(CounterPartyRepository cpRepo, CountryRepository ctryRepo, SiteRepository siteRepo,
			CountryCURepository ctryCuRepo, CurrencyRepository currRepo, TransactionAmendmentRepository trxRepo,
			DAATransCtryExposureRepository daaTransCtryExposureRepository,
			DAATransCustExposureRepository daaTransCustExposureRepository, BlockTransExposure blockTransExposure,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo,
			DAATransPfExposureRepository daaTransPfExposureRepository) {

		super(cpRepo, ctryRepo, siteRepo, ctryCuRepo, currRepo, ruleExecutorRepo);
		this.transactionAmendmentRepository = trxRepo;
		this.currencyRepository = currRepo;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.blockTransExposure = blockTransExposure;
		this.daaTransPfExposureRepository = daaTransPfExposureRepository;

	}

	@Override
	public boolean CalculateExposureAmounts(TransactionAmendmentModel modelObject) {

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
//			modelObject.setPrevBalAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getPrevBalAmount().doubleValue(), ccyRate.doubleValue())));
//			modelObject.setBidDetchAmountCv(BigDecimal.valueOf(CalculateCounterValue(modelObject.getBidDetchAmount().doubleValue(), ccyRate.doubleValue())));

		return false;
	}

	@Override
	public int updateParentDealVersionForChildUpdates(Long prntDealSysSeq, int prntDealCurVersionNo) {
		// TODO Auto-generated method stub
		int iResult = transactionAmendmentRepository.updatePrntDealVersionForChildUpates(prntDealSysSeq, prntDealCurVersionNo);
		return iResult;

	}

	@Override
	public VersionCheckingDto fetchParentDealVersionForConcurrencyCheck(Long prntDealSysSeq) {
		VersionCheckingDto versionDto = transactionAmendmentRepository.fetchPrntDealVersionForConcurrencyCheck(prntDealSysSeq);
		return versionDto;
	}

	@Override
	public boolean CalculateDates(TransactionAmendmentModel modelObject) {
		// TODO Auto-generated method stub
		return false;
	}

}
