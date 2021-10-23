/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.corrrisk.common.CollGuarDataValidation;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;

/**
 * @author asad
 *
 */
@Service
public class TransCollateralService {

	private TransCollateralRepository transCollateralRepository;
	private TransactionRepository transactionRepository;
	private TransCollateralComputationsAndValidations transCollateralComputationsAndValidations;
	private TransDataValidations transDataValidations;
	private DealActionTrans dealActionTrans;
	private CollGuarDataValidation<TransGuarantorModel,TransCollateralModel> collGuarDataValidation;
	private TransComputations transComputations;
	private TransLogService transLogger;
	private TransactionService transSerice;

	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding collateral, guarantor etc

	/**
	 * 
	 */

	@Autowired
	private Environment env;

	/**
	 * Constructor with auto wired Objects
	 * 
	 * @param transCollateralRepository
	 * @param transCollateralComputationsAndValidations
	 * @param transDataValidations
	 * @see TransCollateralRepository
	 * @see TransCollateralComputationsAndValidations
	 * @see TransDataValidations
	 */
	@Autowired
	public TransCollateralService(TransCollateralRepository transCollateralRepository,
			TransCollateralComputationsAndValidations transCollateralComputationsAndValidations,
			TransDataValidations transDataValidations, CollGuarDataValidation<TransGuarantorModel,TransCollateralModel> transCollGuarDataValidation,
			TransComputations trxComputations, TransLogService trxLogService,
			TransactionRepository transactionRepository, TransactionService transSerice,
			DealActionTrans dealActionTrans
			) {

		this.transCollateralRepository = transCollateralRepository;
		this.transCollateralComputationsAndValidations = transCollateralComputationsAndValidations;
		this.transDataValidations = transDataValidations;
		this.collGuarDataValidation = transCollGuarDataValidation;
		this.transComputations = trxComputations;
		this.transLogger = trxLogService;
		this.transactionRepository = transactionRepository;
		this.transSerice = transSerice;
		this.dealActionTrans = dealActionTrans;

		this.tableID = EnmSysTable.TRANSACTION;
	}

	/**
	 * @return List of Collaterals from TransCollateralRepository.
	 * @see TransCollateralRepository
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<TransCollateralModel> getAll() {
		// TODO Auto-generated method stub
		return transCollateralRepository.findAll();
	}

	/**
	 * @param transId
	 * @return List of Collaterals from TransCollateralRepository with respect to
	 *         parent SysSeq
	 * @see TransCollateralRepository
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransCollateralModel> getGrid(long transId) {

		taskID = EnmSysTask.VIEW;

		List<TransCollateralModel> models = transCollateralRepository.findAllByprntTransactionSysSeq(transId);

		// TODO:appLogger.info("Record grid has been fetched successfully");

		return models;
	}

	/**
	 * this method is used to request a Collateral from TransCollateralRepository.
	 * 
	 * @param transId
	 * @param id
	 * @return single Collateral from TransCollateralRepository
	 * @see TransCollateralRepository
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransCollateralModel getDetail(long transId, long id) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.VIEW;
		}

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		Optional<TransCollateralModel> modelobj = transCollateralRepository.findById(id);
		if (modelobj != null) {
			TransCollateralModel modelObject = modelobj.get();

			// fetching the sysSeq of the newly added record
			long sysSeq = modelObject.getTrxCollSysSeq();

			// createTransLog(sysSeq); // TODO: -- Log
			// appLogger.info("Transaction Collateral Record has been added successfully");

			return modelObject;

		}
		return null;
	}

	/**
	 * This method used to add a Collateral into TransCollateralRepository. This
	 * method also invokes
	 * {@link TransCollateralComputationsAndValidations#PerformComputationsAndValidations(Object)}
	 * to check Collateral validation and Calculations amd
	 * {@link TransDataValidations#performDataValidations(Long, java.math.BigDecimal)}
	 * to perform collateral and guarantor based validations.
	 * 
	 * @param transId
	 * @param modelobj
	 * @param versionNo
	 * @param sysSeq2
	 * @param type
	 * @return new added Collateral
	 * @see transCollateralRepository
	 */
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransCollateralModel add(long transId, TransCollateralModel modelobj, int versionNo, long sysSeq2,
			String type) {

		boolean bResult = false;

		taskID = EnmSysTask.ADD_COLLATERAL;

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		bResult = transCollateralComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performCollateralDataValidations(transId, modelobj.getEffCltrlAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			TransCollateralModel modelObject = transCollateralRepository.save(modelobj);
			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransCollateralModel> collaterals = transCollateralRepository.findAllByprntTransactionSysSeq(transId);
			for (int i = 0; i < collaterals.size(); i++) {
				AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
				AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
			}

			if (transComputations.updateComCollateralAmt(transId, AmntSum, AmntCvSum) == 0) {
				return null;
			}

			if (modelObject != null) {

				System.out.println("DAA-COLLATERAL-START"); // TODO - SGD - this transaction
				// fetch will be optimized for a concise JPQL.
				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
						.get();
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
				daaDealInfoDto.setCumCollateralAmt(AmntSum);
				daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
				transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
				daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
				daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
				boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
			}

			// Call Block Exp Here --->

			//

			// fetching the sysSeq of the newly added record
			long sysSeq = modelObject.getTrxCollSysSeq();

			secondaryTaskID = EnmSysTask.ADD_COLLATERAL;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified);
			return modelObject;

		} else {
			return null;
		}

	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, TransCollateralModel modelObject,
			TransactionModel transactionModel) {
		daaDealInfoDto.setDealSysSeq(transactionModel.getSysSeq());
		daaDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(transactionModel.getIncdntDlIndctr());
		daaDealInfoDto.setGuarSysSeq(null);
		daaDealInfoDto.setIsGuarantor(false);
		daaDealInfoDto.setLegalEntitySysSeq(transactionModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(transactionModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(transactionModel.getBalAmount());
		daaDealInfoDto.setDealBalanceAmtCV(transactionModel.getBalAmountCv());
		daaDealInfoDto.setMaxDealAmt(transactionModel.getMaxTrxAmount());
		daaDealInfoDto.setMaxDealAmtCV(transactionModel.getMaxTrxAmountCv());

	}
	
	public void updateCollateralByCcyReval(Long trxSysSeq,BigDecimal avgRate) {
		
		transCollateralRepository.updateCollateralByCcyReval(trxSysSeq,avgRate);
		
	}
	

	/**
	 * This method used to update a Collateral into TransCollateralRepository. This
	 * method also invokes
	 * {@link TransCollateralComputationsAndValidations#PerformComputationsAndValidations(Object)}
	 * to check Collateral validation and Calculations amd
	 * {@link TransDataValidations#performDataValidations(Long, java.math.BigDecimal)}
	 * to perform collateral and guarantor based validations.
	 * 
	 * @param transId
	 * @param cltrlSysSeq
	 * @param modelobj
	 * @param versionNo
	 * @param sysSeq2
	 * @param type
	 * @return updated Collateral from TransCollateralRepository.
	 * @see transCollateralRepository
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public TransCollateralModel update(long transId, long cltrlSysSeq, TransCollateralModel modelobj, int versionNo,
			long sysSeq2, String type) {

		boolean bResult = false;

		taskID = EnmSysTask.MODIFY_COLLATERAL;

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		bResult = transCollateralComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performCollateralDataValidations(transId, modelobj.getEffCltrlAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			modelobj.setTrxCollSysSeq(cltrlSysSeq);
			modelobj.setPrntTransactionSysSeq(transId);

			TransCollateralModel modelObject = transCollateralRepository.save(modelobj);

			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransCollateralModel> collaterals = transCollateralRepository.findAllByprntTransactionSysSeq(transId);
			for (int i = 0; i < collaterals.size(); i++) {
				AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
				AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
			}

			if (transComputations.updateComCollateralAmt(transId, AmntSum, AmntCvSum) == 0) {
				// TODO : Throw Eror
			}

			if (modelObject != null) {

				System.out.println("DAA-COLLATERAL-START"); // TODO - SGD - this transaction
				// fetch will be optimized for a concise JPQL.
				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
						.get();
				
				if(transactionModel.getIsResrvLmt() == 0) {
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
					daaDealInfoDto.setCumCollateralAmt(AmntSum);
					daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
					transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
					boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
				}
			}

			long sysSeq = modelObject.getTrxCollSysSeq();

			secondaryTaskID = EnmSysTask.MODIFY_COLLATERAL;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

			return modelObject;

		} else {
			return null;
		}

	}

	/**
	 * This method is used to delete a collateral from TransCollateralRepository
	 * using parent SysSeq.
	 * 
	 * @param transId
	 * @param id
	 * @param pviversionNo
	 * @see transCollateralRepository
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long transId, long id, int versionNo) {

		boolean bResult = true; // Would be reset to false, if any real validation is added here

		taskID = EnmSysTask.DELETE_COLLATERAL;

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			transCollateralRepository.deleteById(id);

			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransCollateralModel> collaterals = transCollateralRepository.findAllByprntTransactionSysSeq(transId);
			for (int i = 0; i < collaterals.size(); i++) {
				AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
				AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
			}

			if (transComputations.updateComCollateralAmt(transId, AmntSum, AmntCvSum) == 0) {
				// TODO : Throw Eror
			}
			
			System.out.println("DAA-COLLATERAL-START"); // TODO - SGD - this transaction
			// fetch will be optimized for a concise JPQL.
			TransactionModel transactionModel = transactionRepository.findById(transId)
					.get();
			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
			fillDAADealInfoDto(daaDealInfoDto, null, transactionModel);
			daaDealInfoDto.setCumCollateralAmt(AmntSum);
			daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
			daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
			daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
			daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
			daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
			transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
			boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);

			secondaryTaskID = EnmSysTask.DELETE_COLLATERAL;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

		} else {

		}

	}

	/**
	 * This method adds trans log entries for operations records. (Transaction
	 * Collateral)
	 * 
	 * @param sysSeq   Parent Transaction's numeric system sequence number.
	 * @param trxType  Always T here
	 * @param statusID Current status of the parent deal (Transaction)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long sysSeq, String trxType, EnmSysStatus statusID) {

		Long parentRecordID = null;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		}

		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.T);

	}

//	public void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto)
//	{
//		BigDecimal AmntSum = BigDecimal.ZERO;
//		BigDecimal AmntCvSum = BigDecimal.ZERO;
//		List<TransCollateralModel> collaterals = transCollateralRepository.findAllByprntTransactionSysSeq(daaDealInfoDto.getDealSysSeq());
//		for (int i = 0; i < collaterals.size(); i++) {
//			AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
//			AmntCvSum = AmntSum.add(collaterals.get(i).getEffCltrlAmountCv());
//		}
//		daaDealInfoDto.setCumCollateralAmt(AmntSum);
//		daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
//	}

	/*
	 * TODO: NO NEED FOR THESE TWO METHODS. Would be removed in the near future.
	 * 
	 * 
	 * public Long verifyWithRevertChangesConsideration(long transId, long sysSeq,
	 * int versionNo) {
	 * 
	 * return null; }
	 * 
	 * public Long revertChanges(long transId, long sysSeq, int versionNo) {
	 * 
	 * return null; }
	 * 
	 */

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	public void applyPaymentEffect(DAAdealRequestModel dealActionReqModel, TransCollateralModel collateralModel) {
		blockUnBlockExp(dealActionReqModel, false);
		
		System.out.println("COLL SYSSEQ AND TRX SYSSEQ " + dealActionReqModel.getLongData().get("sysSeq") + " " + dealActionReqModel.getLongData().get("trxSysSeq"));
		transCollateralRepository.updateCollateralPaymentEffects(dealActionReqModel.getLongData().get("sysSeq"),dealActionReqModel.getLongData().get("trxSysSeq"),
				dealActionReqModel.getBigDecimalData().get("reduceByAmt"),dealActionReqModel.getBigDecimalData().get("reduceByAmtCV"));
		
		transactionRepository.updateDealCollBalanceAndEffectsFromPayment(dealActionReqModel.getLongData().get("trxSysSeq"), dealActionReqModel.getBigDecimalData().get("reduceByAmt"),dealActionReqModel.getBigDecimalData().get("reduceByAmtCV"));
		
		blockUnBlockExp(dealActionReqModel, true);
		
	}
	
	private void blockUnBlockExp(DAAdealRequestModel dealActionReqModel,boolean isBlockDeal) {
		System.out.println("PAYEFFECT: Last Action Status:" + dealActionReqModel.getLongData().get("lstActnStatus"));
		
		boolean retModel = dealActionTrans.doDealAction(dealActionReqModel.getLongData().get("trxSysSeq"), EnumDealType.T,
				dealActionReqModel.getLongData().get("leSysSeq"), 0,
				dealActionReqModel.getLongData().get("lstActnStatus"),
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

}
