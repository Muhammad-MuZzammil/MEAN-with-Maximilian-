package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.corrrisk.common.CollGuarDataValidation;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.transaction.TransCollateralComputationsAndValidations;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralRepository;
import com.corrtec.corrrisk.transaction.TransComputations;
import com.corrtec.corrrisk.transaction.TransDataValidations;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;

@Service
public class TransactionAmendmentCollateralService {

	// Amendment
	private TransactionAmendmentCollateralRepository trxAmendCollRepo;
	private TransactionRepository transactionRepository;
	// Amendment

	private TransCollateralComputationsAndValidations transCollateralComputationsAndValidations;
	private TransDataValidations transDataValidations;
	private DealActionTrans dealActionTrans;
	private CollGuarDataValidation<TransactionAmendmentGuarantorModel,TransactionAmendmentCollateralModel> collGuarDataValidation;
	private TransComputations transComputations;
	private TransLogService transLogger;
	private TransactionService transSerice;

	@Autowired
	private Environment env;

	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding collateral, guarantor etc
	
	@Autowired
	public TransactionAmendmentCollateralService(TransactionAmendmentCollateralRepository trxAmendCollRepo,
			TransCollateralComputationsAndValidations transCollateralComputationsAndValidations,
			TransDataValidations transDataValidations, CollGuarDataValidation<TransactionAmendmentGuarantorModel,TransactionAmendmentCollateralModel> transCollGuarDataValidation,
			TransComputations trxComputations, TransLogService trxLogService,
			TransactionRepository transactionRepository, TransactionService transSerice,
			DealActionTrans dealActionTrans
			) {

		this.trxAmendCollRepo = trxAmendCollRepo;
		this.transCollateralComputationsAndValidations = transCollateralComputationsAndValidations;
		this.transDataValidations = transDataValidations;
		this.collGuarDataValidation = transCollGuarDataValidation;
		this.transComputations = trxComputations;
		this.transLogger = trxLogService;
		this.transactionRepository = transactionRepository;
		this.transSerice = transSerice;
		this.dealActionTrans = dealActionTrans;

		this.tableID = EnmSysTable.TRANSACTION_AMEND;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<TransactionAmendmentCollateralModel> getAll() {
		return trxAmendCollRepo.findAll();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionAmendmentCollateralModel> getGrid(long transId) {
		taskID = EnmSysTask.VIEW;
		List<TransactionAmendmentCollateralModel> models = trxAmendCollRepo.findAllByprntTransactionAmdSysSeq(transId);
		return models;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendmentCollateralModel getDetail(long transId, long id) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.VIEW;
		}

		Optional<TransactionAmendmentCollateralModel> modelobj = trxAmendCollRepo.findById(id);
		if (modelobj != null) {

			TransactionAmendmentCollateralModel modelObject = modelobj.get();
			long sysSeq = modelObject.getTrxAmdCollSysSeq();
			return modelObject;

		}
		return null;
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionAmendmentCollateralModel add(long transId, TransactionAmendmentCollateralModel modelobj, int versionNo, long sysSeq2,
			String type) {

		boolean bResult = false;

		taskID = EnmSysTask.ADD_COLLATERAL;

//		bResult = transCollateralComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performCollateralDataValidations(transId, modelobj.getEffCltrlAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
//		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		bResult = true;
//		&& bConcurrencyCheck
		if (bResult ) {

			TransactionAmendmentCollateralModel modelObject = trxAmendCollRepo.save(modelobj);
			
			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransactionAmendmentCollateralModel> collaterals = trxAmendCollRepo.findAllByprntTransactionAmdSysSeq(transId);
			for (int i = 0; i < collaterals.size(); i++) {
				AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
				AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
			}

			if (transComputations.updateComCollateralAmt(transId, AmntSum, AmntCvSum) == 0) {
				return null;
			}

//			if (modelObject != null) {
//
//				System.out.println("DAA-COLLATERAL-START"); // TODO - SGD - this transaction
//				// fetch will be optimized for a concise JPQL.
//				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionAmdSysSeq())
//						.get();
//				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
//				fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
//				daaDealInfoDto.setCumCollateralAmt(AmntSum);
//				daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
//				transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
//				daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
//				daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
//				daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
//				daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
//				boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
//			}

			// Call Block Exp Here --->

			//

			// fetching the sysSeq of the newly added record
			long sysSeq = modelObject.getTrxAmdCollSysSeq();

			secondaryTaskID = EnmSysTask.ADD_COLLATERAL;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);
			return modelObject;

		} else {
			return null;
		}

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public TransactionAmendmentCollateralModel update(long transId, long cltrlSysSeq, TransactionAmendmentCollateralModel modelobj, int versionNo,
			long sysSeq2, String type) {

		boolean bResult = false;

		taskID = EnmSysTask.MODIFY_COLLATERAL;

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		bResult = transCollateralComputationsAndValidations.PerformComputationsAndValidations(modelobj);
		bResult = collGuarDataValidation.performCollateralDataValidations(transId, modelobj.getEffCltrlAmountCv(),
				modelobj);

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);

		bResult = true;
//		&& bConcurrencyCheck
		if (bResult ) {

			modelobj.setTrxAmdCollSysSeq(cltrlSysSeq);
			modelobj.setPrntTransactionAmdSysSeq(transId);

			TransactionAmendmentCollateralModel modelObject = trxAmendCollRepo.save(modelobj);

			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransactionAmendmentCollateralModel> collaterals = trxAmendCollRepo.findAllByprntTransactionAmdSysSeq(transId);
			for (int i = 0; i < collaterals.size(); i++) {
				AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
				AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
			}

			if (transComputations.updateComCollateralAmt(transId, AmntSum, AmntCvSum) == 0) {
				// TODO : Throw Eror
			}

//			if (modelObject != null) {
//
//				System.out.println("DAA-COLLATERAL-START"); // TODO - SGD - this transaction
//				// fetch will be optimized for a concise JPQL.
//				TransactionModel transactionModel = transactionRepository.findById(modelobj.getPrntTransactionSysSeq())
//						.get();
//				
//				if(transactionModel.getIsResrvLmt() == 0) {
//					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
//					fillDAADealInfoDto(daaDealInfoDto, modelObject, transactionModel);
//					daaDealInfoDto.setCumCollateralAmt(AmntSum);
//					daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
//					transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
//					boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);
//				}
//			}

			long sysSeq = modelObject.getTrxAmdCollSysSeq();

			secondaryTaskID = EnmSysTask.MODIFY_COLLATERAL;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

			return modelObject;

		} else {
			return null;
		}

	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long transId, long id, int versionNo) {

		boolean bResult = true; // Would be reset to false, if any real validation is added here

		taskID = EnmSysTask.DELETE_COLLATERAL;

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		// Perform concurrency check on parent Transaction record.
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(transId, versionNo);
//		&& bConcurrencyCheck
		if (bResult ) {

			trxAmendCollRepo.deleteById(id);

			BigDecimal AmntSum = BigDecimal.ZERO;
			BigDecimal AmntCvSum = BigDecimal.ZERO;
			List<TransactionAmendmentCollateralModel> collaterals = trxAmendCollRepo.findAllByprntTransactionAmdSysSeq(transId);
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
//			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
//			fillDAADealInfoDto(daaDealInfoDto, null, transactionModel);
//			daaDealInfoDto.setCumCollateralAmt(AmntSum);
//			daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
//			daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
//			daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
//			daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
//			daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
//			transSerice.fillDAADealInfoDtoForGuarantor(daaDealInfoDto);
//			boolean blocked = transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);

			secondaryTaskID = EnmSysTask.DELETE_COLLATERAL;
//			createTransLog(transId, "Transaction", EnmSysStatus.Modified);

		} else {

		}

	}
	
	
	public void updateTACollateralByCcyReval(Long trxAmendSysSeq,BigDecimal avgRate) {
		
		trxAmendCollRepo.updateTACollateralByCcyReval(trxAmendSysSeq,avgRate);
		
	}
	
	
	
	
}
