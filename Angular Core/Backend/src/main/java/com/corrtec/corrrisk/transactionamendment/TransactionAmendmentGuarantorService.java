package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CollGuarDataValidation;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransComputations;
import com.corrtec.corrrisk.transaction.TransDataValidations;
import com.corrtec.corrrisk.transaction.TransGuarComputationsAndValidations;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.corrrisk.transaction.daa.DAATrans;
import com.corrtec.corrrisk.transactionamendment.daa.DAATransAmend;

@Service
public class TransactionAmendmentGuarantorService {

	private TransactionAmendmentGuarantorRepository transAmendGuarantorRepository;
	private TransactionRepository transactionRepository;

	private TransactionAmendmentRepository transAmendRepository;
	private TransGuarComputationsAndValidations transGuarComputationsAndValidations;
	private DAATransAmend daaTransAmend;
	private TransLogService logger;

	private TransDataValidations transDataValidations;
	private CollGuarDataValidation<TransactionAmendmentGuarantorModel,TransactionAmendmentCollateralModel> collGuarDataValidation;
	private TransComputations transComputations;
	private TransactionService transSerice;
	private DealActionTrans dealActionTrans;
	private ProductService productService;

	private EnmSysTable tableID;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;

	@Autowired
	private Environment env;

	@Autowired
	public TransactionAmendmentGuarantorService(TransactionAmendmentGuarantorRepository transAmendGuarantorRepository,
			TransGuarComputationsAndValidations transGuarComputationsAndValidations,
			TransDataValidations transDataValidations, CollGuarDataValidation<TransactionAmendmentGuarantorModel,TransactionAmendmentCollateralModel> transCollGuarDataValidation,
			DealActionTrans dealActionTrans, DAATransAmend daaTransAmend, TransactionRepository transactionRepository,
			TransactionService transSerice, TransComputations trxComputations, ProductService productService,TransactionAmendmentRepository transAmendRepository,
			TransLogService logger) {

		this.transAmendGuarantorRepository = transAmendGuarantorRepository;
		this.transGuarComputationsAndValidations = transGuarComputationsAndValidations;
		this.transDataValidations = transDataValidations;
		this.collGuarDataValidation = transCollGuarDataValidation;
		this.daaTransAmend = daaTransAmend;

		this.transactionRepository = transactionRepository;
		this.transComputations = trxComputations;
		this.transSerice = transSerice;
		this.dealActionTrans = dealActionTrans;
		this.productService = productService;
		this.logger = logger;
		this.transAmendRepository=transAmendRepository;

		this.tableID = EnmSysTable.TRANSACTION_AMEND;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendmentGuarantorModel getDetail(long transId, long id) {
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.VIEW;
		}

		Optional<TransactionAmendmentGuarantorModel> modelobj = transAmendGuarantorRepository
				.findAllByPrntTransactionAmdSysSeq(id);

		if (modelobj.isPresent()) {

			TransactionAmendmentGuarantorModel modelObject = modelobj.get();

			long sysSeq = modelObject.getTrxAmdGuarSysSeq();
			return modelObject;

		} else {
			return modelobj.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionAmendmentGuarantorModel add(long transId, TransactionAmendmentGuarantorModel modelobj,
			int versionNo, long sysSeq2, String type) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		bResult = transGuarComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performGuaranteerDataValidations(transId, modelobj.getEffGuarAmountCv(),
				modelobj);

		// TODO - uncomment below line after testing with DAA
		// bResult = collGuarDataValidation.ValidateTransCollGuar( transId,
		// modelobj.getEffGuarAmountCv());

		// Perform concurrency check on parent Transaction record.
//		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		bResult = true;
//		&& bConcurrencyCheck
		if (bResult) {

			if (modelobj.getIcrSysSeq() == null)
				modelobj.setGuarIcr(null);

			if (modelobj.getIcr2SysSeq() == null)
				modelobj.setGuarIcr2(null);

			if (modelobj.getPcpSysSeq() == null)
				modelobj.setGuarParentCounterParty(null);

			if (modelobj.getDcrSysSeq() == null)
				modelobj.setGuarDcr(null);

			TransactionAmendmentGuarantorModel modelObject = transAmendGuarantorRepository.save(modelobj);

			if (transComputations.updateComGuarantorAmt(transId, modelobj.getEffGuarAmount(),
					modelobj.getEffGuarAmountCv()) == 0) {
				// TODO : Throw Exception -- Not Updated
			}

			if (modelObject != null) {
				System.out.println("DAA-GUARANTOR-START"); // TODO - SGD - this transaction
				// fetch will be optimized for a concise JPQL.
				TransactionAmendmentModel transAmendModel = transAmendRepository.findById(modelobj.getPrntTransactionAmdSysSeq())
						.get();
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, transAmendModel);
				daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
				daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
				daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
				daaTransAmend.createDAA(daaDealInfoDto);
//				transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDto);
//				boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
//				// transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
//				System.out.println("DAA-GUARANTOR-END");

			}

			secondaryTaskID = EnmSysTask.ADD_GUARANTOR;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

			return modelObject;
		} else {
			return null;
		}
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public TransactionAmendmentGuarantorModel update(long transId, long trxGuarSysSeq,
			TransactionAmendmentGuarantorModel modelobj, int versionNo, long sysSeq2, String type) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		bResult = transGuarComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performGuaranteerDataValidations(transId, modelobj.getEffGuarAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
//		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		bResult = true;
//		&& bConcurrencyCheck
		if (bResult) {

			modelobj.setTrxAmdGuarSysSeq(trxGuarSysSeq);
			modelobj.setPrntTransactionAmdSysSeq(transId);

			if (modelobj.getIcrSysSeq() == null)
				modelobj.setGuarIcr(null);

			if (modelobj.getIcr2SysSeq() == null)
				modelobj.setGuarIcr2(null);

			if (modelobj.getPcpSysSeq() == null)
				modelobj.setGuarParentCounterParty(null);

			if (modelobj.getDcrSysSeq() == null)
				modelobj.setGuarDcr(null);

			TransactionAmendmentGuarantorModel modelObject = transAmendGuarantorRepository.save(modelobj);

			if (transComputations.updateComGuarantorAmt(transId, modelobj.getEffGuarAmount(),
					modelobj.getEffGuarAmountCv()) == 0) {
				// TODO : Throw Exception -- Not Updated
			}

			if (modelObject != null) {

				System.out.println("DAA-GUARANTOR-MODIFY-START");
				// fetch will be optimized for a concise JPQL.

				TransactionAmendmentModel transAmendModel = transAmendRepository.findById(modelobj.getPrntTransactionAmdSysSeq())
						.get();

				if(transAmendModel.getIsResrvLmt() == 0) {
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
	
					
					fillDAADealInfoDto(daaDealInfoDto, modelObject, transAmendModel);
					daaTransAmend.deleteDAA(daaDealInfoDto);
					daaTransAmend.createDAA(daaDealInfoDto);
					//EXP WORK
//					DAADealInfoDto daaDealInfoDtoForExp = new DAADealInfoDto();
//					TransactionModel transactionModelForBlockingExp = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
//							.get();
//					fillDAADealInfoDto(daaDealInfoDtoForExp, modelObject, transactionModelForBlockingExp);
//					transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDtoForExp);
//					daaDealInfoDtoForExp.setIsGuarantor(false);
//					boolean blocked =  transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDtoForExp);
//					// ENDS HERE
					System.out.println("DAA-GUARANTOR-MODIFY-END");
				}

			}

			secondaryTaskID = EnmSysTask.MODIFY_GUARANTOR;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

			return modelObject;

		} else {
			return null;
		}
	}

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
//		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);
//		&& bConcurrencyCheck
		if (bResult) {

			TransactionAmendmentGuarantorModel trxGuarModel = transAmendGuarantorRepository
					.findByPrntTransactionAmdSysSeq(transId);

			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
			daaDealInfoDto.setDealSysSeq(transId);
			daaDealInfoDto.setIsGuarantor(true);
			daaDealInfoDto.setGuarSysSeq(trxGuarModel.getTrxAmdGuarSysSeq());
			daaTransAmend.deleteDAA(daaDealInfoDto);

			transAmendGuarantorRepository.deleteByPrntTransactionAmdSysSeq(transId);

			if (transComputations.updateComGuarantorAmt(transId, BigDecimal.ZERO, BigDecimal.ZERO) == 0) {
				// TODO : Throw Exception -- Not Updated
			}
			//TransactionAmendmentModel transactionAmendModel = transAmendRepository.findById(transId).get();
			
			//TransactionAmendmentGuarantorModel modelObject = new TransactionAmendmentGuarantorModel();
//			modelObject.setTrxGuarSysSeq(trxGuarModel.getTrxGuarSysSeq());
//			fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
////			daaTrans.createDAA(daaDealInfoDto);
//			transSerice.fillDAADealInfoDtoForCollateral(daaDealInfoDto);

			//boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);

			secondaryTaskID = EnmSysTask.DELETE_GUARANTOR;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

		} else {

		}

	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, TransactionAmendmentModel transAmendModel,
			TransactionAmendmentGuarantorModel transAmendGuarantorModel) {

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(transAmendModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(transAmendGuarantorModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(transAmendGuarantorModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(transAmendGuarantorModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(transAmendGuarantorModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(transAmendGuarantorModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(transAmendGuarantorModel.getIcr2CbtierSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CT.getLimitEntitySysSeq(), limitEntity_CT);

		// LG
		// System.out.println("DAA-LimitEntity-LG: " + transactionModel.getLgdSysSeq());
		DealEntityValueBasedOnActor limitEntity_LG = new DealEntityValueBasedOnActor();
		limitEntity_LG.setActorBased(false);
		limitEntity_LG.setEntityValue(transAmendModel.getLgdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(), limitEntity_LG);

		// PC
		// System.out.println("DAA-LimitEntity-PC: " +
		// productService.getProductTypeSysSeq(transactionModel.getProdSysSeq()));
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC.setEntityValue((long) productService.getProductTypeSysSeq(transAmendModel.getProdSysSeq()));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);

	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto,
			TransactionAmendmentGuarantorModel transAmendGuarantorModel) {

		daaDealInfoDto.getActors().put(EnumActorType.GCP.getActorTypeSysSeq(),
				transAmendGuarantorModel.getGuarCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GCUST.getActorTypeSysSeq(),
				transAmendGuarantorModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GPCP.getActorTypeSysSeq(),
				transAmendGuarantorModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.GDCR.getActorTypeSysSeq(),
				transAmendGuarantorModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GICR.getActorTypeSysSeq(),
				transAmendGuarantorModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.GICR2.getActorTypeSysSeq(),
				transAmendGuarantorModel.getIcr2SysSeq());

	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto,
			TransactionAmendmentGuarantorModel transAmendGuarantorModel, TransactionAmendmentModel transAmendModel) {
		fillLimitEntitiesInfo(daaDealInfoDto, transAmendModel, transAmendGuarantorModel);
		fillActorsInfo(daaDealInfoDto, transAmendGuarantorModel);

		daaDealInfoDto.setDealSysSeq(transAmendModel.getSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, transAmendModel.getStDate(),
				transAmendModel.getMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);

		daaDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(transAmendModel.getIncdntDlIndctr());
		daaDealInfoDto.setGuarSysSeq(transAmendGuarantorModel.getTrxAmdGuarSysSeq());
		daaDealInfoDto.setParentSysSeq(transAmendModel.getParentTrxSysSeq());
		daaDealInfoDto.setIsGuarantor(true);
		daaDealInfoDto.setLegalEntitySysSeq(transAmendModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(transAmendModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(transAmendModel.getBalAmount());
		daaDealInfoDto.setDealBalanceAmtCV(transAmendModel.getBalAmountCv());
		daaDealInfoDto.setMaxDealAmt(transAmendModel.getMaxTrxAmount());
		daaDealInfoDto.setMaxDealAmtCV(transAmendModel.getMaxTrxAmountCv());
		daaDealInfoDto.setGuarantorEffectiveAmt(transAmendGuarantorModel.getEffGuarAmount());
		daaDealInfoDto.setGuarantorEffectiveAmtCV(transAmendGuarantorModel.getEffGuarAmountCv());
		daaDealInfoDto.setCumGuarantorAmt(transAmendGuarantorModel.getEffGuarAmount());
		daaDealInfoDto.setCumGuarantorAmtCV(transAmendGuarantorModel.getEffGuarAmountCv());
	}
	
	public void updateTAGuarByCcyReval(Long trxAmendSysSeq,BigDecimal avgRate) {
		
		transAmendGuarantorRepository.updateTAGuarByCcyReval(trxAmendSysSeq,avgRate);
		
	}

}
