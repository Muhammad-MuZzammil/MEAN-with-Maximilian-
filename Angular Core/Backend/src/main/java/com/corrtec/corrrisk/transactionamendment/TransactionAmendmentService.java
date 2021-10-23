package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.security.Guard;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.AppResrvDto;
import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.ResrvSelectedDto;
import com.corrtec.corrrisk.common.ValidityOfApprovalDataDto;
import com.corrtec.corrrisk.common.comment.CommentRepository;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleRepository;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.fileupload.FileUploadRepository;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.dealaction.transactionamendment.DealActionTransAmend;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.transaction.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.transaction.EffectCompareDto;
import com.corrtec.corrrisk.transaction.GuarantorDto;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralRepository;
import com.corrtec.corrrisk.transaction.TransCommon;
import com.corrtec.corrrisk.transaction.TransComputations;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransGuarantorRepository;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionLookupValChecksDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtry;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailOptionalModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCust;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailOptionalModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPf;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfRepository;
import com.corrtec.corrrisk.transactionamendment.daa.DAATransAmend;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailOptionalRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustMapper;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transactionamendment.daa.DAATransAmend;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailOptionalRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfMapper;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfRepository;
import com.corrtec.corrrisk.transactionamendment.violations.ViolationsTransAmend;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryMapper;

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
	private DealDualOprRuleRepository dealDualOprRuleRepository;
	private TransLogService transLogger;
	private TransComputations transComputations;
	private ProductService productService;
	private DAATransAmend daaTransAmend;
	private DealActionTransAmend dealActionTransAmend;
	private DAATransAmendCustRepository daaTransAmendCustRepository;
	private DAATransAmendCtryRepository daaTransAmendCtryRepository;
	private DAATransAmendPfRepository daaTransAmendPfRepository;
	private DAATransCustRepository daaTransCustRepository;
	private DAATransCtryRepository daaTransCtryRepository;
	private DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository;

	private DealViolationRepository dealViolationRepository;
	private DealViolationService dealViolationService;
	private CommonRollBack commonRollBack;
	private ViolationsTransAmend violationsTransAmend;
	//private DAATransCustRepository daaTransactionCustRepository;
	//private DAATransCtryRepository daaTransactionCtryRepository;
	private DAATransPfRepository daaTransPfRepository;
	private DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository;
	private DAATransCustDetailRepository daaTransCustDetailRepository;
	private DAATransAmendCustDetailOptionalRepository daaTransAmendCustDetailOptionalRepository;
	private DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository;
	private DAATransAmendCtryExposureRepository  daaTransAmendCtryExposureRepository;
	private DealActionTrans dealActionTrans;

	private TransAmendBusinessValidations transAmendBusinessValidations;
	private MessageService messageService;
	private EnmSysTable tableID = null;
	private EnmSysTask secondaryTaskID = null;
	private TransAmendDataValidations transAmendmentDataValidations;
	private TransAmendComputations transAmendComputations;
	private TransactionRepository transactionRepository;
	private TransactionAmendmentMapper transactionAmendmentMapper;
	private DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository;
	private DAATransAmendPfExposureRepository  daaTransAmendPfExposureRepository;
	private DAATransAmendCtryDetailOptionalRepository daaTransAmendCtryDetailOptionalRepository;
	private DAATransCtry daaTransCtry;
	private DAATransCust daaTransCust;
	private DAATransAmendCustMapper daaTransAmendCustMapper;
	private DAATransAmendCtryMapper daaTransAmendCtryMapper;
	private DAATransPf daaTransPf;
	private DAATransAmendPfMapper daaTransAmendPfMapper;
	private CommentRepository commentRepository;
	private FileUploadRepository fileUploadRepository;
	//private DAATransAmendCustDetailOptionalRepository daaTransAmendCustDetailOptionalRepository;
	
	

	@Autowired
	public TransactionAmendmentService(TransactionAmendmentRepository transactionAmendmentRepository,
			TransAmendDataValidations transAmendmentDataValidations,
			TransactionAmendmentGuarantorRepository transactionAmendmentGuarantorRepository,
			TransactionAmendmentCollateralRepository transactionAmendmentCollateralRepository,
			TransLogService transLogger, TransComputations transComputations,
			TransAmendBusinessValidations transAmendBusinessValidations, MessageService messageService,
			TransCollateralRepository transactionCollateralRepository,
			TransGuarantorRepository transactionGuarantorRepository,
			TransactionAmendmentGuarantorMapper transactionAmendmentGuarantorMapper,
			TransactionAmendmentCollateralMapper transactionCollateralMapper, ProductService productService,
			DAATransAmend daaTransAmend, DealActionTransAmend dealActionTransAmend,
			DAATransAmendCustRepository daaTransAmendCustRepository, DAATransAmendCtryRepository daaTransAmendCtryRepository,
			DealDualOprRuleRepository dealDualOprRuleRepository, DealViolationRepository dealViolationRepository,
			DealViolationService dealViolationService, CommonRollBack commonRollBack,
			ViolationsTransAmend violationsTransAmend, TransAmendComputations transAmendComputations, DAATransCustRepository daaTransCustRepository,
			TransactionAmendmentMapper transactionAmendmentMapper, TransactionRepository transactionRepository, DAATransCtryRepository daaTransCtryRepository,
			DAATransAmendCustDetailOptionalRepository daaTransAmendCustDetailOptionalRepository, DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository,
			DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository, DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository,
			DAATransAmendCtryExposureRepository  daaTransAmendCtryExposureRepository,DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository,
			DAATransAmendPfExposureRepository  daaTransAmendPfExposureRepository,DAATransAmendCtryDetailOptionalRepository daaTransAmendCtryDetailOptionalRepository,
			DAATransCtry daaTransCtry,DAATransCust daaTransCust,DAATransAmendCustMapper daaTransAmendCustMapper,
			DAATransAmendCtryMapper daaTransAmendCtryMapper,DAATransPf daaTransPf,DAATransAmendPfMapper daaTransAmendPfMapper,
			DAATransPfRepository daaTransPfRepository,DAATransAmendPfRepository daaTransAmendPfRepository,
			DealActionTrans dealActionTrans,CommentRepository commentRepository,FileUploadRepository fileUploadRepository) {

		
		// Amendment trx repo
		this.daaTransAmendCustDetailOptionalRepository = daaTransAmendCustDetailOptionalRepository;
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.transLogger = transLogger;
		this.transComputations = transComputations;
		// Amendment trx guarantor repo
		this.transactionAmendmentGuarantorRepository = transactionAmendmentGuarantorRepository;
		this.transactionGuarantorRepository = transactionGuarantorRepository;
		this.productService = productService;
		this.daaTransAmend = daaTransAmend;
		this.dealViolationRepository = dealViolationRepository;
		this.commonRollBack = commonRollBack;

		this.messageService = messageService;
		this.transactionAmendmentCollateralRepository = transactionAmendmentCollateralRepository;
		this.transactionCollateralRepository = transactionCollateralRepository;
		this.transAmendBusinessValidations = transAmendBusinessValidations;

		this.transactionAmendmentGuarantorMapper = transactionAmendmentGuarantorMapper;
		this.transactionAmendmentCollateralMapper = transactionCollateralMapper;

		this.tableID = EnmSysTable.TRANSACTION_AMEND;
		this.dealActionTransAmend = dealActionTransAmend;
		this.daaTransAmendCtryRepository = daaTransAmendCtryRepository;
		this.daaTransAmendCustRepository = daaTransAmendCustRepository;
		this.dealDualOprRuleRepository = dealDualOprRuleRepository;
		this.dealViolationService = dealViolationService;
		this.transAmendmentDataValidations = transAmendmentDataValidations;
		this.violationsTransAmend = violationsTransAmend;
		this.transAmendComputations = transAmendComputations;
		//this.daaTransactionCustRepository = daaTransactionCustRepository;
		this.transactionAmendmentMapper = transactionAmendmentMapper;
		this.transactionRepository = transactionRepository;
		//this.daaTransactionCtryRepository = daaTransactionCtryRepository;
		this.dealActionTrans = dealActionTrans;
		this.daaTransAmendCustDetailRepository=daaTransAmendCustDetailRepository;
		this.daaTransAmendCtryDetailRepository=daaTransAmendCtryDetailRepository;
		this.daaTransCustDetailRepository = daaTransCustDetailRepository; 
		this.daaTransAmendCustDetailOptionalRepository = daaTransAmendCustDetailOptionalRepository; 
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository; 
		this.daaTransAmendCtryExposureRepository = daaTransAmendCtryExposureRepository;
		this.daaTransAmendPfDetailRepository =  daaTransAmendPfDetailRepository;
		this.daaTransAmendPfExposureRepository = daaTransAmendPfExposureRepository;
		this.daaTransAmendCtryDetailOptionalRepository = daaTransAmendCtryDetailOptionalRepository;
		this.daaTransCtry = daaTransCtry;
		this.daaTransCust = daaTransCust;
		this.daaTransAmendCustMapper = daaTransAmendCustMapper;
		this.daaTransAmendCtryMapper = daaTransAmendCtryMapper;
		this.daaTransPf = daaTransPf;
		this.daaTransAmendPfMapper = daaTransAmendPfMapper;
		this.daaTransPfRepository = daaTransPfRepository;
		this.daaTransAmendPfRepository = daaTransAmendPfRepository;
		this.daaTransCtryRepository = daaTransCtryRepository;
		this.daaTransCustRepository = daaTransCustRepository;
		this.commentRepository = commentRepository;
		this.fileUploadRepository = fileUploadRepository;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendmentModel getDetail(long id) {

		Optional<TransactionAmendmentModel> trxAmdModel = transactionAmendmentRepository
				.getTransactionAmendmentDetail(id);

		trxAmdModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxAmdModel.get();
	}

	////////////////////////////////////////////////////
	///// LAC
	///////////////////////////////////////////////////
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getTransAmendLAC(Long sysSeq) {

		return transactionAmendmentRepository.getTransAmendLAC(sysSeq);

	}

	///////// GLOBAL POSITION.
	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		return transactionAmendmentRepository.getLimitGlobalPosition(sysSeq);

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

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

//		if (objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null) {
//			transBusinessValidations.vldCreditSave(objModel);
//		}

//		bResult = transComputations.PerformComputations(objModel);
//
		bResult = transAmendmentDataValidations.performDataValidations(objModel);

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

			// Child Save
			List<TransactionAmendmentGuarantorDetailDto> amdGuars = transactionGuarantorRepository
					.findGuarAmdsFromGuars(modelObject.getParentTrxSysSeq(), modelObject.getSysSeq());
			List<TransactionAmendmentCollateralDetailDto> amdCltrls = transactionCollateralRepository
					.getAllCollateralAmendmentsFromCollaterals(modelObject.getParentTrxSysSeq(),
							modelObject.getSysSeq());

			List<TransactionAmendmentCollateralModel> amdCltrlModels = transactionAmendmentCollateralMapper
					.TransAmendCltrlDetailDtosToTransAmendCltrlModels(amdCltrls);
			List<TransactionAmendmentGuarantorModel> amdGuarModels = transactionAmendmentGuarantorMapper
					.TransAmendGuarDetailDtosToTransAmendGuarModels(amdGuars);
			// TODO: Cummulative Amount Validations -> Ammar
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
			Iterable<PortfolioLimitModel> dealPortfolioLimit = transComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.TA);
			// Iterable<PortfolioLimitModel> dealPortfolioLimit = new ArrayList<>();
			TransCommon transCommon = new TransCommon();

			DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
			fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
			daaTransAmend.createDAA(daaDealInfoDto);
			// SHD_A (DistEXP TAG)
			// transactionAmendmentRepository.getDaaDealInfoDtoFromTransAmend()
			daaTransAmend.updateAndBlockDistEffects(daaDealInfoDto);

			long sysSeq = this.getSysSeq(modelObject);
			createTransAmendLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Entered);

			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(modelObject.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(modelObject.getSysSeq(), (int) EnumDealType.TA.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(), dealTokenValuesDto);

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

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		bResult = transComputations.PerformComputations(objModel);

		bResult = transAmendmentDataValidations.performDataValidations(objModel);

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

			// Iterable<PortfolioLimitModel> dealPortfolioLimit = new ArrayList<>();
			if (objModel.getIsResrvLmt() == 0) {
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
				daaTransAmend.deleteDAA(daaDealInfoDto);
				daaTransAmend.createDAA(daaDealInfoDto);
				// SHD_A (DistEXP TAG)
				// transactionAmendmentRepository.getDaaDealInfoDtoFromTransAmend()
				daaTransAmend.updateAndBlockDistEffects(daaDealInfoDto);
			}

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			createTransAmendLog(sysSeq, modelObject.getTrxType(), taskID, EnmSysStatus.Modified);

			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objModel.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.TA.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);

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
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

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
		Long lNoOfGuarRecord = transactionAmendmentGuarantorRepository
				.deleteByPrntTransactionAmdSysSeq(transAmendSysSeq);
		System.out.print("No of Gurarantors Deleted: " + Long.toString(lNoOfGuarRecord));

		// Delete Collateral
		Long lNoOfCollRecord = transactionAmendmentCollateralRepository
				.deleteByPrntTransactionAmdSysSeq(transAmendSysSeq);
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

		daaDealInfoDto.setDealType(EnumDealType.TA.getDealTypeSysSeq());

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

		daaDealInfoDto.setBidDetchAmount(
				transAmendModel.getBidDetchAmount() == null ? BigDecimal.ZERO : transAmendModel.getBidDetchAmount());
		daaDealInfoDto.setBidDetchAmountCv(transAmendModel.getBidDetchAmountCv() == null ? BigDecimal.ZERO
				: transAmendModel.getBidDetchAmountCv());

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal(Long pvlTransAmendSysSeq, EnumDealType pveDealType, Long pvlPrntSysSeq,
			Long pvlLeSysSeq, int pviVersionNo, Long pvlLstActnStatus, boolean isBlockDeal) {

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

	//////////////// AMEND EFFECT
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionAmendmentDetailGridDto> getTransAmendDetailGrid(Long prntSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		List<TransactionAmendmentDetailGridDto> modelObjects = transactionAmendmentRepository
				.fetchTransAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

	//////////////// AMEND EFFECT COMPARE
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<EffectCompareDto> getAmendCompare(Long recordID) {
		return transactionAmendmentRepository.getAmendCompare(recordID);

	}

	// Transaction Amendment Distribution lookup
	/**
	 * @param transId
	 * @return
	 * @see com.corrtec.corrrisk.transactionamendment.TransactionAmendDistributionDto
	 * @see com.corrtec.corrrisk.transactionamendment.TransactionService
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendDistributionDto fillTransactionAmendDistributionDto(long transId) {
		TransactionAmendDistributionDto transactionAmendDistributionDto = transactionAmendmentRepository
				.fetchTransactionAmendDistributionDto(transId);
		return transactionAmendDistributionDto;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendDistributionDto fillTransactionAmendDistributionAmndDto(long transId) {
		TransactionAmendDistributionDto transactionAmendDistributionDto = transactionAmendmentRepository
				.fetchTransactionAmendDistributionDto(transId);
		return transactionAmendDistributionDto;
	}

	public void updateTransAmendBalanceByTransSysSeqCcyReval(Long trxSysSeq, BigDecimal avgRate) {

		transactionAmendmentRepository.updateTransAmendBalanceByTransSysSeqCcyReval(trxSysSeq, avgRate);

	}

	//// DETAIL COUNT.
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxAmd(Long dealSysSeq) {
		TransactionAmendmentOptimizedDetailDto optimizedDto = transactionAmendmentRepository
				.getTrxAmdOptimizedDetailByTrxAmdSysSeq(dealSysSeq);

		DetailScreenCountsDto detailScreenCounts = transactionAmendmentRepository
				.getDetailScreenCountsTrxAmd(dealSysSeq, optimizedDto.getParentTrxSysSeq());
		return detailScreenCounts;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DealLookupGrid> getParentLookupGrid(Pageable pageable, Long parentSysSeq, Long dealSysSeq,
			int isDetached) {
//		EnmSysTask taskID = EnmSysTask.VIEW;

		Page<DealLookupGrid> modelObjects = transactionAmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq,
				isDetached, pageable);
//		List<TransactionGridDto> modelObjects = transactionAmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq, isDetached);
		return modelObjects;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel submit(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		System.out.println("Inside TA Submit");
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		EnmSysTask taskID = EnmSysTask.SUBMIT;
		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}
		// if its bid and it has bid in process amount then throw exception
		// objTransDto.getIsBidDeal() == 1 -> checking for bid not credit
		if (objTransDto.getIsBidDeal() == 1 && objTransDto.getBidInprocessAmountCv() != BigDecimal.ZERO) {
			throw new CorrCustomException("transAmd.vldSubmitBidAmend", null);
		}
		if (tableID != EnmSysTable.NONE) {
			if (objTransDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(), pviVersionNo,
						EnmSysStatus.Entered.getStatusId(), enmNextStatus.getStatusId());
			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(), pviVersionNo,
						objTransDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());
			}
		}
		bResult = true;
		if (!bResult) {
			return null;
		}

		if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
				|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), objTransDto.getLstActnStatus());
		} else {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
		}
		if (transactionAmendmentRepository.isDistExists(objTransDto.getParentTrxSysSeq())) {
			enmNextStatus = EnmSysStatus.Awaiting_Permission;
			transactionAmendmentRepository.updateSecStatus(pvlTrxSysSeq,
					EnmSysStatus.Awaiting_Permission.getStatusId());
			// createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID,
			// EnmSysStatus.Awaiting_Permission);
		}
		createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);
		System.out.println("==========Start Message Generaion==========");
		TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
				.findTrxAmendFieldsForGenerateMsg(objTransDto.getSysSeq());
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);
		messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
				enmNextStatus.getStatusId(), dealTokenValuesDto);
		System.out.println("==========End Message Generaion==========");
		return objModel;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;

		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		transAmendBusinessValidations.vldDeclineTransAmend(objModel, objTransDto, pvlTrxSysSeq);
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
		dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), objTransDto.getLstActnStatus());

			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel pullback(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.PULL_BACK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Pulled_Back;
		}

		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		// transBusVldtion.vldPullbackTrans(objModel, objTransDto);

		dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(),
				objTransDto.getVersionNo(), objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());
			if (objTransDto.getSecStatus().longValue() == EnmSysStatus.Declined.getStatusId()) {
				taskID = EnmSysTask.PULLBACK_DECLINE;
			}
			createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unbound(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.UNBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;

		//
		TransactionAmendmentOptimizedDetailDto transOptimizedDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (transOptimizedDto.getIsResrvLmt() == 1) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			return objModel;
		}

		dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, transOptimizedDto.getLeSysSeq(), pviVersionNo,
				transOptimizedDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Submitted;
		}

		bResult = true;
		if (bResult) {
			if (transOptimizedDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| transOptimizedDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), transOptimizedDto.getLstActnStatus());
			} else {
				transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}

			createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(pvlTrxSysSeq);

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Reserve_Limit;

		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		//////////////// LimitCheckWorkflow Call/////////////////

		transAmendBusinessValidations.vldReserveTransAmend(objModel, objTransAmendDto);

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransAmendDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.TA,
					objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(objModel.getLongData().get("sysSeq"), null,
						false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsTransAmend.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.TA.getDealTypeSysSeq(),
					EnumDealType.T.getDealTypeSysSeq(), objTransAmendDto.getParentTrxSysSeq(),
					EnmSysStatus.Approved.getStatusId());

			createTransAmendLog(objModel.getLongData().get("sysSeq"), "Transaction Amendment",
					EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus);

		}

		System.out.print("Inside Transaction Service - Update");
		dealActionTransAmend.doDealAction(objModel.getLongData().get("sysSeq"), EnumDealType.TA,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"), EnmSysStatus.Reserve_Limit.getStatusId());
		System.out.println("after submit");

		System.out.print("Inside Transaction Service - Update");

		if (!transactionAmendmentRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
		}
		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(objModel.getLongData().get("sysSeq"),
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			transactionAmendmentRepository.updateIsReserveLimit(objModel.getLongData().get("sysSeq"), 1);
			long sysSeq = objModel.getLongData().get("sysSeq");
			createTransAmendLog(sysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransAmendDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unReserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.UNRESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Submitted.getStatusId());

			transactionAmendmentRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);

			removeViolations(pvlTrxSysSeq);
			createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rebound(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;

		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		transAmendBusinessValidations.vldReboundTransAmend(objModel, pvlTrxSysSeq);

		dealActionTransAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(),
				objTransDto.getVersionNo(), objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());

		if (!transactionAmendmentRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded;
		}

		bResult = true;
		if (bResult) {

			transactionAmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

			createTransAmendLog(pvlTrxSysSeq, "Transaction Amendment", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(long pvlTrxAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.REBOUNDED_RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxAmendSysSeq);
		if (objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (objTransAmendDto.getIsResrvLmt() == 1) {
			return null;
		}

		transAmendBusinessValidations.vldReboundTransAmend(objModel, pvlTrxAmendSysSeq);

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransAmendDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
					violationDealInfoDto);
			if (isViolation) {

				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlTrxAmendSysSeq, null, false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			// call override method.
			violationsTransAmend.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.TA.getDealTypeSysSeq(),
					EnumDealType.T.getDealTypeSysSeq(), objTransAmendDto.getParentTrxSysSeq(),
					EnmSysStatus.Approved.getStatusId());

			createTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", EnmSysTask.OVERRIDE_VIOLATIONS,
					enmNextStatus);
		}
		dealActionTransAmend.doDealAction(pvlTrxAmendSysSeq, pveDealType, objTransAmendDto.getLeSysSeq(), pviVersionNo,
				objTransAmendDto.getLstActnStatus(), EnmSysStatus.Reserve_Limit.getStatusId());

		if (!transactionAmendmentRepository.existsById(pvlTrxAmendSysSeq))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded_Reserved;
		}
		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxAmendSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), (int) EnmSysStatus.Reserve_Limit.getStatusId());

			transactionAmendmentRepository.updateReserveDateAndFlag(pvlTrxAmendSysSeq, objModel.getReserveTimeStamp(),
					1);

//			createTransAmendLog(pvlTrxAmendSysSeq, "Transaction", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");
			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransAmendDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(objTransAmendDto.getSysSeq(), pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(long pvlTrxAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.RESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxAmendSysSeq);
		if (objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionTransAmend.doDealAction(pvlTrxAmendSysSeq, pveDealType, objTransAmendDto.getLeSysSeq(), pviVersionNo,
				objTransAmendDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxAmendSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Submitted.getStatusId());

			transactionAmendmentRepository.updateIsReserveLimit(pvlTrxAmendSysSeq, 0);

			createTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");
			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransAmendDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionAmdMsgTokenDto);

			messageService.generateMessage(objTransAmendDto.getSysSeq(), pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(long pvlTrxAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		// No TSK ID FOR ROLL BACK
		EnmSysTask taskID = EnmSysTask.ROLLBACK;

		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxAmendSysSeq);
		if (objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		Long enmNextStatus = objTransAmendDto.getLstActnStatus();
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();

		Long[] values = commonRollBack.rollBackWork(pvlTrxAmendSysSeq, objTransAmendDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];

		if (callWF == 1) {

			dealActionTransAmend.doDealAction(pvlTrxAmendSysSeq, pveDealType, objTransAmendDto.getLeSysSeq(),
					pviVersionNo, rollBackStatus, objTransAmendDto.getLstActnStatus());
		}

		bResult = true;
		if (bResult) {

			if (changeStatus == 1) {

				transactionAmendmentRepository.updateAllStatuses(pvlTrxAmendSysSeq, (int) rollbackto.intValue(),
						rollbackto, rollbackto);
			} else {
				transactionAmendmentRepository.updateStatus(pvlTrxAmendSysSeq, (int) rollbackto.intValue());
				transactionAmendmentRepository.updateSecStatus(pvlTrxAmendSysSeq, rollbackto);
			}

			removeReservations(pvlTrxAmendSysSeq,objTransAmendDto.getSecStatus());
			removeViolations(pvlTrxAmendSysSeq,objTransAmendDto.getSecStatus());

			createTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", taskID, EnmSysStatus.Rolled_Back);
			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(objTransAmendDto.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(objTransAmendDto.getSysSeq(),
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
			daaTransAmendCustDetailRepository.removeReservations(dealSysSeq);
			daaTransAmendCtryDetailRepository.removeReservations(dealSysSeq);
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
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		EnmSysTask taskID = EnmSysTask.APPROVE;
		boolean bResult = false;

		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;

		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Approved.getStatusId(), pveDealType.getDealTypeSysSeq()).getIsDual();

		TransactionAmendmentOptimizedDetailDto objTransDto = transactionAmendmentRepository
				.getTransAmdOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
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

		transAmendBusinessValidations.vldApproveTransAmend(objModel, objTransDto, pvlTrxSysSeq);

		/////////////////// Resrv Selection ////////////////////
		List<ResrvSelectedDto> existingCBReservations = null;
		List<ResrvSelectedDto> existingCtryReservations = null;

		if (objModel.getResrvSelected()) {
			existingCBReservations = transactionAmendmentRepository.getExistingReservatoinsCB(pvlTrxSysSeq);
			existingCtryReservations = transactionAmendmentRepository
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

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.TA,
					objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				rollbackSelectedResrvs(objModel, existingCBReservations, existingCtryReservations);
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(objModel.getLongData().get("sysSeq"), null,
						enmNextStatus == EnmSysStatus.Approved);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			violationsTransAmend.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.TA.getDealTypeSysSeq(),
					EnumDealType.T.getDealTypeSysSeq(), objTransDto.getParentTrxSysSeq(),
					EnmSysStatus.Approved.getStatusId());
			createTransAmendLog(objModel.getLongData().get("sysSeq"), "Transaction Amendment",
					EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus);
			if (objModel.getResrvSelected()) {
				updateSelectedResrv(objModel);
			}
		}

		objModel.getAppResrvDtos().clear();
		////////////////////////////////////////////////////////
		dealActionTransAmend.doDealAction(objModel.getLongData().get("sysSeq"), EnumDealType.TA,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId());

//		Credit Detach Start - WF
//		if (objTransDto.getIsBidDeal().equals(Integer.valueOf(0)) && !(objTransDto.getBidTrxSysSeq() == (null))
//				&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
//				&& (objTransDto.getIsDetached().equals(Integer.valueOf(0)) || objTransDto.getIsDetached() == (null))) {
//
//			bidDetachWf(objModel.getLongData().get("sysSeq"), objModel.getLongData().get("prntDealSysSeq"),
//					objTransDto.getBalAmount(), objTransDto.getBalAmountCv());
//
//		}
//		Credit Detach End - WF		

		if (!transactionAmendmentRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		// TEMPORARY CODE.
		bResult = true;
		if (bResult) {

			transactionAmendmentRepository.updateAllStatuses(objModel.getLongData().get("sysSeq"),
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

			createTransAmendLog(sysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			TransactionAmendmentMsgTokenDto transactionMsgTokenDto = transactionAmendmentRepository
					.findTrxAmendFieldsForGenerateMsg(sysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
			messageService.generateMessage(sysSeq,
					 (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(), enmNextStatus.getStatusId(),
					dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}

	}
	
	/**
	 * This is the main method for Cancel a Transaction record into the repository.
	 * 
	 * @author Shahid Ali
	 * @param objModel The model object (containing input transaction Amendment data) to be
	 *                 cancelled.
	 * @return TA The newly entered model object
	 *
	 */

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel cancel(long pvlTrxAmendSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel,boolean pvbIsCallFromBatch) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.CANCEL;

		EnmSysStatus enmNextStatus = EnmSysStatus.Cancelled;

		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository.getTransAmdOptimizedDetail(pvlTrxAmendSysSeq);
		if(objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}


		/// Release DlDistRequest //////////////
//		if (transactionAmendmentRepository.isDlDistReqExists(pvlTrxAmendSysSeq)) {
//			this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(pvlTrxAmendSysSeq);
//		}

		// Validation

		transAmendBusinessValidations.vldCancelTransAmend(pvlTrxAmendSysSeq);
		/////////////////////////////////////////
		// This will get the dual operation Rule is enabled or not
//		transBusVldtion.vldCancelTrans(objModel, objTransDto);
//		CancelActionOnChilds(pvlTrxSysSeq, objModel, objTransDto);

		dealActionTransAmend.doDealAction(pvlTrxAmendSysSeq, pveDealType,
				objTransAmendDto.getLeSysSeq() , pviVersionNo,
				objTransAmendDto.getLstActnStatus(), EnmSysStatus.Cancelled.getStatusId());
		System.out.println("after submit");

		
		List<Long> statuses = new ArrayList<>();
		statuses.add(EnmSysStatus.Approved.getStatusId());
		statuses.add(EnmSysStatus.Booked.getStatusId());
		Long forRollBack = statuses.contains(objTransAmendDto.getSecStatus())
				? objTransAmendDto.getSecStatus()
				: enmNextStatus.getStatusId();

		bResult = true;
		if (bResult) {
			transactionAmendmentRepository.updateAllStatuses(pvlTrxAmendSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), forRollBack);
			// fetching the sysSeq of the newly added record
			if(pvbIsCallFromBatch)
				createSystemTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			else 
				createTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionMsgTokenDto = transactionAmendmentRepository
//					.findTrxFieldsForGenerateMsg(pvlTrxAmendSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(pvlTrxAmendSysSeq,
//					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for Book a Transaction Amendemnt record into the repository.
	 * 
	 * @author Shahid Ali
	 * @param objModel The model object (containing input transaction data) to be
	 *                 booked.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel book(long pvlTrxAmendSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		
		EnmSysTask taskID = EnmSysTask.BOOK;

		// taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;
		
		
		TransactionAmendmentOptimizedDetailDto objTransAmendDto = transactionAmendmentRepository.getTransAmdOptimizedDetail(pvlTrxAmendSysSeq);
		System.out.println("fe version no = " + pviVersionNo + " optimized version no" + objTransAmendDto.getVersionNo() );
		if(objTransAmendDto == null || objTransAmendDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		//Validation
		transAmendBusinessValidations.vldBookTransAmend(pvlTrxAmendSysSeq);
		
		TransactionOptimizedDetailDto objTransDto = transactionRepository.getTransOptimizedDetail(objTransAmendDto.getParentTrxSysSeq());
		
		
		System.out.println("Unblock TA");
		dealActionTransAmend.doDealAction(pvlTrxAmendSysSeq, pveDealType,
				objTransAmendDto.getLeSysSeq(), pviVersionNo,
				objTransAmendDto.getLstActnStatus(), EnmSysStatus.UnBlockWF.getStatusId());
		
		System.out.println("Unblock T");
		dealActionTrans.doDealAction(objTransAmendDto.getParentTrxSysSeq(), EnumDealType.T,
				objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.UnBlockWF.getStatusId());

		System.out.println("Move Backup");
		moveInTransBackup(pvlTrxAmendSysSeq,objTransAmendDto.getParentTrxSysSeq());
		
		System.out.println("Merge TA");
		this.mergeTransAmdWithTrans(pvlTrxAmendSysSeq, objTransAmendDto.getParentTrxSysSeq());
		
		
		dealActionTrans.doDealAction(objTransAmendDto.getParentTrxSysSeq(), EnumDealType.T,
				objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.BlockWF.getStatusId());
	
			// TEMPORARY CODE.
		bResult = true;
		if (bResult) {

			transactionAmendmentRepository.updateAllStatuses(pvlTrxAmendSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			
			createTransAmendLog(pvlTrxAmendSysSeq, "Transaction Amendment", taskID, enmNextStatus);
//			System.out.println("==========Start Message Generaion==========");
//
//			TransactionMsgTokenDto transactionMsgTokenDto = transactionAmendmentRepository
//					.findTrxFieldsForGenerateMsg(pvlTrxAmendSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(pvlTrxSysSeq,
//					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
//			System.out.println("==========End Message Generaion==========");
//			
//			SysParamsModel sysParam =  sysParamsService.getDetail(1);
//			
//			if(sysParam.getIsAllowAutoBookDist() != null && sysParam.getIsAllowAutoBookDist().equals(1))
//			{
//				this.bookActionOnChilds(pvlTrxSysSeq, objModel);
//			}
			
			
			
			return objModel;
		} else {
			return null;
		}

	}

	
	
	private List<AppResrvDto> processApplicableReservations(DAAdealRequestModel objModel, Long leSysSeq) {
		List<AppResrvDto> appResrvDtos = new ArrayList<>();
		if (!objModel.getResrvSelected() && objModel.getOverrideInfoDto() == null) {
			List<AppResrvDtoInterface> appResrvDtosInterface = transactionAmendmentRepository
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

	private void updateSelectedResrv(DAAdealRequestModel objModel) {
		for (AppResrvDto resrv : objModel.getAppResrvDtos()) {
			if (resrv.getActorTypeSysSeq() == EnumActorType.CP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.CUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.PCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GPCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCP.getActorTypeSysSeq()) {

				transactionAmendmentRepository.updateReservationsCB(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			} else if (resrv.getActorTypeSysSeq() == EnumActorType.DCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR2.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GDCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR2.getActorTypeSysSeq()) {

				transactionAmendmentRepository.updateReservationsCtry(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			}

		}
	}

	private void rollbackSelectedResrvs(DAAdealRequestModel objModel, List<ResrvSelectedDto> existingCBReservations,
			List<ResrvSelectedDto> existingCtryReservations) {
		if (objModel.getResrvSelected()) {
			for (ResrvSelectedDto resrv : existingCBReservations) {
				transactionAmendmentRepository.updateReservationsCB(resrv.getDaadSysSeq(),
						resrv.getResrvSelectedSysSeq());
			}
			for (ResrvSelectedDto resrv : existingCtryReservations) {
				transactionAmendmentRepository.updateReservationsCtry(resrv.getDaadSysSeq(),
						resrv.getResrvSelectedSysSeq());
			}
		}
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public int updateValidityDate(long sysSeq, ValidityOfApprovalDataDto validityOfApprovalDataDto) {

		EnmSysTask taskID = EnmSysTask.VALIDITY_OF_APPROVAL;
		boolean bConcurrencyCheck = transAmendComputations.PerformConcurrenyCheckAndUpdateVersion(sysSeq,
				validityOfApprovalDataDto.getVersionNo());
		if (bConcurrencyCheck) {
			if (!validityOfApprovalDataDto.getStatusDescr().equals("Roll Back")) {
				createTransAmendLog(sysSeq, "Transaction Amendment", taskID, EnmSysStatus.Modified);
			}
			return transactionAmendmentRepository.updateValidityOfApprovalDate(sysSeq,
					validityOfApprovalDataDto.getAppValDate());

		} else {
			return 0;
		}

	}

	public void fillDealTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			TransactionAmendmentMsgTokenDto transactionAmdMsgTokenDto) {
		dealTokenValuesDto.setTrxASysSeq(transactionAmdMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setTrxAAppName(transactionAmdMsgTokenDto.getAppName());
		dealTokenValuesDto.setTrxABeneName(transactionAmdMsgTokenDto.getBeneName());
		dealTokenValuesDto.setTrxASiteCode(transactionAmdMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setTrxACcyRate(transactionAmdMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setTrxACtCode(transactionAmdMsgTokenDto.getCtCode());
		dealTokenValuesDto.setTrxAContrRefNo(transactionAmdMsgTokenDto.getContrRefNo());
		dealTokenValuesDto.setTrxACbname(transactionAmdMsgTokenDto.getCbname());
		dealTokenValuesDto.setTrxADcrName(transactionAmdMsgTokenDto.getDcrName());
		dealTokenValuesDto.setTrxAGdsCode(transactionAmdMsgTokenDto.getGdsCode());
		dealTokenValuesDto.setTrxATotalGrosMrgn(transactionAmdMsgTokenDto.getTotalGrosMrgn());
		dealTokenValuesDto.setTrxAMatDate(transactionAmdMsgTokenDto.getMatDate());
		dealTokenValuesDto.setTrxATotalNetMrgn(transactionAmdMsgTokenDto.getTotalNetMrgn());
		dealTokenValuesDto.setTrxAProductName(transactionAmdMsgTokenDto.getProductName());
		dealTokenValuesDto.setTrxAExpDate(transactionAmdMsgTokenDto.getExpDate());
		dealTokenValuesDto.setTrxALastShipDate(transactionAmdMsgTokenDto.getLastShipDate());
		dealTokenValuesDto.setTrxAShipmentFinalDestCtryName(transactionAmdMsgTokenDto.getShipmentFinalDestCtryName());
		dealTokenValuesDto.setTrxAShipmentFromCtryName(transactionAmdMsgTokenDto.getShipmentFromCtryName());
		dealTokenValuesDto.setTrxAShipmentToCtryName(transactionAmdMsgTokenDto.getShipmentToCtryName());
		dealTokenValuesDto.setTrxAShipmentViaCtryName(transactionAmdMsgTokenDto.getShipmentViaCtryName());
		dealTokenValuesDto.setTrxATfsRefNo(transactionAmdMsgTokenDto.getTfsRefNo());
		dealTokenValuesDto.setTrxAMaxTrxAmount(transactionAmdMsgTokenDto.getMaxTrxAmount());
		dealTokenValuesDto.setTrxABalAmount(transactionAmdMsgTokenDto.getBalAmount());
		dealTokenValuesDto.setTrxAStatus(transactionAmdMsgTokenDto.getStatus());
		dealTokenValuesDto.setTrxABalAmountCv(transactionAmdMsgTokenDto.getBalAmountCv());
		dealTokenValuesDto.setTrxAApprValDate(transactionAmdMsgTokenDto.getValApprDate());

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel declineAndDeleteViolation(DAAdealRequestModel objModel, long dealViolationSysSeq) {
		dealViolationService.deleteViolations(dealViolationSysSeq);
		return decline(objModel.getLongData().get("sysSeq"), EnumDealType.TA, objModel.getIntData().get("versionNo"),
				objModel);
	}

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

		// Two separate calls. One for daaTransAmendCtryRepository, and the other for
		// Customer exposure call
		List<DAALimitExposureDto> dtoDAAExpCust = daaTransAmendCustRepository.fetchDealExposures(dealSysSeq);

		// Country exposure call
		List<DAALimitExposureDto> dtoDAAExpCtry = daaTransAmendCtryRepository.fetchDealExposures(dealSysSeq);

		List<DAALimitExposureDto> dtoDAAExposuresAll = transComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry,
				dtoDAAExpCust);
		return dtoDAAExposuresAll;

	}

	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto,
			TransactionAmendmentOptimizedDetailDto transAmendModel, EnmSysStatus enmNextStatus) {

		violationDealInfoDto.setDealSysSeq(transAmendModel.getSysSeq());
		violationDealInfoDto.setParentDealSysSeq(transAmendModel.getParentTrxSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.TA.getDealTypeSysSeq());

		violationDealInfoDto.setDealSysSeq(transAmendModel.getSysSeq()); // 66429L
		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		violationDealInfoDto.setUserSysSeq(userObj.getId());

		violationDealInfoDto.setDealStatus(enmNextStatus.getStatusId());
		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealContrRefNo(transAmendModel.getContrRefNo());
		violationDealInfoDto.setDealAmt(transAmendModel.getAmount());
		violationDealInfoDto.setDealAmtCV(transAmendModel.getAmountCv());
		violationDealInfoDto.setDealBalanceAmt(transAmendModel.getBalAmount());
		violationDealInfoDto.setDealBalanceAmtCV(transAmendModel.getBalAmountCv());
		violationDealInfoDto.setDealMatDate(transAmendModel.getMatDate());
		violationDealInfoDto.setDealStartDate(transAmendModel.getMatDate());
		violationDealInfoDto.setDealCcySysSeq(transAmendModel.getCcySysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.TA, transAmendModel.getStDate(),
				transAmendModel.getMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxAmendSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = transactionAmendmentRepository
					.getLimitCheckMaster(dealSysSeq, dealViolationSysSeq);
			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = transactionAmendmentRepository
					.getLimitCheckDetail(dealSysSeq, dealViolationSysSeq);

			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

			if (returnLastComments) { // last violation comments.
				List<AppViolationsDto> appViolationsDtos = dealViolationService.getTransAmendAppViolations(dealSysSeq);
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
	
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createSystemTransAmendLog(long sysSeq, String trxType, EnmSysTask taskID, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.addSystemLog(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.TA);

	}

	//@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public boolean moveInTransBackup(Long trxAmdSysSeq, Long trxSysSeq) {
		boolean bResult = true;
		transactionAmendmentRepository.moveInTransBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInTransGuarBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInTransCltrlBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInTransCommentBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInTransFileDocBackup(trxAmdSysSeq, trxSysSeq);
		//transactionAmendmentRepository.moveInTransLogBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransCbBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransCtryBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransDtlCbBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransDtlCbOptlBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransDtlCtryBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransDtlCtryOptlBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransPfBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransDtlPfBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransExpCbBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransExpCtryBackup(trxAmdSysSeq, trxSysSeq);
		transactionAmendmentRepository.moveInDaaTransExpPfBackup(trxAmdSysSeq, trxSysSeq);
//		mergeTransAmdWithTrans(trxAmdSysSeq, trxSysSeq);
		return bResult;
	}

	

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public TransactionAmendValChecksDto getTAValidationChecks(Long dealSysSeq) {

		TransactionAmendValChecksDto transAmendValChecksDto = transactionAmendmentRepository.getTAValidationChecks(dealSysSeq);
		return transAmendValChecksDto;

	}

//	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	//@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public boolean mergeTransAmdWithTrans(Long trxAmdSysSeq, Long trxSysSeq) {

		transactionAmendmentRepository.mergeTransAmdWithTrans(trxAmdSysSeq, trxSysSeq);
//		Optional<TransactionModel> transModel = transactionRepository.findById(trxSysSeq);
		Optional<TransactionAmendmentModel> transAmdModel = transactionAmendmentRepository.findById(trxAmdSysSeq);
		
		
		List<DAATransAmendCtryModel> lstDAATransAmendCtryModel = daaTransAmendCtryRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendCtryDetailModel> lstDAATransAmendCtryDetailModel = daaTransAmendCtryDetailRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendCtryExposureModel> lstDAATransAmendCtryExposureModel = daaTransAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(trxAmdSysSeq);
		
		List<DAATransAmendCtryDetailOptionalModel> lstDAATransAmendCtryDetailOptionalModel = daaTransAmendCtryDetailOptionalRepository.findAllCtryDetailOptByDealSysSeq(trxAmdSysSeq);
		
		List<DAATransAmendCustModel> lstDAATransAmendCustModel = daaTransAmendCustRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendCustDetailModel> lstDAATransAmendCustDetailModel = daaTransAmendCustDetailRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendCustExposureModel> lstDAATransAmendCustExposureModel = daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeq(trxAmdSysSeq);
		
		List<DAATransAmendCustDetailOptionalModel> lstDAATransAmendCustDetailOptionalModel = daaTransAmendCustDetailOptionalRepository.findAllCustDetailOptByDealSysSeq(trxAmdSysSeq);
		
		List<DAATransAmendPfModel> lstDAATransAmendPfModel = daaTransAmendPfRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendPfDetailModel> lstDAATransAmendPfDetailModel = daaTransAmendPfDetailRepository.findAllByDealSysSeq(trxAmdSysSeq);
		List<DAATransAmendPfExposureModel> lstDAATransAmendPfExposureModel = daaTransAmendPfExposureRepository.findAllByDealSysSeq(trxAmdSysSeq);

		
		daaTransCtry.deleteAllCtryDAAByTransSysSeq(trxSysSeq);
		daaTransCust.deleteAllCustDAAByTransSysSeq(trxSysSeq);
		daaTransPf.deleteAllCustDAAByTransSysSeq(trxSysSeq);
		transactionCollateralRepository.deleteAllByPrntTransactionSysSeq(trxSysSeq);
		transactionGuarantorRepository.deleteAllByPrntTransactionSysSeq(trxSysSeq);
		commentRepository.deleteAllCommentsBySysSeq(trxSysSeq);
		fileUploadRepository.deleteByLinkedDealSysSeq(trxSysSeq);
		
		
		
		if (!(transAmdModel.get().getCumCollateralAmt().compareTo(BigDecimal.ZERO) == 0)) {
			
			List<TransactionAmendmentCollateralModel> transAmdCollModels = transactionAmendmentCollateralRepository
					.findAllByprntTransactionAmdSysSeq(trxAmdSysSeq);
			List<TransCollateralModel> transCollModels = transactionAmendmentCollateralMapper
					.TransAmendCltrlModelsToTransCollateralModels(transAmdCollModels);
			for (int i = 0; i < transCollModels.size(); i++) {
				transCollModels.get(i).setPrntTransactionSysSeq(trxSysSeq);
			}
			transactionCollateralRepository.saveAll(transCollModels);
		} 
		
		Long NewGuarSysSeq = -1l;
		TransactionAmendmentGuarantorModel transGuarAmdModel = transactionAmendmentGuarantorRepository.findByPrntTransactionAmdSysSeq(trxAmdSysSeq);
		if(transGuarAmdModel!= null) 
		{
			TransGuarantorModel transGuarModel = transactionAmendmentGuarantorMapper.transGuarantorModelToTransactionAmendmentGuarantorModel(transGuarAmdModel);
			transGuarModel.setPrntTransactionSysSeq(trxSysSeq);
			transGuarModel = transactionGuarantorRepository.save(transGuarModel);
			NewGuarSysSeq = transGuarModel.getTrxGuarSysSeq();
		}
		
		if( !lstDAATransAmendCtryModel.isEmpty())
		{
			List<DAATransCustModel> daaTransCustModel = daaTransAmendCustMapper.DAATransAmendCustModelsToDAATransCustModels(lstDAATransAmendCustModel);
			
			for(int i =0 ;i<daaTransCustModel.size();i++) {
				daaTransCustModel.get(i).setDealSysSeq(trxSysSeq);
				if( daaTransCustModel.get(i).getGuarSysSeq()!= null)
				{
					daaTransCustModel.get(i).setGuarSysSeq(NewGuarSysSeq);
				}
				
				long ab = daaTransCustModel.get(i).getSysSeq();
				DAATransCustModel daaCustTemp = daaTransCustModel.get(i);
				List<DAATransAmendCustDetailModel> tempList=	lstDAATransAmendCustDetailModel.stream()
				.filter(t -> t.getDaaTransAmendCustModel().getSysSeq() == ab)
				.collect(Collectors.toList());			
				daaTransCustModel.get(i).setDaaTransCustDetailModel(transactionAmendmentMapper.daaTransAmendCustDetailModelsToDaaTransCustDetailModelTos(tempList));
				
				List<DAATransAmendCustExposureModel> tempListExp=	lstDAATransAmendCustExposureModel.stream()
						.filter(t -> t.getDaaTransAmendCustModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
						daaTransCustModel.get(i).setDaaTransCustExposureModel(transactionAmendmentMapper.daaTransAmendCustExpModelsToDaaTransCustExpModelTos(tempListExp));

				List<DAATransAmendCustDetailOptionalModel> tempListopt=	lstDAATransAmendCustDetailOptionalModel.stream()
						.filter(t -> t.getDaaTransAmendCustModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
						daaTransCustModel.get(i).setDaaTransCustDetailOptionalModel(transactionAmendmentMapper.daaTransAmendCustDetailOptionalModelsToDaaTransCustDetailOptionalModelTos(tempListopt));

						
			}
			daaTransCustModel = daaTransCustRepository.saveAll(daaTransCustModel);
		}	
		
		if( !lstDAATransAmendCtryModel.isEmpty())
		{
			List<DAATransCtryModel> daaTransCtryModel = daaTransAmendCtryMapper.DAATransAmendCtryModelsToDAATransCtryModels(lstDAATransAmendCtryModel);
			
			for(int i =0 ;i<daaTransCtryModel.size();i++) {
				daaTransCtryModel.get(i).setDealSysSeq(trxSysSeq);
				if( (daaTransCtryModel.get(i).getGuarSysSeq() != null))
				{
					daaTransCtryModel.get(i).setGuarSysSeq(NewGuarSysSeq);
				}
				
				long ab = daaTransCtryModel.get(i).getSysSeq();
				List<DAATransAmendCtryDetailModel> tempList=	lstDAATransAmendCtryDetailModel.stream()
				.filter(t -> t.getDaaTransAmendCtryModel().getSysSeq() == ab)
				.collect(Collectors.toList());			
				daaTransCtryModel.get(i).setDaaTransCtryDetailModel(transactionAmendmentMapper.daaTransAmendCtryDetailModelsToDaaTransCtryDetailModelTos(tempList));
				
				List<DAATransAmendCtryExposureModel> tempListExp=	lstDAATransAmendCtryExposureModel.stream()
						.filter(t -> t.getDaaTransAmendCtryModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
						daaTransCtryModel.get(i).setDaaTransCtryExposureModel(transactionAmendmentMapper.daaTransAmendCtryExpModelsToDaaTransCtryExpModelTos(tempListExp));

				List<DAATransAmendCtryDetailOptionalModel> tempListopt=	lstDAATransAmendCtryDetailOptionalModel.stream()
						.filter(t -> t.getDaaTransAmendCtryModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
						daaTransCtryModel.get(i).setDaaTransCtryDetailOptionalModel(transactionAmendmentMapper.daaTransAmendCtryDetailOptionalModelsToDaaTransCtryDetailOptionalModelTos(tempListopt));
			}
			daaTransCtryModel = daaTransCtryRepository.saveAll(daaTransCtryModel);
		}

		if( !lstDAATransAmendPfModel.isEmpty())
		{
		List<DAATransPfModel> daaTransPfModel = daaTransAmendPfMapper.DAATransAmendPfModelsToDAATransPfModels(lstDAATransAmendPfModel);
			if(daaTransPfModel!= null) {
				for(int i =0 ;i<daaTransPfModel.size();i++) {
					daaTransPfModel.get(i).setDealSysSeq(trxSysSeq);
					
					long ab = daaTransPfModel.get(i).getSysSeq();
					List<DAATransAmendPfDetailModel> tempList=	lstDAATransAmendPfDetailModel.stream()
					.filter(t -> t.getDaaTransAmendPfModel().getSysSeq() == ab)
					.collect(Collectors.toList());			
					daaTransPfModel.get(i).setDaaTransPfDetailModel(transactionAmendmentMapper.daaTransAmendPfDetailModelsToDaaTransPfDetailModelTos(tempList));
					
					List<DAATransAmendPfExposureModel> tempListExp=	lstDAATransAmendPfExposureModel.stream()
							.filter(t -> t.getDaaTransAmendPfModel().getSysSeq() == ab)
							.collect(Collectors.toList());			
							daaTransPfModel.get(i).setDaaTransPfExposureModel(transactionAmendmentMapper.daaTransAmendPfExpModelsToDaaTransPfExpModelTos(tempListExp));
				}
			}
			daaTransPfModel = daaTransPfRepository.saveAll(daaTransPfModel);
		}
			
			transactionAmendmentRepository.updateTransAmendIsMerged(trxAmdSysSeq);
		
		boolean bResult = true;
		System.out.println("Merge Completed");
		return bResult;
	}
	
	
	private void deleteAllGuarantorsByTrxSysSeq( Long trxSysSeq) {
		
		transactionGuarantorRepository.deleteAllByPrntTransactionSysSeq(trxSysSeq);
	}
	

}
