package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionDetailGridDto;
import com.corrtec.corrrisk.transaction.TransBusinessValidations;
import com.corrtec.corrrisk.transaction.TransCollateralRepository;
import com.corrtec.corrrisk.transaction.TransCommon;
import com.corrtec.corrrisk.transaction.TransComputations;
import com.corrtec.corrrisk.transaction.TransGuarantorRepository;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.EffectCompareDto;

import com.corrtec.corrrisk.transactionamendment.daa.DAATransAmend;

@Service
public class TransactionAmendmentService {

	@Autowired
	private Environment env;
	private TransactionAmendmentRepository transactionAmendmentRepository;
	private TransactionAmendmentGuarantorRepository transactionAmendmentGuarantorRepository;
	private TransCollateralRepository transactionCollateralRepository;
	private TransactionAmendmentGuarantorMapper transactionAmendmentGuarantorMapper;
	private TransactionAmendmentCollateralMapper transactionAmendmentCollateralMapper;
	private TransGuarantorRepository transactionGuarantorRepository;
	private TransactionAmendmentCollateralRepository transactionAmendmentCollateralRepository;
	private TransLogService transLogger;
	private TransComputations transComputations;
	private ProductService productService;
	private DAATransAmend daaTransAmend;

	private EnmSysTable tableID = null;
	private EnmSysTask secondaryTaskID = null;

	@Autowired
	public TransactionAmendmentService(TransactionAmendmentRepository transactionAmendmentRepository,
			TransactionAmendmentGuarantorRepository transactionAmendmentGuarantorRepository,
			TransactionAmendmentCollateralRepository transactionAmendmentCollateralRepository,
			TransLogService transLogger, TransComputations transComputations, TransBusinessValidations transBusVldtion,
			TransCollateralRepository transactionCollateralRepository,TransGuarantorRepository transactionGuarantorRepository,
			TransactionAmendmentGuarantorMapper transactionAmendmentGuarantorMapper,
			TransactionAmendmentCollateralMapper transactionCollateralMapper,
			ProductService productService, DAATransAmend daaTransAmend) {
		// Amendment trx repo
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.transLogger = transLogger;
		this.transComputations = transComputations;
		// Amendment trx guarantor repo
		this.transactionAmendmentGuarantorRepository = transactionAmendmentGuarantorRepository;
		this.transactionGuarantorRepository = transactionGuarantorRepository;
		this.productService = productService;
		this.daaTransAmend = daaTransAmend;

		this.transactionAmendmentCollateralRepository = transactionAmendmentCollateralRepository;
		this.transactionCollateralRepository = transactionCollateralRepository;
		
		this.transactionAmendmentGuarantorMapper = transactionAmendmentGuarantorMapper;
		this.transactionAmendmentCollateralMapper = transactionCollateralMapper;
		
		this.tableID = EnmSysTable.TRANSACTION_AMEND;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendmentModel getDetail(long id) {

		Optional<TransactionAmendmentModel> trxAmdModel = transactionAmendmentRepository
				.getTransactionAmendmentDetail(id);

		trxAmdModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxAmdModel.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionAmendmentGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq,
			Long trxSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;
		Page<TransactionAmendmentGridDto> modelObjects = null;
		int excessFor = -1;

		// This will filter Excess Approval Grid Data
		// 131889 is for customer, 131888 is for country
		if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())
				|| MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {
			if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACOUNTRY.getIntDealTypeSysSeq();
			} else if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACUSTOMER.getIntDealTypeSysSeq();
			}

			modelObjects = transactionAmendmentRepository
					.fetchTransactionAmdGridByExcessFor(getStatusByIDInt(MenuSysSeq), userSysSeq, excessFor, pageable);
		} else {
			if (MenuSysSeq.equals(EnumDealType.PDTMENUSYSSEQ.getIntegerDealTypeSysSeq())) {
				modelObjects = transactionAmendmentRepository.fetchTransactionAmdGridForPendingDistReq(userSysSeq,
						pageable);
			} else {
				modelObjects = transactionAmendmentRepository
						.fetchTransactionAmdGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq, pageable);
			}

		}

//		if (transactionAmendmentRepository.isLockExists(trxSysSeq)) {
//			dealLockService.releaseAutoLock(trxSysSeq, userSysSeq);
//		}

		return modelObjects;

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionAmendmentModel add(TransactionAmendmentModel objModel) {

		EnmSysTask taskID;
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

//		if (objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null) {
//			transBusinessValidations.vldCreditSave(objModel);
//		}

//		bResult = transComputations.PerformComputations(objModel);
//
//		bResult = transDataValidations.performDataValidations(objModel);

		bResult = true;

		if (bResult == true) {
			objModel.setCumCollateralAmt(BigDecimal.ZERO);
			objModel.setCumCollateralAmtCv(BigDecimal.ZERO);
			objModel.setCumGuarantorAmt(BigDecimal.ZERO);
			objModel.setCumGuarantorAmtCv(BigDecimal.ZERO);
			objModel.setPostedPaymentAmt(BigDecimal.ZERO);
			objModel.setPostedPaymentAmtCv(BigDecimal.ZERO);
			objModel.setAppDistEffect(BigDecimal.ZERO);
			objModel.setAppDistEffectCv(BigDecimal.ZERO);
			objModel.setBidDetchAmount(BigDecimal.ZERO);
			objModel.setBidDetchAmountCv(BigDecimal.ZERO);
			objModel.setLstActnStatus(10l);

			TransactionAmendmentModel modelObject = transactionAmendmentRepository.save(objModel);
			
			//Child Save
			List<TransactionAmendmentGuarantorDetailDto> amdGuars 
			= transactionGuarantorRepository.findGuarAmdsFromGuars(modelObject.getParentTrxSysSeq(), modelObject.getSysSeq());
			List<TransactionAmendmentCollateralDetailDto> amdCltrls 
			= transactionCollateralRepository.getAllCollateralAmendmentsFromCollaterals(modelObject.getParentTrxSysSeq(), modelObject.getSysSeq());
			
			List<TransactionAmendmentCollateralModel> amdCltrlModels 
			= transactionAmendmentCollateralMapper.TransAmendCltrlDetailDtosToTransAmendCltrlModels(amdCltrls);
			List<TransactionAmendmentGuarantorModel>  amdGuarModels  
			= transactionAmendmentGuarantorMapper.TransAmendGuarDetailDtosToTransAmendGuarModels(amdGuars);
			
			transactionAmendmentGuarantorRepository.saveAll(amdGuarModels);
			transactionAmendmentCollateralRepository.saveAll(amdCltrlModels);
			
			//
			
//			if (objModel.getIsBidDeal() == 0) {
//				transactionAmendmentRepository.addBidInProcess(objModel.getBidTrxSysSeq(), modelObject.getBalAmount(),
//						modelObject.getBalAmountCv());
//			}

			/**
			 * COMMENT ADDED BY - Asad Sheikh IMPORTANT - Please don't remove the following
			 * call to .updateTempDataInTransaction() method. This method does not alter the
			 * state of the Trx record, it is only a dummy update in database (through JPQL)
			 * which will force Hibernate to write the data into the database. (Although the
			 * DB Transaction would be committed later at the end of method). --- This is a
			 * MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this
			 * newly added / updated Trx record.
			 */
//			int iRecords = transactionAmendmentRepository.updateTempDataInTransactionAmendment(objModel.getSysSeq());

			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = transComputations.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.TA);
			//Iterable<PortfolioLimitModel> dealPortfolioLimit = new ArrayList<>();
			TransCommon transCommon = new TransCommon();

			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
			fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
			daaTransAmend.createDAA(daaDealInfoDto);

			long sysSeq = this.getSysSeq(modelObject);
			createTransAmendLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Entered);

			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
//					.findTrxFieldsForGenerateMsg(modelObject.getSysSeq());

//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

//			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

//			messageService.generateMessage(modelObject.getSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
//					taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");

			return modelObject;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionAmendmentModel update(TransactionAmendmentModel objModel) {

		boolean bResult = false;
		EnmSysTask taskID;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside Transaction Amendment Service - Update");

		if (!transactionAmendmentRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("transaction.TransNotFound", null);

//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		bResult = transComputations.PerformComputations(objModel);

//		bResult = transDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for Transaction Business Validations
		// bResult = transBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.
		bResult = true;

		if (bResult) {

			// For concurrency control - @VersionNo auto tfillLimitEntitiesInfoakes care of
			// version increment
			// and checking for version updates.
			TransactionAmendmentGuarantorModel guarModel = null;

			CollateralandGuarantorAmountSum(objModel.getSysSeq(), objModel, guarModel);

			objModel.setPostedPaymentAmt(BigDecimal.ZERO);
			objModel.setPostedPaymentAmtCv(BigDecimal.ZERO);
			objModel.setAppDistEffect(BigDecimal.ZERO);
			objModel.setAppDistEffectCv(BigDecimal.ZERO);
			objModel.setBidDetchAmount(BigDecimal.ZERO);
			objModel.setBidDetchAmountCv(BigDecimal.ZERO);

			if (objModel.getLstActnStatus() == (null))
				objModel.setLstActnStatus(10l);

			// BID IN PROCESS AMOUNT UPDATE HERE
			// for bidinprocess amount
//			TransactionAmendmentOptimizedDetailDto bidTransDto = transactionAmendmentRepository.getTransAmdOptimizedDetail(objModel.getBidTrxSysSeq());
			// for crd prev balance amount, for some reason im not able to get prev cred
			// amount
//			TransactionAmendmentOptimizedDetailDto credTransDto = transactionAmendmentRepository.getTransAmdOptimizedDetail(objModel.getSysSeq());

			TransactionAmendmentModel modelObject = transactionAmendmentRepository.save(objModel);

//			BigDecimal updatedBidInProcessAmount = (bidTransDto.getBidInprocessAmountCv()
//					.subtract(credTransDto.getBalAmountCv())).add(modelObject.getAmountCv());

//			BigDecimal updatedBidInProcessAmountCv = (bidTransDto.getBidInprocessAmountCv()
//					.subtract(credTransDto.getBalAmountCv())).add(modelObject.getAmountCv());

//			if (objModel.getIsBidDeal() == 0) {
//				int result = transactionAmendmentRepository.updateBidInProcessAmount(modelObject.getBidTrxSysSeq(),
//						updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidTransDto.getVersionNo());
//			}
			// BID IN PROCESS AMOUNT UPDATE HERE

//			if (guarModel != null)
//				guarModel = transactionAmendmentGuarantorRepository.save(guarModel);

			/**
			 * COMMENT ADDED BY - Asad Sheikh IMPORTANT - Please don't remove the following
			 * call to .updateTempDataInTransaction() method. This method does not alter the
			 * state of the Trx record, it is only a dummy update in database (through JPQL)
			 * which will force Hibernate to write the data into the database. (Although the
			 * DB Transaction would be committed later at the end of method). --- This is a
			 * MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this
			 * newly added / updated Trx record.
			 */
//			transactionAmendmentRepository.updateTempDataInTransaction(objModel.getSysSeq());

			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = transComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.TA);

			//Iterable<PortfolioLimitModel> dealPortfolioLimit = new ArrayList<>();
			if (objModel.getIsResrvLmt() == 0) {
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
				daaTransAmend.deleteDAA(daaDealInfoDto);
				daaTransAmend.createDAA(daaDealInfoDto);
			}

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			createTransAmendLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Modified);

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto
//			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
//					.findTrxFieldsForGenerateMsg(objModel.getSysSeq());
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
//					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return modelObject;
		} else {
			return null;
		}

	}

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long transAmendSysSeq, int versionNo) {

		EnmSysTask taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		TransactionAmendmentModel transModel = getDetail(transAmendSysSeq);

//		if (transModel.getIsResrvLmt() == 1) {
//			dealActionTrans.doDealAction(transID, EnumDealType.T, transModel.getLeSysSeq(), transModel.getVersionNo(),
//					transModel.getLstActnStatus(), EnmSysStatus.None.getStatusId());
//		}

		// delete Transaction msgs of this sysseq from DB (Table:
		// CORRRISKADMIN.DL_ACTION_MSG)
//		messageService.deleteEmailMsgsForTransaction(transID);

		if (!transactionAmendmentRepository.existsById(transAmendSysSeq))
			throw new CorrCustomException("transaction.TransNotFound", null);
//		==============================================================================
		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();

		TransactionAmendmentGuarantorModel trxAmendGuarModel = transactionAmendmentGuarantorRepository
				.findByPrntTransactionAmdSysSeq(transAmendSysSeq);

		if (transactionAmendmentGuarantorRepository.existsByPrntTransactionAmdSysSeq(transAmendSysSeq)) {
			daaDealInfoDto.setDealSysSeq(transAmendSysSeq);
			daaDealInfoDto.setIsGuarantor(true);
			daaDealInfoDto.setGuarSysSeq(trxAmendGuarModel.getTrxAmdGuarSysSeq());
			daaTransAmend.deleteDAA(daaDealInfoDto);
			transactionAmendmentGuarantorRepository.deleteByPrntTransactionAmdSysSeq(transAmendSysSeq);
		}

//		transRepository.removeBidInProcess(transModel.getBidTrxSysSeq(), transModel.getBalAmount(),
//				transModel.getBalAmountCv());

		daaDealInfoDto.setDealSysSeq(transAmendSysSeq);
		daaDealInfoDto.setIsGuarantor(false);
		if (trxAmendGuarModel != null)
			daaDealInfoDto.setGuarSysSeq(trxAmendGuarModel.getTrxAmdGuarSysSeq());
		daaTransAmend.deleteDAA(daaDealInfoDto);

		// Deleting the child entities (Guaranteer, Collateral, Documents, (AND IN THE
		// FUTURE) Income records
		// Delete Guaranteer
		Long lNoOfGuarRecord = transactionAmendmentGuarantorRepository.deleteByPrntTransactionAmdSysSeq(transAmendSysSeq);
		System.out.print("No of Gurarantors Deleted: " + Long.toString(lNoOfGuarRecord));

		// Delete Collateral
		Long lNoOfCollRecord = transactionAmendmentCollateralRepository.deleteByPrntTransactionAmdSysSeq(transAmendSysSeq);
		System.out.print("No of Collaterals Deleted: " + Long.toString(lNoOfGuarRecord));

		// Deleting Documents / Attachments
//		fileRepository.deleteByLinkedDealSysSeq(transID);

		// Deleting Transaction itself
		transactionAmendmentRepository.deleteById(transAmendSysSeq);

		// create the audit log entry
		// TODO: Change the "T" with a generic type of logic here
		createTransAmendLog(transAmendSysSeq, "Transaction Amendment", taskID, EnmSysStatus.Entered);

//		This part was already commented in the Transaction also.		
//		System.out.println("==========Start Message Generaion==========");
//
//		// create and fill DealTokenValuesDto
//
//		TransactionAmendmentModel transModel2 = getDetail2(objModel.getSysSeq());
//
//		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//		fillDealTokenValuesDto(dealTokenValuesDto, transModel2);
//		messageService.generateMessage(objModel.getSysSeq(),
//				(int) EnumDealType.T.getDealTypeSysSeq(), EnmSysStatus.Entered.getStatusId(),EnmSysStatus.Modified.getStatusId(),
//				dealTokenValuesDto);
//		System.out.println("==========End Message Generaion==========");

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public float CollateralandGuarantorAmountSum(long transId, TransactionAmendmentModel trx,
			TransactionAmendmentGuarantorModel guarModel) {

		List<TransactionAmendmentCollateralModel> collaterals = transactionAmendmentCollateralRepository
				.findAllByprntTransactionAmdSysSeq(transId);
		TransactionAmendmentGuarantorModel gurantor = transactionAmendmentGuarantorRepository
				.findByPrntTransactionAmdSysSeq(transId);
		guarModel = gurantor;

		float sum = 0;
		float colsum = 0;
		for (Iterator iterator = collaterals.iterator(); iterator.hasNext();) {
			TransactionAmendmentCollateralModel model = (TransactionAmendmentCollateralModel) iterator.next();
			System.out.println("Add Called" + model.getEffCltrlAmountCv());
			sum += model.getEffCltrlAmountCv().floatValue();
			colsum += model.getEffCltrlAmount().floatValue();
		}

		if (trx != null) {
			trx.setCumCollateralAmt(new BigDecimal(colsum));
			trx.setCumCollateralAmtCv(new BigDecimal(sum));
		}

		if (gurantor != null) {

			if (trx != null) {
				BigDecimal per = gurantor.getGuarPcnt();
				gurantor.setEffGuarAmount(getPercentAmount(trx.getBalAmount(), per));
				gurantor.setEffGuarAmountCv(getPercentAmount(trx.getBalAmountCv(), per));
				gurantor.setGuarAmount(gurantor.getEffGuarAmount());
				gurantor.setGuarAmountCv(gurantor.getEffGuarAmountCv());

				trx.setCumGuarantorAmt(gurantor.getEffGuarAmount());
				trx.setCumGuarantorAmtCv(gurantor.getEffGuarAmountCv());
			}
			sum += gurantor.getEffGuarAmountCv().floatValue();
			if (trx != null) {
				trx.setCumGuarantorAmt(gurantor.getEffGuarAmount());
				trx.setCumGuarantorAmtCv(gurantor.getEffGuarAmountCv());
			}

		}
		return sum;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CPViewMoreDetailDto getCPViewMoreDetail(long id, long branchid) {

		CPViewMoreDetailDto trxCPViewMoreDetailDto = transComputations.FindBasicInfoForCounterParty(id, branchid);
		return trxCPViewMoreDetailDto;
	}

	/**
	 * This method adds trans Amendment log entries for operations records.
	 * (Transaction Amendment)
	 * 
	 * @param sysSeq   Transaction's Amendment numeric system sequence number.
	 * @param trxType  Always TA here
	 * @param statusID Current status of the parent deal (Transaction Amendment)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransAmendLog(long sysSeq, String trxType, EnmSysTask taskID, EnmSysStatus statusID) {

		Long parentRecordID = null;

		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.TA);

	}

	public List<Integer> getStatusByIDInt(Integer menuSysSeq) {

		TransactionAmendmentStatusListDto transactionAmdStatusListDto = transactionAmendmentRepository
				.getStatusListByMenuSysSeq(menuSysSeq);

		List<Integer> convertedRankList = Stream.of(transactionAmdStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Integer::parseInt).collect(Collectors.toList());
		return convertedRankList;
	}

	BigDecimal getPercentAmount(BigDecimal b, BigDecimal per) {
		return b.divide(new BigDecimal(100)).multiply(per);
	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		TransactionAmendmentStatusListDto transactionAmdStatusListDto = transactionAmendmentRepository
				.getStatusListByMenuSysSeq(menuSysSeq);

		List<Long> convertedRankList = Stream.of(transactionAmdStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	public int getIsDlDistRequestExists(long sysSeq) {
		if (transactionAmendmentRepository.isDlDistReqExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionAmendmentGridDto> getGridLookup(Pageable pageable, Long userSysSeq, Long trxSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		Page<TransactionAmendmentGridDto> modelObjects = transactionAmendmentRepository
				.fetchTransactionAmdGridByFolderIDForLinkedToBid(getStatusByID(101349), userSysSeq, pageable);

		return modelObjects;

	}

	public TransactionAmendmentOptimizedDetailDto getTransAmdOptimizedDetail(Long pvlTrxSysSeq) {
		return transactionAmendmentRepository.getTransAmdOptimizedDetail(pvlTrxSysSeq);
	}

	public int getIsLockExists(long sysSeq) {
		if (transactionAmendmentRepository.isLockExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	private long getSysSeq(TransactionAmendmentModel modelObject) {
		return modelObject.getSysSeq();
	}

	private void setStatus(TransactionAmendmentModel objModel, int statusId) {
		objModel.setStatus(statusId);
		objModel.setSecStatus((long) statusId);

	}

	private void setVersionNo(TransactionAmendmentModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, TransactionAmendmentModel transAmendModel) {

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(transAmendModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(transAmendModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(transAmendModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(transAmendModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(transAmendModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(transAmendModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(transAmendModel.getIcr2CbtierSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CT.getLimitEntitySysSeq(), limitEntity_CT);

		// BU
		DealEntityValueBasedOnActor limitEntity_BU = new DealEntityValueBasedOnActor();
		limitEntity_BU.setActorBased(false);
		limitEntity_BU.setEntityValue(transAmendModel.getBranchSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BU.getLimitEntitySysSeq(), limitEntity_BU);

		// CG
		DealEntityValueBasedOnActor limitEntity_CG = new DealEntityValueBasedOnActor();
		limitEntity_CG.setActorBased(true);
		limitEntity_CG.setEntityValue_CP(transAmendModel.getCpCustGrpSysSeq());
		limitEntity_CG.setEntityValue_CUST(transAmendModel.getCustCustGrpSysSeq());
		limitEntity_CG.setEntityValue_PCP(transAmendModel.getPcpCustGrpSysSeq());
		limitEntity_CG.setEntityValue_DCR(transAmendModel.getDcrCustGrpSysSeq());
		limitEntity_CG.setEntityValue_ICR(transAmendModel.getIcrCustGrpSysSeq());
		limitEntity_CG.setEntityValue_ICR2(transAmendModel.getIcr2CustGrpSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CG.getLimitEntitySysSeq(), limitEntity_CG);

		// TM
		// SC
		// OE
		// CY
		// CB
		// UW

		// BF
		// System.out.println("DAA-LimitEntity-BF: " +
		// transactionModel.getBeneSysSeq());
		DealEntityValueBasedOnActor limitEntity_BF = new DealEntityValueBasedOnActor();
		limitEntity_BF.setActorBased(false);
		limitEntity_BF.setEntityValue(transAmendModel.getBeneSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BF.getLimitEntitySysSeq(), limitEntity_BF);

		// AC

		// System.out.println("DAA-LimitEntity-AC: " +
		// transactionModel.getApplSysSeq());
		DealEntityValueBasedOnActor limitEntity_AC = new DealEntityValueBasedOnActor();
		limitEntity_AC.setActorBased(false);
		limitEntity_AC.setEntityValue(transAmendModel.getApplSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.AC.getLimitEntitySysSeq(), limitEntity_AC);

		// ST

		// System.out.println("DAA-LimitEntity-ST: " +
		// transactionModel.getBranchSysSeq());
		DealEntityValueBasedOnActor limitEntity_ST = new DealEntityValueBasedOnActor();
		limitEntity_ST.setActorBased(false);
		limitEntity_ST.setEntityValue(transAmendModel.getBranchSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.ST.getLimitEntitySysSeq(), limitEntity_ST);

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

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, TransactionAmendmentModel transAmendModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {

		daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), transAmendModel.getCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), transAmendModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), transAmendModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), transAmendModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), transAmendModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), transAmendModel.getIcr2SysSeq());

		Stack<Long> pfSysSeqs = new Stack<Long>();
		dealPortfolioLimit.forEach(sysSeqItem -> {

			// pfSysSeqs.push(80166L);
			pfSysSeqs.push(sysSeqItem.getSysSeq());
		});

		daaDealInfoDto.setCaps(pfSysSeqs);

	}

	private void fillDAADealInfoDto(final DAADealInfoDto daaDealInfoDto,
			final TransactionAmendmentModel transAmendModel, final List<PortfolioLimitModel> dealPortfolioLimit) {
		fillLimitEntitiesInfo(daaDealInfoDto, transAmendModel);

		if (dealPortfolioLimit != null)
			fillActorsInfo(daaDealInfoDto, transAmendModel, dealPortfolioLimit);
		daaDealInfoDto.setDealSysSeq(transAmendModel.getSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, transAmendModel.getStDate(),
				transAmendModel.getMatDate());

		daaDealInfoDto.setParentSysSeq(transAmendModel.getParentTrxSysSeq());

		daaDealInfoDto.setDealTenor(dealTenor);

		daaDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());

		daaDealInfoDto.setIncidentalDealIndicator(transAmendModel.getIncdntDlIndctr());

		daaDealInfoDto.setGuarSysSeq(null);

		daaDealInfoDto.setIsGuarantor(false);

		daaDealInfoDto.setLegalEntitySysSeq(transAmendModel.getLeSysSeq());

		daaDealInfoDto.setCuSysSeq(transAmendModel.getCuSysSeq() == null ? 0 : transAmendModel.getCuSysSeq());

		daaDealInfoDto.setDealBalanceAmt(transAmendModel.getBalAmount());

		daaDealInfoDto.setDealBalanceAmtCV(transAmendModel.getBalAmountCv());

		daaDealInfoDto.setMaxDealAmt(transAmendModel.getMaxTrxAmount());

		daaDealInfoDto.setMaxDealAmtCV(transAmendModel.getMaxTrxAmountCv());

		daaDealInfoDto.setCumCollateralAmt(transAmendModel.getCumCollateralAmt() == null ? BigDecimal.ZERO
				: transAmendModel.getCumCollateralAmt());

		daaDealInfoDto.setCumCollateralAmtCV(transAmendModel.getCumCollateralAmtCv() == null ? BigDecimal.ZERO
				: transAmendModel.getCumCollateralAmtCv());

		daaDealInfoDto.setCumGuarantorAmt(
				transAmendModel.getCumGuarantorAmt() == null ? BigDecimal.ZERO : transAmendModel.getCumGuarantorAmt());

		daaDealInfoDto.setCumGuarantorAmtCV(transAmendModel.getCumGuarantorAmtCv() == null ? BigDecimal.ZERO
				: transAmendModel.getCumGuarantorAmtCv());

		daaDealInfoDto.setPostedPaymentAmt(transAmendModel.getPostedPaymentAmt() == null ? BigDecimal.ZERO
				: transAmendModel.getPostedPaymentAmt());
		daaDealInfoDto.setPostedPaymentAmtCV(transAmendModel.getPostedPaymentAmtCv() == null ? BigDecimal.ZERO
				: transAmendModel.getPostedPaymentAmtCv());

	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal(Long pvlTransAmendSysSeq, EnumDealType pveDealType, Long pvlPrntSysSeq, Long pvlLeSysSeq,
			int pviVersionNo, Long pvlLstActnStatus, boolean isBlockDeal) {

//		dealActionTransAmendment.blockUnBlockDeal(pvlTransAmendSysSeq, pveDealType, pvlPrntSysSeq, pvlLeSysSeq,
//				pviVersionNo, pvlLstActnStatus,
//				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}
	

	public List<TransactionAmendmentOptimizedDetailDto> getTransAmdOptimizedDetailByTrxSysSeqAndStatusList(
			Long pvlTrxSysSeq, List<Integer> unApprovedStatusList) {
		return transactionAmendmentRepository.getTransAmdOptimizedDetailByTrxSysSeqAndStatusList(pvlTrxSysSeq,
				unApprovedStatusList);

	}

	public Page<TransactionAmendmentGridDto> getParentGrid(Pageable pageable, Integer menuSysSeq, Long userSysSeq,
			Long trxSysSeq) {
		return this.transactionAmendmentRepository.fetchTransactionAmdGridByParentID(trxSysSeq, userSysSeq, pageable);
	}

	////////////////AMEND EFFECT
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionAmendmentDetailGridDto> getTransAmendDetailGrid(Long prntSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		List<TransactionAmendmentDetailGridDto> modelObjects = transactionAmendmentRepository
				.fetchTransAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

	////////////////AMEND EFFECT COMPARE	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<EffectCompareDto> getAmendCompare(Long recordID) {
		return transactionAmendmentRepository.getAmendCompare(recordID);

	}	
	
	public void updateTransAmendBalanceByTransSysSeqCcyReval(Long trxSysSeq,BigDecimal avgRate) {
		
		transactionAmendmentRepository.updateTransAmendBalanceByTransSysSeqCcyReval(trxSysSeq,avgRate);
		
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxAmd(Long dealSysSeq) {
		TransactionAmendmentOptimizedDetailDto optimizedDto = transactionAmendmentRepository
				.getTrxAmdOptimizedDetailByTrxAmdSysSeq(dealSysSeq);

		DetailScreenCountsDto detailScreenCounts = transactionAmendmentRepository
				.getDetailScreenCountsTrxAmd(dealSysSeq, optimizedDto.getParentTrxSysSeq());
		return detailScreenCounts;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DealLookupGrid> getParentLookupGrid(Pageable pageable, Long parentSysSeq, Long dealSysSeq,int isDetached) {
//		EnmSysTask taskID = EnmSysTask.VIEW;
		
		Page<DealLookupGrid> modelObjects = transactionAmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq, isDetached,pageable);
//		List<TransactionGridDto> modelObjects = transactionAmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq, isDetached);
		return modelObjects;
	}
	

}
