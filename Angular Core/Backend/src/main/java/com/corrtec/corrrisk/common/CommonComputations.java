/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseObject;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.site.SiteRepository;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterparty.CounterPartyRepository;
import com.corrtec.core.setup.country.CountryCUModel;
import com.corrtec.core.setup.country.CountryCURepository;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryRepository;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;

/**
 * Class for performing generic computations used in all operations objects. It
 * has generic methods with their implementations as well (to be used in all
 * derived / child classes), as well as abstract methods (These are specific
 * methods which must be present in the derived / child classes) because each
 * entity has separate business computation logic.
 * 
 * @author Asad Sheikh
 * @param <T>
 * @param <T>
 */
@Component
public abstract class CommonComputations<T> extends BaseObject {

	private static final Logger logger = LoggerFactory.getLogger(CommonComputations.class);

	CounterPartyRepository cpRepository;
	CountryRepository ctryRepository;
	SiteRepository siteRepository;
	CountryCURepository ctryCuRepository;
	CurrencyRepository currencyRepository;
	RuleEngineExecutorRepository ruleEngineExecutorRepository;
	
	@Autowired
	public CommonComputations(CounterPartyRepository cpRepo, CountryRepository ctryRepo, SiteRepository siteRepo,
			CountryCURepository ctrycuRepo, CurrencyRepository curRepo,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo) {
		
		this.cpRepository = cpRepo;
		this.ctryRepository = ctryRepo;
		this.siteRepository = siteRepo;
		this.ctryCuRepository = ctrycuRepo;
		this.currencyRepository = curRepo;
		this.ruleEngineExecutorRepository = ruleExecutorRepo;
		
	}

	/**
	 * This would be the main entry point method for the computations in each
	 * operations entity. Specific implementation needs to be done in the derived /
	 * child class.
	 * 
	 * @author Asad Sheikh
	 */
	public boolean PerformComputations(T modelObject) {

		boolean bResult;

		bResult = this.CalculateExposureAmounts(modelObject);

		bResult = this.CalculateDates(modelObject);

		return bResult;

	};

	/**
	 * This would be the main method for the calculation of amounts, and exposure
	 * related amounts. Specific implementation needs to be done in the derived /
	 * child class.
	 * 
	 * @author Asad Sheikh
	 * @param <T>
	 * @see com.corrtec.corrrisk.transaction.TransactionService
	 * @see com.corrtec.corrrisk.transaction.TransComputations
	 */
	// TODO: Exposure amount should be deal specific or generic in nature. TBD?
	// TODO: If it is generic then a Dto should be used instead of a model object.
	public abstract boolean CalculateExposureAmounts(T modelObject);

	/**
	 * This method calculates the different dates of a deal type (using it's own
	 * parameters for date calculations)
	 * 
	 * @author Asad Sheikh
	 * @param <T>
	 * 
	 */
	public abstract boolean CalculateDates(T modelObject);

	/**
	 * This method updates the version number (for concurrency control) of a parent
	 * deal. It must be invoked after fetching the current version (from the
	 * Repository (custom) methods).
	 * 
	 * @param prntDealSysSeq       System sequence number.
	 * @param prntDealCurVersionNo Current version number as fetched in the
	 *                             {@link VersionCheckingDto VesionCheckingDto}
	 * @return Number of records updated (Must be greater than zero)
	 */
	public abstract int updateParentDealVersionForChildUpdates(Long prntDealSysSeq, int prntDealCurVersionNo);
	
	/**
	 * This method fetches the current / repository version of a parent deal using
	 * custom repository method.
	 * 
	 * @param prntDealSysSeq System sequence number.
	 * @return A Dto containing parent deal's system sequence and repository version
	 *         number (i.e. the current DB version number)
	 */
	public abstract VersionCheckingDto fetchParentDealVersionForConcurrencyCheck(Long prntDealSysSeq);

	/**
	 * This method calculates the counter value (in base currency) based on a
	 * provided ccyRate if exists
	 * 
	 * @param inputValue
	 * @param ccyRate
	 * @return
	 * @author Asad Sheikh
	 */
	protected double CalculateCounterValue(double inputValue, double ccyRate) {
		return (inputValue / ccyRate);
	}

	/**
	 * This method calculates the counter value (in base currency) based on a
	 * provided cureency. The recent rates of that currency would be fetched from
	 * the repository (CurrencyRepository) and the rates would be used to calculate
	 * counter value.
	 * 
	 * @author Asad Sheikh
	 * @see com.corrtec.core.setup.currency.CurrencyRepository
	 * @see com.corrtec.core.setup.currency.CurrencyModel
	 */
	protected double CalculateCounterValue(double inputValue, Long ccySysSeq) {

		double ccyRate = 1.0;
		double ccyConvertedAmount = 0.0;
		// TODO: Fetch currency rate for currency repository (for ccySysSeq) and use it
		// for calculation

//		CurrencyModel model = currencyRepository.findBySysSeq(ccySysSeq);
//		ccyRate = model.getAvgRate().doubleValue();

		ccyConvertedAmount = inputValue / ccyRate;

		return ccyConvertedAmount;
	}

	/**
	 * This method performs concurrency checks (by version comparison) and the
	 * version increment in the repository. This is done by invoking
	 * {@link #fetchParentDealVersionForConcurrencyCheck(Long) FetchCurrentversion}
	 * and {@link #updateParentDealVersionForChildUpdates(Long, int)
	 * updateParentversion} abstract methods. <b> This is a common method and can be
	 * used by all deal types. (Both for Operational actions like Approve, Submit
	 * etc) and for child updates (like Collateral, Income, Guarantor etc). </b>
	 * 
	 * @param prntDealSysSeq            System sequence number.
	 * @param prntDealPreviousVersionNo Previous version number as sent from the UI
	 *                                  / client.
	 * @return A boolean indicating whether a concurrency check and update was
	 *         successful or not.
	 * @see CommonComputations#fetchParentDealVersionForConcurrencyCheck(Long)
	 *      fetchParentDealVersionForConcurrencyCheck
	 * @see #updateParentDealVersionForChildUpdates(Long, int)
	 *      updateParentDealVersionForChildUpates
	 */
	public boolean PerformConcurrenyCheckAndUpdateVersion(Long prntDealSysSeq, int prntDealPreviousVersionNo) {

		boolean bResult;
		bResult = true;

		VersionCheckingDto versionCheckDto = this.fetchParentDealVersionForConcurrencyCheck(prntDealSysSeq);

		if (prntDealPreviousVersionNo != versionCheckDto.getRepoVersionNo()) {
			bResult = false;
			// If version check fails then throw an exception (Another user modified
			// exception)
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		int iCount = this.updateParentDealVersionForChildUpdates(prntDealSysSeq, versionCheckDto.getRepoVersionNo());
		if (iCount == 0) {
			bResult = false;
			// TODO: Write code to thrown an exception (No record updated... something like
			// that)
			System.out.println("ZERO record updated by version update query");
		}

		return bResult;
	}
	
	

	/**
	 * This method is used to perform deal pre-Save calculation and identification
	 * of all basic information for a counter party (of a deal). <br>
	 * Details like DCR, ICR, ICR2, Customer Group, Counter Party Tier, UCR etc are
	 * determined in this method. <br>
	 * Due to heavy data loading in this method, it is kept as Non Transactional.
	 * 
	 * @author Asad Sheikh
	 * @param counterPartyID This is the counter party, for which details need to be
	 *                       fetched & all other necessary calculations be
	 *                       performed.
	 * @return A Dto containing all CP related details and its parent.
	 * @see CPViewMoreDetailDto
	 */

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CPViewMoreDetailDto FindBasicInfoForCounterParty(Long counterPartyID, Long branchID) {

		CPViewMoreDetailDto dtoOut;
		dtoOut = new CPViewMoreDetailDto();

		Optional<CounterPartyModel> cpModelTemp = cpRepository.findById(counterPartyID);
		cpModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		Long icrSysSeq, icr2SysSeq, pcpSysSeq;
		long dcrSysSeq, custSysSeq;
		long leSysSeq, cuSysSeq;

		CounterPartyModel cpModel = cpModelTemp.get();

		// 1. Setting CounterParty related fields
		dtoOut.setCpSysSeq(cpModel.getSysSeq());
		dtoOut.setCpCode(cpModel.getCbcode());
		dtoOut.setCpName(cpModel.getCbname());
		dtoOut.setCpUcrCode(cpModel.getUcrModel().getUcrCode());

		dtoOut.setCpIsLclRisk(0);
		dtoOut.setCpCbtierSysSeq((long) cpModel.getCbtierSysSeq());
		dtoOut.setCpCustGrpSysSeq((long) cpModel.getCustgrpSysSeq());
		dtoOut.setCpCustGrpName(cpModel.getCustgrpModel().getCustomerGroupName());

		dtoOut.setCpCpTierCode(cpModel.getCbtierModel().getCptierCode());
		dtoOut.setCpCpTierName(cpModel.getCbtierModel().getCptierName());

		dtoOut.setCpCpTypeCode(cpModel.getCptModel().getCptypeCode());
		dtoOut.setCpCpTypeName(cpModel.getCptModel().getCptypeName());

		// 2. Setting Customer related fields
		// 2.1 - If this Counter Party is a Branch Office then lookup parent HO's fields
		// using the ctrprtyModel property of the Counter Party model object.
		if (cpModel.getCbtype().equals("BR")) {
			custSysSeq = (long) cpModel.getPrntCbSysSeq(); // Storing for further usage (below)

			dtoOut.setCustSysSeq((long) cpModel.getPrntCbSysSeq());
			dtoOut.setCustCode(cpModel.getCtrprtyModel().getCbcode());
			dtoOut.setCustName(cpModel.getCtrprtyModel().getCbname());
			dtoOut.setCustUcrCode(cpModel.getCtrprtyModel().getUcrModel().getUcrCode());

			dtoOut.setCustIsLclRisk(0);
			dtoOut.setCustCbtierSysSeq((long) cpModel.getCtrprtyModel().getCbtierSysSeq());
			dtoOut.setCustCustGrpSysSeq((long) cpModel.getCtrprtyModel().getCustgrpSysSeq());
			dtoOut.setCustCustGrpName(cpModel.getCtrprtyModel().getCustgrpModel().getCustomerGroupName());

		}
		// 2.2 - If it is a Head Office, then it is it's own Customer.
		else {
			custSysSeq = cpModel.getSysSeq(); // Same as Branch's Sys Seq
			dtoOut.setCustSysSeq(cpModel.getSysSeq());
			
			// Code inserted as per Bushra's request - Bug no. 978 - Customer fields empty if CP = CUST
			// All display fields (codes and names set as empty if above is true)
			dtoOut.setCustCode("");
			dtoOut.setCustName("");
			dtoOut.setCustUcrCode("");

			dtoOut.setCustIsLclRisk(0);
			dtoOut.setCustCbtierSysSeq((long) cpModel.getCbtierSysSeq());
			dtoOut.setCustCustGrpSysSeq((long) cpModel.getCustgrpSysSeq());
			dtoOut.setCustCustGrpName("");
			
			/*
				// Code commented as per Bushra's request - Bug no. 978 - Customer fields empty if CP = CUST
				dtoOut.setCustCode(cpModel.getCbcode());
				dtoOut.setCustName(cpModel.getCbname());
				dtoOut.setCustUcrCode(cpModel.getUcrModel().getUcrCode());

				dtoOut.setCustIsLclRisk(0);
				dtoOut.setCustCbtierSysSeq((long) cpModel.getCbtierSysSeq());
				dtoOut.setCustCustGrpSysSeq((long) cpModel.getCustgrpSysSeq());
				dtoOut.setCustCustGrpName(cpModel.getCustgrpModel().getCustomerGroupName());
			*/
		}

		// This is a mandatory call to determine DCR and ICR based on policy parameters
		DetermineDCRAndICR(custSysSeq, cpModel, dtoOut);

		// 3. Setting DCR related fields.
		Optional<CountryModel> ctryModelTemp = ctryRepository.findById(dtoOut.getDcrSysSeq());
		ctryModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		CountryModel ctryModel = ctryModelTemp.get();
		dcrSysSeq = ctryModel.getSysSeq();

		dtoOut.setDcrSysSeq(ctryModel.getSysSeq());
		dtoOut.setDcrCode(ctryModel.getCtryCode());
		dtoOut.setDcrName(ctryModel.getCtryName());
		dtoOut.setDcrUcrCode(ctryModel.getUcrModel().getUcrCode());
		dtoOut.setDcrRegionName(ctryModel.getRegion().getRegionName());

		dtoOut.setDcrIsLclRisk(0);
		// For DCR and ICR, the CB Tier and Customer Group should be the same as that
		// of the Counter Party's data respectively.
		dtoOut.setDcrCbtierSysSeq((long) cpModel.getCbtierSysSeq());
		dtoOut.setDcrCustGrpSysSeq((long) cpModel.getCustgrpSysSeq());
		dtoOut.setDcrCustGrpName(cpModel.getCustgrpModel().getCustomerGroupName());

		ctryModelTemp = null;
		ctryModel = null;

		// 4. Setting ICR related values (if applicable)
		// If DCR and ICR are the same, then set ICR as null or N/A
		if (dtoOut.getDcrSysSeq() == dtoOut.getIcrSysSeq()) {
			logger.info("ICR set as ZERO");
			dtoOut.setIcrSysSeq(null);
		}

		if (dtoOut.getIcrSysSeq() != null) {

			icrSysSeq = dtoOut.getIcrSysSeq();

			ctryModelTemp = ctryRepository.findById(icrSysSeq.longValue());
			ctryModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

			ctryModel = ctryModelTemp.get();

			dtoOut.setIcrSysSeq(ctryModel.getSysSeq());
			dtoOut.setIcrCode(ctryModel.getCtryCode());
			dtoOut.setIcrName(ctryModel.getCtryName());
			dtoOut.setIcrUcrCode(ctryModel.getUcrModel().getUcrCode());
			dtoOut.setIcrRegionName(ctryModel.getRegion().getRegionName());

			dtoOut.setIcrIsLclRisk(0);
			// For DCR and ICR, the CB Tier and Customer Group should be the same as that
			// of the Counter Party's data respectively.
			dtoOut.setIcrCbtierSysSeq((long) cpModel.getCbtierSysSeq());
			dtoOut.setIcrCustGrpSysSeq((long) cpModel.getCustgrpSysSeq());
			dtoOut.setIcrCustGrpName(cpModel.getCustgrpModel().getCustomerGroupName());

		}

		// 5. Setting PCP related values (if applicable)
		// Check if Parent Office exists for a Counter Party (It is a Long object type
		// and can be checked for null)
		if ((cpModel.getCbtype().equals("HO") && cpModel.getPrntCbSysSeq() != null)
				|| (cpModel.getCbtype().equals("BR") && cpModel.getCtrprtyModel().getPrntCbSysSeq() != null)) {

			// Parent HO
			if (cpModel.getCbtype().equals("HO")) {
				pcpSysSeq = cpModel.getPrntCbSysSeq();
			} else { // Counter Party Parent HO's Parent
				pcpSysSeq = cpModel.getCtrprtyModel().getPrntCbSysSeq();
			}

			Optional<CounterPartyModel> pcpModelTemp = cpRepository.findById(pcpSysSeq.longValue());
			pcpModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

			CounterPartyModel pcpModel = pcpModelTemp.get();

			dtoOut.setPcpSysSeq(pcpModel.getSysSeq());
			dtoOut.setPcpCode(pcpModel.getCbcode());
			dtoOut.setPcpName(pcpModel.getCbname());
			dtoOut.setPcpUcrCode(pcpModel.getUcrModel().getUcrCode());

			dtoOut.setPcpIsLclRisk(0);

			dtoOut.setPcpCbtierSysSeq((long) pcpModel.getCbtierSysSeq());
			dtoOut.setPcpCustGrpSysSeq((long) pcpModel.getCustgrpSysSeq());
			dtoOut.setPcpCustGrpName(pcpModel.getCustgrpModel().getCustomerGroupName());

			ctryModel = null;
			ctryModelTemp = null;

			// 6. Setting ICR2 related values (if applicable)
			icr2SysSeq = pcpModel.getCtrySysSeq();
			dtoOut.setIcr2SysSeq(icr2SysSeq); //This step is mandatory
			
			// If DCR or ICR matches ICR2 then set ICR2 as null or N/A
			if ((dtoOut.getDcrSysSeq() == icr2SysSeq) || (dtoOut.getIcrSysSeq() == icr2SysSeq)) {
				dtoOut.setIcr2SysSeq(null);
			}

			if (dtoOut.getIcr2SysSeq() != null)
			{

				ctryModelTemp = ctryRepository.findById(icr2SysSeq.longValue());
				ctryModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

				ctryModel = ctryModelTemp.get();

				//Special check - If ICR is null or N/A Either DUE TO 1) same as DCR or 2) Counter Party = Customer
				// Set ICR2 related data in the ICR fields
				if (dtoOut.getIcrSysSeq() == null && dtoOut.getIcr2SysSeq() != null) {
					
					dtoOut.setIcrSysSeq(ctryModel.getSysSeq());
					dtoOut.setIcrCode(ctryModel.getCtryCode());
					dtoOut.setIcrName(ctryModel.getCtryName());
					dtoOut.setIcrUcrCode(ctryModel.getUcrModel().getUcrCode());
					dtoOut.setIcrRegionName(ctryModel.getRegion().getRegionName());

					dtoOut.setIcrIsLclRisk(0);
					// For DCR and ICR, the CB Tier and Customer Group should be the same as that
					// of the Parent Office's data respectively.
					dtoOut.setIcrCbtierSysSeq((long) pcpModel.getCbtierSysSeq());
					dtoOut.setIcrCustGrpSysSeq((long) pcpModel.getCustgrpSysSeq());
					dtoOut.setIcrCustGrpName(pcpModel.getCustgrpModel().getCustomerGroupName());
					
					dtoOut.setIcr2SysSeq(null); //This must be done to let UI/FE know
				}
				//else it is a normal case when ICR and ICR2 are two different countries
				else {
					dtoOut.setIcr2SysSeq(ctryModel.getSysSeq());
					dtoOut.setIcr2Code(ctryModel.getCtryCode());
					dtoOut.setIcr2Name(ctryModel.getCtryName());
					dtoOut.setIcr2UcrCode(ctryModel.getUcrModel().getUcrCode());
					dtoOut.setIcr2RegionName(ctryModel.getRegion().getRegionName());

					dtoOut.setIcr2IsLclRisk(0);
					// For DCR and ICR, the CB Tier and Customer Group should be the same as that
					// of the Parent Office's data respectively.
					dtoOut.setIcr2CbtierSysSeq((long) pcpModel.getCbtierSysSeq());
					dtoOut.setIcr2CustGrpSysSeq((long) pcpModel.getCustgrpSysSeq());
					dtoOut.setIcr2CustGrpName(pcpModel.getCustgrpModel().getCustomerGroupName());
				}	

			}

		}

		// 7. Setting Legal Entity related data.
		Optional<SiteModel> siteModelTemp = siteRepository.findById(branchID);
		siteModelTemp.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		SiteModel siteModel = siteModelTemp.get();

		leSysSeq = (long) siteModel.getLeSysSeq();

		dtoOut.setLeSysSeq((long) siteModel.getLeSysSeq());
		dtoOut.setLeCode(siteModel.getLeModel().getLeCode());
		dtoOut.setLeName(siteModel.getLeModel().getLeName());

		// 8. Setting Controlling Unit (CU) for a deal.
		// Searching for CU, based on Deal's DCRSysSeq and Branch's Legal Entity.
		// This search needs to be performed in the CountryCURepository (i.e. CTRYCU
		// table)
		Optional<CountryCUModel> cuModelTemp = ctryCuRepository.findByCtrySysSeqEqualsAndCuLeSysSeqEquals(dcrSysSeq,
				leSysSeq);
		cuModelTemp.orElseThrow(() -> new CorrCustomException("genOp.cuNotDefinedForLE", null));

		CountryCUModel cuModel = cuModelTemp.get();

		dtoOut.setCuSysSeq(cuModel.getCu().getSysSeq());
		dtoOut.setCuCode(cuModel.getCu().getCuCode());
		dtoOut.setCuName(cuModel.getCu().getCuName());

		return dtoOut;

	}

	/*
	 * This method determines the DCR and ICR of a deal (based on Counter Party ID
	 * and by using a combination of business policy parameters.
	 */
	private void DetermineDCRAndICR(long custSysSeq, CounterPartyModel cpModel, CPViewMoreDetailDto dtoOut) {

		// TODO: Add specific code for using Business Policy parameters

		// In the case, when there is no separate Head Office (for Deal's Counter Party)
		if (cpModel.getSysSeq() == custSysSeq) {
			dtoOut.setDcrSysSeq(cpModel.getCtrySysSeq());
			dtoOut.setIcrSysSeq(cpModel.getCtrySysSeq()); // No ICR
		} else {
			dtoOut.setDcrSysSeq(cpModel.getCtrySysSeq());
			dtoOut.setIcrSysSeq(cpModel.getCtrprtyModel().getCtrySysSeq());
		}

		// TODO: Add code for ICR2 as well
		// dtoOut.setIcr2SysSeq(USE_CALCULATED_SYS_SEQ_HERE);

	}

	/**
	 * 
	 * @param dateToConvert
	 * @return
	 */
	public static LocalDate convertToLocalDate(Date dateToConvert) {
		return dateToConvert.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	}

	public static Long CalculateDealTenor(EnumDealType dealType, Date startDate, Date maturityDate) {

//		TODO - parameters consideration need to be implemented
//		systemDate vs startDate
//		plusOne consideration

		LocalDate startDateLocal = convertToLocalDate(startDate);
		LocalDate maturityDateLocal = convertToLocalDate(maturityDate);
		LocalDate businessDateLocal = convertToLocalDate(new Date());

		Long dealTenor = null;

		if (dealType == EnumDealType.T || dealType == EnumDealType.TA) {
			dealTenor = ChronoUnit.DAYS.between(businessDateLocal, maturityDateLocal);

		} else if (dealType == EnumDealType.PB || dealType == EnumDealType.PBA) {
			dealTenor = ChronoUnit.DAYS.between(businessDateLocal, maturityDateLocal);

		} else if (dealType == EnumDealType.D || dealType == EnumDealType.DA) {
			dealTenor = ChronoUnit.DAYS.between(businessDateLocal, maturityDateLocal);

		}

		if (dealTenor == null) {
			throw new CorrCustomException("daa.dealTenorCalculationFailed", null);
		}

		return dealTenor;
	}

	/**
	 * This method associates a deal with Portfolio caps by calling the appropriate rule engine stored procedures.
	 * @param dealSysSeq
	 * @param dealTypeSysSeq
	 * @return
	 */
	
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	public Iterable<PortfolioLimitModel> AssociatePortfolioCaps(long dealSysSeq, int dealTypeSysSeq) {
		
		Iterable<PortfolioLimitModel> dealPortfolioBinding = ruleEngineExecutorRepository.SearchApplicablePortfolioCaps(dealSysSeq, dealTypeSysSeq);
		return dealPortfolioBinding;
	}
	
	/**
	 * This method associates a deal with Contingent External Condition Sets by calling the appropriate rule engine stored procedures.
	 * @param dealSysSeq
	 * @param dealTypeSysSeq
	 * @param agreementSysSeq
	 * @param underwriterSysSeq
	 * @return
	 */
	public Iterable<ContingentConditionSetModel> AssociateContingentExtConditionSet(long dealSysSeq, long dealTypeSysSeq, long agreementSysSeq, long underwriterSysSeq) {
		
		Iterable<ContingentConditionSetModel> dealContingentBinding = ruleEngineExecutorRepository.SearchApplicableContingentExtLimit(dealSysSeq, dealTypeSysSeq, agreementSysSeq, underwriterSysSeq);
		return dealContingentBinding;
	}
	
	/**
	 * This method provides a list of applicable Agreement Limits (master) which can be bound / used for a distribution, based on 
	 * condition sets defined. It does this by calling the appropriate rule engine stored procedures. 
	 * @param dealSysSeq
	 * @param dealTypeSysSeq
	 * @return
	 */
	
	public Iterable<AgreementLimitModel> getAgreementForDistributionLookup(long dealSysSeq, int dealTypeSysSeq) {
		
		Iterable<AgreementLimitModel> dealContingentBinding = ruleEngineExecutorRepository.SearchApplicableAgreementForLookUp(dealSysSeq, dealTypeSysSeq);
		return dealContingentBinding;
	}

	/**
	 * This method provides a list of applicable under writers which can be bound / used for a distribution, based on 
	 * condition sets defined for underwriters. It does this by calling the appropriate rule engine stored procedures. 
	 * @param dealSysSeq
	 * @param dealTypeSysSeq
	 * @param agreementSysSeq
	 * @return
	 */
	
	public Iterable<ExternalLimitModel> getApplicableUnderwriterForDistributionLookup(long dealSysSeq, int dealTypeSysSeq, long agreementSysSeq) {

		Iterable<ExternalLimitModel> dealUWBinding = ruleEngineExecutorRepository.SearchApplicableUnderwriterForLookUp(dealSysSeq, dealTypeSysSeq, agreementSysSeq);
		return dealUWBinding;
		
	}
	
	/**
	 * This method consolidates Customer, Country, and Portfolio Exposure Amounts (of a deal) into
	 * a single List.
	 * It also apply some basic checks for adjusting Gross and Net exposure fields within the Dto.
	 * And for the creation of a Header (exposure Row header) for each actor's exposure.
	 * @param dtoDAAExpCtry A list of {@link com.corrtec.corrrisk.daa.common.DAALimitExposureDto DAALimitExposureDto} containing country exposures.
	 * @param dtoDAAExpCust A list of DAALimitExposureDto containing customer exposures.
	 * @return A consolidated list of exposures in a list of Dto Objects.
	 * @see com.corrtec.corrrisk.daa.common.DAALimitExposureDto
	 * @see com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel
	 * @see com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel
	 */
	public List<DAALimitExposureDto> MergeCtryAndCustAndPfExposures(List<DAALimitExposureDto> dtoDAAExpCtry,
			List<DAALimitExposureDto> dtoDAAExpCust) {
		
		String gridHeaderTemp;
		List<DAALimitExposureDto> dtoConsolidatedExposure = new ArrayList<DAALimitExposureDto>();
		
		
		//Iterating All Customer exposures and inserting / appending these into the new consolidated list of Dtos.
		for (DAALimitExposureDto dtoPerCustomerExp : dtoDAAExpCust) {
			
			// For Gross limits, copy the Gross exposures (which are fetched from the repository 
			// into the exposureAmount2 and exposureAmountCv2 fields; 
			// into the Dto (main) exposure fields; i.e. exposureAmount and exposureAmountCv 
			if (dtoPerCustomerExp.getIsGrossLmt() == GlobalConstants.BYTE_TRUE) {
				dtoPerCustomerExp.setExposureAmount(dtoPerCustomerExp.getExposureAmount2());
				dtoPerCustomerExp.setExposureAmountCv(dtoPerCustomerExp.getExposureAmountCv2());
			}
			
			gridHeaderTemp = dtoPerCustomerExp.getDealDAActorTypeName() + " : " + dtoPerCustomerExp.getDealDAActorName();
			dtoPerCustomerExp.setGridHeader(gridHeaderTemp);
			
			dtoConsolidatedExposure.add(dtoPerCustomerExp);
			
		}
		
		//Iterating All Country exposures and inserting / appending these into the new consolidated list of Dtos.
		for (DAALimitExposureDto dtoPerCtryExp : dtoDAAExpCtry) {
			
			// For Gross limits, copy the Gross exposures (which are fetched from the repository 
			// into the exposureAmount2 and exposureAmountCv2 fields; 
			// into the Dto (main) exposure fields; i.e. exposureAmount and exposureAmountCv
			if (dtoPerCtryExp.getIsGrossLmt() == GlobalConstants.BYTE_TRUE) {
				dtoPerCtryExp.setExposureAmount(dtoPerCtryExp.getExposureAmount2());
				dtoPerCtryExp.setExposureAmountCv(dtoPerCtryExp.getExposureAmountCv2());
			}
			
			gridHeaderTemp = dtoPerCtryExp.getDealDAActorTypeName() + " : " + dtoPerCtryExp.getDealDAActorName();
			dtoPerCtryExp.setGridHeader(gridHeaderTemp);
			
			dtoConsolidatedExposure.add(dtoPerCtryExp);
			
		}
		
		return dtoConsolidatedExposure;
	}

	
}
