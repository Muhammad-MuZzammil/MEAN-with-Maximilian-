/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.AppResrvDto;
import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.ApprovalDetailDto;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.PaymentNotificationMsgDto;
import com.corrtec.corrrisk.common.ResrvSelectedDto;
import com.corrtec.corrrisk.common.ValidityOfApprovalDataDto;
import com.corrtec.corrrisk.common.VoaNotificationMsgDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealappstatus.DealAppStatusService;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestService;
import com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleRepository;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.fileupload.FileUploadRepository;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto;
import com.corrtec.corrrisk.distribution.DistributionService;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleMsgTknDto;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleRepository;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.transaction.daa.DAATrans;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustRepository;
import com.corrtec.corrrisk.transaction.violations.ViolationsTrans;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Asad Sheikh
 *
 */
@Service
public class TransactionService {
	private MessageService messageService;
	private TransactionRepository transRepository;
	private MaturityScheduleRepository maturityScheduleRepository;
	private TransComputations transComputations;
	private TransDataValidations transDataValidations;
	private TransBusinessValidations transBusinessValidations;
	private DAATrans daaTrans;
	private TransCollateralRepository transCollRepository;
	private TransGuarantorRepository transGuarRepository;
	private DealAppStatusService appStatusService;
	private FileUploadRepository fileRepository;
	private TransLogService transLogger;
	private CommonRollBack commonRollBack;
	private ViolationsTrans violationsTrans;
	private DAATransCtryRepository daaTransCtryRepository;
	private DAATransCustRepository daaTransCustRepository;
	private DealActionTrans dealActionTrans;
	private DealViolationRepository dealViolationRepository;
	private DealDualOprRuleRepository dealDualOprRuleRepository;
	private EnmSysTable tableID = null;
	// private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding collateral, guarantor etc
	private DealViolationService dealViolationService;
	private TransBusinessValidations transBusVldtion;
	private DealLockService dealLockService;
	private DlDistRequestService dlDistRequestService;
	private DistributionService distService;
	private ProductService productService;
	private DAATransCustDetailRepository daaTransCustDetailRepository;
	private DAATransCtryDetailRepository daaTransCtryDetailRepository;
	private StatusModePolicyService statusModePolicyService;
	private SysParamsService sysParamsService;

	//private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");

	@Autowired
	private Environment env;

	
	// @Autowired
	// springBatchService springBatchService;
	
//	@Autowired
//    JobLauncher jobLauncher;
//
//    @Autowired
//    @Qualifier("movetohistory")
//    Job job;
//    
//    
//    @Autowired
//    @Qualifier("PaymentReceiveJob")
//    Job job2;

	@Autowired
	public TransactionService(TransactionRepository trxRepository, TransComputations trxComputations,
			TransDataValidations trxValidations, TransBusinessValidations trxBussValidations,
			TransCollateralRepository trxCollRepository, TransGuarantorRepository trxGuarRepository,
			FileUploadRepository flRepository, /* DAADealInfoDto daaDealInfoDto , */TransLogService trxLogger,
			DAATrans daaTrans, ViolationsTrans violationsTrans, DAATransCtryRepository daaCtryRepo,
			DAATransCustRepository daaCustRepo, DealActionTrans dealActionTrans,
			DealViolationRepository dealViolationRepository, DealViolationService dealViolationService,
			DealDualOprRuleRepository dealDualOprRuleRepository, CommonRollBack commonRollBack,
			DealAppStatusService appStatusService, TransBusinessValidations transBusVldtion,
			MessageService messageService, DealLockService dealLockService, DlDistRequestService dlDistRequestService,
			DistributionService distService, ProductService productService,
			DAATransCustDetailRepository daaTransCustDetailRepository,
			DAATransCtryDetailRepository daaTransCtryDetailRepository,StatusModePolicyService statusModePolicyService,
			SysParamsService sysParamsService,MaturityScheduleRepository maturityScheduleRepository) {

		this.transRepository = trxRepository;
		this.transComputations = trxComputations;
		this.transDataValidations = trxValidations;
		this.transBusinessValidations = trxBussValidations;
		this.transCollRepository = trxCollRepository;
		this.transGuarRepository = trxGuarRepository;
		this.daaTrans = daaTrans;
		this.fileRepository = flRepository;
		// this.daaDealInfoDto = daaDealInfoDto;
		this.transLogger = trxLogger;
		this.violationsTrans = violationsTrans;
		this.daaTransCtryRepository = daaCtryRepo;
		this.daaTransCustRepository = daaCustRepo;
		this.dealActionTrans = dealActionTrans;
		this.dealViolationRepository = dealViolationRepository;
		this.dealViolationService = dealViolationService;
		this.dealDualOprRuleRepository = dealDualOprRuleRepository;
		this.appStatusService = appStatusService;
		this.commonRollBack = commonRollBack;
		this.transBusVldtion = transBusVldtion;
		this.messageService = messageService;
		this.dealLockService = dealLockService;
		this.dlDistRequestService = dlDistRequestService;
		this.distService = distService;
		this.productService = productService;
		this.daaTransCustDetailRepository = daaTransCustDetailRepository;
		this.daaTransCtryDetailRepository = daaTransCtryDetailRepository;
		this.statusModePolicyService = statusModePolicyService;
		this.sysParamsService = sysParamsService; 
		this.maturityScheduleRepository = maturityScheduleRepository;
		this.tableID = EnmSysTable.TRANSACTION;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionModel getDetail(long id) {
		
//		try {
//			jobLauncher.run(job2, new JobParameters());
//		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
//				| JobParametersInvalidException e) {
//			// TODO Auto-generated catch block
////			e.printStackTrace();
//		}
		
		// boolean restarted = springBatchService.resumeWorkflow(185l);
		// System.out.println("RESTARTED : " + restarted);

//		EnmSysTask taskID = EnmSysTask.VIEW;
		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<TransactionModel> trxModel = transRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxModel.get();
	}

	public TransactionModel getDetail3(long id) {

//		EnmSysTask taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<TransactionModel> trxModel = transRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxModel.get();
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionModel getDetail2(long id) {

//		EnmSysTask taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<TransactionModel> trxModel = transRepository.getTransactionDetail(id);

		trxModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

//		System.out.println("AUTO--> POSTED PAYMENT AMOUNT " + trxModel.get().getPostedPaymentAmt());
//		System.out.println("AUTO--> POSTED PAYMENT AMOUNTCV " + trxModel.get().getPostedPaymentAmtCv());
		return trxModel.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq, Long trxSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;
		Page<TransactionGridDto> modelObjects = null;
		int excessFor = -1;
		
		
//		try {
//		//new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters();
//			jobLauncher.run(job, new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters());
//		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
//				| JobParametersInvalidException e) {
//			// TODO Auto-generated catch block
////			e.printStackTrace();
//		}
		
		// This will filter Excess Approval Grid Data
		// 131889 is for customer, 131888 is for country
		if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())
				|| MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {
			if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACOUNTRY.getIntDealTypeSysSeq();
			} else if (MenuSysSeq.equals(EnumDealType.EAMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACUSTOMER.getIntDealTypeSysSeq();
			}

			modelObjects = transRepository.fetchTransactionGridByExcessFor(getStatusByIDInt(MenuSysSeq), userSysSeq,
					excessFor, pageable);
		} else {
			// TODO: Use the folderID param to create an Array list based on this folder
			// Fetching Pending Distribution Queue Grid Records
			if (MenuSysSeq.equals(EnumDealType.PDTMENUSYSSEQ.getIntegerDealTypeSysSeq())) {
				modelObjects = transRepository.fetchTransactionGridForPendingDistReq(userSysSeq, pageable);
			} else {
				modelObjects = transRepository.fetchTransactionGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq,
						pageable);
			}

		}

//		if (transRepository.isLockExists(trxSysSeq)) {
//			dealLockService.releaseAutoLock(trxSysSeq, userSysSeq);
//		}

		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionGridDto> getParentLookupGrid(Pageable pageable, Long userSysSeq, Long dealSysSeq,int isDetached) {
		EnmSysTask taskID = EnmSysTask.VIEW;
		
		Page<TransactionGridDto> modelObjects = transRepository.fetchTransactionGridByBidSysSeq(dealSysSeq, userSysSeq, isDetached, pageable);
		
		return modelObjects;
	}
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionGridDto> getGridLookup(Pageable pageable, Long userSysSeq, Long trxSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		// TODO: Use the folderID param to create an Array list based on this folder
		List<Integer> allowed = statusModePolicyService.getStatusModelPolicyList(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode());
		Page<TransactionGridDto> modelObjects = transRepository
				.fetchTransactionGridByFolderIDForLinkedToBid(getStatusByID(119), userSysSeq, allowed, pageable);
		System.out.println("--------------<<<<<<<<<<<<<<<<<<>>>>>>>>");
//		System.out.println(getStatusByID(101349));
		System.out.println("--------------<<<<<<<<<<<<<<<<<<>>>>>>>>");

		return modelObjects;

	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		TransactionStatusListDto transactionStatusListDto = transRepository.getStatusListByMenuSysSeq(menuSysSeq);

		List<Long> convertedRankList = Stream.of(transactionStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	public List<Integer> getStatusByIDInt(Integer menuSysSeq) {

		TransactionStatusListDto transactionStatusListDto = transRepository.getStatusListByMenuSysSeq(menuSysSeq);

		List<Integer> convertedRankList = Stream.of(transactionStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Integer::parseInt).collect(Collectors.toList());
		return convertedRankList;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CPViewMoreDetailDto getCPViewMoreDetail(long id, long branchid) {

		CPViewMoreDetailDto trxCPViewMoreDetailDto = transComputations.FindBasicInfoForCounterParty(id, branchid);
		return trxCPViewMoreDetailDto;
	}

	/**
	 * This is the main method for ADDING a Transaction record into the repository.
	 * 
	 * @author Asad Sheikh
	 * @param objModel The model object (containing input transaction data) to be
	 *                 added in the repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionModel add(TransactionModel objModel) {

		EnmSysTask taskID;
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}
		
		if (objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null)
		{
			transBusinessValidations.vldCreditSave(objModel);
		}

		// TODO: Uncomment the Code for the Transaction related Computations
		bResult = transComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the Transaction Data Validations
		bResult = transDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for Transaction Business Validations
		// bResult = transBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.

//		bResult = true;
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
			TransactionModel modelObject = transRepository.save(objModel);

			// 0 is Credit, 1 is Bid
			if (objModel.getIsBidDeal() == 0) {
				transRepository.addBidInProcess(objModel.getBidTrxSysSeq(), modelObject.getBalAmount(),
						modelObject.getBalAmountCv());
			}

			/**
			 * COMMENT ADDED BY - Asad Sheikh
			 * IMPORTANT - Please don't remove the following call to .updateTempDataInTransaction()
			 * method. This method does not alter the state of the Trx record, it is only a dummy
			 * update in database (through JPQL) which will force Hibernate to write the data into 
			 * the database. (Although the DB Transaction would be committed later at the end of method).
			 * ---
			 * This is a MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this newly
			 * added / updated Trx record. 
			 */
			int iRecords = transRepository.updateTempDataInTransaction(objModel.getSysSeq());
			
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = transComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.T);

		
			TransCommon transCommon = new TransCommon();

			System.out.println("DAA-TRANS-START");
			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
			fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);

			daaTrans.createDAA(daaDealInfoDto);
			System.out.println("DAA-TRANS-END");

			// transCommon.fillTransDealInfoMap(daaDealInfoDto,objModel);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			createTransLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Entered);

			// appLogger.info("Transaction Record has been added successfully");
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

//			TransactionModel transModel2 = getDetail2(objModel.getSysSeq());
			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(modelObject.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(modelObject.getSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return modelObject;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for MODIFYING / UPDATING a Transaction record into
	 * the repository.
	 * 
	 * @author Asad Sheikh
	 * @param objModel The model object (containing input transaction data) to be
	 *                 added in the repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public TransactionModel update(TransactionModel objModel) {

		boolean bResult = false;
		EnmSysTask taskID;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside Transaction Service - Update");

		if (!transRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("transaction.TransNotFound", null);

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		if (tableID != EnmSysTable.NONE) {
//			if (objModel.getStatus() == 10)
//				this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
//			else
//				this.setStatus(objModel, (int) EnmSysStatus.Modified.getStatusId());
//		}

		// TODO: Uncomment the Code for the Transaction related Computations
		bResult = transComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the Transaction Data Validations
		bResult = transDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for Transaction Business Validations
		// bResult = transBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.
//		bResult = true;
		if (bResult) {

			// For concurrency control - @VersionNo auto tfillLimitEntitiesInfoakes care of
			// version increment
			// and checking for version updates.
			TransGuarantorModel guarModel = null;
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
			TransactionOptimizedDetailDto bidTransDto = transRepository
					.getTransOptimizedDetail(objModel.getBidTrxSysSeq());
			// for crd prev balance amount, for some reason im not able to get prev cred
			// amount
			TransactionOptimizedDetailDto credTransDto = transRepository.getTransOptimizedDetail(objModel.getSysSeq());

			TransactionModel modelObject = transRepository.save(objModel);

			if (bidTransDto != null) {

				BigDecimal updatedBidInProcessAmount = (bidTransDto.getBidInprocessAmountCv()
						.subtract(credTransDto.getBalAmountCv())).add(modelObject.getAmountCv());

				BigDecimal updatedBidInProcessAmountCv = (bidTransDto.getBidInprocessAmountCv()
						.subtract(credTransDto.getBalAmountCv())).add(modelObject.getAmountCv());

				// this query will only run in-case of credit deal
				if (objModel.getIsBidDeal() == 0) {
					int result = transRepository.updateBidInProcessAmount(modelObject.getBidTrxSysSeq(),
							updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidTransDto.getVersionNo());
				}
			}
			// BID IN PROCESS AMOUNT UPDATE HERE
			
			if (guarModel != null)
				guarModel = transGuarRepository.save(guarModel);
			
			/**
			 * COMMENT ADDED BY - Asad Sheikh
			 * IMPORTANT - Please don't remove the following call to .updateTempDataInTransaction()
			 * method. This method does not alter the state of the Trx record, it is only a dummy
			 * update in database (through JPQL) which will force Hibernate to write the data into 
			 * the database. (Although the DB Transaction would be committed later at the end of method).
			 * ---
			 * This is a MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this newly
			 * added / updated Trx record. 
			 */
			transRepository.updateTempDataInTransaction(objModel.getSysSeq());
			
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = transComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.T);

			
			
			if(objModel.getIsResrvLmt() == 0) {
				System.out.println("DAA-TRANS-MODIFY-START");
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
				daaTrans.deleteDAA(daaDealInfoDto);
				daaTrans.createDAA(daaDealInfoDto);
				System.out.println("DAA-TRANS-MODIFY-END");
			}	

	

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			createTransLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Modified);

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

//			TransactionModel transModel2 = getDetail2(objModel.getSysSeq());
			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(objModel.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.T.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return modelObject;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for deleting a Transaction record from the
	 * repository.
	 * 
	 * @author Asad Sheikh
	 * @param transID  The Transaction sys sequence to be deleted
	 * @param versioNo The current (client side) version of the transaction
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long transID, int versionNo) {

		EnmSysTask taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		TransactionModel transModel = getDetail2(transID);
		if(transModel.getIsResrvLmt() == 1)
		{
			dealActionTrans.doDealAction(transID, EnumDealType.T, transModel.getLeSysSeq(), transModel.getVersionNo(), transModel.getLstActnStatus(), EnmSysStatus.None.getStatusId());
		}		
		messageService.deleteEmailMsgsForTransaction(transID); // delete Transaction msgs of this sysseq from DB (Table:
													// CORRRISKADMIN.DL_ACTION_MSG)

		if (!transRepository.existsById(transID))
			throw new CorrCustomException("transaction.TransNotFound", null);
//		==============================================================================
		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();

		TransGuarantorModel trxGuarModel = transGuarRepository.findByPrntTransactionSysSeq(transID);

		if (transGuarRepository.existsByPrntTransactionSysSeq(transID)) {
			System.out.println("Guarantor Sysseq  found");

			daaDealInfoDto.setDealSysSeq(transID);
			daaDealInfoDto.setIsGuarantor(true);
			daaDealInfoDto.setGuarSysSeq(trxGuarModel.getTrxGuarSysSeq());
			daaTrans.deleteDAA(daaDealInfoDto);

			transGuarRepository.deleteByPrntTransactionSysSeq(transID);
		}


		transRepository.removeBidInProcess(transModel.getBidTrxSysSeq(), transModel.getBalAmount(),
				transModel.getBalAmountCv());

		daaDealInfoDto.setDealSysSeq(transID);
		daaDealInfoDto.setIsGuarantor(false);
		if (trxGuarModel != null)
			daaDealInfoDto.setGuarSysSeq(trxGuarModel.getTrxGuarSysSeq());
		daaTrans.deleteDAA(daaDealInfoDto);

//		===============================================================================

		// Deleting the child entities (Guaranteer, Collateral, Documents, (AND IN THE
		// FUTURE) Income records
		// Delete Guaranteer
		Long lNoOfGuarRecord = transGuarRepository.deleteByPrntTransactionSysSeq(transID);
		System.out.print("No of Gurarantors Deleted: " + Long.toString(lNoOfGuarRecord));

		// Delete Collateral
		Long lNoOfCollRecord = transCollRepository.deleteByPrntTransactionSysSeq(transID);
		System.out.print("No of Collaterals Deleted: " + Long.toString(lNoOfGuarRecord));

		// Deleting Documents / Attachments
		fileRepository.deleteByLinkedDealSysSeq(transID);

		// Deleting Transaction itself
		transRepository.deleteById(transID);

		// create the audit log entry
		// TODO: Change the "T" with a generic type of logic here
		createTransLog(transID, "Transaction", taskID, EnmSysStatus.Entered);
//		System.out.println("==========Start Message Generaion==========");
//
//		// create and fill DealTokenValuesDto
//
//		TransactionModel transModel2 = getDetail2(objModel.getSysSeq());
//
//		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//		fillDealTokenValuesDto(dealTokenValuesDto, transModel2);
//		messageService.generateMessage(objModel.getSysSeq(),
//				(int) EnumDealType.T.getDealTypeSysSeq(), EnmSysStatus.Entered.getStatusId(),EnmSysStatus.Modified.getStatusId(),
//				dealTokenValuesDto);
//		System.out.println("==========End Message Generaion==========");

	}

	/**
	 * This method adds trans log entries for operations records. (Transaction)
	 * 
	 * @param sysSeq   Transaction's numeric system sequence number.
	 * @param trxType  Always T here
	 * @param statusID Current status of the parent deal (Transaction)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long sysSeq, String trxType, EnmSysTask taskID, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.T);

	}
	
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createSystemTransLog(long sysSeq, String trxType, EnmSysTask taskID, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.addSystemLog(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.T);

	}

	private long getSysSeq(TransactionModel modelObject) {
		return modelObject.getSysSeq();
	}

	private void setVersionNo(TransactionModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	// TODO: The update of lstActnStatus should be removed from this method.
	// This was done ONLY to temporarily allow UI/FE to by pass this field during
	// save / modify
	private void setStatus(TransactionModel objModel, int statusId) {
		objModel.setStatus(statusId); // This would set the Status of the model object)
		objModel.setSecStatus((long) statusId); // TEMP Code - This would set the Status of the model object)

	}

	private String GetCurrentUserID() {

		// For calls from postman a default currentUserID is set - sgd. This is for
		// development purpose only.
		String currentUserID = "";
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		// Check to confirm, if the user principle is (actually) authenticated or not
		if (!(auth instanceof AnonymousAuthenticationToken)) {
			currentUserID = auth.getName();

		}
		return currentUserID;

	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public float CollateralandGuarantorAmountSum(long transId, TransactionModel trx, TransGuarantorModel guarModel) {

		List<TransCollateralModel> collaterals = transCollRepository.findAllByprntTransactionSysSeq(transId);
		TransGuarantorModel gurantor = transGuarRepository.findByPrntTransactionSysSeq(transId);
		guarModel = gurantor;

		float sum = 0;
		float colsum = 0;
		for (Iterator iterator = collaterals.iterator(); iterator.hasNext();) {
			TransCollateralModel model = (TransCollateralModel) iterator.next();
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

	BigDecimal getPercentValue(BigDecimal b, BigDecimal c) {
		return b.multiply(new BigDecimal(100)).divide(c);
	}

	BigDecimal getPercentAmount(BigDecimal b, BigDecimal per) {
		return b.divide(new BigDecimal(100)).multiply(per);
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, TransactionModel transactionModel) {

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(transactionModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(transactionModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(transactionModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(transactionModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(transactionModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(transactionModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(transactionModel.getIcr2CbtierSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CT.getLimitEntitySysSeq(), limitEntity_CT);

		// BU
		DealEntityValueBasedOnActor limitEntity_BU = new DealEntityValueBasedOnActor();
		limitEntity_BU.setActorBased(false);
		limitEntity_BU.setEntityValue(transactionModel.getBranchSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BU.getLimitEntitySysSeq(), limitEntity_BU);

		// CG
		DealEntityValueBasedOnActor limitEntity_CG = new DealEntityValueBasedOnActor();
		limitEntity_CG.setActorBased(true);
		limitEntity_CG.setEntityValue_CP(transactionModel.getCpCustGrpSysSeq());
		limitEntity_CG.setEntityValue_CUST(transactionModel.getCustCustGrpSysSeq());
		limitEntity_CG.setEntityValue_PCP(transactionModel.getPcpCustGrpSysSeq());
		limitEntity_CG.setEntityValue_DCR(transactionModel.getDcrCustGrpSysSeq());
		limitEntity_CG.setEntityValue_ICR(transactionModel.getIcrCustGrpSysSeq());
		limitEntity_CG.setEntityValue_ICR2(transactionModel.getIcr2CustGrpSysSeq());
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
		limitEntity_BF.setEntityValue(transactionModel.getBeneSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BF.getLimitEntitySysSeq(), limitEntity_BF);

		// AC

		// System.out.println("DAA-LimitEntity-AC: " +
		// transactionModel.getApplSysSeq());
		DealEntityValueBasedOnActor limitEntity_AC = new DealEntityValueBasedOnActor();
		limitEntity_AC.setActorBased(false);
		limitEntity_AC.setEntityValue(transactionModel.getApplSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.AC.getLimitEntitySysSeq(), limitEntity_AC);

		// ST

		// System.out.println("DAA-LimitEntity-ST: " +
		// transactionModel.getBranchSysSeq());
		DealEntityValueBasedOnActor limitEntity_ST = new DealEntityValueBasedOnActor();
		limitEntity_ST.setActorBased(false);
		limitEntity_ST.setEntityValue(transactionModel.getBranchSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.ST.getLimitEntitySysSeq(), limitEntity_ST);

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

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, TransactionModel transactionModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {

		daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), transactionModel.getCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), transactionModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), transactionModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), transactionModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), transactionModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), transactionModel.getIcr2SysSeq());

		Stack<Long> pfSysSeqs = new Stack<Long>();
		dealPortfolioLimit.forEach(sysSeqItem -> {

			// pfSysSeqs.push(80166L);
			pfSysSeqs.push(sysSeqItem.getSysSeq());
		});

		daaDealInfoDto.setCaps(pfSysSeqs);

	}

	public void fillDAADealInfoDtoForCollateral(DAADealInfoDto daaDealInfoDto) {
		BigDecimal AmntSum = BigDecimal.ZERO;
		BigDecimal AmntCvSum = BigDecimal.ZERO;
		List<TransCollateralModel> collaterals = transCollRepository
				.findAllByprntTransactionSysSeq(daaDealInfoDto.getDealSysSeq());
		for (int i = 0; i < collaterals.size(); i++) {
			AmntSum = AmntSum.add(collaterals.get(i).getEffCltrlAmount());
			AmntCvSum = AmntCvSum.add(collaterals.get(i).getEffCltrlAmountCv());
		}
		daaDealInfoDto.setCumCollateralAmt(AmntSum);
		daaDealInfoDto.setCumCollateralAmtCV(AmntCvSum);
		daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
		daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
		daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);
	}

	public void fillDAADealInfoDtoForGuarantor(DAADealInfoDto daaDealInfoDto) {
		TransGuarantorModel gurantor = transGuarRepository.findByPrntTransactionSysSeq(daaDealInfoDto.getDealSysSeq());

		if (gurantor != null) {
			daaDealInfoDto.setCumGuarantorAmt(gurantor.getEffGuarAmount());
			daaDealInfoDto.setCumGuarantorAmtCV(gurantor.getEffGuarAmountCv());
		} else {
			daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
			daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);

		}
		daaDealInfoDto.setPostedPaymentAmt(BigDecimal.ZERO);
		daaDealInfoDto.setPostedPaymentAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setBidDetchAmount(BigDecimal.ZERO);
		daaDealInfoDto.setBidDetchAmountCv(BigDecimal.ZERO);

	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, TransactionModel transactionModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {
		fillLimitEntitiesInfo(daaDealInfoDto, transactionModel);

		if (dealPortfolioLimit != null)
			fillActorsInfo(daaDealInfoDto, transactionModel, dealPortfolioLimit);
		daaDealInfoDto.setDealSysSeq(transactionModel.getSysSeq());

		// final long dealTenor
		// =ChronoUnit.DAYS.between(CommonComputations.convertToLocalDate(transactionModel.getExpDate()),
		// CommonComputations.convertToLocalDate(transactionModel.getMatDate()));
		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, transactionModel.getStDate(),
				transactionModel.getMatDate());
		// System.out.println("DealTenor--->>>" + dealTenor);
		daaDealInfoDto.setDealTenor(dealTenor);

		daaDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());

		daaDealInfoDto.setIncidentalDealIndicator(transactionModel.getIncdntDlIndctr());

		daaDealInfoDto.setGuarSysSeq(null);

		daaDealInfoDto.setIsGuarantor(false);

		daaDealInfoDto.setLegalEntitySysSeq(transactionModel.getLeSysSeq());

		daaDealInfoDto.setCuSysSeq(transactionModel.getCuSysSeq() == null ? 0 : transactionModel.getCuSysSeq());

		daaDealInfoDto.setDealBalanceAmt(transactionModel.getBalAmount());

		daaDealInfoDto.setDealBalanceAmtCV(transactionModel.getBalAmountCv());

		daaDealInfoDto.setMaxDealAmt(transactionModel.getMaxTrxAmount());

		daaDealInfoDto.setMaxDealAmtCV(transactionModel.getMaxTrxAmountCv());

		daaDealInfoDto.setCumCollateralAmt(transactionModel.getCumCollateralAmt() == null ? BigDecimal.ZERO
				: transactionModel.getCumCollateralAmt());

		daaDealInfoDto.setCumCollateralAmtCV(transactionModel.getCumCollateralAmtCv() == null ? BigDecimal.ZERO
				: transactionModel.getCumCollateralAmtCv());

		daaDealInfoDto.setCumGuarantorAmt(transactionModel.getCumGuarantorAmt() == null ? BigDecimal.ZERO
				: transactionModel.getCumGuarantorAmt());

		daaDealInfoDto.setCumGuarantorAmtCV(transactionModel.getCumGuarantorAmtCv() == null ? BigDecimal.ZERO
				: transactionModel.getCumGuarantorAmtCv());

		daaDealInfoDto.setPostedPaymentAmt(transactionModel.getPostedPaymentAmt() == null ? BigDecimal.ZERO
				: transactionModel.getPostedPaymentAmt());
		daaDealInfoDto.setPostedPaymentAmtCV(transactionModel.getPostedPaymentAmtCv() == null ? BigDecimal.ZERO
				: transactionModel.getPostedPaymentAmtCv());

	}

	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto, TransactionOptimizedDetailDto transactionModel,
			EnmSysStatus enmNextStatus) {

		violationDealInfoDto.setDealSysSeq(transactionModel.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());

		// violationDealInfoDto.setDealActionSysSeq(50L); // TODO - actionSysSeq
		violationDealInfoDto.setDealSysSeq(transactionModel.getSysSeq()); // 66429L
		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		violationDealInfoDto.setUserSysSeq(userObj.getId());

		violationDealInfoDto.setDealStatus(enmNextStatus.getStatusId());
		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealContrRefNo(transactionModel.getContrRefNo());
		violationDealInfoDto.setDealAmt(transactionModel.getAmount());
		violationDealInfoDto.setDealAmtCV(transactionModel.getAmountCv());
		violationDealInfoDto.setDealBalanceAmt(transactionModel.getBalAmount());
		violationDealInfoDto.setDealBalanceAmtCV(transactionModel.getBalAmountCv());
		violationDealInfoDto.setDealMatDate(transactionModel.getMatDate());
		violationDealInfoDto.setDealStartDate(transactionModel.getMatDate());
		violationDealInfoDto.setDealCcySysSeq(transactionModel.getCcySysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, transactionModel.getStDate(),
				transactionModel.getMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	/**
	 * @param leSysSeq
	 * @param pageable
	 * @return
	 * @see com.corrtec.corrrisk.transaction.TransactionLookupDto
	 * @see com.corrtec.corrrisk.transaction.TransactionRepository.fetchTransactionLookupByDeal
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransactionLookupDto> fillTransactionLookupDto(long leSysSeq, Pageable pageable) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		Page<TransactionLookupDto> transactionLookupDto = transRepository.fetchTransactionLookupByDeal(leSysSeq,
				listOfStatusToFilterData, pageable);
		return transactionLookupDto;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionLookupValChecksDto> lookupvalidationchecks(long leSysSeq, long policyCode) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		List<TransactionLookupValChecksDto> transactionLookupDto = transRepository.lookupvalidationchecks(leSysSeq, policyCode);
		return transactionLookupDto;
	}	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionBidLookupValChecksDto> bidlookupvalidationchecks(long leSysSeq, long policyCode) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		List<TransactionBidLookupValChecksDto> transactionbidLookupDto = transRepository.bidlookupvalidationchecks(leSysSeq, policyCode);
		return transactionbidLookupDto;
	}

	/**
	 * @param transId
	 * @return
	 * @see com.corrtec.corrrisk.transaction.fillTransactionDistributionDto
	 * @see com.corrtec.corrrisk.transaction.TransactionRepository.fetchTransactionDistributionDto
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionDistributionDto fillTransactionDistributionDto(long transId) {
		TransactionDistributionDto transactionDistributionDto = transRepository
				.fetchTransactionDistributionDto(transId);
		return transactionDistributionDto;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getTransLAC(Long sysSeq) {

		return transRepository.getTransLAC(sysSeq);

	}

	List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(Long sysSeq, Long leSysSeq) {

		return transRepository.getDealLimitCommentRestriction(sysSeq, leSysSeq);

	}

	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		return transRepository.getLimitGlobalPosition(sysSeq);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = transRepository.getLimitCheckMaster(dealSysSeq,
					dealViolationSysSeq);
			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = transRepository.getLimitCheckDetail(dealSysSeq,
					dealViolationSysSeq);

			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

			if (returnLastComments) { // last violation comments.
				List<AppViolationsDto> appViolationsDtos = dealViolationService.getTransAppViolations(dealSysSeq);
				if (!appViolationsDtos.isEmpty()) {
					limitCheckWindowDto.setComments(appViolationsDtos.get(0).getComments());
					limitCheckWindowDto.setExternalComments(appViolationsDtos.get(0).getExternalComments());
					limitCheckWindowDto.setExtApprover(GlobalConstants.BYTE_TRUE);
				}
			} else { // current violation comments.
				limitCheckWindowDto.setComments(dealViolationModel.getApprComments());
				limitCheckWindowDto.setExternalComments(dealViolationModel.getExtApprComments());
				limitCheckWindowDto.setExtApprover(dealViolationModel.getIsExtAppr());

			}
		}
		return limitCheckWindowDto;

	}

	/**
	 * This is the main method for submit a Transaction record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 submitted.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel submit(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		EnmSysTask taskID = EnmSysTask.SUBMIT;
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		

		if (tableID != EnmSysTable.NONE) {
			if (objTransDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
						objTransDto.getLeSysSeq(), pviVersionNo,
						EnmSysStatus.Entered.getStatusId(), enmNextStatus.getStatusId());

			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
						objTransDto.getLeSysSeq(), pviVersionNo,
						objTransDto.getLstActnStatus(),
						EnmSysStatus.Submitted.getStatusId());
			}
		}

		bResult = true;
		if (bResult) {
			if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				transRepository.updateAllStatuses(pvlTrxSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						objTransDto.getLstActnStatus());
			} else {
				transRepository.updateAllStatuses(pvlTrxSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						EnmSysStatus.Submitted.getStatusId());
			}

			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");
			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//			
			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			
// 			System.out.println("==========Start Message Generaion==========");
			
// 			MaturityScheduleMsgTknDto matSchMsgTokenDto = maturityScheduleRepository
// 					.findMSFieldsForGenerateMsg(136657L);
// 			DealTokenValuesDto msdDalTokenValuesDto = new DealTokenValuesDto();
// //			
// 			fillMsTokenValuesDto(msdDalTokenValuesDto, matSchMsgTokenDto);
// 			messageService.generateMessage(136657,
// 					(int)13, 3242L,
// 					enmNextStatus.getStatusId(), msdDalTokenValuesDto);
// 			System.out.println("==========End Message Generaion==========");
			
			
			
			
			if (!Objects.isNull(objTransDto.getBidTrxSysSeq()) && transRepository.isDistExists(objTransDto.getBidTrxSysSeq()) &&  objTransDto.getIsBidDeal() == 0) {
				System.out.println(">>>>> IN IF bidTrxSysSeq");

				transRepository.updateSecStatus(pvlTrxSysSeq, EnmSysStatus.Awaiting_Permission.getStatusId());
				createTransLog(pvlTrxSysSeq, "Transaction", taskID,
						EnmSysStatus.Awaiting_Permission);

				return objModel;
			}
			
			

			return objModel;
		} else {
			return null;
		}

	}
	//only for testing
	public void fillMsTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			MaturityScheduleMsgTknDto matSchMsgTokenDto) {

		dealTokenValuesDto.setMsSysSeq(matSchMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setMsTrxSysSeq(matSchMsgTokenDto.getTrxSysSeq());;
		dealTokenValuesDto.setMsPartBoughtSysSeq(matSchMsgTokenDto.getPartBoughtSysSeq());
		dealTokenValuesDto.setMaturityRefNo(matSchMsgTokenDto.getMaturityRefNo());
		dealTokenValuesDto.setExpPaymentDate(matSchMsgTokenDto.getExpPaymentDate());
		dealTokenValuesDto.setMsContrRefNo(matSchMsgTokenDto.getMsContrRefNo());
		dealTokenValuesDto.setMsCbname(matSchMsgTokenDto.getMsCbname());
	}
	//only for testing
	public int updateStatusToPaid(Long pvlTrxSysSeq,int pviStatus, long pviSecStatus,long pviLstActionStatus) {

		int i = transRepository.updateAllStatuses(pvlTrxSysSeq, pviStatus,
				pviSecStatus, pviLstActionStatus);
		
		return i;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel declineAndDeleteViolation(DAAdealRequestModel objModel, long dealViolationSysSeq) {
		dealViolationService.deleteViolations(dealViolationSysSeq);
		return decline(objModel.getLongData().get("sysSeq") ,EnumDealType.T,objModel.getIntData().get("versionNo"),objModel);
	}

	
	/**
	 * This is the main method for decline a Transaction record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		transBusVldtion.vldDeclineTrans(objModel, objTransDto);

		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Declined.getStatusId(), pveDealType.getDealTypeSysSeq()).getIsDual();

		if (isDual.equals(1)) {
			if (tableID != EnmSysTable.NONE) {
				if (objTransDto.getSecStatus() == EnmSysStatus.First_Decline.getStatusId())
					enmNextStatus = EnmSysStatus.Declined;
				else
					enmNextStatus = EnmSysStatus.First_Decline;
			}
		}
		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					objTransDto.getLstActnStatus());

			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for Rebound a Transaction record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rebound(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}


		transBusinessValidations.vldReboundTrans(objModel);
		
		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq() , objTransDto.getVersionNo(),
				objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());

		if (!transRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded;
		}

		bResult = true;
		if (bResult) {

			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());


			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unbound(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.UNBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;

		//		
		TransactionOptimizedDetailDto transOptimizedDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(transOptimizedDto.getIsResrvLmt() == 1)
		{
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId());
			return objModel;
		}
		
		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				transOptimizedDto.getLeSysSeq(), pviVersionNo,
				transOptimizedDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());


		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Submitted;
		}

		bResult = true;
		if (bResult) {
			if (transOptimizedDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| transOptimizedDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				transRepository.updateAllStatuses(pvlTrxSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						transOptimizedDto.getLstActnStatus());
			} else {
				transRepository.updateAllStatuses(pvlTrxSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						EnmSysStatus.Submitted.getStatusId());
			}

	
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		// No TSK ID FOR ROLL BACK
		EnmSysTask taskID = EnmSysTask.ROLLBACK;
		
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		Long enmNextStatus = objTransDto.getLstActnStatus();
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();

		Long[] values = commonRollBack.rollBackWork(pvlTrxSysSeq,objTransDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];


		if (callWF == 1) {
			dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
					objTransDto.getLeSysSeq(),pviVersionNo, rollBackStatus,
					objTransDto.getLstActnStatus());
		}


		bResult = true;
		if (bResult) {


			if (changeStatus == 1) {

				transRepository.updateAllStatuses(pvlTrxSysSeq,
						(int) rollbackto.intValue(), rollbackto, rollbackto);
			} else {
				transRepository.updateStatus(pvlTrxSysSeq,
						(int) rollbackto.intValue());
				transRepository.updateSecStatus(pvlTrxSysSeq, rollbackto);
			}

			removeReservations(pvlTrxSysSeq,objTransDto.getSecStatus());
			removeViolations(pvlTrxSysSeq,objTransDto.getSecStatus());

			
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, EnmSysStatus.Rolled_Back);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(),taskID.getTaskID(), enmNextStatus,
					dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	private void removeReservations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			daaTransCustDetailRepository.removeReservations(dealSysSeq);
			daaTransCtryDetailRepository.removeReservations(dealSysSeq);
		}
	}

	private void removeViolations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxSysSeq(dealSysSeq);
			if(dealViolationSysSeq!=null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
		}
	}

	private void removeViolations(Long dealSysSeq) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxSysSeq(dealSysSeq);
			if(dealViolationSysSeq!=null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
	}

//	private Long[] rollBackWork(DAAdealRequestModel objModel) {
//		List<TransLogDto> logs = transLogger.findLogForTransByRecordID(objModel.getLongData().get("sysSeq"));
//		
//		//Long rollbackto = decideRollBackTo(logs);
//		List<DealAppStatusModel> appStatuses = appStatusService.findLogForTransByStatus(objModel.getLongData().get("secStatus"));
////		Long rollbackto = decideRollBackToAppStatus(logs,appStatuses);
//		//
//		System.out.println("YAHAN TK AGYA --" + "get App Statuses"  );
//		
//		Long rollbackto = -1L;
//		Long changeStatus = -1L;
//		Long callWF = -1L;
//		List<Long> statuses = new ArrayList<>();
//		for (Iterator iterator = appStatuses.iterator(); iterator.hasNext();) {
//			DealAppStatusModel model = (DealAppStatusModel) iterator.next();
//			statuses.add(model.appSecStatus);
//			System.out.println("secStatus " + model.appSecStatus);
//		}
//		
//		for (int i = 0; i < logs.size(); i++) {
//			if( statuses.contains( logs.get(i).getLogRecStatusID())) {
//				rollbackto = logs.get(i).getLogRecStatusID();
//				int index = statuses.indexOf(rollbackto);
//				changeStatus = appStatuses.get(index).changeLstActnStatus;
//				callWF = appStatuses.get(index).callRollBack;
//				break;
//			}
//		}
//		Long[] values = {rollbackto,changeStatus,callWF};
//		return values;
//	}
//	
//	private Long decideRollBackToAppStatus(List<TransLogDto> logs, List<DealAppStatusModel> appStatus) {
//		List<Long> statuses = new ArrayList<>();
//		for (Iterator iterator = appStatus.iterator(); iterator.hasNext();) {
//			DealAppStatusModel model = (DealAppStatusModel) iterator.next();
//			statuses.add(model.appSecStatus);
//		}
//
//		for (int i = 0; i < logs.size(); i++) {
//			if (statuses.contains(logs.get(i).getLogRecStatusID()))
//				return logs.get(i).getLogRecStatusID();
//		}
//
//		return 0L;
//	}

//	private Long decideRollBackTo(List<TransLogDto> logs) {
//
//		int rollbacks = 0;
//		int i = 1;
//		Long statusAtI = 0L;
//		while (true) {
//			statusAtI = logs.get(i).getLogRecStatusID();
//			if (statusAtI.longValue() == EnmSysStatus.Rolled_Back.getStatusId()) {
//				rollbacks += 1;
//				i += 2;
//			} else {
//				statusAtI = logs.get(i + rollbacks).getLogRecStatusID();
//				i = i + rollbacks;
//				if (statusAtI.longValue() != EnmSysStatus.Rolled_Back.getStatusId()) {
//					break;
//				}
//			}
//		}
//
//		return statusAtI;
//
//	}

	/**
	 * This method would return the (consolidated) deal specific exposures of a
	 * deal. It internally invokes the fetchDealExposure (named) method for every
	 * actor type from the exposure repositories. And builds up the consolidated
	 * picture of exposures for all actor types involved in a deal (CB, DCR, ICR,
	 * GUAR etc).
	 * 
	 * @param dealSysSeq     The numeric sequence number of the deal, for which
	 *                       exposure needs to be fetched.
	 * @param dealTypeSysSeq The numeric sequence number of the deal type (T/PB/D
	 *                       etc).
	 * @return A List of Dtos containing the specific (and limited) data for the
	 *         limit exposures only.
	 * @see com.corrtec.corrrisk.daa.common.DAALimitExposureDto
	 */
	public List<DAALimitExposureDto> fetchDealExposureConslidated(long dealSysSeq) {

		// Two separate calls. One for DAATransCtryRepository, and the other for
		// DAATransCBRepository

		// Customer exposure call
		List<DAALimitExposureDto> dtoDAAExpCust = daaTransCustRepository.fetchDealExposures(dealSysSeq);

		// Country exposure call
		List<DAALimitExposureDto> dtoDAAExpCtry = daaTransCtryRepository.fetchDealExposures(dealSysSeq);

		List<DAALimitExposureDto> dtoDAAExposuresAll = transComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry,
				dtoDAAExpCust);
		return dtoDAAExposuresAll;

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel pullback(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.PULL_BACK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Pulled_Back;
		}

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		transBusVldtion.vldPullbackTrans(objModel, objTransDto);

		dealActionTrans.doDealAction(pvlTrxSysSeq,pveDealType,
				objTransDto.getLeSysSeq(), objTransDto.getVersionNo(),
				objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());


		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());
			if(objTransDto.getSecStatus().longValue() == EnmSysStatus.Declined.getStatusId())
			{
				taskID = EnmSysTask.PULLBACK_DECLINE;
			}
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(),  taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	/*
	 * This is the main method for Approve a Transaction record into the repository.
	 * /* This is the main method for Approve a Transaction record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * 
	 * @param objModel The model object (containing input transaction data) to be
	 * approved.
	 * 
	 * @return T The newly entered model object
	 * 
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		EnmSysTask taskID = EnmSysTask.APPROVE;
		boolean bResult = false;
		

		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;

		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Approved.getStatusId(), pveDealType.getDealTypeSysSeq()).getIsDual();

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		
		if (isDual.equals(1)) {

			if (tableID != EnmSysTable.NONE)
				if (objTransDto.getSecStatus() == (int) EnmSysStatus.First_Approve.getStatusId())
					enmNextStatus = EnmSysStatus.Approved;
				else {
					enmNextStatus = EnmSysStatus.First_Approve;
					// taskID = EnmSysTask.FIRST_APPROVE;
				}
		}

		transBusVldtion.vldApproveTrans(objModel, objTransDto);

		/////////////////// Resrv Selection ////////////////////
		List<ResrvSelectedDto> existingCBReservations = null;
		List<ResrvSelectedDto> existingCtryReservations = null;

		if (objModel.getResrvSelected()) {
			existingCBReservations = transRepository.getExistingReservatoinsCB(pvlTrxSysSeq);
			existingCtryReservations = transRepository
					.getExistingReservatoinsCtry(objModel.getLongData().get("sysSeq"));
		}
		objModel.setAppResrvDtos(processApplicableReservations(objModel, objModel.getLongData().get("leSysSeq")));
		if (!objModel.getResrvSelected() && !objModel.getAppResrvDtos().isEmpty()) {
			return objModel;
		}

		////////////////////////////////////////////////////////

		//////////////// LimitCheckWorkflow Call ///////////////
		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
			fillViolationDealInfoDto(violationDealInfoDto, objTransDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.T,
					objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				rollbackSelectedResrvs(objModel, existingCBReservations, existingCtryReservations);
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(objModel.getLongData().get("sysSeq"), null,
						enmNextStatus == EnmSysStatus.Approved);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			violationsTrans.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.T.getDealTypeSysSeq(), null, null, null);
			createTransLog(objModel.getLongData().get("sysSeq"), "Transaction", EnmSysTask.OVERRIDE_VIOLATIONS,
					enmNextStatus);
			if (objModel.getResrvSelected()) {
				updateSelectedResrv(objModel);
			}
		}

		objModel.getAppResrvDtos().clear();
		////////////////////////////////////////////////////////
		dealActionTrans.doDealAction(objModel.getLongData().get("sysSeq"), EnumDealType.T,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId());

//		Credit Detach Start - WF
		if (objTransDto.getIsBidDeal().equals(Integer.valueOf(0)) && !(objTransDto.getBidTrxSysSeq() == (null))
				&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
				&& (objTransDto.getIsDetached().equals(Integer.valueOf(0)) || objTransDto.getIsDetached() == (null))) {

			bidDetachWf(objModel.getLongData().get("sysSeq"), objModel.getLongData().get("prntDealSysSeq"),
					objTransDto.getBalAmount(), objTransDto.getBalAmountCv());

		}
//		Credit Detach End - WF		

		if (!transRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		// TEMPORARY CODE.
		bResult = true;
		if (bResult) {

			transRepository.updateAllStatuses(objModel.getLongData().get("sysSeq"),
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Approve ? objModel.getLongData().get("lstActnStatus")
							: enmNextStatus.getStatusId());
			// fetching the sysSeq of the newly added record
			long sysSeq = objModel.getLongData().get("sysSeq");

			if (enmNextStatus == EnmSysStatus.First_Approve) {
				taskID = EnmSysTask.FIRST_APPROVE;
			} else {
				taskID = EnmSysTask.APPROVE;
			}

			createTransLog(sysSeq, "Transaction", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(objModel.getLongData().get("sysSeq"));

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(objModel.getLongData().get("sysSeq"),
					(int) EnumDealType.T.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	public void paid(DAAdealRequestModel objModel) {

		transBusVldtion.vldPaidTrans(objModel);

	}

	private void updateSelectedResrv(DAAdealRequestModel objModel) {
		for (AppResrvDto resrv : objModel.getAppResrvDtos()) {
			if (resrv.getActorTypeSysSeq() == EnumActorType.CP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.CUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.PCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GPCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCP.getActorTypeSysSeq()) {

				transRepository.updateReservationsCB(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			} else if (resrv.getActorTypeSysSeq() == EnumActorType.DCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR2.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GDCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR2.getActorTypeSysSeq()) {

				transRepository.updateReservationsCtry(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			}

		}
	}

	private void rollbackSelectedResrvs(DAAdealRequestModel objModel, List<ResrvSelectedDto> existingCBReservations,
			List<ResrvSelectedDto> existingCtryReservations) {
		if (objModel.getResrvSelected()) {
			for (ResrvSelectedDto resrv : existingCBReservations) {
				transRepository.updateReservationsCB(resrv.getDaadSysSeq(), resrv.getResrvSelectedSysSeq());
			}
			for (ResrvSelectedDto resrv : existingCtryReservations) {
				transRepository.updateReservationsCtry(resrv.getDaadSysSeq(), resrv.getResrvSelectedSysSeq());
			}
		}
	}

	private List<AppResrvDto> processApplicableReservations(DAAdealRequestModel objModel, Long leSysSeq) {
		List<AppResrvDto> appResrvDtos = new ArrayList<>();
		if (!objModel.getResrvSelected() && objModel.getOverrideInfoDto() == null) {
			List<AppResrvDtoInterface> appResrvDtosInterface = transRepository
					.getApplicableReservations(objModel.getLongData().get("sysSeq"), leSysSeq);
			if (!appResrvDtosInterface.isEmpty()) {

				for (AppResrvDtoInterface obj : appResrvDtosInterface) {
					AppResrvDto appResrvDto = new AppResrvDto(obj.getActorDescrGroup(), obj.getActorDescrHead(),
							obj.getLimitName(), obj.getCodeValueSysSeq(), obj.getLimitDetailSysSeq(),
							obj.getReservationSysSeq(), obj.getResrvType(), obj.getAllocAmtCv(), obj.getBlockAmtCv(),
							obj.getUtilizedAmtCV(), obj.getExpiryDate(), obj.getShortPurpose(), obj.getLongPurpose(),
							obj.getRestrictions(), obj.getActorTypeSysSeq(), obj.getDaadSysSeq(),
							obj.getAvailableReservedAmt(), obj.getSelected());
					appResrvDtos.add(appResrvDto);
				}
				return appResrvDtos;
			}
		} else if (objModel.getResrvSelected()) {
			updateSelectedResrv(objModel);
			return objModel.getAppResrvDtos();
		}
		return appResrvDtos;
	}

	/**
	 * This is the main method for Book a Transaction record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 booked.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel book(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.BOOK;

		// taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;
		
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}


		
		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.Booked.getStatusId());

	
			// TEMPORARY CODE.
		bResult = true;
		if (bResult) {

			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			
			SysParamsModel sysParam =  sysParamsService.getDetail(1);
			
			if(sysParam.getIsAllowAutoBookDist() != null && sysParam.getIsAllowAutoBookDist().equals(1))
			{
				this.bookActionOnChilds(pvlTrxSysSeq, objModel);
			}
			
			
			
			return objModel;
		} else {
			return null;
		}

	}
	
		/**
	 * This is the main method for Cancel a Transaction record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 cancelled.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel cancel(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel,boolean pvbIsCallFromBatch) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.CANCEL;

		EnmSysStatus enmNextStatus = EnmSysStatus.Cancelled;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}


		/// Release DlDistRequest //////////////
		if (transRepository.isDlDistReqExists(pvlTrxSysSeq)) {
			this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(pvlTrxSysSeq);
		}

		// Validation

		/////////////////////////////////////////
		// This will get the dual operation Rule is enabled or not
		transBusVldtion.vldCancelTrans(objModel, objTransDto);
		CancelActionOnChilds(pvlTrxSysSeq, objModel, objTransDto);

		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq() , pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.Cancelled.getStatusId());
		System.out.println("after submit");

		
		List<Long> statuses = new ArrayList<>();
		statuses.add(EnmSysStatus.Approved.getStatusId());
		statuses.add(EnmSysStatus.Booked.getStatusId());
		Long forRollBack = statuses.contains(objTransDto.getSecStatus())
				? objTransDto.getSecStatus()
				: enmNextStatus.getStatusId();

		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), forRollBack);
			// fetching the sysSeq of the newly added record
			if(pvbIsCallFromBatch)
				createSystemTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			else 
				createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel CancelActionOnChilds(Long dealSysSeq, EnumDealType dealType) {
		
		// sysSeq, trxSysSeq, leSysSeq, versionNo, lstActnStatus, secStatus,
		DAAdealRequestModel reqModel = new DAAdealRequestModel();
		reqModel = CancelAllChilds(dealSysSeq, dealType);

		return reqModel;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel CancelAllChilds(Long dealSysSeq, EnumDealType ActionOnDealType) {

		DAAdealRequestModel reqModel = new DAAdealRequestModel();
		List<DistInfoDto> distInfoDto = null;
		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();

		longData.clear();
		intData.clear();

		if (ActionOnDealType == EnumDealType.TA) {

		} else if (ActionOnDealType == EnumDealType.D) {
			distInfoDto = distService.getDistByTransSysSeq(dealSysSeq);

			for (int i = 0; i < distInfoDto.size(); i++) {
				longData.put("sysSeq", distInfoDto.get(i).getDealSysSeq());
				longData.put("trxSysSeq", distInfoDto.get(i).getDealType());
				longData.put("leSysSeq", distInfoDto.get(i).getLeSysSeq());
				longData.put("lstActnStatus", distInfoDto.get(i).getLstActnStatus());
				intData.put("versionNo", distInfoDto.get(i).getVersionNo());

				reqModel.setLongData(longData);
				reqModel.setIntData(intData);

				distService.cancel(distInfoDto.get(i).getDealSysSeq(),EnumDealType.D ,distInfoDto.get(i).getVersionNo(),reqModel,false/*pvbIsCallFromBatch*/);
			}

		}
		return reqModel;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reserve(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Reserve_Limit;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		//////////////// LimitCheckWorkflow Call/////////////////

		transBusVldtion.vldReserveTrans(objModel, objTransDto);

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.T,
					objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(objModel.getLongData().get("sysSeq"), null,
						false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsTrans.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.T.getDealTypeSysSeq(), null, null, null);
			createTransLog(objModel.getLongData().get("sysSeq"), "Transaction", EnmSysTask.OVERRIDE_VIOLATIONS,
					enmNextStatus);

		}

		System.out.print("Inside Transaction Service - Update");
		dealActionTrans.doDealAction(objModel.getLongData().get("sysSeq"), EnumDealType.T,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"), EnmSysStatus.Reserve_Limit.getStatusId());
		System.out.println("after submit");

		System.out.print("Inside Transaction Service - Update");

		if (!transRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
		}
		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(objModel.getLongData().get("sysSeq"),
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			transRepository.updateIsReserveLimit(objModel.getLongData().get("sysSeq"), 1);
			long sysSeq = objModel.getLongData().get("sysSeq");
			createTransLog(sysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(objModel.getLongData().get("sysSeq"));
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(objModel.getLongData().get("sysSeq"),
					(int) EnumDealType.T.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unReserve(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.UNRESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq(),pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Submitted.getStatusId());

			transRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);
			
			removeViolations(pvlTrxSysSeq);
			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(),taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.RESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq(),pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());


		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Submitted.getStatusId());

			transRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);

			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.REBOUNDED_RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		
		if (objTransDto.getIsResrvLmt() == 1) {
			return null;
		}
		
		transBusinessValidations.vldReboundTrans(objModel);
		
		
		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
					violationDealInfoDto);
			if (isViolation) {

				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlTrxSysSeq, null,
						false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			// call override method.
			violationsTrans.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(), null, null, null);
			createTransLog(pvlTrxSysSeq, "Transaction", EnmSysTask.OVERRIDE_VIOLATIONS,
					enmNextStatus);
		}
		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.Reserve_Limit.getStatusId());

		if (!transRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded_Reserved;
		}
		bResult = true;
		if (bResult) {
			transRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					(int) EnmSysStatus.Reserve_Limit.getStatusId());
			
			transRepository.updateReserveDateAndFlag(pvlTrxSysSeq,objModel.getReserveTimeStamp(),1);

			createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal( Long pvlTrxSysSeq,EnumDealType pveDealType,Long pvlLeSysSeq,int pviVersionNo,Long pvlLstActnStatus ,   boolean isBlockDeal) {

		dealActionTrans.doDealAction(pvlTrxSysSeq, pveDealType,
				pvlLeSysSeq, pviVersionNo,pvlLstActnStatus,
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDealFromDist(DAAdealRequestModel objModel, boolean isBlockDeal) {
		System.out.println("PAYEFFECT: Last Action Status:" + objModel.getLongData().get("lstActnStatus"));
		if (!transRepository.existsById(objModel.getLongData().get("trxSysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		dealActionTrans.doDealAction(objModel.getLongData().get("trxSysSeq"), EnumDealType.T,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"), 590L,
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

	public void bidDetachWf(Long creditSysSeq, Long bidSysSeq, BigDecimal detachAmt, BigDecimal detachAmtCV) {

		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();
		//TransactionModel bidDealModel = getDetail(bidSysSeq);
		
		TransactionOptimizedDetailDto bidDealDto = getTransOptimizedDetail(bidSysSeq);
		longData.clear();
		intData.clear();
		bigData.clear();
		bigData.put("paymentAmt", detachAmt);
		bigData.put("paymentAmtCV", detachAmtCV);
		longData.put("sysSeq", bidDealDto.getSysSeq());
		longData.put("dealTypeSysSeq", EnumDealType.T.getDealTypeSysSeq());
		longData.put("leSysSeq", bidDealDto.getLeSysSeq());
		longData.put("lstActnStatus", bidDealDto.getLstActnStatus());
		intData.put("versionNo", bidDealDto.getVersionNo());
		intData.put("callFromPayment", 0);
		dealActionReqModel.setLongData(longData);
		dealActionReqModel.setIntData(intData);
		dealActionReqModel.setBigDecimalData(bigData);

		applyPaymentEffect(bidDealDto.getSysSeq(), EnumDealType.T ,bidDealDto.getLeSysSeq(), bidDealDto.getVersionNo(),bidDealDto.getLstActnStatus() ,detachAmt,detachAmtCV,/*callFromPayment*/0,/*CallFromMature*/ 0);
		
		transRepository.setCreditDetached(creditSysSeq);

//		Credit Detach End - WF		

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void applyPaymentEffect(Long pvlTrxSysSeq,EnumDealType pveDealType,Long pvlLeSysSeq,int pviVersionNo,Long pvlLstActnStatus ,BigDecimal pvbPaymentAmt,BigDecimal pvbPaymentAmtCV, int pviCallFromPayment,int pviCallFromMature ) {


		this.blockUnBlockDeal(pvlTrxSysSeq ,pveDealType,pvlLeSysSeq,pviVersionNo,pvlLstActnStatus,  false);

		if (pviCallFromPayment == 1)
			transRepository.updateDealBalanceAndEffectsFromPayment(pvlTrxSysSeq,
					pviVersionNo, pvbPaymentAmt,pvbPaymentAmtCV);
		else {
			transRepository.updateBidDealBalanceAndDetachAmount(pvlTrxSysSeq,
					pviVersionNo, pvbPaymentAmt,pvbPaymentAmtCV);
		}

		createDaaDealAndUpdateExposure(pvlTrxSysSeq);


		this.blockUnBlockDeal(pvlTrxSysSeq ,pveDealType,pvlLeSysSeq,pviVersionNo,pvlLstActnStatus, true);
	}

	private void createDaaDealAndUpdateExposure(Long sysSeq) {

		DAADealInfoDto daaDealInfoDto = transRepository.getDaaDealInfoDtoFromTransaction(sysSeq);
		
		transComputations.blockExposureByGuarOrCollCommAmnt(daaDealInfoDto);

	}

	/**
	 * This is Transaction Deal Permit Method from repository
	 * 
	 * @author Natesh Kumar
	 * @param ObjModel
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel dealPermitted(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		
		EnmSysTask taskID = EnmSysTask.DEAL_PERMIT; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.DEAL_PERMITTED;
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		if (tableID != EnmSysTable.NONE) {


			transRepository.updateSecStatus(pvlTrxSysSeq, enmNextStatus.getStatusId());
		}

		createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
		System.out.println("==========Start Message Generaion==========");

		// create and fill DealTokenValuesDto

//		TransactionModel transModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
		TransactionMsgTokenDto transactionMsgTokenDto = transRepository
				.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

		fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
		messageService.generateMessage(pvlTrxSysSeq, (int) pveDealType.getDealTypeSysSeq(),
				taskID.getTaskID(), enmNextStatus.getStatusId(), dealTokenValuesDto);
		System.out.println("==========End Message Generaion==========");
		return objModel;
	}

	/**
	 * This is Transaction Deal Decline Method from repository this will change
	 * status from awaiting to decline deal
	 * 
	 * @author Natesh Kumar
	 * @param ObjModel
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel dealDecline(long pvlTrxSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		EnmSysTask taskID = EnmSysTask.DEAL_DECLINE_FOR_DIST_BID; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.DEAL_DECLINED;
		
		TransactionOptimizedDetailDto objTransDto = transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
		if(objTransDto == null || objTransDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		if (tableID != EnmSysTable.NONE) {

			//transRepository.updateStatus(objModel.getLongData().get("sysSeq"), enmNextStatus.getStatusIdInt());
			transRepository.updateSecStatus(pvlTrxSysSeq, enmNextStatus.getStatusId());
		}

		createTransLog(pvlTrxSysSeq, "Transaction", taskID, enmNextStatus);
		System.out.println("==========Start Message Generaion==========");

		TransactionMsgTokenDto transactionMsgTokenDto = transRepository
				.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

		fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
		messageService.generateMessage(pvlTrxSysSeq, (int) pveDealType.getDealTypeSysSeq(),
				taskID.getTaskID(), enmNextStatus.getStatusId(), dealTokenValuesDto);
		System.out.println("==========End Message Generaion==========");
		return objModel;
	}

	public TransactionBidLookupDto getTransBidLookupDto(long sysSeq) {

		System.out.println(">>>In getTransBid Service");

		TransactionBidLookupDto transactionBidLookupDto = transRepository.getBidSummary(sysSeq);
		DetailScreenCountsDto dto = getDetailScreenCountsTrx(sysSeq);
		transactionBidLookupDto.setBidBalanceAmount(dto.getBalanceAmount());
		transactionBidLookupDto.setBidBalanceAmountCv(dto.getBalanceAmountCv());
		transactionBidLookupDto.setPostedPaymentAmount(dto.getPostedPaymentAmount());
		transactionBidLookupDto.setPostedPaymentAmountCv(dto.getPostedPaymentAmountCv());
		transactionBidLookupDto.setBidRiskReductionAmount(dto.getInProcessPaymentAmount().add(dto.getBidInProcessMatSchAmount()));
		transactionBidLookupDto.setBidRiskReductionAmountCv(dto.getInProcessPaymentAmountCv().add(dto.getBidInProcessMatSchAmountCv()));
		return transactionBidLookupDto;
	}

	public void fillDealTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			TransactionMsgTokenDto transactionMsgTokenDto) {

		dealTokenValuesDto.setTrxSysSeq(transactionMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setTrxAppName(transactionMsgTokenDto.getAppName());
		dealTokenValuesDto.setTrxBeneName(transactionMsgTokenDto.getBeneName());
		dealTokenValuesDto.setTrxSiteCode(transactionMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setTrxCcyRate(transactionMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setTrxCtCode(transactionMsgTokenDto.getCtCode());
		dealTokenValuesDto.setTrxContrRefNo(transactionMsgTokenDto.getContrRefNo());
		dealTokenValuesDto.setTrxCbname(transactionMsgTokenDto.getCbname());
		dealTokenValuesDto.setTrxDcrName(transactionMsgTokenDto.getDcrName());
		dealTokenValuesDto.setTrxGdsCode(transactionMsgTokenDto.getGdsCode());
		dealTokenValuesDto.setTrxTotalGrosMrgn(transactionMsgTokenDto.getTotalGrosMrgn());
		dealTokenValuesDto.setTrxMatDate(transactionMsgTokenDto.getMatDate());
		dealTokenValuesDto.setTrxTotalNetMrgn(transactionMsgTokenDto.getTotalNetMrgn());
		dealTokenValuesDto.setTrxProductName(transactionMsgTokenDto.getProductName());
		dealTokenValuesDto.setTrxExpDate(transactionMsgTokenDto.getExpDate());
		dealTokenValuesDto.setTrxLastShipDate(transactionMsgTokenDto.getLastShipDate());
		dealTokenValuesDto.setTrxShipmentFinalDestCtryName(transactionMsgTokenDto.getShipmentFinalDestCtryName());
		dealTokenValuesDto.setTrxShipmentFromCtryName(transactionMsgTokenDto.getShipmentFromCtryName());
		dealTokenValuesDto.setTrxShipmentToCtryName(transactionMsgTokenDto.getShipmentToCtryName());
		dealTokenValuesDto.setTrxShipmentViaCtryName(transactionMsgTokenDto.getShipmentViaCtryName());
		dealTokenValuesDto.setTrxTfsRefNo(transactionMsgTokenDto.getTfsRefNo());
		dealTokenValuesDto.setTrxMaxTrxAmount(transactionMsgTokenDto.getMaxTrxAmount());
		dealTokenValuesDto.setTrxBalAmount(transactionMsgTokenDto.getBalAmount());
		dealTokenValuesDto.setTrxStatus(transactionMsgTokenDto.getStatus());
		dealTokenValuesDto.setTrxBalAmountCv(transactionMsgTokenDto.getBalAmountCv());
		dealTokenValuesDto.setTrxApprValDate(transactionMsgTokenDto.getValApprDate());

	}

	public boolean blockUnBlockAppDistEffect(Long trxSysSeq, BigDecimal distbalAmount, BigDecimal distbalAmountCv,
			boolean isBlock) {

		if (isBlock) {
			transRepository.blockAppDistEffect(trxSysSeq, distbalAmount, distbalAmountCv);
		} else {
			transRepository.unBlockAppDistEffect(trxSysSeq, distbalAmount, distbalAmountCv);
		}

		return true;

	}

	public TransactionDetailDto getTransAmountDtoFromTransaction(Long long1) {
		return transRepository.getTransAmountFromTransaction(long1);
	}

	public void updateDealDistEffectsFromPayment(Long SysSeq, int prntDealCurVersionNo, BigDecimal reduceByAmount,
			BigDecimal reduceByAmountCV) {
		transRepository.updateDealDistEffectsFromPayment(SysSeq, reduceByAmount, reduceByAmountCV);
	}

	public int getIsLockExists(long sysSeq) {
		if (transRepository.isLockExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	public int getIsDlDistRequestExists(long sysSeq) {
		if (transRepository.isDlDistReqExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	public ApprovalDetailDto getApprovalDetail(Long sysSeq) {

		ApprovalDetailDto approvalDetailDto = null;
//		approvalDetailDto = transRepository.findBySysSeq(sysSeq);
		return approvalDetailDto;
	}
	
	public void updateTransBalanceByCcyReval(Long trxSysSeq,BigDecimal avgRate) {
		
		transRepository.updateTransBalanceByCcyReval(trxSysSeq,avgRate);
		
	}
	
	
	

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrx(Long dealSysSeq) {

		DetailScreenCountsDto detailScreenCounts = transRepository.getDetailScreenCountsTrx(dealSysSeq);
		return detailScreenCounts;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<AppResrvDtoInterface> getApplicableReservations(long dealSysSeq, long leSysSeq) {

		return transRepository.getApplicableReservations(dealSysSeq, leSysSeq);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public int updateValidityDate(long sysSeq, ValidityOfApprovalDataDto validityOfApprovalDataDto) {

		EnmSysTask taskID = EnmSysTask.VALIDITY_OF_APPROVAL;
		boolean bConcurrencyCheck = transComputations.PerformConcurrenyCheckAndUpdateVersion(sysSeq,
				validityOfApprovalDataDto.getVersionNo());
		if (bConcurrencyCheck) {
			if (!validityOfApprovalDataDto.getStatusDescr().equals("Roll Back")) {
				createTransLog(sysSeq, "Transaction", taskID, EnmSysStatus.Modified);
			}
			return transRepository.updateValidityOfApprovalDate(sysSeq, validityOfApprovalDataDto.getAppValDate());
			
		} 
		else {
			return 0;
		}
		
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public int updateValueDate(long sysSeq, Date valueDate) {
		
		EnmSysTask taskID = EnmSysTask.UPDATE_VALUE_DATE;
		createTransLog(sysSeq, "Transaction", taskID, EnmSysStatus.Modified);

			return transRepository.updateValueDate(sysSeq, valueDate);
	}
	public void CancelActionOnChilds(Long pvlTrxSysSeq, DAAdealRequestModel objModel, TransactionOptimizedDetailDto TransOptmDetailDto ) 
	{
		if(TransOptmDetailDto.getIsBidDeal() != null && TransOptmDetailDto.getIsBidDeal().equals(1) )
		{
			List<DistributionOptimizedDetailDto>	appDistLst =	distService.getDistOptimizedDetailByTrxSysSeqAndStatusList(pvlTrxSysSeq ,statusModePolicyService.getStatusModelPolicyList(EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode()));
			
			distService.CancellAll(appDistLst);
		}
	}
	
	
	private void bookActionOnChilds(Long pvlTrxSysSeq,DAAdealRequestModel objModel) 
	{
		
		List<DistributionOptimizedDetailDto> appDistLst = distService.getDistOptimizedDetailByTrxSysSeqAndStatusList(pvlTrxSysSeq ,statusModePolicyService.getStatusModelPolicyList(EnumStatusModePolicy.ApprovedDeals.getStatusModePolicyCode()));
		distService.bookAllApprovedDist(appDistLst);
	
	}
	
	public TransactionOptimizedDetailDto  getTransOptimizedDetail(Long pvlTrxSysSeq) {
	return transRepository.getTransOptimizedDetail(pvlTrxSysSeq);
	}
	
	public List<PaymentNotificationMsgDto> getApplicableMaturitySchedulesForNotificationProcess() {
		
		SysParamsModel sysParam =  sysParamsService.getDetail(1L);
		return transRepository.getApplicableMaturitySchedulesForNotificationProcess(sysParam.getDueOverDuePrPymnt().longValue());
	}
	
	public List<VoaNotificationMsgDto> getApplicableVoaRecordsForNotificationProcess() {
		
		SysParamsModel sysParam =  sysParamsService.getDetail(1L);
		return transRepository.getApplicableVoaRecordsForNotificationProcess(sysParam.getSendVOAMsgAfterXDays());
	}
	
}
		

	

	

