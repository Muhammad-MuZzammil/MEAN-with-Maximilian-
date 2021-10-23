
package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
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
import com.corrtec.core.common.menu.MenuService;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.StatusListDto;
import com.corrtec.corrrisk.common.comment.CommentRepository;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleRepository;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.fileupload.FileUploadRepository;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.partbought.DealActionPartBought;
import com.corrtec.corrrisk.dealaction.partboughtamendment.DealActionPartBoughtAmend;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.partbought.EffectCompareDto;
import com.corrtec.corrrisk.partbought.PartBoughtMsgTokenDto;
import com.corrtec.corrrisk.partbought.PartBoughtOptimizedDetailDto;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtry;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCust;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPf;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.DAATransPartBoughtAmend;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailOptionalModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailOptionalRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryMapper;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailOptionalModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailOptionalRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustMapper;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfMapper;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfRepository;
import com.corrtec.corrrisk.partboughtammendment.violations.ViolationsPartBoughtAmend;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentDetailGridDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGuarantorModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.mis.operations.ParticipationBoughtAmendment.ParticipationBoughtAmendmentMapper;


/**
 * @author abdul hadi
 *
 */
@Service
public class PartBoughtAmmendmentService {

	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;
	private ProductService productService;
	private PartBoughtAmmendmentRepository partBoughtAmmendmentRepository;
	private TransLogService transLogger;
	private PartBoughtAmmendmentBusinessValidations partBoughtAmmendmentBusinessValidations;
	private PartBoughtAmmendmentComputations partBoughtAmmendmentComputations;
	private PartBoughtAmmendmentDataValidations partBoughtAmmendmentDataValidations;
	private DAATransPartBoughtAmend daaTransPartBoughtAmend;
	private MenuService menuService;
	private MessageService messageService;
	private DealDualOprRuleRepository dealDualOprRuleRepository;
	private DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository;
	private DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository;
	private DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository;
	private DAATransPartBoughtAmendCtryDetailOptionalRepository daaTransPartBoughtAmendCtryDetailOptionalRepository;
	
	
	private DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository;
	private DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository;
	private DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository;
	private DAATransPartBoughtAmendCustDetailOptionalRepository daaTransPartBoughtAmendCustDetailOptionalRepository;
	
	
	private DealActionPartBoughtAmend dealActionPartBoughtAmend;
	private CommonRollBack commonRollBack;
	private DealViolationService dealViolationService;
	private DealViolationRepository dealViolationRepository;
	private ViolationsPartBoughtAmend violationsPartBoughtAmend;
	
	private PartBoughtAmmendmentMapper partBoughtAmmendmentMapper;
	private DAATransPartBoughtAmendCustMapper daaTransPartBoughtAmendCustMapper;
	private DAATransPartBoughtAmendCtryMapper daaTransPartBoughtAmendCtryMapper;
	private DAAPartBoughtAmendPfMapper daaPartBoughtAmendPfMapper;
	
	private PartBoughtRepository partBoughtRepository;
	private DealActionPartBought dealActionPartBought; 
	
	private DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository;
	private DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository;
	private DAAPartBoughtAmendPfDetailRepository daaPartBoughtAmendPfDetailRepository;
	
	private DAATransPartBoughtCtry daaTransPartBoughtCtry;
	private DAATransPartBoughtCust daaTransPartBoughtCust;
	private DAAPartBoughtPf daaPartBoughtPf; 
	private CommentRepository commentRepository;
	private FileUploadRepository fileUploadRepository;
	
	//private DAATransPartBoughtAmendCustMapper daaTransPartBoughtAmendCustMapper;
	//private DAATransPartBoughtAmendCtryMapper daaTransPartBoughtAmendCtryMapper;
	//private DAAPartBoughtAmendPfMapper daaPartBoughtAmendPfMapper;
	private PartBoughtAmmendmentMapper partBoughtAmendmentMapper;
	private DAATransPartBoughtCtryRepository daaPartBoughtCtryRepository;
	private DAATransPartBoughtCustRepository daaPartBoughtCustRepository;
	private DAAPartBoughtPfRepository daaPartBoughtPfRepository;
	
	
	
	

	@Autowired
	private Environment env;

	@Autowired
	public PartBoughtAmmendmentService(PartBoughtAmmendmentRepository partBoughtAmmendmentRepository,
			TransLogService transLogger, ProductService productService,
			PartBoughtAmmendmentBusinessValidations partBoughtAmmendmentBusinessValidations,
			PartBoughtAmmendmentComputations partBoughtAmmendmentComputations,
			PartBoughtAmmendmentDataValidations partBoughtAmmendmentDataValidations, MenuService menuService,
			DAATransPartBoughtAmend daaTransPartBoughtAmend, MessageService messageService,
			DealDualOprRuleRepository dealDualOprRuleRepository,
			DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository,
			DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository,
			DealActionPartBoughtAmend dealActionPartBoughtAmend, CommonRollBack commonRollBack,
			DealViolationService dealViolationService, DealViolationRepository dealViolationRepository,
			ViolationsPartBoughtAmend violationsPartBoughtAmend,PartBoughtRepository partBoughtRepository,
			DealActionPartBought dealActionPartBought,
			DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository,DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository,
			DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository,DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository,
			DAATransPartBoughtAmendCtryDetailOptionalRepository daaTransPartBoughtAmendCtryDetailOptionalRepository, DAATransPartBoughtAmendCustDetailOptionalRepository daaTransPartBoughtAmendCustDetailOptionalRepository,
			DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository,DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository,
			DAAPartBoughtAmendPfDetailRepository daaPartBoughtAmendPfDetailRepository,DAATransPartBoughtCtry daaTransPartBoughtCtry,
			DAATransPartBoughtCust daaTransPartBoughtCust,DAAPartBoughtPf daaPartBoughtPf,CommentRepository commentRepository,
			FileUploadRepository fileUploadRepository,DAATransPartBoughtAmendCustMapper daaTransPartBoughtAmendCustMapper,
			DAATransPartBoughtAmendCtryMapper DAATransPartBoughtAmendCtryMapper,PartBoughtAmmendmentMapper partBoughtAmendmentMapper,
			DAATransPartBoughtCtryRepository daaPartBoughtCtryRepository,DAATransPartBoughtCustRepository daaPartBoughtCustRepository,
			DAAPartBoughtPfRepository daaPartBoughtPfRepository
	
			
			) {

		this.partBoughtAmmendmentRepository = partBoughtAmmendmentRepository;
		this.transLogger = transLogger;
		this.productService = productService;
		this.partBoughtAmmendmentBusinessValidations = partBoughtAmmendmentBusinessValidations;
		this.partBoughtAmmendmentComputations = partBoughtAmmendmentComputations;
		this.partBoughtAmmendmentDataValidations = partBoughtAmmendmentDataValidations;
		this.menuService = menuService;
		this.daaTransPartBoughtAmend = daaTransPartBoughtAmend;
		this.messageService = messageService;
		this.dealDualOprRuleRepository = dealDualOprRuleRepository;
		this.daaTransPartBoughtAmendCtryRepository = daaTransPartBoughtAmendCtryRepository;
		this.daaTransPartBoughtAmendCustRepository = daaTransPartBoughtAmendCustRepository;
		this.dealActionPartBoughtAmend = dealActionPartBoughtAmend;
		this.commonRollBack = commonRollBack;
		tableID = EnmSysTable.PARTICIPATION_AMEND;
		this.dealViolationService = dealViolationService;
		this.dealViolationRepository = dealViolationRepository;
		this.violationsPartBoughtAmend = violationsPartBoughtAmend;
		this.partBoughtRepository = partBoughtRepository;
		this.dealActionPartBought = dealActionPartBought;
		this.daaTransPartBoughtAmendCtryDetailRepository  = daaTransPartBoughtAmendCtryDetailRepository;
		this.daaTransPartBoughtAmendCtryExposureRepository = daaTransPartBoughtAmendCtryExposureRepository;
		this.daaTransPartBoughtAmendCtryDetailOptionalRepository = daaTransPartBoughtAmendCtryDetailOptionalRepository;
		this.daaTransPartBoughtAmendCustDetailRepository  = daaTransPartBoughtAmendCustDetailRepository;
		this.daaTransPartBoughtAmendCustExposureRepository = daaTransPartBoughtAmendCustExposureRepository;
		this.daaTransPartBoughtAmendCustDetailOptionalRepository = daaTransPartBoughtAmendCustDetailOptionalRepository;
		this.daaPartBoughtAmendPfRepository= daaPartBoughtAmendPfRepository ;
		this.daaPartBoughtAmendPfExposureRepository= daaPartBoughtAmendPfExposureRepository;
		this.daaPartBoughtAmendPfDetailRepository= daaPartBoughtAmendPfDetailRepository ;
		this.daaPartBoughtPf = daaPartBoughtPf;
		this.daaTransPartBoughtCust = daaTransPartBoughtCust;
		this.daaTransPartBoughtCtry = daaTransPartBoughtCtry;
		this.commentRepository = commentRepository;
		this.fileUploadRepository = fileUploadRepository;
		this.daaTransPartBoughtAmendCustMapper = daaTransPartBoughtAmendCustMapper;
		this.daaTransPartBoughtAmendCtryMapper = DAATransPartBoughtAmendCtryMapper;
		this.partBoughtAmendmentMapper = partBoughtAmendmentMapper;
		this.daaPartBoughtCtryRepository = daaPartBoughtCtryRepository;
		this.daaPartBoughtCustRepository = daaPartBoughtCustRepository;
		this.daaPartBoughtPfRepository = daaPartBoughtPfRepository;
	}

	public Page<PartBoghtAmmendmentGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq,
			Long dealSysSeq) {
		taskID = EnmSysTask.VIEW;

		// TODO: Use the folderID param to create an Array list based on this folder
		int excessFor = -1;
		Page<PartBoghtAmmendmentGridDto> modelObjects = null;
		// 137683 Customer and 137637 Country
		System.out.println(">>>>>>>>>>>>>>>>>>OUTSide");
		System.out.println(MenuSysSeq);
		if (MenuSysSeq.equals(EnumDealType.EAPBMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())
				|| MenuSysSeq.equals(EnumDealType.EAPBMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {

			if (MenuSysSeq.equals(EnumDealType.EAPBMENUSYSSEQCOUNTRY.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACOUNTRY.getIntDealTypeSysSeq();
			} else if (MenuSysSeq.equals(EnumDealType.EAPBMENUSYSSEQCUSTOMER.getIntegerDealTypeSysSeq())) {
				excessFor = EnumDealType.EACUSTOMER.getIntDealTypeSysSeq();
			}
//			modelObjects = partBoughtAmmendmentRepository.fetchPartBoughtGridByExcessFor(getStatusByIDInt(MenuSysSeq), excessFor,
//					pageable);
		} else {

//			if (MenuSysSeq.equals(EnumDealType.PDPBMENUSYSSEQ.getIntDealTypeSysSeq())) {
//				modelObjects = partBoughtAmmendmentRepository.fetchPartBoughtGridForPendingDistReq(userSysSeq, pageable);	
//			}
//			else
			{
				modelObjects = partBoughtAmmendmentRepository
						.fetchPartBoughtAmmendmentGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq, pageable);
			}
		}
//		if (partBoughtRepository.isLockExists(dealSysSeq)) {
//			dealLockService.releaseAutoLock(dealSysSeq, userSysSeq);
//		}
		return modelObjects;

	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		StatusListDto partBoughtStatusListDto = menuService.getStatusListByMenuSysSeq(menuSysSeq);
		List<Long> convertedRankList = Stream.of(partBoughtStatusListDto.getStatusList().split(",")).map(String::trim)
				.map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtAmmendmentModel getDetail(long id) {
		Optional<PartBoughtAmmendmentModel> model = partBoughtAmmendmentRepository.findById(id);
		model.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));
		return model.get();
	}

	public PartBoughtAmmendmentModel getDetailWithoutTransactionScope(long id) {
//		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<PartBoughtAmmendmentModel> model = partBoughtAmmendmentRepository.findById(id);
		model.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return model.get();
	}

	//////////////// AMEND EFFECT COMPARE
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<EffectCompareDto> getAmendCompare(Long recordID) {
		return partBoughtAmmendmentRepository.getAmendCompare(recordID);

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public PartBoughtAmmendmentModel add(PartBoughtAmmendmentModel objModel) {

		boolean bResult = true;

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
			objModel.setLstActnStatus(EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

		if (objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null) {
			partBoughtAmmendmentBusinessValidations.vldCreditSave(objModel);
		}

//		 TODO: Uncomment the Code for the PartBought related Computations
//		bResult = partBoughtAmmendmentComputations.PerformComputations(objModel);
//
//		// TODO: Uncomment the code for the PartBought Data Validations
//		bResult = partBoughtAmmendmentDataValidations.performDataValidations(objModel);
//
//		// TODO: Uncomment the Code for PartBought Business Validations
//		 bResult = partBoughtAmmendmentBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.
		// bResult = true;
		if (bResult == true) {
			objModel.setLstActnStatus(10L);
			objModel.setPostedPaymentAmt(BigDecimal.ZERO);
			objModel.setPostedPaymentAmtCv(BigDecimal.ZERO);
			objModel.setAppDistEffect(BigDecimal.ZERO);
			objModel.setAppDistEffectCv(BigDecimal.ZERO);
			objModel.setBidDetchAmount(BigDecimal.ZERO);
			objModel.setBidDetchAmountCv(BigDecimal.ZERO);

			PartBoughtAmmendmentModel modelObject = partBoughtAmmendmentRepository.save(objModel);

			// 0 is Credit, 1 is Bid
			if (objModel.getIsBidDeal() == 0) {
				partBoughtAmmendmentRepository.addBidInProcess(objModel.getBidTrxSysSeq(), modelObject.getBalAmount(),
						modelObject.getBalAmountCv());
			}

			/**
			 * COMMENT ADDED BY - Asad Sheikh IMPORTANT - Please don't remove the following
			 * call to .updateTempDataInPartBought() method. This method does not alter the
			 * state of the Trx record, it is only a dummy update in database (through JPQL)
			 * which will force Hibernate to write the data into the database. (Although the
			 * DB Transaction would be committed later at the end of method). --- This is a
			 * MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this
			 * newly added / updated Trx record.
			 */
			int iRecords = partBoughtAmmendmentRepository.updateTempDataInPartBought(objModel.getSysSeq());

			// //Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = partBoughtAmmendmentComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.PBA);

			// TransCommon transCommon = new TransCommon();

			if (modelObject != null) {
				System.out.println("DAA-TRANSPB-START");
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
				daaTransPartBoughtAmend.createDAA(daaDealInfoDto);
				System.out.println("DAA-TRANSPB-END");
				// SHD_A (DistEXP TAG)
				daaTransPartBoughtAmend.updateAndBlockDistEffects(daaDealInfoDto);

			}

			// transCommon.fillTransDealInfoMap(daaDealInfoDto,objModel);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);

			createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Entered);

			// appLogger.info("PartBought Record has been added successfully");
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getSysSeq());
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository
//					.findPbFieldsForGenerateMsg(modelObject.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

//			 fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			 messageService.generateMessage(objModel.getSysSeq(), (int)
//			 EnumDealType.PBA.getDealTypeSysSeq(),
//			 taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(),
//			 dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public PartBoughtAmmendmentModel update(PartBoughtAmmendmentModel objModel) {
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside PartBought Service - Update");

		if (!partBoughtAmmendmentRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("partBought.PartBoughtNotFound", null);

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		if (tableID != EnmSysTable.NONE) {
//			if (objModel.getStatus() == 10)
//				this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
//			else
//				this.setStatus(objModel, (int) EnmSysStatus.Modified.getStatusId());
//		}

		// TODO: Uncomment the Code for the PartBought related Computations
		bResult = partBoughtAmmendmentComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the PartBought Data Validations
//		bResult = partBoughtAmmendmentDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for PartBought Business Validations
		// bResult = partBoughtBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.
		// bResult = true;
		if (bResult) {
			if (objModel.getLstActnStatus().equals(null))
				objModel.setLstActnStatus(10L);

			objModel.setPostedPaymentAmt(BigDecimal.ZERO);
			objModel.setPostedPaymentAmtCv(BigDecimal.ZERO);
			objModel.setAppDistEffect(BigDecimal.ZERO);
			objModel.setAppDistEffectCv(BigDecimal.ZERO);
			objModel.setBidDetchAmount(BigDecimal.ZERO);
			objModel.setBidDetchAmountCv(BigDecimal.ZERO);

			// objModel.setLstActnStatus(10L);
			// For concurrency control - @VersionNo auto takes care of version increment
			// and checking for version updates.
			// PartBoughtModel modelObject = partBoughtRepository.save(objModel);

			// BID IN PROCESS AMOUNT UPDATE HERE
			// for bidinprocess amount
//			PartBoughtAmmendmentOptimizedDetailDto bidPartBoughtDto = partBoughtAmmendmentRepository
//					.getPartBoughtAmmendmentOptimizedDetailDto(objModel.getBidTrxSysSeq());
//			// for crd prev balance amount, for some reason im not able to get prev cred
//			// amount
////			PartBoughtOptimizedDetailDto credPartBoughtDto = partBoughtAmmendmentRepository.getPartBoughtOptimizedDetail(objModel.getSysSeq());
//
//			PartBoughtAmmendmentOptimizedDetailDto credPartBoughtDto = partBoughtAmmendmentRepository
//					.getPartBoughtAmmendmentOptimizedDetailDto(objModel.getSysSeq());
//			
			PartBoughtAmmendmentModel modelObject = partBoughtAmmendmentRepository.save(objModel);
//
//			BigDecimal updatedBidInProcessAmount = (bidPartBoughtDto.getBidInprocessAmountCv()
//					.subtract(credPartBoughtDto.getBalAmountCv())).add(modelObject.getAmountCv());
//
//			BigDecimal updatedBidInProcessAmountCv = (bidPartBoughtDto.getBidInprocessAmountCv()
//					.subtract(credPartBoughtDto.getBalAmountCv())).add(modelObject.getAmountCv());

			// this query will only run in-case of credit deal
//			if (objModel.getIsBidDeal() == 0) {
//				int result = partBoughtAmmendmentRepository.updateBidInProcessAmount(modelObject.getBidTrxSysSeq(),
//						updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidPartBoughtDto.getVersionNo());
//			}
			// BID IN PROCESS AMOUNT UPDATE HERE

			/**
			 * COMMENT ADDED BY - Asad Sheikh IMPORTANT - Please don't remove the following
			 * call to .updateTempDataInPartBought() method. This method does not alter the
			 * state of the Trx record, it is only a dummy update in database (through JPQL)
			 * which will force Hibernate to write the data into the database. (Although the
			 * DB Transaction would be committed later at the end of method). --- This is a
			 * MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this
			 * newly added / updated Trx record.
			 */
			int iRecords = partBoughtAmmendmentRepository.updateTempDataInPartBought(objModel.getSysSeq());

			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = partBoughtAmmendmentComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.PBA);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
//			List<PortfolioLimitModel> pfModel = portfolioLimitRepository.findAllBySysSeq(Long.valueOf("195215"));
			if (modelObject != null) {
				if (modelObject.getIsResrvLmt() == 0) {
					System.out.println("DAA-TRANSPB-MODIFY-START");
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
					daaTransPartBoughtAmend.deleteDAA(daaDealInfoDto);
					daaTransPartBoughtAmend.createDAA(daaDealInfoDto);
					System.out.println("DAA-TRANSPB-MODIFY-END");
					// SHD_A (DistEXP TAG)
					daaTransPartBoughtAmend.updateAndBlockDistEffects(daaDealInfoDto);

					// System.out.println("LV-PB-MODIFY-STARTS");
					// ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
					// fillViolationDealInfoDto(violationDealInfoDto, modelObject);
					// violationsPartBought.checkViolations(violationDealInfoDto);
					// System.out.println("LV-PB-MODIFY-ENDS");
				}
			}

			createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Modified);
			System.out.println("==========Start Message Generaion==========");

			PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto = partBoughtAmmendmentRepository
					.findPbFieldsForGenerateMsg(objModel.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbAMsgTokenDto);

			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.PBA.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long partBoughtId, int versionNo) {
		taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//		messageService.deleteEmailMsgsForPartBought(partBoughtId); // delete partbought msgs of this sysseq from DB
		// (Table: CORRRISKADMIN.DL_ACTION_MSG)

		if (!partBoughtAmmendmentRepository.existsById(partBoughtId))
			throw new CorrCustomException("partBought.PartBoughtNotFound", null);

		PartBoughtAmmendmentModel pbModel = getDetail(partBoughtId);

		if (pbModel.getIsResrvLmt() == 1) {
//			dealActionPartBought.delete(partBoughtId, EnumDealType.PB, pbModel.getLeSysSeq(), pbModel.getVersionNo(), pbModel.getLstActnStatus(), EnmSysStatus.None.getStatusId());
		}

		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
		daaDealInfoDto.setDealSysSeq(partBoughtId);
		daaTransPartBoughtAmend.deleteDAA(daaDealInfoDto);

//		partBoughtAmmendmentRepository.removeBidInProcess(pbModel.getBidTrxSysSeq(), pbModel.getBalAmount(),
//				pbModel.getBalAmountCv());

		// Deleting Documents / Attachments
//		fileRepository.deleteByLinkedDealSysSeq(partBoughtId);

		// Deleting PartBought itself
		partBoughtAmmendmentRepository.deleteById(partBoughtId);

		// create the audit log entry
		// TODO: Change the "T" with a generic type of logic here
		createTransLog(partBoughtId, "Participation Bought", EnmSysStatus.Entered);
		// System.out.println("==========Start Message Generaion==========");
		//
		// // create and fill DealTokenValuesDto
		//
		// PartBoughtModel transModel2 = getDetail2(objModel.getSysSeq());
		//
		// DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
		//
		// fillDealTokenValuesDto(dealTokenValuesDto, transModel2);
		// messageService.generateMessage(objModel.getSysSeq(),
		// (int) EnumDealType.PB.getDealTypeSysSeq(),
		// EnmSysStatus.Entered.getStatusId(),EnmSysStatus.Modified.getStatusId(),
		// dealTokenValuesDto);
		// System.out.println("==========End Message Generaion==========");

	}

	private void setStatus(PartBoughtAmmendmentModel objModel, int statusId) {
		objModel.setStatus(statusId); // This would set the Status of the model object)
		objModel.setSecStatus((long) statusId); // TEMP Code - This would set the Status of the model object)

	}

	private void setVersionNo(PartBoughtAmmendmentModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	private long getSysSeq(PartBoughtAmmendmentModel modelObject) {
		return modelObject.getSysSeq();
	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	/**
	 * TODO:
	 * 
	 * @param sysSeq
	 * @param trxType
	 * @param statusID
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long sysSeq, String trxType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.PBA);

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal(Long pvlPbAmendSysSeq, EnumDealType pveDealType, Long pvlPrntSysSeq, Long pvlLeSysSeq,
			int pviVersionNo, Long pvlLstActnStatus, boolean isBlockDeal) {

//		dealActionPbAmendment.blockUnBlockDeal(pvlTransAmendSysSeq, pveDealType, pvlPrntSysSeq, pvlLeSysSeq,
//				pviVersionNo, pvlLstActnStatus,
//				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, PartBoughtAmmendmentModel partBoughtAmmendmentModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {
		fillLimitEntitiesInfo(daaDealInfoDto, partBoughtAmmendmentModel);
		fillActorsInfo(daaDealInfoDto, partBoughtAmmendmentModel, dealPortfolioLimit);
		daaDealInfoDto.setDealSysSeq(partBoughtAmmendmentModel.getSysSeq());
		daaDealInfoDto.setParentSysSeq(partBoughtAmmendmentModel.getParentPbSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PB,
				partBoughtAmmendmentModel.getPurchaseDate(), partBoughtAmmendmentModel.getPurchaseMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);

		daaDealInfoDto.setDealType(EnumDealType.PBA.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(partBoughtAmmendmentModel.getIncdntDlIndctr());
		daaDealInfoDto.setLegalEntitySysSeq(partBoughtAmmendmentModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(
				partBoughtAmmendmentModel.getCuSysSeq() == null ? 0 : partBoughtAmmendmentModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(partBoughtAmmendmentModel.getPurchaseAmount());
		daaDealInfoDto.setDealBalanceAmtCV(partBoughtAmmendmentModel.getPurchaseAmountCv());
		daaDealInfoDto.setMaxDealAmt(partBoughtAmmendmentModel.getPurchaseAmount());
		daaDealInfoDto.setMaxDealAmtCV(partBoughtAmmendmentModel.getPurchaseAmountCv());

		daaDealInfoDto.setCumCollateralAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumCollateralAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);

		daaDealInfoDto.setPostedPaymentAmt(partBoughtAmmendmentModel.getPostedPaymentAmt() == null ? BigDecimal.ZERO
				: partBoughtAmmendmentModel.getPostedPaymentAmt());
		daaDealInfoDto.setPostedPaymentAmtCV(partBoughtAmmendmentModel.getPostedPaymentAmtCv() == null ? BigDecimal.ZERO
				: partBoughtAmmendmentModel.getPostedPaymentAmtCv());

		daaDealInfoDto.setBidDetchAmount(partBoughtAmmendmentModel.getBidDetchAmount() == null ? BigDecimal.ZERO
				: partBoughtAmmendmentModel.getBidDetchAmount());
		daaDealInfoDto.setBidDetchAmountCv(partBoughtAmmendmentModel.getBidDetchAmountCv() == null ? BigDecimal.ZERO
				: partBoughtAmmendmentModel.getBidDetchAmountCv());

	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, PartBoughtAmmendmentModel partBoughtAmmendmentModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {
		daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), partBoughtAmmendmentModel.getCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(),
				partBoughtAmmendmentModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(),
				partBoughtAmmendmentModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(),
				partBoughtAmmendmentModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(),
				partBoughtAmmendmentModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(),
				partBoughtAmmendmentModel.getIcr2SysSeq());

		Stack<Long> pfSysSeqs = new Stack<Long>();
		dealPortfolioLimit.forEach(sysSeqItem -> {
			// pfSysSeqs.push(68812L);
			// pfSysSeqs.push(68836L);
			// pfSysSeqs.push(80166L);
			pfSysSeqs.push(sysSeqItem.getSysSeq());
		});

		daaDealInfoDto.setCaps(pfSysSeqs);

	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto,
			PartBoughtAmmendmentModel partBoughtAmmendmentModel) {
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(partBoughtAmmendmentModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(partBoughtAmmendmentModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(partBoughtAmmendmentModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(partBoughtAmmendmentModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(partBoughtAmmendmentModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(partBoughtAmmendmentModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(partBoughtAmmendmentModel.getIcr2CbtierSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CT.getLimitEntitySysSeq(), limitEntity_CT);

		// //BU
		// DealEntityValueBasedOnActor limitEntity_BU = new
		// DealEntityValueBasedOnActor();
		// limitEntity_BU.setActorBased(false);
		// limitEntity_BU.setEntityValue(transactionModel.getBranchSysSeq());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BU.getLimitEntitySysSeq(),
		// limitEntity_BU);
		//
		// //CG
		// DealEntityValueBasedOnActor limitEntity_CG = new
		// DealEntityValueBasedOnActor();
		// limitEntity_CG.setActorBased(true);
		// limitEntity_CG.setEntityValue_CP(transactionModel.getCpCustGrpSysSeq());
		// limitEntity_CG.setEntityValue_CUST(transactionModel.getCustCustGrpSysSeq());
		// limitEntity_CG.setEntityValue_PCP(transactionModel.getPcpCustGrpSysSeq());
		// limitEntity_CG.setEntityValue_DCR(transactionModel.getDcrCustGrpSysSeq());
		// limitEntity_CG.setEntityValue_ICR(transactionModel.getIcrCustGrpSysSeq());
		// limitEntity_CG.setEntityValue_ICR2(transactionModel.getIcr2CustGrpSysSeq());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.CG.getLimitEntitySysSeq(),
		// limitEntity_CG);
		//
		//
		// //TM
		// //SC
		// //OE
		// //CY
		// //CB
		// //UW
		//
		//
		// //BF
		// DealEntityValueBasedOnActor limitEntity_BF = new
		// DealEntityValueBasedOnActor();
		// limitEntity_BF.setActorBased(false);
		// limitEntity_BF.setEntityValue(transactionModel.getBeneSysSeq());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.BF.getLimitEntitySysSeq(),
		// limitEntity_BF);
		//
		// //AC
		//
		// DealEntityValueBasedOnActor limitEntity_AC = new
		// DealEntityValueBasedOnActor();
		// limitEntity_AC.setActorBased(false);
		// limitEntity_AC.setEntityValue(transactionModel.getApplSysSeq());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.AC.getLimitEntitySysSeq(),
		// limitEntity_AC);
		//
		// //ST
		// DealEntityValueBasedOnActor limitEntity_ST = new
		// DealEntityValueBasedOnActor();
		// limitEntity_ST.setActorBased(false);
		// limitEntity_ST.setEntityValue(transactionModel.getBranchSysSeq());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.ST.getLimitEntitySysSeq(),
		// limitEntity_ST);
		//
		//
		// //LG
		DealEntityValueBasedOnActor limitEntity_LG = new DealEntityValueBasedOnActor();
		limitEntity_LG.setActorBased(false);
		limitEntity_LG.setEntityValue(partBoughtAmmendmentModel.getLgdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(), limitEntity_LG);
		//
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC
				.setEntityValue((long) productService.getProductTypeSysSeq(partBoughtAmmendmentModel.getProdSysSeq()));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);

		// needs further filling.

	}

	// // detail count.
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxPbAmd(Long dealSysSeq) {
		PartBoughtAmmendmentOptimizedDetailDto optimizedDto = partBoughtAmmendmentRepository
				.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(dealSysSeq);
		DetailScreenCountsDto detailScreenCounts = partBoughtAmmendmentRepository
				.getDetailScreenCountsTrxPbAmd(dealSysSeq, optimizedDto.getParentPbSysSeq());
		return detailScreenCounts;

	}

	public List<PartBoughtAmmendmentOptimizedDetailDto> getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(
			Long pvlTrxSysSeq, List<Integer> unApprovedStatusList) {
		return partBoughtAmmendmentRepository.getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(pvlTrxSysSeq,
				unApprovedStatusList);

	}

	public Page<PartBoghtAmmendmentGridDto> getParentGrid(Pageable pageable, Integer menuSysSeq, Long userSysSeq,
			Long dealSysSeq) {
		return this.partBoughtAmmendmentRepository.fetchPartBoughtAmmendmentGridByParentID(dealSysSeq, userSysSeq,
				pageable);
	}

	public void updatePBAmendBalanceByPBSysSeqCcyReval(Long pbSysSeq, BigDecimal avgRate) {

		partBoughtAmmendmentRepository.updatePBAmendBalanceByPBSysSeqCcyReval(pbSysSeq, avgRate);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionAmendmentDetailGridDto> getPbAmendDetailGrid(Long prntSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		List<TransactionAmendmentDetailGridDto> modelObjects = partBoughtAmmendmentRepository
				.fetchPartBoughtAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DealLookupGrid> getParentLookupGrid(Pageable pageable, Long parentSysSeq, Long dealSysSeq,
			int isDetached) {

		Page<DealLookupGrid> modelObjects = partBoughtAmmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq,
				isDetached, pageable);

		return modelObjects;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtAmendmentDistributionDto fillPartBoughtAmndDistributionDto(long transPBId) {
		PartBoughtAmendmentDistributionDto partBoughtAmendmentDistributionDto = partBoughtAmmendmentRepository
				.fetchPartBoughtAmendmentDistributionDto(transPBId);
		return partBoughtAmendmentDistributionDto;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtAmendmentDistributionDto fillPartBoughtAmndDistributionAmndDto(long transPBId) {
		PartBoughtAmendmentDistributionDto partBoughtAmendmentDistributionDto = partBoughtAmmendmentRepository
				.fetchPartBoughtAmendmentDistributionDto(transPBId);
		return partBoughtAmendmentDistributionDto;
	}
	
	
	

	/**
	 * This is the main method for submit a Participation bought record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input transaction data) to be
	 *                 submitted.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel submit(long pvlPbASysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		taskID = EnmSysTask.SUBMIT;
		boolean retModel = false;

		int isBidDeal = objModel.getIntData().get("isBidDeal");
		Long bidTrxSysSeq = objModel.getLongData().get("bidTrxSysSeq");
		Long pbASysSeq = pvlPbASysSeq;
		Long leSysSeq = objModel.getLongData().get("leSysSeq");

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbASysSeq);

		if (tableID != EnmSysTable.NONE) {

			if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
			} else if (objTransDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				retModel = dealActionPartBoughtAmend.submit(pvlPbASysSeq, EnumDealType.PBA, leSysSeq, pviVersionNo,
						EnmSysStatus.Entered.getStatusId(), enmNextStatus.getStatusId());
			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				retModel = dealActionPartBoughtAmend.resubmit(pvlPbASysSeq, EnumDealType.PBA, leSysSeq, pviVersionNo,
						// EnmSysStatus.Entered.getStatusId(),
						objTransDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());
			}
		}

		bResult = true;

		if (!bResult) {
			return null;
		}

		if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
				|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {

			partBoughtAmmendmentRepository.updateAllStatuses(pvlPbASysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), objTransDto.getLstActnStatus());
		} else {
			partBoughtAmmendmentRepository.updateAllStatuses(pvlPbASysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
		}
		long sysSeq = pvlPbASysSeq;

		System.out.println(">>>>> IN IF bidTrxSysSeq");
		if (partBoughtAmmendmentRepository.isDistExists(objTransDto.getParentPbSysSeq()) && isBidDeal == 0) {

			enmNextStatus = EnmSysStatus.Awaiting_Permission;

			partBoughtAmmendmentRepository.updateSecStatus(pbASysSeq, EnmSysStatus.Awaiting_Permission.getStatusId());
//				createTransLog(pvlPbASysSeq, "Participation Bought", EnmSysStatus.Awaiting_Permission);
//
//				return objModel;
		}

		createTransLog(sysSeq, "Participation Ammendment Bought", enmNextStatus);

		/*
		 * TODO: transRepository.isDistExists(bidTrxSysSeq) replace with distribution
		 * deal count field in Trx
		 */
		System.out.println("==========Start Message Generaion==========");

		PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto = partBoughtAmmendmentRepository
				.findPbFieldsForGenerateMsg(objTransDto.getSysSeq());

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

		fillDealTokenValuesDto(dealTokenValuesDto, pbAMsgTokenDto);

		messageService.generateMessage(pvlPbASysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
				enmNextStatus.getStatusId(), dealTokenValuesDto);

		System.out.println("==========End Message Generaion==========");

		return objModel;

	}

	public void fillDealTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto) {

		dealTokenValuesDto.setPbASysSeq(pbAMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setPbAAppName(pbAMsgTokenDto.getAppName());
		dealTokenValuesDto.setPbABeneName(pbAMsgTokenDto.getBeneName());
		dealTokenValuesDto.setPbASiteCode(pbAMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setPbACcyRate(pbAMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setPbACtCode(pbAMsgTokenDto.getCtCode());
		dealTokenValuesDto.setPbAContrRefNo(pbAMsgTokenDto.getContrRefNo());
		dealTokenValuesDto.setPbACbname(pbAMsgTokenDto.getCbname());
		dealTokenValuesDto.setPbACtryName(pbAMsgTokenDto.getCtryName());
		dealTokenValuesDto.setPbAGdsCode(pbAMsgTokenDto.getGdsCode());
		dealTokenValuesDto.setPbATotalGrosMrgn(pbAMsgTokenDto.getTotalGrosMrgn());
		dealTokenValuesDto.setPbAExpDate(pbAMsgTokenDto.getExpDate());
		dealTokenValuesDto.setPbALastShipDate(pbAMsgTokenDto.getLastShipDate());
		dealTokenValuesDto.setPbAMatDate(pbAMsgTokenDto.getMatDate());
		dealTokenValuesDto.setPbATotalNetMrgn(pbAMsgTokenDto.getTotalNetMrgn());
		dealTokenValuesDto.setPbAPurchaseAmount(pbAMsgTokenDto.getPurchaseAmount());
		dealTokenValuesDto.setPbABalAmount(pbAMsgTokenDto.getBalAmount());
		dealTokenValuesDto.setPbAProductName(pbAMsgTokenDto.getProductName());
		dealTokenValuesDto.setPbAPurchaseDate(pbAMsgTokenDto.getPurchaseDate());
		dealTokenValuesDto.setPbASellerCbName(pbAMsgTokenDto.getSellerCbName());
		dealTokenValuesDto.setPbASellerRefNo(pbAMsgTokenDto.getSellerRefNo());
		dealTokenValuesDto.setPbATfsRefNo(pbAMsgTokenDto.getTfsRefNo());
		dealTokenValuesDto.setPbAMaxTrxAmount(pbAMsgTokenDto.getMaxTrxAmount());
		dealTokenValuesDto.setPbAStatus(pbAMsgTokenDto.getStatus());
		dealTokenValuesDto.setPbABalAmountCv(pbAMsgTokenDto.getBalAmountCv());
		dealTokenValuesDto.setPbAApprValDate(pbAMsgTokenDto.getApprValDate());

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel pullback(long pvlPbASysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.PULL_BACK; // TODo need to add pull back in enmtask
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbASysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		// pbBusVldtion.vldPullbackPartBought(objModel,objTransDto);
		boolean retModel = dealActionPartBoughtAmend.doDealAction(pvlPbASysSeq, EnumDealType.PBA,
				objTransDto.getLeSysSeq(), pviVersionNo, objTransDto.getLstActnStatus(),
				EnmSysStatus.Entered.getStatusId());

		if (!partBoughtAmmendmentRepository.existsById(pvlPbASysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Pulled_Back;

		}
		bResult = true;
		if (bResult) {
			int success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbASysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());
			long sysSeq = pvlPbASysSeq;
			if (objTransDto.getSecStatus().longValue() == EnmSysStatus.Declined.getStatusId()) {
				taskID = EnmSysTask.PULLBACK_DECLINE;
			}
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto = partBoughtAmmendmentRepository
					.findPbFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbAMsgTokenDto);

			messageService.generateMessage(pvlPbASysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(long pvlPbASysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;

		/////////////////////////////////////////

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbASysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

//		pbBusVldtion.vldDeclinePartBought(objModel,objTransDto);
		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Declined.getStatusId(), EnumDealType.PBA.getDealTypeSysSeq()).getIsDual();

		if (isDual.equals(1)) {
			if (tableID != EnmSysTable.NONE) {
				if (objTransDto.getSecStatus() == EnmSysStatus.First_Decline.getStatusId())
					enmNextStatus = EnmSysStatus.Declined;
				else
					// enmNextStatus = EnmSysStatus.Declined;
					enmNextStatus = EnmSysStatus.First_Decline;
			}
		}

//		
		boolean retModel = dealActionPartBoughtAmend.doDealAction(pvlPbASysSeq, EnumDealType.PBA,
				objTransDto.getLeSysSeq(), pviVersionNo, objTransDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		if (!partBoughtAmmendmentRepository.existsById(pvlPbASysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		bResult = true;
		if (bResult) {
			int success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbASysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Decline ? objTransDto.getLstActnStatus()
							: EnmSysStatus.Entered.getStatusId()
			// objModel.getLongData().get("lstActnStatus")
			);
			long sysSeq = pvlPbASysSeq;

			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto = partBoughtAmmendmentRepository
					.findPbFieldsForGenerateMsg(objTransDto.getSysSeq());

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbAMsgTokenDto);

			messageService.generateMessage(pvlPbASysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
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
		PartBoughtAmmendmentOptimizedDetailDto pbaOptimizedDto = partBoughtAmmendmentRepository
				.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(pvlTrxSysSeq);
		if (pbaOptimizedDto.getIsResrvLmt() == 1) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			partBoughtAmmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			return objModel;
		}

		dealActionPartBoughtAmend.doDealAction(pvlTrxSysSeq, pveDealType, pbaOptimizedDto.getLeSysSeq(), pviVersionNo,
				pbaOptimizedDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Submitted;
		}

		bResult = true;
		if (bResult) {
			if (pbaOptimizedDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| pbaOptimizedDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				partBoughtAmmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), pbaOptimizedDto.getLstActnStatus());
			} else {
				partBoughtAmmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}

			createTransAmendLog(pvlTrxSysSeq, "Participation Bought Amendment", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			PartBoughtAmmendmentMsgTokenDto pbAMsgTokenDto = partBoughtAmmendmentRepository
					.findPbFieldsForGenerateMsg(pvlTrxSysSeq);

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbAMsgTokenDto);

			messageService.generateMessage(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);

			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransAmendLog(long sysSeq, String trxType, EnmSysTask taskID, EnmSysStatus statusID) {

		Long parentRecordID = null;

		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.TA);

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rebound(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		partBoughtAmmendmentBusinessValidations.vldReboundPartBought(objModel);

		dealActionPartBoughtAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(),
				objTransDto.getVersionNo(), objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());

		if (!partBoughtAmmendmentRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded;
		}

		bResult = true;
		if (bResult) {

			partBoughtAmmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

			createTransAmendLog(pvlTrxSysSeq, "Participation Bought Amendment", taskID, enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
//					.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(pvlTrxSysSeq,
//					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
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

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		//////////////// LimitCheckWorkflow Call/////////////////

		// transBusVldtion.vldReserveTrans(objModel, objTransDto);

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransDto, enmNextStatus);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PBA,
					objModel.getLongData().get("lstActnStatus"), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(objModel.getLongData().get("sysSeq"), null,
						false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsPartBoughtAmend.overrideViolations(objModel.getOverrideInfoDto(),
					EnumDealType.PBA.getDealTypeSysSeq(), null, null, null);
			createTransAmendLog(objModel.getLongData().get("sysSeq"), "Transaction Amendment",
					EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus);

		}

		System.out.print("Inside Transaction Service - Update");
		dealActionPartBoughtAmend.doDealAction(objModel.getLongData().get("sysSeq"), EnumDealType.PBA,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"), EnmSysStatus.Reserve_Limit.getStatusId());
		System.out.println("after submit");

		System.out.print("Inside Transaction Service - Update");

		if (!partBoughtAmmendmentRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("transaction.TransNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
		}
		bResult = true;
		if (bResult) {
			partBoughtAmmendmentRepository.updateAllStatuses(objModel.getLongData().get("sysSeq"),
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			partBoughtAmmendmentRepository.updateIsReserveLimit(objModel.getLongData().get("sysSeq"), 1);
			long sysSeq = objModel.getLongData().get("sysSeq");
			createTransAmendLog(sysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionMsgTokenDto = transRepository
//					.findTrxFieldsForGenerateMsg(objModel.getLongData().get("sysSeq"));
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(objModel.getLongData().get("sysSeq"),
//					(int) EnumDealType.T.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(long pvlPbAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.REBOUNDED_RESERVE;// TODO: Add task rebound and reserve in sysTask And DB
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		PartBoughtAmmendmentOptimizedDetailDto objPbAmendDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbAmendSysSeq);
		if (objPbAmendDto == null || objPbAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		// pbBusVldtion.vldReboundPartBought(objModel);

		//////////////// LimitCheckWorkflow Call/////////////////

//		PartBoughtOptimizedDetailDto partBoughtModel = partBoughtRepository.getPartBoughtOptimizedDetail(objModel.getLongData().get("sysSeq"));
		if (objPbAmendDto.getIsResrvLmt() == 1) {
			return null;
		}
//		if (objModel.getOverrideInfoDto() == null) {
//			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
//
//			fillViolationDealInfoDto(violationDealInfoDto, objPbAmendDto);
//
//			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PBA,
//					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
//					violationDealInfoDto);
//			if (isViolation) {
//				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlPbAmendSysSeq, null, false);
//				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
//				return objModel;
//			}
//		} else {
//			violationsPartBought.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.PBA.getDealTypeSysSeq(), null, null, null);
//			transLogger.add(objModel.getLongData().get("sysSeq"), tableID, EnmSysTask.OVERRIDE_VIOLATIONS,
//					enmNextStatus, null, ConstDealType.PB);
//		}
		////////////////////////////////////////////////////////

		boolean retModel = dealActionPartBoughtAmend.reboundWithReserve(pvlPbAmendSysSeq, EnumDealType.PBA,
				objPbAmendDto.getLeSysSeq(), pviVersionNo, objPbAmendDto.getLstActnStatus(),
				EnmSysStatus.Reserve_Limit.getStatusId());

		if (!partBoughtAmmendmentRepository.existsById(pvlPbAmendSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		}
		bResult = true;
		if (bResult) {

			int success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbAmendSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					EnmSysStatus.Reserve_Limit.getStatusId());
			long sysSeq = pvlPbAmendSysSeq;
			partBoughtAmmendmentRepository.updateIsReserveLimit(pvlPbAmendSysSeq, 1);
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository
//					.findPbFieldsForGenerateMsg(pvlPbAmendSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			messageService.generateMessage(pvlPbAmendSysSeq,
//					(int) EnumDealType.PBA.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(long pvlPbAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.RESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		PartBoughtAmmendmentOptimizedDetailDto objPbAmendDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbAmendSysSeq);
		if (objPbAmendDto == null || objPbAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionPartBoughtAmend.doDealAction(pvlPbAmendSysSeq, pveDealType, objPbAmendDto.getLeSysSeq(), pviVersionNo,
				objPbAmendDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {
			partBoughtAmmendmentRepository.updateAllStatuses(pvlPbAmendSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Submitted.getStatusId());

			partBoughtAmmendmentRepository.updateIsReserveLimit(pvlPbAmendSysSeq, 0);

			createTransAmendLog(pvlPbAmendSysSeq, "Transaction Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionMsgTokenDto = partBoughtAmmendmentRepository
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

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unReserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;

		EnmSysTask taskID = EnmSysTask.UNRESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		PartBoughtAmmendmentOptimizedDetailDto objTransDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionPartBoughtAmend.doDealAction(pvlTrxSysSeq, pveDealType, objTransDto.getLeSysSeq(), pviVersionNo,
				objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {
			partBoughtAmmendmentRepository.updateAllStatuses(pvlTrxSysSeq, (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Submitted.getStatusId());

			partBoughtAmmendmentRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);

//			removeViolations(pvlTrxSysSeq);
			createTransAmendLog(pvlTrxSysSeq, "Participation Bought Amendment", taskID, enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

//			TransactionMsgTokenDto transactionMsgTokenDto = transRepository.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
//			messageService.generateMessage(pvlTrxSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(long pvlPbAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.APPROVE;

		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;
		PartBoughtAmmendmentOptimizedDetailDto objPbAmendDto = partBoughtAmmendmentRepository
				.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(pvlPbAmendSysSeq);
		// System.out.println("LastAction Status From FE:" +
		// objModel.getLongData().get("lstActnStatus"));
		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Approved.getStatusId(), EnumDealType.PBA.getDealTypeSysSeq()).getIsDual();

		if (isDual.equals(1)) {

			if (tableID != EnmSysTable.NONE)
				if (objPbAmendDto.getSecStatus() == (int) EnmSysStatus.First_Approve.getStatusId())
					enmNextStatus = EnmSysStatus.Approved;
				else
					enmNextStatus = EnmSysStatus.First_Approve;
		}

		PartBoughtAmmendmentOptimizedDetailDto pbAmendModel = objPbAmendDto;

//		pbBusVldtion.vldApprovePartBought(objModel,partBoughtModel);
//
//		//////////////// LimitCheckWorkflow Call/////////////////
//
//		if (tableID != EnmSysTable.NONE) {
//
//			if (objModel.getOverrideInfoDto() == null) {
//				ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
//				fillViolationDealInfoDto(violationDealInfoDto, pbAmendModel);
//
//				boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PBA,
//						objPbAmendDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
//				if (isViolation) {
//					LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlPbAmendSysSeq, null,
//							enmNextStatus == EnmSysStatus.Approved);
//					objModel.setLimitCheckWindowDto(limitCheckWindowDto);
//					
//					
//
//					return objModel;
//				}
//			} else {
//				violationsPartBought.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.PBA.getDealTypeSysSeq(), null, null, null);
//				transLogger.add(pvlPbAmendSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS,
//						enmNextStatus, null, ConstDealType.PBA);
//
//
		boolean retModel = dealActionPartBoughtAmend.doDealAction(pvlPbAmendSysSeq, EnumDealType.PBA,
				objPbAmendDto.getLeSysSeq(), objPbAmendDto.getVersionNo(), objPbAmendDto.getLstActnStatus(),
				enmNextStatus.getStatusId());

////			Credit Detach Start - WF
//			if (partBoughtModel.getIsBidDeal().equals(Integer.valueOf(0))
//					&& !(partBoughtModel.getBidTrxSysSeq() == null)
//					&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
//					&& (partBoughtModel.getIsDetached().equals(Integer.valueOf(0))
//							|| partBoughtModel.getIsDetached().equals(null))) {
//				bidDetachWf(pvlTrxSysSeq, objTransDto.getBidTrxSysSeq(),
//						partBoughtModel.getBalAmount(), partBoughtModel.getBalAmountCv());
//			}
//
//			if (!partBoughtRepository.existsById(pvlTrxSysSeq))
//				throw new CorrCustomException("partBought.partBoughtNotFound", null);
//
//		}
		bResult = true;

		if (bResult) {
			// System.out.println("Call Update Status for LAST ACTIOn Status: nextStaus =" +
			// (int) enmNextStatus.getStatusId() + " Last Action =" +
			// objModel.getLongData().get("lstActnStatus"));
			int success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbAmendSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Approve ? objPbAmendDto.getLstActnStatus()
							: enmNextStatus.getStatusId());
			long sysSeq = pvlPbAmendSysSeq;

			if (enmNextStatus.getStatusId() == EnmSysStatus.First_Approve.getStatusId()) {
				taskID = EnmSysTask.FIRST_APPROVE;
			} else {
				taskID = EnmSysTask.APPROVE;
			}

//			System.out.println("==========Start Message Generaion==========");
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository
//					.findPbFieldsForGenerateMsg(pvlPbAmendSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			messageService.generateMessage(pvlPbAmendSysSeq,
//					(int) EnumDealType.PBA.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			createTransAmendLog(pvlPbAmendSysSeq, "Participation Bought Amendment", taskID, enmNextStatus);

			return objModel;
		} else {
			return null;
		}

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
	public DAAdealRequestModel book(long pvlPbAmendSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;

		PartBoughtAmmendmentOptimizedDetailDto objPbAmendDto = partBoughtAmmendmentRepository.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(pvlPbAmendSysSeq);

		if (objPbAmendDto == null || objPbAmendDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}
		
		//partBoughtAmmendmentBusinessValidations.vldBookPbAmend(pvlPbAmendSysSeq);

		
		PartBoughtOptimizedDetailDto objPbDto = partBoughtRepository.getPartBoughtOptimizedDetail(objPbAmendDto.getParentPbSysSeq());
		
		
		System.out.println("Unblock PBA");
		dealActionPartBoughtAmend.doDealAction(pvlPbAmendSysSeq, pveDealType,
				objPbAmendDto.getLeSysSeq(), pviVersionNo,
				objPbAmendDto.getLstActnStatus(), EnmSysStatus.UnBlockWF.getStatusId());
		
		System.out.println("Unblock PB");
		dealActionPartBought.doDealAction(objPbAmendDto.getParentPbSysSeq(), EnumDealType.PB,
				objPbDto.getLeSysSeq(), pviVersionNo,
				objPbDto.getLstActnStatus(), EnmSysStatus.UnBlockWF.getStatusId());

		System.out.println("Move Backup");
		moveInPbBackup(pvlPbAmendSysSeq,objPbAmendDto.getParentPbSysSeq());
		
		System.out.println("Merge TA");
		this.mergePbAmdWithPb(pvlPbAmendSysSeq, objPbAmendDto.getParentPbSysSeq());
		
		dealActionPartBought.doDealAction(objPbAmendDto.getParentPbSysSeq(), EnumDealType.PB,
				objPbDto.getLeSysSeq(), pviVersionNo,
				objPbDto.getLstActnStatus(), EnmSysStatus.BlockWF.getStatusId());
	

//		boolean retModel = dealActionPartBoughtAmend.doDealAction(pvlPbAmendSysSeq, EnumDealType.PBA, objPbAmendDto.getLeSysSeq(),
//				pviVersionNo, objPbAmendDto.getLstActnStatus(), EnmSysStatus.Booked.getStatusId());

//		if (!partBoughtAmmendmentRepository.existsById(pvlTrxSysSeq))
//			throw new CorrCustomException("partBought.partBoughtNotFound", null);
		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Booked;
		}

		bResult = true;
		if (bResult) {
			int success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbAmendSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			long sysSeq = pvlPbAmendSysSeq;
			createTransLog(sysSeq, "Participation Bought Amendment", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel transModel2 =
			// getDetail2(objModel.getLongData().get("sysSeq"));
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PBA.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

//			SysParamsModel sysParam = sysParamsService.getDetail(1);

//			if (sysParam.getIsAllowAutoBookDist() != null && sysParam.getIsAllowAutoBookDist().equals(1)) {
//				this.bookActionOnChilds(pvlTrxSysSeq, EnumDealType.PB, pviVersionNo, objModel);
//			}

			return objModel;
		} else {
			return null;
		}

	}

	
	
	
	

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(long pvlPbSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		// No TSK ID FOR ROLL BACK
		taskID = EnmSysTask.ROLLBACK;

		PartBoughtAmmendmentOptimizedDetailDto objPartBoughtDto = partBoughtAmmendmentRepository
				.getPartBoughtAmmendmentOptimizedDetail(pvlPbSysSeq);

		if (objPartBoughtDto == null || objPartBoughtDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		Long enmNextStatus = objPartBoughtDto.getLstActnStatus();
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();

		Long[] values = commonRollBack.rollBackWork(pvlPbSysSeq, objPartBoughtDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];

		boolean retModel = false;
		if (callWF == 1) {
//			System.out.println("Sec status " + objModel.getLongData().get("secStatus"));
			if (objPartBoughtDto.getSecStatus().equals(Long.valueOf(EnmSysStatus.Declined.getStatusId()))) {
//				System.out.println("inside decline if ");

				if (rollbackto == EnmSysStatus.Resubmitted.getStatusId()
						|| rollbackto == EnmSysStatus.Submitted.getStatusId()
						|| rollbackto == EnmSysStatus.First_Decline.getStatusId()) {
					// rollbackto= EnmSysStatus.Submitted.getStatusId();
					retModel = dealActionPartBoughtAmend.doDealAction(pvlPbSysSeq, EnumDealType.PBA,
							objPartBoughtDto.getLeSysSeq(), pviVersionNo, rollBackStatus,
							EnmSysStatus.Submitted.getStatusId());
					partBoughtAmmendmentRepository.updateLstActnStatus(pvlPbSysSeq,
							EnmSysStatus.Submitted.getStatusId());
				}
			} else {

				retModel = dealActionPartBoughtAmend.doDealAction(pvlPbSysSeq, EnumDealType.PBA,
						objPartBoughtDto.getLeSysSeq(), pviVersionNo, rollBackStatus,
						objPartBoughtDto.getLstActnStatus());
			}
		}
		if (!partBoughtAmmendmentRepository.existsById(pvlPbSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = objPartBoughtDto.getLstActnStatus();

		}
		bResult = true;
		if (bResult) {
			int success = -1;
			if (changeStatus == 1) {
				success = partBoughtAmmendmentRepository.updateAllStatuses(pvlPbSysSeq, (int) rollbackto.intValue(),
						rollbackto, rollbackto);
			} else {
				success = partBoughtAmmendmentRepository.updateStatus(pvlPbSysSeq, (int) rollbackto.intValue());
				success = partBoughtAmmendmentRepository.updateSecStatus(pvlPbSysSeq, rollbackto);
			}

			// removeViolations(pvlPbSysSeq, objPartBoughtDto.getSecStatus());

			long sysSeq = pvlPbSysSeq;
			createTransLog(sysSeq, "Participation Bought Amendment", EnmSysStatus.Rolled_Back);

//			removeReservations(objModel.getLongData().get("sysSeq"), objModel.getLongData().get("secStatus"));

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository
//					.findPbFieldsForGenerateMsg(pvlPbSysSeq);
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			messageService.generateMessage(pvlPbSysSeq,
//					(int) EnumDealType.PBA.getDealTypeSysSeq(), taskID.getTaskID(), enmNextStatus,
//					dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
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

		// Two separate calls. One for DAATransPartBoughtCtryRepository, and the other
		// for DAATransPartBoughtCustRepository

		// Customer exposure call
		List<DAALimitExposureDto> dtoDAAExpCust = daaTransPartBoughtAmendCustRepository.fetchDealExposures(dealSysSeq);

		// Country exposure call
		List<DAALimitExposureDto> dtoDAAExpCtry = daaTransPartBoughtAmendCtryRepository.fetchDealExposures(dealSysSeq);

		List<DAALimitExposureDto> dtoDAAExposuresAll = partBoughtAmmendmentComputations
				.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry, dtoDAAExpCust);
		return dtoDAAExposuresAll;

	}

////////////////////////////////////////////////////
/////LAC
///////////////////////////////////////////////////
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getPartBoughtAmendLAC(Long sysSeq) {

		return partBoughtAmmendmentRepository.getPartBoughtAmendLAC(sysSeq);

	}

/////////GLOBAL POSITION.
	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		return partBoughtAmmendmentRepository.getLimitGlobalPosition(sysSeq);

	}

	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto,
			PartBoughtAmmendmentOptimizedDetailDto partBoughtAmendModel, EnmSysStatus enmNextStatus) {

		violationDealInfoDto.setDealSysSeq(partBoughtAmendModel.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.PBA.getDealTypeSysSeq());
		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		violationDealInfoDto.setUserSysSeq(userObj.getId());

		violationDealInfoDto.setIsExternalApproval(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealStatus(enmNextStatus.getStatusId());
		// violationDealInfoDto.setDealStatus(partBoughtAmendModel.getStatus());
		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealContrRefNo(partBoughtAmendModel.getContrRefNo());
		violationDealInfoDto.setDealAmt(partBoughtAmendModel.getAmount());
		violationDealInfoDto.setDealAmtCV(partBoughtAmendModel.getAmountCv());
		violationDealInfoDto.setDealBalanceAmt(partBoughtAmendModel.getBalAmount());
		violationDealInfoDto.setDealBalanceAmtCV(partBoughtAmendModel.getBalAmountCv());
		violationDealInfoDto.setDealMatDate(partBoughtAmendModel.getMatDate());
		violationDealInfoDto.setDealStartDate(partBoughtAmendModel.getMatDate());
		violationDealInfoDto.setDealCcySysSeq(partBoughtAmendModel.getCcySysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PBA,
				partBoughtAmendModel.getPurchaseDate(), partBoughtAmendModel.getPurchaseMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public boolean moveInPbBackup(Long pbAmdSysSeq, Long pbSysSeq) {
		boolean bResult = true;
		partBoughtAmmendmentRepository.moveInPbBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInPbCommentBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInPbFileDocBackup(pbAmdSysSeq, pbSysSeq);
//		partBoughtAmmendmentRepository.moveInPbLogBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbCbBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbCtryBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbDtlCbBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbDtlCbOptlBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbDtlCtryBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbDtlCtryOptlBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbPfBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbDtlPfBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbExpCbBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbExpCtryBackup(pbAmdSysSeq, pbSysSeq);
		partBoughtAmmendmentRepository.moveInDaaPbExpPfBackup(pbAmdSysSeq, pbSysSeq);
		
//		mergePbAmdWithPb(PbAmdSysSeq, PbSysSeq);
		return bResult;
	}
	

	public boolean mergePbAmdWithPb(Long pbAmendSysSeq, Long pbSysSeq) {

		partBoughtAmmendmentRepository.mergePartBoughtAmdWithPartBought(pbAmendSysSeq, pbSysSeq);
//		Optional<TransactionModel> transModel = transactionRepository.findById(pbSysSeq);
		Optional<PartBoughtAmmendmentModel> pbAmdModel = partBoughtAmmendmentRepository.findById(pbAmendSysSeq);
		
		
		List<DAATransPartBoughtAmendCtryModel> lstDAAPbAmendCtryModel = daaTransPartBoughtAmendCtryRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAATransPartBoughtAmendCtryDetailModel> lstDAAPbAmendCtryDetailModel = daaTransPartBoughtAmendCtryDetailRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAATransPartBoughtAmendCtryExposureModel> lstDAAPbAmendCtryExposureModel = daaTransPartBoughtAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pbAmendSysSeq);
		
		List<DAATransPartBoughtAmendCtryDetailOptionalModel> lstDAAPbAmendCtryDetailOptionalModel = daaTransPartBoughtAmendCtryDetailOptionalRepository.findAllCtryDetailOptByDealSysSeq(pbAmendSysSeq);
		
		List<DAATransPartBoughtAmendCustModel> lstDAAPbAmendCustModel = daaTransPartBoughtAmendCustRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAATransPartBoughtAmendCustDetailModel> lstDAAPbAmendCustDetailModel = daaTransPartBoughtAmendCustDetailRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAATransPartBoughtAmendCustExposureModel> lstDAAPbAmendCustExposureModel = daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeq(pbAmendSysSeq);
		
		List<DAATransPartBoughtAmendCustDetailOptionalModel> lstDAAPbAmendCustDetailOptionalModel = daaTransPartBoughtAmendCustDetailOptionalRepository.findAllByDealSysSeq(pbAmendSysSeq);
		
		List<DAAPartBoughtAmendPfModel> lstDAAPbAmendPfModel = daaPartBoughtAmendPfRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAAPartBoughtAmendPfDetailModel> lstDAAPbAmendPfDetailModel = daaPartBoughtAmendPfDetailRepository.findAllByDealSysSeq(pbAmendSysSeq);
		List<DAAPartBoughtAmendPfExposureModel> lstDAAPbAmendPfExposureModel = daaPartBoughtAmendPfExposureRepository.findAllByDealSysSeq(pbAmendSysSeq);

		
		daaTransPartBoughtCtry.deleteAllCtryDAAByTransSysSeq(pbSysSeq);
		daaTransPartBoughtCust.deleteAllCustDAAByTransSysSeq(pbSysSeq);
		daaPartBoughtPf.deleteAllCustDAAByTransSysSeq(pbSysSeq);
		commentRepository.deleteAllCommentsBySysSeq(pbSysSeq);
		fileUploadRepository.deleteByLinkedDealSysSeq(pbSysSeq);
		

		
		
		
		

		
		
		
		
		if(!lstDAAPbAmendCustModel.isEmpty()) 
		{
			System.out.println("Inside CUST: lstDAAPbAmendCustModel");
			List<DAATransPartBoughtCustModel> daaPbCustModel = daaTransPartBoughtAmendCustMapper.DAATransPartBoughtAmendCustModelsToDAATransPartBoughtCustModels(lstDAAPbAmendCustModel);
			for(int i =0 ;i<daaPbCustModel.size();i++) {
				daaPbCustModel.get(i).setDealSysSeq(pbSysSeq);
				
				long ab = daaPbCustModel.get(i).getSysSeq();
				//DAATransPartBoughtCustModel daaCustTemp = daaPbCustModel.get(i);
				List<DAATransPartBoughtAmendCustDetailModel> tempList=	lstDAAPbAmendCustDetailModel.stream()
				.filter(t -> t.getDaaTransPartBoughtAmendCustModel().getSysSeq() == ab)
				.collect(Collectors.toList());			
				daaPbCustModel.get(i).setDaaTransPartBoughtCustDetailModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCustDetailModelsToDaaTransPartBoughtCustDetailModelTos(tempList));
				
				List<DAATransPartBoughtAmendCustExposureModel> tempListExp=	lstDAAPbAmendCustExposureModel.stream()
						.filter(t -> t.getDaaTransPartBoughtAmendCustModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
				daaPbCustModel.get(i).setDaaTransPartBoughtCustExposureModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCustExpModelsToDaaTransPartBoughtCustExpModelTos(tempListExp));

				List<DAATransPartBoughtAmendCustDetailOptionalModel> tempListopt=	lstDAAPbAmendCustDetailOptionalModel.stream()
						.filter(t -> t.getDaaTransPartBoughtAmendCustModel().getSysSeq() == ab)
						.collect(Collectors.toList());			
				daaPbCustModel.get(i).setDaaTransPartBoughtCustDetailOptionalModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCustDetailOptionalModelsToDaaTransPartBoughtCustDetailOptionalModelTos(tempListopt));

						
			}
			daaPbCustModel = daaPartBoughtCustRepository.saveAll(daaPbCustModel);
		}

		
			if(   !lstDAAPbAmendCtryModel.isEmpty()  )
			{
				System.out.println("Inside Ctry: lstDAAPbAmendCtryModel");
				List<DAATransPartBoughtCtryModel> daaPbCtryModel = daaTransPartBoughtAmendCtryMapper.DAATransPartBoughtAmendCtryModelsToDAATransCtryModels(lstDAAPbAmendCtryModel);
				for(int i =0 ;i<daaPbCtryModel.size();i++) {
					daaPbCtryModel.get(i).setDealSysSeq(pbSysSeq);
									
					long ab = daaPbCtryModel.get(i).getSysSeq();
					List<DAATransPartBoughtAmendCtryDetailModel> tempList=	lstDAAPbAmendCtryDetailModel.stream()
					.filter(t -> t.getDaaTransPartBoughtAmendCtryModel().getSysSeq() == ab)
					.collect(Collectors.toList());			
					daaPbCtryModel.get(i).setDaaTransPartBoughtCtryDetailModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCtryDetailModelsToDaaTransPartBoughtCtryDetailModelTos(tempList));
					
					List<DAATransPartBoughtAmendCtryExposureModel> tempListExp=	lstDAAPbAmendCtryExposureModel.stream()
							.filter(t -> t.getDaaTransPartBoughtAmendCtryModel().getSysSeq() == ab)
							.collect(Collectors.toList());			
					daaPbCtryModel.get(i).setDaaTransPartBoughtCtryExposureModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCtryExpModelsToDaaTransPartBoughtCtryExpModelTos(tempListExp));
	
					List<DAATransPartBoughtAmendCtryDetailOptionalModel> tempListopt=	lstDAAPbAmendCtryDetailOptionalModel.stream()
							.filter(t -> t.getDaaTransPartBoughtAmendCtryModel().getSysSeq() == ab)
							.collect(Collectors.toList());			
					daaPbCtryModel.get(i).setDaaTransPartBoughtCtryDetailOptionalModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendCtryDetailOptionalModelsToDaaTransPartBoughtCtryDetailOptionalModelTos(tempListopt));
				}
				daaPbCtryModel = daaPartBoughtCtryRepository.saveAll(daaPbCtryModel);
			}

			
			if( !lstDAAPbAmendPfModel.isEmpty()) {
				System.out.println("Inside PF: lstDAAPbAmendPfModel");
				List<DAAPartBoughtPfModel> daaPbPfModel = daaPartBoughtAmendPfMapper.DAATransPartBoughtAmendPfModelsToDAATransPartBoughtPfModels(lstDAAPbAmendPfModel);
				for(int i =0 ;i<daaPbPfModel.size();i++) {
					daaPbPfModel.get(i).setDealSysSeq(pbSysSeq);
					
					long ab = daaPbPfModel.get(i).getSysSeq();
					List<DAAPartBoughtAmendPfDetailModel> tempList=	lstDAAPbAmendPfDetailModel.stream()
					.filter(t -> t.getDaaPartBoughtAmendPfModel().getSysSeq() == ab)
					.collect(Collectors.toList());			
					daaPbPfModel.get(i).setDaaPartBoughtPfDetailModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendPfDetailModelsToDaaTransPartBoughtPfDetailModelTos(tempList));
					
					List<DAAPartBoughtAmendPfExposureModel> tempListExp=	lstDAAPbAmendPfExposureModel.stream()
							.filter(t -> t.getDaaPartBoughtAmendPfModel().getSysSeq() == ab)
							.collect(Collectors.toList());			
							daaPbPfModel.get(i).setDaaPartBoughtPfExposureModel(partBoughtAmendmentMapper.daaTransPartBoughtAmendPfExpModelsToDaaTransPartBoughtPfExpModelTos(tempListExp));
				}
				daaPbPfModel = daaPartBoughtPfRepository.saveAll(daaPbPfModel);
			}
			
			//daaPbCtryModel = daaPartBoughtCtryRepository.saveAll(daaPbCtryModel);
//			if(daaPbCustModel!=null) {
//				daaPbCustModel = daaPartBoughtCustRepository.saveAll(daaPbCustModel);
//			}
//			if(daaPbPfModel!= null) {
//				daaPbPfModel = daaPartBoughtPfRepository.saveAll(daaPbPfModel);
//			}
			
			partBoughtAmmendmentRepository.updatePartBoughtAmendIsMerged(pbAmendSysSeq);
		
		boolean bResult = true;
		System.out.println("Merge Completed");
		return bResult;
	}

	
	

	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxPbAmendSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = partBoughtAmmendmentRepository
					.getLimitCheckMaster(dealSysSeq, dealViolationSysSeq);
			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = partBoughtAmmendmentRepository
					.getLimitCheckDetail(dealSysSeq, dealViolationSysSeq);

			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

			if (returnLastComments) { // last violation comments.
				List<AppViolationsDto> appViolationsDtos = dealViolationService
						.getPartBoughtAmendAppViolations(dealSysSeq);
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

}
