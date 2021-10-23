/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Stack;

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
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CollGuarDataValidation;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.transaction.daa.DAATrans;

/**
 * Description Goes here...
 * 
 * @author Asad Sheikh
 *
 */

@Service
public class TransGuarantorService {

	private TransGuarantorRepository transGuarantorRepository;
	private TransactionRepository transactionRepository;
	private TransGuarComputationsAndValidations transGuarComputationsAndValidations;
	private DAATrans daaTrans;
	private TransLogService logger;
	private TransGuarantorRepository transGuarRepository;
	private TransDataValidations transDataValidations;
	private CollGuarDataValidation<TransGuarantorModel,TransCollateralModel> collGuarDataValidation;
	private TransComputations transComputations;
	private TransactionService transSerice;
	private DealActionTrans dealActionTrans;
	private ProductService productService;
	private EnmSysTable tableID;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding Guar, guarantor etc

	/**
	 * 
	 */

	@Autowired
	private Environment env;

	/**
	 * Constructor with Autowired Objects
	 * 
	 * @param transGuarantorRepository
	 * @param transGuarComputationsAndValidations
	 * @param transDataValidations
	 * @see TransGuarantorRepository
	 * @see TransGuarComputationsAndValidations
	 * @see TransDataValidations
	 * 
	 */
	@Autowired
	public TransGuarantorService(TransGuarantorRepository transGuarantorRepository,
			TransGuarComputationsAndValidations transGuarComputationsAndValidations,
			TransDataValidations transDataValidations, CollGuarDataValidation<TransGuarantorModel,TransCollateralModel> transCollGuarDataValidation,DealActionTrans dealActionTrans,
			DAATrans daaTrans, TransactionRepository transactionRepository,
			TransGuarantorRepository trxGuarRepository,
			TransactionService transSerice,TransComputations trxComputations, 
			ProductService productService, TransLogService logger) {
		
		this.transGuarantorRepository = transGuarantorRepository;
		this.transGuarComputationsAndValidations = transGuarComputationsAndValidations;
		this.transDataValidations = transDataValidations;
		this.collGuarDataValidation = transCollGuarDataValidation;
		this.daaTrans = daaTrans;
		this.transGuarRepository = trxGuarRepository;
		
		this.transactionRepository = transactionRepository;
		this.transComputations = trxComputations;
		this.transSerice = transSerice;
		this.dealActionTrans = dealActionTrans;
		this.productService=productService;
		this.logger = logger;
		
		this.tableID = EnmSysTable.TRANSACTION;
	}

	/**
	 * This method deletes a Guaranteer record from TransGurantorRepository. This
	 * method also invokes the
	 * {@link com.corrtec.core.common.AuthorizeUserAspect#authorizeUser(EnmSysTable, EnmSysTask)}
	 * 
	 * @param transId
	 * @param pviversionNo
	 * @param sysSeq
	 * @param type
	 * @see com.corrtec.corrrisk.transaction.TransGuarantorRepository
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long transId, int versionNo, long sysSeq, String type) {

		boolean bResult = true; // Would be reset to false, if any real validation is added here

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.DELETE;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			System.out.println(transId + "======>>>>>");
			TransGuarantorModel trxGuarModel = transGuarRepository.findByPrntTransactionSysSeq(transId);
			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();

			daaDealInfoDto.setDealSysSeq(transId);
			daaDealInfoDto.setIsGuarantor(true);
			daaDealInfoDto.setGuarSysSeq(trxGuarModel.getTrxGuarSysSeq());
			
			
			
			
			daaTrans.deleteDAA(daaDealInfoDto);
			
			transGuarantorRepository.deleteByPrntTransactionSysSeq(transId);

			if (transComputations.updateComGuarantorAmt(transId, BigDecimal.ZERO, BigDecimal.ZERO) == 0) {
				// TODO : Throw Exception -- Not Updated
			}
			TransactionModel transactionModel = transactionRepository.findById(transId).get();
			
			TransGuarantorModel modelObject = new TransGuarantorModel();
			modelObject.setTrxGuarSysSeq(trxGuarModel.getTrxGuarSysSeq());
			fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
//			daaTrans.createDAA(daaDealInfoDto);
			transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDto);
			
			boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);

			secondaryTaskID = EnmSysTask.DELETE_GUARANTOR;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

		} else {

		}

	}

	/**
	 * This method adds a new Guaranteer record into the TransGurantorRepository.
	 * This method also invokes the
	 * {@link com.corrtec.corrrisk.transaction.TransDataValidations#ValidateTransCollGuar(Long, java.math.BigDecimal)
	 * GuarantorCollAmountValidation} method for performing Guarantor and collateral
	 * amount checks.
	 * 
	 * @param transId   Parent Transaction's sys sequence.
	 * @param modelobj  Entity model for newly saved Trans Guaranteer
	 * @param versionNo Parent Transaction's version no (version no of the
	 *                  transaction)
	 * @param sysSeq2   Parent Transaction's... removed
	 * @param type      Parent Transaction's Type (T or PB)
	 * @return Newly entered Guaranteer record from the TransGuarantorRepository
	 * @see com.corrtec.corrrisk.transaction.TransGuarantorRepository
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransGuarantorModel add(long transId, TransGuarantorModel modelobj, int versionNo, long sysSeq2,
			String type) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		bResult = transGuarComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performGuaranteerDataValidations(transId, modelobj.getEffGuarAmountCv(),
				modelobj);

		// TODO - uncomment below line after testing with DAA
		// bResult = collGuarDataValidation.ValidateTransCollGuar( transId,
		// modelobj.getEffGuarAmountCv());

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			if (modelobj.getIcrSysSeq() == null)
				modelobj.setGuarIcr(null);

			if (modelobj.getIcr2SysSeq() == null)
				modelobj.setGuarIcr2(null);

			if (modelobj.getPcpSysSeq() == null)
				modelobj.setGuarParentCounterParty(null);

			if (modelobj.getDcrSysSeq() == null)
				modelobj.setGuarDcr(null);

			TransGuarantorModel modelObject = transGuarantorRepository.save(modelobj);

			if (transComputations.updateComGuarantorAmt(transId, modelobj.getEffGuarAmount(),
					modelobj.getEffGuarAmountCv()) == 0) {
				// TODO : Throw Exception -- Not Updated
			}

			if (modelObject != null) {

 
				

				
				
				System.out.println("DAA-GUARANTOR-START"); // TODO - SGD - this transaction
				// fetch will be optimized for a concise JPQL.
				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
						.get();
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
				daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
				daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
				daaTrans.createDAA(daaDealInfoDto);
				transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDto);
				boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
				//transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
				System.out.println("DAA-GUARANTOR-END");

			}

			secondaryTaskID = EnmSysTask.ADD_GUARANTOR;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified); 

			return modelObject;
		} else {
			return null;
		}
	}

	/**
	 * This method is used to request a Guaranteer Model from
	 * TransGuarantorRepository against parent SysSeq.
	 * 
	 * @param transId
	 * @param id
	 * @return the TransGuarantorModel requested
	 * @see com.corrtec.corrrisk.transaction.TransGuarantorRepository
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransGuarantorModel getDetail(long transId, long id) {
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.VIEW;
		}

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		Optional<TransGuarantorModel> modelobj = transGuarantorRepository.findAllByprntTransactionSysSeq(id);
		
		if(modelobj.isPresent()) {
			TransGuarantorModel modelObject = modelobj.get();
			long sysSeq = modelObject.getTrxGuarSysSeq();
			return modelObject;
			// createTransLog(sysSeq); // TODO: -- Log
			// appLogger.info("Transaction Guar Record has been added successfully");	
		} else {
			return modelobj.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));
		}
		
//		if (modelobj != null) {
//			TransGuarantorModel modelObject = modelobj.get();
//
//			// fetching the sysSeq of the newly added record
//			long sysSeq = modelObject.getTrxGuarSysSeq();
//
//			// createTransLog(sysSeq); // TODO: -- Log
//			// appLogger.info("Transaction Guar Record has been added successfully");
//
//			return modelObject;
//
//		}
//		return null;
	}

	/**
	 * This method updates a Guaranteer record into the TransGurantorRepository.
	 * This method also invokes the
	 * {@link com.corrtec.corrrisk.transaction.TransDataValidations#ValidateTransCollGuar(Long, java.math.BigDecimal)
	 * GuarantorCollAmountValidation} method for performing Guarantor and collateral
	 * amount checks.
	 * 
	 * @param transId
	 * @param trxGuarSysSeq
	 * @param modelobj
	 * @param versionNo
	 * @param sysSeq2
	 * @param type
	 * @return updated Guaranteer record from the TransGuarantorRepository
	 * @see com.corrtec.corrrisk.transaction.TransGuarantorRepository
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public TransGuarantorModel update(long transId, long trxGuarSysSeq, TransGuarantorModel modelobj, int versionNo,
			long sysSeq2, String type) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		bResult = transGuarComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performGuaranteerDataValidations(transId, modelobj.getEffGuarAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		if (bResult && bConcurrencyCheck) {

			modelobj.setTrxGuarSysSeq(trxGuarSysSeq);
			modelobj.setPrntTransactionSysSeq(transId);

			if (modelobj.getIcrSysSeq() == null)
				modelobj.setGuarIcr(null);

			if (modelobj.getIcr2SysSeq() == null)
				modelobj.setGuarIcr2(null);

			if (modelobj.getPcpSysSeq() == null)
				modelobj.setGuarParentCounterParty(null);

			if (modelobj.getDcrSysSeq() == null)
				modelobj.setGuarDcr(null);

			TransGuarantorModel modelObject = transGuarantorRepository.save(modelobj);

			if (transComputations.updateComGuarantorAmt(transId, modelobj.getEffGuarAmount(),
					modelobj.getEffGuarAmountCv()) == 0) {
				// TODO : Throw Exception -- Not Updated
			}
			
			if (modelObject != null) {

				System.out.println("DAA-GUARANTOR-MODIFY-START");
				// fetch will be optimized for a concise JPQL.
				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
						.get();
				
				if(transactionModel.getIsResrvLmt() == 0) {
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
	
					
					fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
					daaTrans.deleteDAA(daaDealInfoDto);
					daaTrans.createDAA(daaDealInfoDto);
					//EXP WORK
					DAADealInfoDto daaDealInfoDtoForExp = new DAADealInfoDto();
					TransactionModel transactionModelForBlockingExp = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
							.get();
					fillDAADealInfoDto(daaDealInfoDtoForExp, modelObject, transactionModelForBlockingExp);
					transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDtoForExp);
					daaDealInfoDtoForExp.setIsGuarantor(false);
					boolean blocked =  transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDtoForExp);
					// ENDS HERE
					System.out.println("DAA-GUARANTOR-MODIFY-END");
				}

			}

			secondaryTaskID = EnmSysTask.MODIFY_GUARANTOR;
			createTransLog(transId, "Transaction", EnmSysStatus.Modified);
			
			return modelObject;

		} else {
			return null;
		}
	}
	
	
	
	public void updateGuarByCcyReval(Long trxSysSeq,BigDecimal avgRate) {
		
		transGuarRepository.updateGuarByCcyReval(trxSysSeq,avgRate);
		
	}
	
	

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, TransactionModel transactionModel,
			TransGuarantorModel transGuarantorModel) {

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(transactionModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(transGuarantorModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(transGuarantorModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(transGuarantorModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(transGuarantorModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(transGuarantorModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(transGuarantorModel.getIcr2CbtierSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CT.getLimitEntitySysSeq(), limitEntity_CT);

		// LG
		// System.out.println("DAA-LimitEntity-LG: " + transactionModel.getLgdSysSeq());
		DealEntityValueBasedOnActor limitEntity_LG = new DealEntityValueBasedOnActor();
		limitEntity_LG.setActorBased(false);
		limitEntity_LG.setEntityValue(transactionModel.getLgdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(), limitEntity_LG);

		// PC
		// System.out.println("DAA-LimitEntity-PC: " +
		// productService.getProductTypeSysSeq(transactionModel.getProdSysSeq()));
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC.setEntityValue((long) productService.getProductTypeSysSeq(transactionModel.getProdSysSeq()));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);

	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, TransGuarantorModel transGuarantorModel
			) {

		daaDealInfoDto.getActors().put(EnumActorType.GCP.getActorTypeSysSeq(), transGuarantorModel.getGuarCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GCUST.getActorTypeSysSeq(), transGuarantorModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GPCP.getActorTypeSysSeq(), transGuarantorModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.GDCR.getActorTypeSysSeq(), transGuarantorModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GICR.getActorTypeSysSeq(), transGuarantorModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GICR2.getActorTypeSysSeq(), transGuarantorModel.getIcr2SysSeq());


	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, TransGuarantorModel transGuarantorModel,
			TransactionModel transactionModel) {
		fillLimitEntitiesInfo(daaDealInfoDto, transactionModel, transGuarantorModel);
		fillActorsInfo(daaDealInfoDto, transGuarantorModel);

		daaDealInfoDto.setDealSysSeq(transactionModel.getSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, transactionModel.getStDate(),
				transactionModel.getMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);

		daaDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(transactionModel.getIncdntDlIndctr());
		daaDealInfoDto.setGuarSysSeq(transGuarantorModel.getTrxGuarSysSeq());
		daaDealInfoDto.setIsGuarantor(true);
		daaDealInfoDto.setLegalEntitySysSeq(transactionModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(transactionModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(transactionModel.getBalAmount());
		daaDealInfoDto.setDealBalanceAmtCV(transactionModel.getBalAmountCv());
		daaDealInfoDto.setMaxDealAmt(transactionModel.getMaxTrxAmount());
		daaDealInfoDto.setMaxDealAmtCV(transactionModel.getMaxTrxAmountCv());
		daaDealInfoDto.setGuarantorEffectiveAmt(transGuarantorModel.getEffGuarAmount());
		daaDealInfoDto.setGuarantorEffectiveAmtCV(transGuarantorModel.getEffGuarAmountCv());
		daaDealInfoDto.setCumGuarantorAmt(transGuarantorModel.getEffGuarAmount());
		daaDealInfoDto.setCumGuarantorAmtCV(transGuarantorModel.getEffGuarAmountCv());
	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	public void applyPaymentEffect(DAAdealRequestModel dealActionReqModel,TransGuarantorModel transGuarantorModel) {
		blockUnBlockExp(dealActionReqModel,false);
		
		System.out.println("GUAR SYSSEQ AND TRX SYSSEQ " + dealActionReqModel.getLongData().get("sysSeq") + " " + dealActionReqModel.getLongData().get("trxSysSeq"));

		transGuarRepository.updateGuarPaymentEffects(dealActionReqModel.getLongData().get("sysSeq"),dealActionReqModel.getLongData().get("trxSysSeq"),
				dealActionReqModel.getBigDecimalData().get("reduceByAmt"),dealActionReqModel.getBigDecimalData().get("reduceByAmtCV"));
		
		transactionRepository.updateDealGuarBalanceAndEffectsFromPayment(dealActionReqModel.getLongData().get("trxSysSeq"), dealActionReqModel.getBigDecimalData().get("reduceByAmt"),dealActionReqModel.getBigDecimalData().get("reduceByAmtCV"));
		
		updatePaymentExposures(dealActionReqModel,transGuarantorModel);
		
		blockUnBlockExp(dealActionReqModel,true);
	}

	private void updatePaymentExposures(DAAdealRequestModel dealActionReqModel,TransGuarantorModel transGuarantorModel) {
		
//		transGuarantorModel = transGuarantorRepository.findByPrntTransactionSysSeq(dealActionReqModel.getLongData().get("trxSysSeq"));
		DAADealInfoDto daaDealInfoDto = transactionRepository.getDaaDealInfoDtoFromTransaction(dealActionReqModel.getLongData().get("trxSysSeq"));
		updateDAADealInfoDto(daaDealInfoDto,dealActionReqModel);
		daaDealInfoDto.setGuarantorEffectiveAmt(transGuarantorModel.getEffGuarAmount().subtract(dealActionReqModel.getBigDecimalData().get("reduceByAmt")));
		daaDealInfoDto.setGuarantorEffectiveAmtCV(transGuarantorModel.getEffGuarAmountCv().subtract(dealActionReqModel.getBigDecimalData().get("reduceByAmtCV")));
		daaDealInfoDto.setCumGuarantorAmt(transGuarantorModel.getEffGuarAmount().subtract(dealActionReqModel.getBigDecimalData().get("reduceByAmt")));
		daaDealInfoDto.setCumGuarantorAmtCV(transGuarantorModel.getEffGuarAmountCv().subtract(dealActionReqModel.getBigDecimalData().get("reduceByAmtCV")));
		transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
		
		
	}

	private void updateDAADealInfoDto(DAADealInfoDto daaDealInfoDto, DAAdealRequestModel dealActionReqModel) {
		daaDealInfoDto.setIsGuarantor(true);
		daaDealInfoDto.setGuarSysSeq(dealActionReqModel.getLongData().get("sysSeq"));
	}

	private void blockUnBlockExp(DAAdealRequestModel dealActionReqModel,boolean isBlockDeal) {
		System.out.println("PAYEFFECT: Last Action Status:" + dealActionReqModel.getLongData().get("lstActnStatus"));
		
		boolean retModel = dealActionTrans.doDealAction(dealActionReqModel.getLongData().get("trxSysSeq"), EnumDealType.T,
				dealActionReqModel.getLongData().get("leSysSeq"), 0,
				dealActionReqModel.getLongData().get("lstActnStatus"),
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}
	
	/**
	 * This method adds trans log entries for operations records. 
	 * (for Transaction Guarantor)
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

		logger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.T);

	}

}
