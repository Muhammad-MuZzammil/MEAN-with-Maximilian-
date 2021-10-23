package com.corrtec.corrrisk.partbought;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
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
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitRepository;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.AppResrvDto;
import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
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
import com.corrtec.corrrisk.dealaction.partbought.DealActionPartBought;
import com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto;
import com.corrtec.corrrisk.distribution.DistributionService;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.daa.DAATransPartBought;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustRepository;
import com.corrtec.corrrisk.partbought.violations.ViolationsPartBought;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionLookupValChecksDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author abdul hadi
 *
 */
@Service
public class PartBoughtService {
	private MessageService messageService;
	private PartBoughtRepository partBoughtRepository;
	private PartBoughtDataValidations partBoughtDataValidations;
	private PartBoughtComputations partBoughtComputations;
	private FileUploadRepository fileRepository;
	private TransLogService transLogger;
	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null;
	private DAATransPartBought daaTransPartBought;
	private DealActionPartBought dealActionPartBought;
	private ViolationsPartBought violationsPartBought;
	private DealViolationRepository dealViolationRepository;
	private PortfolioLimitRepository portfolioLimitRepository;
	private DealViolationService dealViolationService;
	private DealAppStatusService appStatusService;
	private CommonRollBack commonRollBack;
	private DAATransPartBoughtCtryRepository daaPartBoughtCtryRepository;
	private DAATransPartBoughtCustRepository daaPartBoughtCustRepository;
	private DealDualOprRuleRepository dealDualOprRuleRepository;
	private PartBoughtBusinessValidations pbBusVldtion;
	private DealLockService dealLockService;
	private DistributionService distService;
	private ProductService productService;
	private DlDistRequestService dlDistRequestService;
	private DAATransPartBoughtCustDetailRepository daaTransPartBoughtCustDetailRepository;
	private DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository;
	private StatusModePolicyService statusModePolicyService;
	private SysParamsService sysParamsService;
	@Autowired
	private Environment env;

	@Autowired
	public PartBoughtService(PartBoughtRepository partBoughtRepository,
			PartBoughtDataValidations partBoughtDataValidations, PartBoughtComputations partBoughtComputations,
			FileUploadRepository fileRepository, DAATransPartBought daaTransPartBought, TransLogService transLogger,
			DAATransPartBoughtCtryRepository daaCtryRepo, DAATransPartBoughtCustRepository daaCustRepo,
			DealActionPartBought dealActionPartBought, ViolationsPartBought violationsPartBought,
			DealViolationRepository dealViolationRepository, DealViolationService dealViolationService,
			CommonRollBack commonRollBack, DealDualOprRuleRepository dealDualOprRuleRepository,
			DealAppStatusService appStatusService, PartBoughtBusinessValidations pbBusVldtion,
			MessageService messageService, DealLockService dealLockService,
			PortfolioLimitRepository portfolioLimitRepository, DistributionService distService,
			ProductService productService,
			DAATransPartBoughtCustDetailRepository daaTransPartBoughtCustDetailRepository,
			DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository,
			DlDistRequestService dlDistRequestService, StatusModePolicyService statusModePolicyService,
			SysParamsService sysParamsService) {
		this.partBoughtRepository = partBoughtRepository;
		this.partBoughtDataValidations = partBoughtDataValidations;
		this.partBoughtComputations = partBoughtComputations;
		this.fileRepository = fileRepository;
		this.transLogger = transLogger;
		this.daaTransPartBought = daaTransPartBought;
		this.daaPartBoughtCtryRepository = daaCtryRepo;
		this.daaPartBoughtCustRepository = daaCustRepo;
		this.dealActionPartBought = dealActionPartBought;
		this.violationsPartBought = violationsPartBought;
		this.dealViolationRepository = dealViolationRepository;
		this.dealViolationService = dealViolationService;
		this.dealDualOprRuleRepository = dealDualOprRuleRepository;
		this.appStatusService = appStatusService;
		this.commonRollBack = commonRollBack;
		this.tableID = EnmSysTable.PARTICIPATION;
		this.pbBusVldtion = pbBusVldtion;
		this.messageService = messageService;
		this.dealLockService = dealLockService;
		this.distService = distService;
		this.portfolioLimitRepository = portfolioLimitRepository;
		this.productService = productService;
		this.dlDistRequestService = dlDistRequestService;
		this.daaTransPartBoughtCustDetailRepository = daaTransPartBoughtCustDetailRepository;
		this.daaTransPartBoughtCtryDetailRepository = daaTransPartBoughtCtryDetailRepository;
		this.statusModePolicyService = statusModePolicyService;
		this.sysParamsService = sysParamsService;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtModel getDetail(long id) {
//		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<PartBoughtModel> model = partBoughtRepository.findById(id);
		model.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return model.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtModel getDetail2(long id) {
//		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<PartBoughtModel> model = partBoughtRepository.findById(id);
		model.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return model.get();
	}

	public PartBoughtModel getDetail3(long id) {
//		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		Optional<PartBoughtModel> model = partBoughtRepository.findById(id);
		model.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return model.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PartBoghtGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq, Long dealSysSeq) {

		taskID = EnmSysTask.VIEW;

		// TODO: Use the folderID param to create an Array list based on this folder
		int excessFor = -1;
		Page<PartBoghtGridDto> modelObjects = null;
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
			modelObjects = partBoughtRepository.fetchPartBoughtGridByExcessFor(getStatusByIDInt(MenuSysSeq), excessFor,
					pageable);
		} else {

			if (MenuSysSeq.equals(EnumDealType.PDPBMENUSYSSEQ.getIntDealTypeSysSeq())) {
				modelObjects = partBoughtRepository.fetchPartBoughtGridForPendingDistReq(userSysSeq, pageable);
			} else {
				modelObjects = partBoughtRepository.fetchPartBoughtGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq,
						pageable);
			}
		}
//		if (partBoughtRepository.isLockExists(dealSysSeq)) {
//			dealLockService.releaseAutoLock(dealSysSeq, userSysSeq);
//		}
		return modelObjects;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PartBoghtGridDto> getParentLookupGrid(Pageable pageable, Long userSysSeq, Long dealSysSeq,
			int isDetached) {

		taskID = EnmSysTask.VIEW;

		// TODO: Use the folderID param to create an Array list based on this folder
		Page<PartBoghtGridDto> modelObjects = partBoughtRepository.fetchPartBoughtGridByBidSysSeq(dealSysSeq,
				userSysSeq, isDetached, pageable);

		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PartBoghtGridDto> getGridLookup(Pageable pageable, Long userSysSeq, Long dealSysSeq) {

		taskID = EnmSysTask.VIEW;
		List<Integer> allowed = statusModePolicyService
				.getStatusModelPolicyList(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode());
		// TODO: Use the folderID param to create an Array list based on this folder
		Page<PartBoghtGridDto> modelObjects = partBoughtRepository
				.fetchPartBoughtGridByFolderIDForLinkedToBid(getStatusByID(101349), userSysSeq, allowed, pageable);
		System.out.println("--------------<<<<<<<<<<<<<<<<<<>>>>>>>>");
		System.out.println(getStatusByID(101349));
		System.out.println("--------------<<<<<<<<<<<<<<<<<<>>>>>>>>");

		return modelObjects;

	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		PartBoughtStatusListDto partBoughtStatusListDto = partBoughtRepository.getStatusListByMenuSysSeq(menuSysSeq);
		List<Long> convertedRankList = Stream.of(partBoughtStatusListDto.getStatusList().split(",")).map(String::trim)
				.map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	public List<Integer> getStatusByIDInt(Integer menuSysSeq) {

		PartBoughtStatusListDto partBoughtStatusListDto = partBoughtRepository.getStatusListByMenuSysSeq(menuSysSeq);
		List<Integer> convertedRankList = Stream.of(partBoughtStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Integer::parseInt).collect(Collectors.toList());
		return convertedRankList;
	}

	/**
	 * @param leSysSeq
	 * @param pageable
	 * @return
	 * @see com.corrtec.corrrisk.partbought.PartBoughtLookupDto
	 * @see com.corrtec.corrrisk.partbought.PartBoughtAmmendmentRepository.fetchPartBoughtLookupByDeal
	 */
	public Page<PartBoughtLookupDto> fillPartBoughtLookupDto(long leSysSeq, Pageable pageable) {

		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
		Page<PartBoughtLookupDto> partBoughtLookupDto = partBoughtRepository.fetchPartBoughtLookupByDeal(leSysSeq,
				listOfStatusToFilterData, pageable);
		return partBoughtLookupDto;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public PartBoughtModel add(PartBoughtModel objModel) {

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
			objModel.setLstActnStatus(EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

		if (objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null) {
			pbBusVldtion.vldCreditSave(objModel);
		}

		// TODO: Uncomment the Code for the PartBought related Computations
		bResult = partBoughtComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the PartBought Data Validations
		bResult = partBoughtDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for PartBought Business Validations
		// bResult = partBoughtBusinessValidations.PerformBusinessValidations(objModel);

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

			PartBoughtModel modelObject = partBoughtRepository.save(objModel);

			// 0 is Credit, 1 is Bid
			if (objModel.getIsBidDeal() == 0) {
				partBoughtRepository.addBidInProcess(objModel.getBidTrxSysSeq(), modelObject.getBalAmount(),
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
			int iRecords = partBoughtRepository.updateTempDataInPartBought(objModel.getSysSeq());

			// //Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = partBoughtComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.PB);

			// TransCommon transCommon = new TransCommon();

			if (modelObject != null) {
				System.out.println("DAA-TRANSPB-START");
				DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
				fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
				daaTransPartBought.createDAA(daaDealInfoDto);
				System.out.println("DAA-TRANSPB-END");
			}

			// transCommon.fillTransDealInfoMap(daaDealInfoDto,objModel);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);

			createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Entered);

			// appLogger.info("PartBought Record has been added successfully");
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getSysSeq());
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository
					.findPbFieldsForGenerateMsg(modelObject.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}
	}

	public void fillDealTokenValuesDto(DealTokenValuesDto dealTokenValuesDto, PartBoughtMsgTokenDto pbMsgTokenDto) {

		dealTokenValuesDto.setPbSysSeq(pbMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setPbAppName(pbMsgTokenDto.getAppName());
		dealTokenValuesDto.setPbBeneName(pbMsgTokenDto.getBeneName());
		dealTokenValuesDto.setPbSiteCode(pbMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setPbCcyRate(pbMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setPbCtCode(pbMsgTokenDto.getCtCode());
		dealTokenValuesDto.setPbContrRefNo(pbMsgTokenDto.getContrRefNo());
		dealTokenValuesDto.setPbCbname(pbMsgTokenDto.getCbname());
		dealTokenValuesDto.setPbCtryName(pbMsgTokenDto.getCtryName());
		dealTokenValuesDto.setPbGdsCode(pbMsgTokenDto.getGdsCode());
		dealTokenValuesDto.setPbTotalGrosMrgn(pbMsgTokenDto.getTotalGrosMrgn());
		dealTokenValuesDto.setPbExpDate(pbMsgTokenDto.getExpDate());
		dealTokenValuesDto.setPbLastShipDate(pbMsgTokenDto.getLastShipDate());
		dealTokenValuesDto.setPbMatDate(pbMsgTokenDto.getMatDate());
		dealTokenValuesDto.setPbTotalNetMrgn(pbMsgTokenDto.getTotalNetMrgn());
		dealTokenValuesDto.setPbPurchaseAmount(pbMsgTokenDto.getPurchaseAmount());
		dealTokenValuesDto.setPbBalAmount(pbMsgTokenDto.getBalAmount());
		dealTokenValuesDto.setPbProductName(pbMsgTokenDto.getProductName());
		dealTokenValuesDto.setPbPurchaseDate(pbMsgTokenDto.getPurchaseDate());
		dealTokenValuesDto.setPbSellerCbName(pbMsgTokenDto.getSellerCbName());
		dealTokenValuesDto.setPbSellerRefNo(pbMsgTokenDto.getSellerRefNo());
		dealTokenValuesDto.setPbTfsRefNo(pbMsgTokenDto.getTfsRefNo());
		dealTokenValuesDto.setPbMaxTrxAmount(pbMsgTokenDto.getMaxTrxAmount());
		dealTokenValuesDto.setPbStatus(pbMsgTokenDto.getStatus());
		dealTokenValuesDto.setPbBalAmountCv(pbMsgTokenDto.getBalAmountCv());

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public PartBoughtModel update(PartBoughtModel objModel) {
		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside PartBought Service - Update");

		if (!partBoughtRepository.existsById(objModel.getSysSeq()))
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
		bResult = partBoughtComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the PartBought Data Validations
		bResult = partBoughtDataValidations.performDataValidations(objModel);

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
			PartBoughtOptimizedDetailDto bidPartBoughtDto = partBoughtRepository
					.getPartBoughtOptimizedDetail(objModel.getBidTrxSysSeq());
			// for crd prev balance amount, for some reason im not able to get prev cred
			// amount
			PartBoughtOptimizedDetailDto credPartBoughtDto = partBoughtRepository
					.getPartBoughtOptimizedDetail(objModel.getSysSeq());

			PartBoughtModel modelObject = partBoughtRepository.save(objModel);

			if (bidPartBoughtDto != null) {

				BigDecimal updatedBidInProcessAmount = (bidPartBoughtDto.getBidInprocessAmountCv()
						.subtract(credPartBoughtDto.getBalAmountCv())).add(modelObject.getAmountCv());

				BigDecimal updatedBidInProcessAmountCv = (bidPartBoughtDto.getBidInprocessAmountCv()
						.subtract(credPartBoughtDto.getBalAmountCv())).add(modelObject.getAmountCv());

				// this query will only run in-case of credit deal
				if (objModel.getIsBidDeal() == 0) {
					int result = partBoughtRepository.updateBidInProcessAmount(modelObject.getBidTrxSysSeq(),
							updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidPartBoughtDto.getVersionNo());
				}
			}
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
			int iRecords = partBoughtRepository.updateTempDataInPartBought(objModel.getSysSeq());

			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = partBoughtComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.PB);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
//			List<PortfolioLimitModel> pfModel = portfolioLimitRepository.findAllBySysSeq(Long.valueOf("195215"));
			if (modelObject != null) {
				if (modelObject.getIsResrvLmt() == 0) {
					System.out.println("DAA-TRANSPB-MODIFY-START");
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
					daaTransPartBought.deleteDAA(daaDealInfoDto);
					daaTransPartBought.createDAA(daaDealInfoDto);
					System.out.println("DAA-TRANSPB-MODIFY-END");

					// System.out.println("LV-PB-MODIFY-STARTS");
					// ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
					// fillViolationDealInfoDto(violationDealInfoDto, modelObject);
					// violationsPartBought.checkViolations(violationDealInfoDto);
					// System.out.println("LV-PB-MODIFY-ENDS");
				}
			}

			createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Modified);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getSysSeq());
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(objModel.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public CPViewMoreDetailDto getCPViewMoreDetail(long id, long branchid) {

		CPViewMoreDetailDto pboughtCPViewMoreDetailDto = partBoughtComputations.FindBasicInfoForCounterParty(id,
				branchid);
		return pboughtCPViewMoreDetailDto;
	}

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long partBoughtId, int versionNo) {
		taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		messageService.deleteEmailMsgsForPartBought(partBoughtId); // delete partbought msgs of this sysseq from DB
																	// (Table: CORRRISKADMIN.DL_ACTION_MSG)

		if (!partBoughtRepository.existsById(partBoughtId))
			throw new CorrCustomException("partBought.PartBoughtNotFound", null);

		PartBoughtModel pbModel = getDetail2(partBoughtId);

		if (pbModel.getIsResrvLmt() == 1) {
			dealActionPartBought.delete(partBoughtId, EnumDealType.PB, pbModel.getLeSysSeq(), pbModel.getVersionNo(),
					pbModel.getLstActnStatus(), EnmSysStatus.None.getStatusId());
		}

		// Delete all (CB,CTRY and PF) daaDealActors tables in DB
		System.out.println("DAA-TRANSPB-DELETE-START");
		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
		daaDealInfoDto.setDealSysSeq(partBoughtId);
		daaTransPartBought.deleteDAA(daaDealInfoDto);

		System.out.println("DAA-TRANSPB-DELETE-END");

		partBoughtRepository.removeBidInProcess(pbModel.getBidTrxSysSeq(), pbModel.getBalAmount(),
				pbModel.getBalAmountCv());

		// Deleting Documents / Attachments
		fileRepository.deleteByLinkedDealSysSeq(partBoughtId);

		// Deleting PartBought itself
		partBoughtRepository.deleteById(partBoughtId);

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

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtDistributionDto fillPartBoughtDistributionDto(long transPBId) {
		PartBoughtDistributionDto partboughtDistributionDto = partBoughtRepository
				.fetchPartBoughtDistributionDto(transPBId);
		return partboughtDistributionDto;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PartBoughtDistributionDto fillPartBoughtDistributionAmndDto(long transPBId) {
		PartBoughtDistributionDto partboughtDistributionDto = partBoughtRepository
				.fetchPartBoughtDistributionDto(transPBId);
		return partboughtDistributionDto;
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
		transLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.PB);

	}

	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createSystemTransLog(long sysSeq, String trxType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.addSystemLog(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.PB);

	}

	private String GetCurrentUserID() {

		// For calls from postman a default currentUserID is set - sgd. This is for
		// development purpose only.
		String currentUserID = "sgd";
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
	public List<TransactionLookupValChecksDto> lookupvalidationchecks(long leSysSeq, long policyCode) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		List<TransactionLookupValChecksDto> transactionLookupDto = partBoughtRepository.lookupvalidationchecks(leSysSeq,
				policyCode);
		return transactionLookupDto;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<PartBoughtBidLookupValChecksDto> bidlookupvalidationchecks(long leSysSeq, long policyCode) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		List<PartBoughtBidLookupValChecksDto> partBoughtbidLookupDto = partBoughtRepository
				.bidlookupvalidationchecks(leSysSeq, policyCode);
		return partBoughtbidLookupDto;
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
		List<DAALimitExposureDto> dtoDAAExpCust = daaPartBoughtCustRepository.fetchDealExposures(dealSysSeq);

		// Country exposure call
		List<DAALimitExposureDto> dtoDAAExpCtry = daaPartBoughtCtryRepository.fetchDealExposures(dealSysSeq);

		List<DAALimitExposureDto> dtoDAAExposuresAll = partBoughtComputations
				.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry, dtoDAAExpCust);
		return dtoDAAExposuresAll;

	}

	private void setStatus(PartBoughtModel objModel, int statusId) {
		objModel.setStatus(statusId); // This would set the Status of the model object)
		objModel.setSecStatus((long) statusId); // TEMP Code - This would set the Status of the model object)

	}

	private void setVersionNo(PartBoughtModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	private long getSysSeq(PartBoughtModel modelObject) {
		return modelObject.getSysSeq();
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, PartBoughtModel partBoughtModel) {

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		limitEntity_PD.setEntityValue(partBoughtModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		limitEntity_CT.setEntityValue_CP(partBoughtModel.getCpCbtierSysSeq());
		limitEntity_CT.setEntityValue_CUST(partBoughtModel.getCustCbtierSysSeq());
		limitEntity_CT.setEntityValue_PCP(partBoughtModel.getPcpCbtierSysSeq());
		limitEntity_CT.setEntityValue_DCR(partBoughtModel.getDcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR(partBoughtModel.getIcrCbtierSysSeq());
		limitEntity_CT.setEntityValue_ICR2(partBoughtModel.getIcr2CbtierSysSeq());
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
		limitEntity_LG.setEntityValue(partBoughtModel.getLgdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(), limitEntity_LG);
		//
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC.setEntityValue((long) productService.getProductTypeSysSeq(partBoughtModel.getProdSysSeq()));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);

		// needs further filling.
	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, PartBoughtModel partBoughtModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {

		daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), partBoughtModel.getCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), partBoughtModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), partBoughtModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), partBoughtModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), partBoughtModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), partBoughtModel.getIcr2SysSeq());

		Stack<Long> pfSysSeqs = new Stack<Long>();
		dealPortfolioLimit.forEach(sysSeqItem -> {
			// pfSysSeqs.push(68812L);
			// pfSysSeqs.push(68836L);
			// pfSysSeqs.push(80166L);
			pfSysSeqs.push(sysSeqItem.getSysSeq());
		});

		daaDealInfoDto.setCaps(pfSysSeqs);
	}

	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, PartBoughtModel partBoughtModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {
		fillLimitEntitiesInfo(daaDealInfoDto, partBoughtModel);
		fillActorsInfo(daaDealInfoDto, partBoughtModel, dealPortfolioLimit);
		daaDealInfoDto.setDealSysSeq(partBoughtModel.getSysSeq());

		// final long dealTenor
		// =ChronoUnit.DAYS.between(CommonComputations.convertToLocalDate(transactionModel.getExpDate()),
		// CommonComputations.convertToLocalDate(transactionModel.getMatDate()));
		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PB, partBoughtModel.getPurchaseDate(),
				partBoughtModel.getPurchaseMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);
		daaDealInfoDto.setDealType(EnumDealType.PB.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(partBoughtModel.getIncdntDlIndctr());
		// daaDealInfoDto.setGuarSysSeq(null);
		// daaDealInfoDto.setIsGuarantor(false);
		daaDealInfoDto.setLegalEntitySysSeq(partBoughtModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(partBoughtModel.getCuSysSeq() == null ? 0 : partBoughtModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(partBoughtModel.getPurchaseAmount());
		daaDealInfoDto.setDealBalanceAmtCV(partBoughtModel.getPurchaseAmountCv());
		daaDealInfoDto.setMaxDealAmt(partBoughtModel.getPurchaseAmount());
		daaDealInfoDto.setMaxDealAmtCV(partBoughtModel.getPurchaseAmountCv());

		daaDealInfoDto.setCumCollateralAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumCollateralAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);

	}

	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto,
			PartBoughtOptimizedDetailDto partBoughtModel) {

		violationDealInfoDto.setDealSysSeq(partBoughtModel.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.PB.getDealTypeSysSeq());
		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		violationDealInfoDto.setUserSysSeq(userObj.getId());

		violationDealInfoDto.setIsExternalApproval(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealStatus(partBoughtModel.getStatus());
		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealContrRefNo(partBoughtModel.getContrRefNo());
		violationDealInfoDto.setDealAmt(partBoughtModel.getAmount());
		violationDealInfoDto.setDealAmtCV(partBoughtModel.getAmountCv());
		violationDealInfoDto.setDealBalanceAmt(partBoughtModel.getBalAmount());
		violationDealInfoDto.setDealBalanceAmtCV(partBoughtModel.getBalAmountCv());
		violationDealInfoDto.setDealMatDate(partBoughtModel.getMatDate());
		violationDealInfoDto.setDealStartDate(partBoughtModel.getMatDate());
		violationDealInfoDto.setDealCcySysSeq(partBoughtModel.getCcySysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PB, partBoughtModel.getPurchaseDate(),
				partBoughtModel.getPurchaseMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getTransLAC(Long sysSeq) {

		return partBoughtRepository.getPartBoughtLAC(sysSeq);

	}

	List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(Long sysSeq, Long leSysSeq) {

		return partBoughtRepository.getDealLimitCommentRestriction(sysSeq, leSysSeq);

	}

	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		return partBoughtRepository.getLimitGlobalPosition(sysSeq);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxPbSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = partBoughtRepository
					.getLimitCheckMaster(dealSysSeq, dealViolationSysSeq);
			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = partBoughtRepository
					.getLimitCheckDetail(dealSysSeq, dealViolationSysSeq);

			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

			if (returnLastComments) { // last violation comments.
				List<AppViolationsDto> appViolationsDtos = dealViolationService.getPartBoughtAppViolations(dealSysSeq);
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
	public DAAdealRequestModel submit(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		taskID = EnmSysTask.SUBMIT;
		boolean retModel = false;

		int isBidDeal = objModel.getIntData().get("isBidDeal");
		Long bidTrxSysSeq = objModel.getLongData().get("bidTrxSysSeq");
		Long trxSysSeq = pvlTrxSysSeq;
		Long leSysSeq = objModel.getLongData().get("leSysSeq");

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (tableID != EnmSysTable.NONE) {

			if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
			} else if (objTransDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				retModel = dealActionPartBought.submit(pvlTrxSysSeq, EnumDealType.PB, leSysSeq, pviVersionNo,
						EnmSysStatus.Entered.getStatusId(), enmNextStatus.getStatusId());
			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				retModel = dealActionPartBought.resubmit(pvlTrxSysSeq, EnumDealType.PB, leSysSeq, pviVersionNo,
						// EnmSysStatus.Entered.getStatusId(),
						objTransDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());
			}
		}

		bResult = true;
		if (bResult) {
			if (objTransDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objTransDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {

				partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), objTransDto.getLstActnStatus());
			} else {
				partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}
			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

//			PartBoughtModel pbModel = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);

//			if (objModel.getIntData().get("isBidDeal") == 0) {
//				partBoughtRepository.addBidDetach(objModel.getLongData().get("bidTrxSysSeq"),
//						pbMsgTokenDto.getBalAmount(), pbMsgTokenDto.getBalAmountCv());
//			}

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			/*
			 * TODO: transRepository.isDistExists(bidTrxSysSeq) replace with distribution
			 * deal count field in Trx
			 */
			if (!Objects.isNull(bidTrxSysSeq)) {
				System.out.println(">>>>> IN IF bidTrxSysSeq");
				if (partBoughtRepository.isDistExists(bidTrxSysSeq) && isBidDeal == 0) {
					// enmNextStatus = EnmSysStatus.Awaiting_Permission;
					// partBoughtRepository.updateStatus(trxSysSeq,
					// EnmSysStatus.Awaiting_Permission.getStatusIdInt());
					partBoughtRepository.updateSecStatus(trxSysSeq, EnmSysStatus.Awaiting_Permission.getStatusId());
					createTransLog(pvlTrxSysSeq, "Participation Bought", EnmSysStatus.Awaiting_Permission);
					return objModel;
				}

			}

			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for Approve a Transaction record into the repository.
	 * /* This is the main method for Approve a Transaction record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * 
	 * @param objModel The model object (containing input transaction data) to be
	 *                 approved.
	 * 
	 * @return T The newly entered model object
	 * 
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.APPROVE;

		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;
		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);
		// System.out.println("LastAction Status From FE:" +
		// objModel.getLongData().get("lstActnStatus"));
		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Approved.getStatusId(), EnumDealType.PB.getDealTypeSysSeq()).getIsDual();

		if (isDual.equals(1)) {

			if (tableID != EnmSysTable.NONE)
				if (objTransDto.getSecStatus() == (int) EnmSysStatus.First_Approve.getStatusId())
					enmNextStatus = EnmSysStatus.Approved;
				else
					enmNextStatus = EnmSysStatus.First_Approve;
		}

		PartBoughtOptimizedDetailDto partBoughtModel = objTransDto;

		pbBusVldtion.vldApprovePartBought(objModel, partBoughtModel);
		/////////////////// Resrv Selection ////////////////////
		List<ResrvSelectedDto> existingCBReservations = null;
		List<ResrvSelectedDto> existingCtryReservations = null;

		if (objModel.getResrvSelected()) {
			existingCBReservations = partBoughtRepository
					.getExistingReservatoinsCB(objModel.getLongData().get("sysSeq"));
			existingCtryReservations = partBoughtRepository
					.getExistingReservatoinsCtry(objModel.getLongData().get("sysSeq"));
		}
		objModel.setAppResrvDtos(processApplicableReservations(objModel, objModel.getLongData().get("leSysSeq")));
		if (!objModel.getResrvSelected() && !objModel.getAppResrvDtos().isEmpty()) {
			return objModel;
		}

		////////////////////////////////////////////////////////

		//////////////// LimitCheckWorkflow Call/////////////////

		if (tableID != EnmSysTable.NONE) {

			if (objModel.getOverrideInfoDto() == null) {
				ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
				fillViolationDealInfoDto(violationDealInfoDto, partBoughtModel);

				boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PB,
						objTransDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
				if (isViolation) {
					rollbackSelectedResrvs(objModel, existingCBReservations, existingCtryReservations);
					LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlTrxSysSeq, null,
							enmNextStatus == EnmSysStatus.Approved);
					objModel.setLimitCheckWindowDto(limitCheckWindowDto);

					return objModel;
				}
			} else {
				violationsPartBought.overrideViolations(objModel.getOverrideInfoDto(),
						EnumDealType.PB.getDealTypeSysSeq(), null, null, null);
				transLogger.add(pvlTrxSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus, null,
						ConstDealType.PB);
				if (objModel.getResrvSelected()) {
					updateSelectedResrv(objModel);
				}
			}
			objModel.getAppResrvDtos().clear();
			////////////////////////////////////////////////////////

			boolean retModel = dealActionPartBought.approve(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
					objTransDto.getVersionNo(), objTransDto.getLstActnStatus(), enmNextStatus.getStatusId());

//			Credit Detach Start - WF
			if (partBoughtModel.getIsBidDeal().equals(Integer.valueOf(0))
					&& !(partBoughtModel.getBidTrxSysSeq() == null)
					&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
					&& (partBoughtModel.getIsDetached().equals(Integer.valueOf(0))
							|| partBoughtModel.getIsDetached().equals(null))) {
				bidDetachWf(pvlTrxSysSeq, objTransDto.getBidTrxSysSeq(), partBoughtModel.getBalAmount(),
						partBoughtModel.getBalAmountCv());
			}

			if (!partBoughtRepository.existsById(pvlTrxSysSeq))
				throw new CorrCustomException("partBought.partBoughtNotFound", null);

		}
		bResult = true;

		if (bResult) {
			// System.out.println("Call Update Status for LAST ACTIOn Status: nextStaus =" +
			// (int) enmNextStatus.getStatusId() + " Last Action =" +
			// objModel.getLongData().get("lstActnStatus"));
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Approve ? objTransDto.getLstActnStatus()
							: enmNextStatus.getStatusId());
			long sysSeq = pvlTrxSysSeq;

			if (enmNextStatus.getStatusId() == EnmSysStatus.First_Approve.getStatusId()) {
				taskID = EnmSysTask.FIRST_APPROVE;
			} else {
				taskID = EnmSysTask.APPROVE;
			}

			System.out.println("==========Start Message Generaion==========");
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);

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
	public DAAdealRequestModel book(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		boolean retModel = dealActionPartBought.book(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.Booked.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);
		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Booked;
		}

		bResult = true;
		if (bResult) {
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel transModel2 =
			// getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			SysParamsModel sysParam = sysParamsService.getDetail(1);

			if (sysParam.getIsAllowAutoBookDist() != null && sysParam.getIsAllowAutoBookDist().equals(1)) {
				this.bookActionOnChilds(pvlTrxSysSeq, EnumDealType.PB, pviVersionNo, objModel);
			}

			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for decline a Participation bought record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Partbought data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;

		/////////////////////////////////////////

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		pbBusVldtion.vldDeclinePartBought(objModel, objTransDto);
		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualOprRuleRepository.findByStatusAndDlTypeSysSeq(
				(long) EnmSysStatus.Declined.getStatusId(), EnumDealType.PB.getDealTypeSysSeq()).getIsDual();

		if (isDual.equals(1)) {
			if (tableID != EnmSysTable.NONE) {
				if (objTransDto.getSecStatus() == EnmSysStatus.First_Decline.getStatusId())
					enmNextStatus = EnmSysStatus.Declined;
				else
					// enmNextStatus = EnmSysStatus.Declined;
					enmNextStatus = EnmSysStatus.First_Decline;
			}
		}

		boolean retModel = dealActionPartBought.decline(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		bResult = true;
		if (bResult) {
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Decline ? objTransDto.getLstActnStatus()
							: EnmSysStatus.Entered.getStatusId()
			// objModel.getLongData().get("lstActnStatus")
			);
			long sysSeq = pvlTrxSysSeq;

			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for cancel a Participation bought record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Partbought data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel cancel(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel, boolean pvbIsCallFromBatch) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.CANCEL;
		EnmSysStatus enmNextStatus = EnmSysStatus.Cancelled;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		/// Release DlDistRequest //////////////
		if (partBoughtRepository.isDlDistReqExists(pvlTrxSysSeq)) {
			this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(pvlTrxSysSeq);
		}

		pbBusVldtion.vldCancelPartBought(objModel, objTransDto);
		CancelActionOnChilds(objModel, objTransDto);

		/////////////////////////////////////////

		boolean retModel = dealActionPartBought.cancel(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.Cancelled.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Cancelled;
		}

		List<Long> statuses = new ArrayList<>();
		statuses.add(EnmSysStatus.Approved.getStatusId());
		statuses.add(EnmSysStatus.Booked.getStatusId());
		Long forRollBack = statuses.contains(objTransDto.getSecStatus()) ? objTransDto.getSecStatus()
				: enmNextStatus.getStatusId();

		bResult = true;
		if (bResult) {
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), forRollBack);
			long sysSeq = pvlTrxSysSeq;
			if (pvbIsCallFromBatch)
				createSystemTransLog(sysSeq, "Participation Bought", enmNextStatus);
			else
				createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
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
		boolean bDualAction = false;
		taskID = EnmSysTask.PULL_BACK; // TODo need to add pull back in enmtask
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		pbBusVldtion.vldPullbackPartBought(objModel, objTransDto);
		boolean retModel = dealActionPartBought.pullback(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Pulled_Back;

		}
		bResult = true;
		if (bResult) {
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());
			long sysSeq = pvlTrxSysSeq;
			if (objTransDto.getSecStatus().longValue() == EnmSysStatus.Declined.getStatusId()) {
				taskID = EnmSysTask.PULLBACK_DECLINE;
			}
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for Rebound a Participation bought record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Partbought data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rebound(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		pbBusVldtion.vldReboundPartBought(objModel);

		boolean retModel = dealActionPartBought.rebound(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.Entered.getStatusId());
		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded;
		}
		bResult = true;
		if (bResult) {
			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());
			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		// No TSK ID FOR ROLL BACK
		taskID = EnmSysTask.ROLLBACK;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		Long enmNextStatus = objTransDto.getLstActnStatus();
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();

		Long[] values = commonRollBack.rollBackWork(pvlTrxSysSeq, objTransDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];

		boolean retModel = false;
		if (callWF == 1) {
//			System.out.println("Sec status " + objModel.getLongData().get("secStatus"));
			if (objTransDto.getSecStatus().equals(Long.valueOf(EnmSysStatus.Declined.getStatusId()))) {
//				System.out.println("inside decline if ");

				if (rollbackto == EnmSysStatus.Resubmitted.getStatusId()
						|| rollbackto == EnmSysStatus.Submitted.getStatusId()
						|| rollbackto == EnmSysStatus.First_Decline.getStatusId()) {
					// rollbackto= EnmSysStatus.Submitted.getStatusId();
					retModel = dealActionPartBought.rollback(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
							pviVersionNo, rollBackStatus, EnmSysStatus.Submitted.getStatusId());
					partBoughtRepository.updateLstActnStatus(pvlTrxSysSeq, EnmSysStatus.Submitted.getStatusId());
				}
			} else {

				retModel = dealActionPartBought.rollback(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
						pviVersionNo, rollBackStatus, objTransDto.getLstActnStatus());
			}
		}
		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = objTransDto.getLstActnStatus();

		}
		bResult = true;
		if (bResult) {
			int success = -1;
			if (changeStatus == 1) {
				success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) rollbackto.intValue(), rollbackto,
						rollbackto);
			} else {
				success = partBoughtRepository.updateStatus(pvlTrxSysSeq, (int) rollbackto.intValue());
				success = partBoughtRepository.updateSecStatus(pvlTrxSysSeq, rollbackto);
			}

			removeViolations(pvlTrxSysSeq, objTransDto.getSecStatus());

			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", EnmSysStatus.Rolled_Back);

//			removeReservations(objModel.getLongData().get("sysSeq"), objModel.getLongData().get("secStatus"));

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus, dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	private void removeViolations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxPbSysSeq(dealSysSeq);
			if (dealViolationSysSeq != null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
		}
	}

	private void removeViolations(Long dealSysSeq) {
		Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxPbSysSeq(dealSysSeq);
		if (dealViolationSysSeq != null) {
			dealViolationService.deleteViolations(dealViolationSysSeq);
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unbound(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.UNBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;

		PartBoughtOptimizedDetailDto pbOptimizedDetailDto = partBoughtRepository
				.getPartBoughtOptimizedDetail(pvlTrxSysSeq);
		if (pbOptimizedDetailDto == null || pbOptimizedDetailDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}
		if (pbOptimizedDetailDto.getIsResrvLmt() == 1) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			return objModel;
		}

		boolean retModel = dealActionPartBought.unbound(pvlTrxSysSeq, EnumDealType.PB,
				pbOptimizedDetailDto.getLeSysSeq(), pviVersionNo, pbOptimizedDetailDto.getLstActnStatus(),
				EnmSysStatus.Submitted.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Submitted;
		}
		bResult = true;
		if (bResult) {
			if (pbOptimizedDetailDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| pbOptimizedDetailDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), pbOptimizedDetailDto.getLstActnStatus());
			} else {
				int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}
			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	/**
	 * This is the main method for Rebound & Reserve a Participation bought record
	 * into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Partbought data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.REBOUNDED_RESERVE;// TODO: Add task rebound and reserve in sysTask And DB
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		pbBusVldtion.vldReboundPartBought(objModel);

		//////////////// LimitCheckWorkflow Call/////////////////

//		PartBoughtOptimizedDetailDto partBoughtModel = partBoughtRepository.getPartBoughtOptimizedDetail(objModel.getLongData().get("sysSeq"));
		if (objTransDto.getIsResrvLmt() == 1) {
			return null;
		}
		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PB,
					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
					violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlTrxSysSeq, null, false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			violationsPartBought.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.PB.getDealTypeSysSeq(),
					null, null, null);
			transLogger.add(objModel.getLongData().get("sysSeq"), tableID, EnmSysTask.OVERRIDE_VIOLATIONS,
					enmNextStatus, null, ConstDealType.PB);
		}
		////////////////////////////////////////////////////////

		boolean retModel = dealActionPartBought.reboundWithReserve(pvlTrxSysSeq, EnumDealType.PB,
				objTransDto.getLeSysSeq(), pviVersionNo, objTransDto.getLstActnStatus(),
				EnmSysStatus.Reserve_Limit.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		}
		bResult = true;
		if (bResult) {

			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId());
			long sysSeq = pvlTrxSysSeq;
			partBoughtRepository.updateIsReserveLimit(pvlTrxSysSeq, 1);
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	/**
	 * This is the main method for Reserve a Participation bought record into the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Partbought data) to be
	 *                 declined.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.RESERVE;// TODO: Add task reserve in sysTask And DB
		EnmSysStatus enmNextStatus = EnmSysStatus.Reserve_Limit;

//		/////////////////// Resrv Selection ////////////////////
//		List<ResrvSelectedDto> existingCBReservations = null;
//		List<ResrvSelectedDto> existingCtryReservations = null;
//
//		if (objModel.getResrvSelected()) {
//			existingCBReservations = partBoughtRepository
//					.getExistingReservatoinsCB(objModel.getLongData().get("sysSeq"));
//			existingCtryReservations = partBoughtRepository
//					.getExistingReservatoinsCtry(objModel.getLongData().get("sysSeq"));
//		}
//		objModel.setAppResrvDtos(processApplicableReservations(objModel, objModel.getLongData().get("leSysSeq")));
//		if (!objModel.getResrvSelected() && !objModel.getAppResrvDtos().isEmpty()) {
//			return objModel;
//		}
//
//		////////////////////////////////////////////////////////

		//////////////// LimitCheckWorkflow Call/////////////////
		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (objTransDto.getIsResrvLmt() == 1) {
			return null;
		}

		pbBusVldtion.vldReservePartBought(objModel, objTransDto);

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objTransDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(EnumDealType.PB,
					objTransDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				// rollbackSelectedResrvs(objModel, existingCBReservations,
				// existingCtryReservations);
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlTrxSysSeq, null, false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);

				return objModel;
			}
		} else {
			violationsPartBought.overrideViolations(objModel.getOverrideInfoDto(), EnumDealType.PB.getDealTypeSysSeq(),
					null, null, null);
			transLogger.add(pvlTrxSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus, null,
					ConstDealType.PB);
//			if (objModel.getResrvSelected()) {
//				updateSelectedResrv(objModel);
//			}

		}
		// objModel.getAppResrvDtos().clear();
		////////////////////////////////////////////////////////

		boolean retModel = dealActionPartBought.reserve(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.Reserve_Limit.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		taskID = EnmSysTask.RESERVE;
		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;

		}
		bResult = true;
		if (bResult) {

			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			partBoughtRepository.updateIsReserveLimit(pvlTrxSysSeq, 1);
			long sysSeq = pvlTrxSysSeq;
			System.out.println("==========Start Message Generaion==========");

			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);

			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unreserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.UNRESERVE;// TODO: Add task reserve in sysTask And DB
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		boolean retModel = dealActionPartBought.unreserve(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.UnReserve_Limit;

		}
		bResult = true;
		if (bResult) {

			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), EnmSysStatus.Resubmitted.getStatusId(),
					EnmSysStatus.Submitted.getStatusId());
			partBoughtRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);

			removeViolations(pvlTrxSysSeq);

			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.UNRESERVE;// TODO: Add task reserve in sysTask And DB
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);
		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		boolean retModel = dealActionPartBought.unreserve(pvlTrxSysSeq, EnumDealType.PB, objTransDto.getLeSysSeq(),
				pviVersionNo, objTransDto.getLstActnStatus(), EnmSysStatus.UnReserve_Limit.getStatusId());

		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.UnReserve_Limit;

		}
		bResult = true;
		if (bResult) {

			int success = partBoughtRepository.updateAllStatuses(pvlTrxSysSeq,
					(int) EnmSysStatus.Resubmitted.getStatusId(), EnmSysStatus.Resubmitted.getStatusId(),
					EnmSysStatus.Submitted.getStatusId());
			partBoughtRepository.updateIsReserveLimit(pvlTrxSysSeq, 0);
			long sysSeq = pvlTrxSysSeq;
			createTransLog(sysSeq, "Participation Bought", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
			messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	/**
	 * This is Transaction Deal Permit Method from repository
	 * 
	 * @author Natesh Kumar
	 * @param ObjModel
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel dealPermitted(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.DEAL_PERMIT; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.DEAL_PERMITTED;

		PartBoughtOptimizedDetailDto objTransDto = partBoughtRepository.getPartBoughtOptimizedDetail(pvlTrxSysSeq);

		if (objTransDto == null || objTransDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (tableID != EnmSysTable.NONE) {
			// partBoughtRepository.updateStatus(objModel.getLongData().get("sysSeq"),
			// enmNextStatus.getStatusIdInt());
			partBoughtRepository.updateSecStatus(pvlTrxSysSeq, enmNextStatus.getStatusId());

		}
		if (!partBoughtRepository.existsById(pvlTrxSysSeq))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		createTransLog(objModel.getLongData().get("sysSeq"), "Participation Bought", enmNextStatus);
		System.out.println("==========Start Message Generaion==========");

		// create and fill DealTokenValuesDto

		// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
		PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

		fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
		messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
				enmNextStatus.getStatusId(), dealTokenValuesDto);
		System.out.println("==========End Message Generaion==========");
		return objModel;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel declineAndDeleteViolation(DAAdealRequestModel daaDealRequestModel,
			long dealViolationSysSeq) {
		dealViolationService.deleteViolations(dealViolationSysSeq);
		return decline(daaDealRequestModel.getLongData().get("sysSeq"), EnumDealType.T,
				daaDealRequestModel.getIntData().get("versionNo"), daaDealRequestModel);
	}

	/**
	 * This is Transaction Deal Decline Method from repository this will change
	 * status from awaiting to decline deal
	 * 
	 * @author Natesh Kumar
	 * @param ObjModel
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel dealDecline(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.DEAL_DECLINE_FOR_DIST_BID; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.DEAL_DECLINED;
		if (tableID != EnmSysTable.NONE) {
			// partBoughtRepository.updateStatus(objModel.getLongData().get("sysSeq"),
			// enmNextStatus.getStatusIdInt());
			partBoughtRepository.updateSecStatus(objModel.getLongData().get("sysSeq"), enmNextStatus.getStatusId());

		}
		if (!partBoughtRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		createTransLog(objModel.getLongData().get("sysSeq"), "Participation Bought", enmNextStatus);
		System.out.println("==========Start Message Generaion==========");

		// create and fill DealTokenValuesDto

		// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
		PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

		fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
		messageService.generateMessage(pvlTrxSysSeq, (int) EnumDealType.PB.getDealTypeSysSeq(), taskID.getTaskID(),
				enmNextStatus.getStatusId(), dealTokenValuesDto);
		System.out.println("==========End Message Generaion==========");
		return objModel;
	}

	public void blockUnBlockDeal(DAAdealRequestModel objModel, boolean isBlockDeal) {

		if (!partBoughtRepository.existsById(objModel.getLongData().get("sysSeq")))
			throw new CorrCustomException("partBought.partBoughtNotFound", null);

		boolean retModel = dealActionPartBought.blockUnBlockDeal(objModel.getLongData().get("sysSeq"), EnumDealType.PB,
				objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
				objModel.getLongData().get("lstActnStatus"),
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal(Long pvlPbAmendSysSeq, EnumDealType pveDealType, Long pvlLeSysSeq, int pviVersionNo,
			Long pvlLstActnStatus, boolean isBlockDeal) {

		dealActionPartBought.blockUnBlockDeal(pvlPbAmendSysSeq, pveDealType, pvlLeSysSeq, pviVersionNo,
				pvlLstActnStatus,
				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void bidDetachWf(Long creditSysSeq, Long bidSysSeq, BigDecimal detachAmt, BigDecimal detachAmtCV) {

		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();
		PartBoughtModel bidDealModel = getDetail(bidSysSeq);

		longData.clear();
		intData.clear();
		bigData.clear();
		bigData.put("paymentAmt", detachAmt);
		bigData.put("paymentAmtCV", detachAmtCV);
		longData.put("sysSeq", bidDealModel.getSysSeq());
		longData.put("dealTypeSysSeq", EnumDealType.PB.getDealTypeSysSeq());
		longData.put("leSysSeq", bidDealModel.getLeSysSeq());
		longData.put("lstActnStatus", bidDealModel.getLstActnStatus());
		intData.put("versionNo", bidDealModel.getVersionNo());
		intData.put("callFromPayment", 0);
		dealActionReqModel.setLongData(longData);
		dealActionReqModel.setIntData(intData);
		dealActionReqModel.setBigDecimalData(bigData);

		applyPaymentEffect(dealActionReqModel);

		partBoughtRepository.setCreditDetached(creditSysSeq);

//		Credit Detach End - WF		

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void applyPaymentEffect(DAAdealRequestModel objModel) {

		System.out.println("Unblock Deal");
		this.blockUnBlockDeal(objModel, false);
		System.out.println("Update Payment Exposures");
		// dealActionPartBought.updatePaymentExposures(objModel.getLongData().get("sysSeq"),objModel.getBigDecimalData().get("paymentAmt"),objModel.getBigDecimalData().get("paymentAmtCV"));
		System.out.println("Block Deal");
		System.out.println("Update deal Balance");
		// TODO: YAHAN paymentAmt jaiga jub change krengy to

		if (objModel.getIntData().get("callFromPayment") == 1) {
			partBoughtRepository.updateDealBalanceAndEffectsFromPayment(objModel.getLongData().get("sysSeq"),
					objModel.getIntData().get("versionNo"), objModel.getBigDecimalData().get("paymentAmt"),
					objModel.getBigDecimalData().get("paymentAmtCV"));
		} else {
			partBoughtRepository.updateBidDealBalanceAndDetachAmount(objModel.getLongData().get("sysSeq"),
					objModel.getIntData().get("versionNo"), objModel.getBigDecimalData().get("paymentAmt"),
					objModel.getBigDecimalData().get("paymentAmtCV"));
		}

		createDaaDealAndUpdateExposure(objModel.getLongData().get("sysSeq"));

		this.blockUnBlockDeal(objModel, true);

	}

	private void createDaaDealAndUpdateExposure(Long sysSeq) {
		DAADealInfoDto daaDealInfoDto = partBoughtRepository.getDaaDealInfoDtoFromPB(sysSeq);
		partBoughtComputations.blockExposureAmnt(daaDealInfoDto);

	}

	public void applyPaymentEffect(DAAdealRequestModel objModel, Long paymentsysSeq) {

		this.blockUnBlockDeal(objModel, false);

	}

	public boolean blockUnBlockAppDistEffect(Long pbSysSeq, BigDecimal distbalAmount, BigDecimal distbalAmountCv,
			boolean isBlock) {

		if (isBlock) {
			partBoughtRepository.blockAppDistEffect(pbSysSeq, distbalAmount, distbalAmountCv);
		} else {
			partBoughtRepository.unBlockAppDistEffect(pbSysSeq, distbalAmount, distbalAmountCv);
		}

		return true;

	}

	public PartBoughtBidLookupDto getPartboughtBidLookupDto(long sysSeq) {

		System.out.println(">>>In getPbBid Service");

		PartBoughtBidLookupDto partBoughtBidLookupDto = partBoughtRepository.getBidSummary(sysSeq);
		DetailScreenCountsDto dto = getDetailScreenCountsTrxPb(sysSeq);
		partBoughtBidLookupDto.setBidBalanceAmount(dto.getBalanceAmount());
		partBoughtBidLookupDto.setBidBalanceAmountCv(dto.getBalanceAmountCv());
		partBoughtBidLookupDto.setPostedPaymentAmount(dto.getPostedPaymentAmount());
		partBoughtBidLookupDto.setPostedPaymentAmountCv(dto.getPostedPaymentAmountCv());
		partBoughtBidLookupDto
				.setBidRiskReductionAmount(dto.getInProcessPaymentAmount().add(dto.getBidInProcessMatSchAmount()));
		partBoughtBidLookupDto.setBidRiskReductionAmountCv(
				dto.getInProcessPaymentAmountCv().add(dto.getBidInProcessMatSchAmountCv()));

		return partBoughtBidLookupDto;
	}

	public int updateStatusToPaid(PartBoughtModel partBoughtModel) {
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;
		int i = partBoughtRepository.updateAllStatuses(partBoughtModel.getSysSeq(), enmNextStatus.getStatusIdInt(),
				enmNextStatus.getStatusId(), partBoughtModel.getLstActnStatus());
		return i;

	}

	public PartBoughtDetailDto getPBAmountFromPartBought(Long dealSysSeq) {
		// TODO Auto-generated method stub
		return this.partBoughtRepository.getPBAmountFromPartBought(dealSysSeq);
	}

	public void updateDealDistEffectsFromPayment(Long SysSeq, int prntDealCurVersionNo, BigDecimal reduceByAmount,
			BigDecimal reduceByAmountCV) {
		partBoughtRepository.updateDealDistEffectsFromPayment(SysSeq, reduceByAmount, reduceByAmountCV);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxPb(Long dealSysSeq) {

		DetailScreenCountsDto detailScreenCounts = partBoughtRepository.getDetailScreenCountsTrxPb(dealSysSeq);
		return detailScreenCounts;

	}

	// Set DTO Value islock = 1 otherwise 0
	public int getIsLockExists(long sysSeq) {
		if (partBoughtRepository.isLockExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<AppResrvDtoInterface> getApplicableReservations(long dealSysSeq, long leSysSeq) {

		return partBoughtRepository.getApplicableReservations(dealSysSeq, leSysSeq);
	}

	private List<AppResrvDto> processApplicableReservations(DAAdealRequestModel objModel, Long leSysSeq) {
		List<AppResrvDto> appResrvDtos = new ArrayList<>();
		if (!objModel.getResrvSelected() && objModel.getOverrideInfoDto() == null) {
			List<AppResrvDtoInterface> appResrvDtosInterface = partBoughtRepository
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

	public int getIsDlDistRequestExists(long sysSeq) {
		if (partBoughtRepository.isDlDistReqExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	private void updateSelectedResrv(DAAdealRequestModel objModel) {
		for (AppResrvDto resrv : objModel.getAppResrvDtos()) {
			if (resrv.getActorTypeSysSeq() == EnumActorType.CP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.CUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.PCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GPCP.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCUST.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GCP.getActorTypeSysSeq()) {

				partBoughtRepository.updateReservationsCB(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			} else if (resrv.getActorTypeSysSeq() == EnumActorType.DCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.ICR2.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GDCR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR.getActorTypeSysSeq()
					|| resrv.getActorTypeSysSeq() == EnumActorType.GICR2.getActorTypeSysSeq()) {

				partBoughtRepository.updateReservationsCtry(resrv.getDaadSysSeq(),
						(resrv.getSelected() == GlobalConstants.BYTE_TRUE) ? resrv.getReservationSysSeq() : null);

			}

		}
	}

	private void rollbackSelectedResrvs(DAAdealRequestModel objModel, List<ResrvSelectedDto> existingCBReservations,
			List<ResrvSelectedDto> existingCtryReservations) {
		if (objModel.getResrvSelected()) {
			for (ResrvSelectedDto resrv : existingCBReservations) {
				partBoughtRepository.updateReservationsCB(resrv.getDaadSysSeq(), resrv.getResrvSelectedSysSeq());
			}
			for (ResrvSelectedDto resrv : existingCtryReservations) {
				partBoughtRepository.updateReservationsCtry(resrv.getDaadSysSeq(), resrv.getResrvSelectedSysSeq());
			}
		}
	}

	private void removeReservations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			daaTransPartBoughtCustDetailRepository.removeReservations(dealSysSeq);
			daaTransPartBoughtCtryDetailRepository.removeReservations(dealSysSeq);
		}
	}

	public void CancelActionOnChilds(DAAdealRequestModel objModel, TransactionOptimizedDetailDto TransOptmDetailDto) {

		if (TransOptmDetailDto.getIsBidDeal() != null && TransOptmDetailDto.getIsBidDeal().equals(1)) {
			List<DistributionOptimizedDetailDto> appDistLst = distService
					.getDistOptimizedDetailByTrxPbSysSeqAndStatusList(objModel.getLongData().get("sysSeq"),
							statusModePolicyService.getStatusModelPolicyList(
									EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode()));
			System.out.println("Cancel all child trans");

			distService.CancellAll(appDistLst);

		}

	}

	public void BookActionOnChilds(DAAdealRequestModel objModel, TransactionOptimizedDetailDto TransOptmDetailDto) {

		if (TransOptmDetailDto.getIsBidDeal() != null && TransOptmDetailDto.getIsBidDeal().equals(1)) {
			List<DistributionOptimizedDetailDto> appDistLst = distService
					.getDistOptimizedDetailByTrxPbSysSeqAndStatusList(objModel.getLongData().get("sysSeq"),
							statusModePolicyService.getStatusModelPolicyList(
									EnumStatusModePolicy.ApprovedDeals.getStatusModePolicyCode()));

			distService.bookAllApprovedDist(appDistLst);
		}

	}

	public void paid(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo, DAAdealRequestModel objModel) {

		pbBusVldtion.vldPaidTrans(objModel);

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public int updateValidityDate(long sysSeq, ValidityOfApprovalDataDto validityOfApprovalDataDto) {

		boolean bConcurrencyCheck = partBoughtComputations.PerformConcurrenyCheckAndUpdateVersion(sysSeq,
				validityOfApprovalDataDto.getVersionNo());

		if (bConcurrencyCheck) {

			return partBoughtRepository.updateValidityOfApprovalDate(sysSeq, validityOfApprovalDataDto.getAppValDate());

		} else {
			return 0;
		}

	}

	public void CancelActionOnChilds(DAAdealRequestModel objModel,
			PartBoughtOptimizedDetailDto partBoughtOptmDetailDto) {

		if (partBoughtOptmDetailDto.getIsBidDeal() != null && partBoughtOptmDetailDto.getIsBidDeal().equals(1)) {
			List<DistributionOptimizedDetailDto> appDistLst = distService
					.getDistOptimizedDetailByTrxPbSysSeqAndStatusList(partBoughtOptmDetailDto.getSysSeq(),
							statusModePolicyService.getStatusModelPolicyList(
									EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode()));

			distService.CancellAll(appDistLst);
		}

	}

	private void bookActionOnChilds(long pvlTrxSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		List<DistributionOptimizedDetailDto> appDistLst = distService.getDistOptimizedDetailByTrxPbSysSeqAndStatusList(
				objModel.getLongData().get("sysSeq"), statusModePolicyService
						.getStatusModelPolicyList(EnumStatusModePolicy.ApprovedDeals.getStatusModePolicyCode()));
		distService.bookAllApprovedDist(appDistLst);

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public int updateValueDate(long sysSeq, Date valueDate) {

		return partBoughtRepository.updateValueDate(sysSeq, valueDate);
	}

	public PartBoughtOptimizedDetailDto getPartBoughtOptimizedDetail(Long sysSeq) {
		return partBoughtRepository.getPartBoughtOptimizedDetail(sysSeq);
	}

	public void updatePbBalanceByCcyReval(Long trxSysSeq, BigDecimal avgRate) {

		partBoughtRepository.updatePbBalanceByCcyReval(trxSysSeq, avgRate);

	}

	public List<PaymentNotificationMsgDto> getApplicableMaturitySchedulesForNotificationProcess() {

		SysParamsModel sysParam = sysParamsService.getDetail(1L);
		return partBoughtRepository
				.getApplicableMaturitySchedulesForNotificationProcess(sysParam.getDueOverDuePrPymnt().longValue());
	}

	public List<VoaNotificationMsgDto> getApplicableVoaRecordsForNotificationProcess() {

		SysParamsModel sysParam = sysParamsService.getDetail(1L);
		return partBoughtRepository.getApplicableVoaRecordsForNotificationProcess(sysParam.getSendVOAMsgAfterXDays());
	}

}
