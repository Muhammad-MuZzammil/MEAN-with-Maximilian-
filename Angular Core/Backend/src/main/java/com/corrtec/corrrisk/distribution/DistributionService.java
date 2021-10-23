/**
 * 
 */
package com.corrtec.corrrisk.distribution;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.EnumDistType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.constants.ConstSysStatus;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestRepository;
import com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleRepository;
import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.daa.common.DAAContingentAgreementLimitExposureDto;
import com.corrtec.corrrisk.dealaction.distribution.DealActionTransDistribution;
import com.corrtec.corrrisk.distribution.daa.DAATransDistribution;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustRepository;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntService;
import com.corrtec.corrrisk.distribution.violations.ViolationsDist;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtLookupDto;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionBidLookupDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.TransactionLookupValChecksDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@Service
public class DistributionService {
	private MessageService messageService;
	private DistributionRepository distRepository;
	private UWPrtcpntService uwPrtcpntService;
	private DistributionComputations distComputations;
	private TransLogService dealLogger;
	private CommonRollBack commonRollBack;
	private DealDualOprRuleRepository dealDualRuleRepository;

	private DAATransDistributionCtryRepository daaDistCtryRepository;
	private DAATransDistributionCustRepository daaDistCustRepository;

	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding collateral, guarantor etc
	private DAATransDistribution daaTransDistribution;
	private DealActionTransDistribution dealActionTransDistribution;
	private ViolationsDist violationsDist;
	private DealViolationRepository dealViolationRepository;
	private DealViolationService dealViolationService;
	private DistributionBusinessValidations DistBusVldtion;
	private TransactionRepository transRepository;
	private TransactionAmendmentRepository transactionAmendmentRepository;
	private PartBoughtAmmendmentRepository partBoughtAmmendmentRepository;
	private PartBoughtRepository pbRepository;
	private DealLockService dealLockService;
	private ProductService productService;
	private StatusModePolicyService statusModePolicyService;
	private DlDistRequestRepository dlDistRequestRepository;
	@Autowired
	private Environment env;

	@Autowired
	public DistributionService(DAATransDistribution daaTransDistribution, DistributionRepository trx_distRepository,
			DealDualOprRuleRepository dealDualRuleRepository, DistributionComputations distComputations,

			TransLogService dealLogger, DAATransDistributionCtryRepository daaCtryRepo, MessageService messageService,
			DAATransDistributionCustRepository daaCustRepo, DealActionTransDistribution dealActionTransDistribution,
			ViolationsDist violationsDist, DealViolationRepository dealViolationRepository,
			CommonRollBack commonRollBack,
			DealViolationService dealViolationService, DistributionBusinessValidations DistBusVldtion,
			PartBoughtRepository pbRepository, TransactionRepository transRepository, TransactionAmendmentRepository transactionAmendmentRepository, PartBoughtAmmendmentRepository partBoughtAmmendmentRepository , UWPrtcpntService uwPrtcpntService,DlDistRequestRepository dlDistRequestRepository,
			DealLockService dealLockService, ProductService productService,StatusModePolicyService statusModePolicyService) {
			

		this.distRepository = trx_distRepository;
		this.distComputations = distComputations;
		this.dealLogger = dealLogger;
		this.daaTransDistribution = daaTransDistribution;
		this.daaDistCtryRepository = daaCtryRepo;
		this.daaDistCustRepository = daaCustRepo;
		this.dealActionTransDistribution = dealActionTransDistribution;
		this.violationsDist = violationsDist;
		this.dealViolationRepository = dealViolationRepository;
		this.dealDualRuleRepository = dealDualRuleRepository;
		this.dealViolationService = dealViolationService;
		this.commonRollBack = commonRollBack;
		this.tableID = EnmSysTable.DISTRIBUTION;
		this.DistBusVldtion = DistBusVldtion;
		this.pbRepository = pbRepository;
		this.transRepository = transRepository;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.partBoughtAmmendmentRepository = partBoughtAmmendmentRepository;
		this.uwPrtcpntService = uwPrtcpntService;
		this.messageService = messageService;
		this.dealLockService = dealLockService;
		this.productService = productService;
		this.statusModePolicyService = statusModePolicyService;
		this.dlDistRequestRepository = dlDistRequestRepository;
		
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DistributionModel getDetail(long id) {

		taskID = EnmSysTask.VIEW;

		Optional<DistributionModel> trxModel = distRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxModel.get();
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public DistributionModel getDetail2(long id) {

		taskID = EnmSysTask.VIEW;

		Optional<DistributionModel> trxModel = distRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		return trxModel.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq, Long dealSysSeq) {

		taskID = EnmSysTask.VIEW;

		Page<DistributionGridDto> modelObjects = distRepository
				.fetchDistributionGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq, pageable);

//		if (distRepository.isLockExists(dealSysSeq)) {
//			dealLockService.releaseAutoLock(dealSysSeq, userSysSeq);
//		}
		return modelObjects;

	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		DistributionStatusListDto distributionStatusListDto = distRepository.getStatusListByMenuSysSeq(menuSysSeq);

		List<Long> convertedRankList = Stream.of(distributionStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DistributionDetailGridDto> getDistDetailGrid(Long prntSysSeq) {

		taskID = EnmSysTask.VIEW;

		List<DistributionDetailGridDto> modelObjects = distRepository
				.fetchDistributionDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getDistLAC(Long sysSeq, Long uwSysSeq) {

		return distRepository.getDistLAC(sysSeq, uwSysSeq);

	}

	List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(Long sysSeq, Long leSysSeq) {

		return distRepository.getDealLimitCommentRestriction(sysSeq, leSysSeq);

	}

	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		return distRepository.getLimitGlobalPosition(sysSeq);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = distRepository.getLimitCheckMaster(dealSysSeq,
					dealViolationSysSeq);
			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = distRepository.getLimitCheckDetail(dealSysSeq,
					dealViolationSysSeq);

			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

			if (returnLastComments) { // last violation comments.
				List<AppViolationsDto> appViolationsDtos = dealViolationService.getDistAppViolations(dealSysSeq);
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
	 * This is the main method for ADDING a Distribution record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Distribution data) to be
	 *                 added in the repository.
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DistributionModel add(DistributionModel objModel) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}
		objModel.setBidDetchAmount(BigDecimal.ZERO);
		objModel.setBidDetchAmountCv(BigDecimal.ZERO);
		objModel.setPrevBalAmount(BigDecimal.ZERO);
		objModel.setPrevBalAmountCv(BigDecimal.ZERO);
		objModel.setPostedPaymentAmount(BigDecimal.ZERO);
		objModel.setPostedPaymentAmountCv(BigDecimal.ZERO);

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		DistBusVldtion.vldAmountExcess(objModel);

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			objModel.setLstActnStatus(EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}
		bResult = true;
		UWPrtcpntModel uwmodelObject;
		if (bResult == true) {
			if(objModel.getReqstSysSeq() != null)
			{
				dlDistRequestRepository.updateDlDistRequestIsCmptd(1,objModel.getReqstSysSeq().longValue());
			}
			objModel.setLstActnStatus(10L);
			List<UWPrtcpntModel> uwPrtcpntModel = objModel.getUwPrtcpnt();
			DistributionModel modelObject = distRepository.save(objModel);
			
			// 0 is Credit, 1 is Bid
			if (objModel.getIsBidDeal() == 0) {
				distRepository.addBidInProcess(objModel.getBidTrxDistSysSeq(), modelObject.getBalAmount(),
						modelObject.getBalAmountCv());
			}

			if (uwPrtcpntModel != null) {
				for (int i = 0; i < uwPrtcpntModel.size(); i++) {
					uwPrtcpntModel.get(i).setTrxDistSysSeq(modelObject.getSysSeq());
					uwmodelObject = uwPrtcpntService.add(uwPrtcpntModel.get(i));
				}
			}
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = distComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.D);

			if (modelObject != null) {

				if (modelObject.getDistType() == EnumDistType.Contingent.getDistType()) {

					for (UWPrtcpntModel uw : uwPrtcpntModel) {
						System.out.println("DAA-TRANSDistribution-START");
						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						fillDAADealInfoDto(daaDealInfoDto, modelObject, uw); //
						daaTransDistribution.createDAA(daaDealInfoDto);
						System.out.println("DAA-TRANSDistribution-END");
					}

				} else {
					System.out.println("DAA-TRANSDistribution-START");
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, null); //
					daaTransDistribution.createDAA(daaDealInfoDto);
					System.out.println("DAA-TRANSDistribution-END");
				}

			}

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			// SMH createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Entered);
			createDistLog(sysSeq, "Distribution", EnmSysStatus.Entered);

			// appLogger.info("Transaction Record has been added successfully");

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// DistributionModel DISTModel2 = getDetail2(objModel.getSysSeq());
			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(modelObject.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(modelObject.getSysSeq(), (int) EnumDealType.D.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Entered.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}

	}

//	private Long sysSeq;
//	private String siteCode; // booking brance name
//	private BigDecimal ccyRate; // CCY
//	private String ctryName; // DCR ??
//	private String distRefNo; // Distribution RefNo
//	private BigDecimal balAmount; // Distribution Balance Amount
//	private BigDecimal grossTotalMarginAmount;// Gross total margin Amount
//	private Date matDate; // Maturity Date
//	private BigDecimal netTotalMarginAmount;// Net total margin amount
//	private BigDecimal trxBalAmount; // Transaction Balance Amount
//	private int status;
//	private BigDecimal balAmountCv;

	private void fillDealTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			DistributionMsgTokenDto distributionMsgTokenDto) {

		dealTokenValuesDto.setDistSysSeq(distributionMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setDistSiteCode(distributionMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setDistCcyRate(distributionMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setDistCtryName(distributionMsgTokenDto.getCtryName());
		dealTokenValuesDto.setDistRefNo(distributionMsgTokenDto.getDistRefNo());
		dealTokenValuesDto.setDistBalAmount(distributionMsgTokenDto.getBalAmount());
//		dealTokenValuesDto.setDistGrossTotalMarginAmount(distributionMsgTokenDto.getGrossTotalMarginAmount());
		dealTokenValuesDto.setDistMatDate(distributionMsgTokenDto.getMatDate());
//		dealTokenValuesDto.setDistNetTotalMarginAmount(distributionMsgTokenDto.getNetTotalMarginAmount());
		dealTokenValuesDto.setDistTrxBalAmount(distributionMsgTokenDto.getTrxBalAmount());
		dealTokenValuesDto.setDistStatus(distributionMsgTokenDto.getStatus());
		dealTokenValuesDto.setDistBalAmountCv(distributionMsgTokenDto.getBalAmountCv());
	}

	/**
	 * This is the main method for MODIFYING / UPDATING a Distribution record into
	 * the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Distribution data) to be
	 *                 added in the repository.
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DistributionModel update(DistributionModel objModel) {

		boolean bResult = false;
		UWPrtcpntModel uwmodelObject;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside Distribution Service - Update");

		if (!distRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("Dist.DistNotFound", null);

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
		// bResult = transComputations.PerformComputations(objModel);

		// TODO: Uncomment the code for the Transaction Data Validations
		// bResult = distDataValidations.performDataValidations(objModel);

		// TODO: Uncomment the Code for Transaction Business Validations
		// bResult = transBusinessValidations.PerformBusinessValidations(objModel);

		// TEMPORARY CODE.
		bResult = true;
		
		///Amount fields should't be null in db
	   // Done by NK on request AH
		objModel.setBidDetchAmount(BigDecimal.ZERO);
		objModel.setBidDetchAmountCv(BigDecimal.ZERO);
		objModel.setPrevBalAmount(BigDecimal.ZERO);
		objModel.setPrevBalAmountCv(BigDecimal.ZERO);
		objModel.setPostedPaymentAmount(BigDecimal.ZERO);
		objModel.setPostedPaymentAmountCv(BigDecimal.ZERO);
		
		if (bResult) {
			// System.out.print("Version " + objModel.getVersionNo() );
			// objModel.setVersionNo(objModel.getVersionNo() + 1);
			System.out.println("Version updated  " + objModel.getVersionNo());
			// For concurrency control - @VersionNo auto takes care of version increment
			// and checking for version updates.
			List<UWPrtcpntModel> uwPrtcpntModel = objModel.getUwPrtcpnt();
//			DistributionModel modelObject = distRepository.save(objModel);

			uwPrtcpntService.delete(objModel.getSysSeq());
			
			DistributionModel modelObject = distRepository.save(objModel);
			
			// BID IN PROCESS AMOUNT UPDATE HERE
			// for bidinprocess amount
			if(objModel.getBidTrxDistSysSeq() != null) {
				DistributionOptimizedDetailDto bidDistDto = distRepository
						.getDistOptimizedDetailBySysSeq(objModel.getBidTrxDistSysSeq());
				// for crd prev balance amount, for some reason im not able to get prev cred
				// amount
				DistributionOptimizedDetailDto credDistDto = distRepository.getDistOptimizedDetailBySysSeq(objModel.getSysSeq());
	
				BigDecimal updatedBidInProcessAmount = (bidDistDto.getBidInprocessAmountCv()
						.subtract(credDistDto.getBalAmountCv())).add(modelObject.getAmountCv());
	
				BigDecimal updatedBidInProcessAmountCv = (bidDistDto.getBidInprocessAmountCv()
						.subtract(credDistDto.getBalAmountCv())).add(modelObject.getAmountCv());
	
				// this query will only run in-case of credit deal
				if (objModel.getIsBidDeal() == 0) {
					int result = distRepository.updateBidInProcessAmount(modelObject.getBidTrxDistSysSeq(),
							updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidDistDto.getVersionNo());
				}
			}
			// BID IN PROCESS AMOUNT UPDATE HERE

			if (uwPrtcpntModel != null) {
				for (int i = 0; i < uwPrtcpntModel.size(); i++) {
					uwPrtcpntModel.get(i).setTrxDistSysSeq(modelObject.getSysSeq());
					uwmodelObject = uwPrtcpntService.add(uwPrtcpntModel.get(i));
				}
			}
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = distComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.D);

			// fetching the sysSeq of the newly added recordPB
			long sysSeq = this.getSysSeq(modelObject);

			if (modelObject != null) {
				if(modelObject.getIsResrvLmt() == 0) {
					if (modelObject.getDistType() == EnumDistType.Contingent.getDistType()) {
					
						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						daaDealInfoDto.setContingentDist(
								(modelObject.getDistType() == EnumDistType.Contingent.getDistType() ? true : false));
						daaDealInfoDto.setDealSysSeq(modelObject.getSysSeq());
						daaTransDistribution.deleteDAA(daaDealInfoDto);

						for (UWPrtcpntModel uw : uwPrtcpntModel) {
							System.out.println("DAA-TRANSDistributionUW-MODIFY-START");
							fillDAADealInfoDto(daaDealInfoDto, modelObject, uw);
							daaTransDistribution.createDAA(daaDealInfoDto);
							System.out.println("DAA-TRANSDistributionUW-MODIFY-END");
						}

					} else {
						System.out.println("DAA-TRANSDistribution-MODIFY-START");
						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						fillDAADealInfoDto(daaDealInfoDto, modelObject, null);
						daaTransDistribution.deleteDAA(daaDealInfoDto);
						daaTransDistribution.createDAA(daaDealInfoDto);
						System.out.println("DAA-TRANSDistribution-MODIFY-END");
					}
				}

			}

			createDistLog(sysSeq, "Distribution", EnmSysStatus.Modified);

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// DistributionModel DISTModel2 = getDetail2(objModel.getSysSeq());
			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(objModel.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.D.getDealTypeSysSeq(),
					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for submit a Distribution record into the repository.
	 * 
	 * @author Natesh Kumar
	 * @param model The model object (containing input distribution data) to be
	 *              submitted.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.distlog.DistLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel submit(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		taskID = EnmSysTask.SUBMIT;
		boolean retModel = false;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		if (tableID != EnmSysTable.NONE)
			if (objDistDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				retModel = dealActionTransDistribution.submit(pvlDistSysSeq, pveDealType,
						objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
						pviVersionNo, EnmSysStatus.Entered.getStatusId(),
						enmNextStatus.getStatusId());
			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				retModel = dealActionTransDistribution.resubmit(pvlDistSysSeq, pveDealType,
						objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),pviVersionNo,
						objDistDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());
			}

		bResult = true;

		if (bResult) {

			if (objDistDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objDistDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				distRepository.updateAllStatuses(pvlDistSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						objDistDto.getLstActnStatus());
			} else {
				distRepository.updateAllStatuses(pvlDistSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						EnmSysStatus.Submitted.getStatusId());
			}

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel declineAndDeleteViolation(DAAdealRequestModel objModel, long dealViolationSysSeq) {
		dealViolationService.deleteViolations(dealViolationSysSeq);
		
		return decline(objModel.getLongData().get("sysSeq"),EnumDealType.D,objModel.getIntData().get("versionNo"),objModel,false/*pvbIsCallFromBatch*/);
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel,boolean pvbIsCallFromBatch) {
		boolean bResult = false;
		taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		DistBusVldtion.vldDeclineDist(objDistDto);
		// This will get the dual operation Rule is enabled or not
		Integer isDual = dealDualRuleRepository
				.findByStatusAndDlTypeSysSeq((long) EnmSysStatus.Declined.getStatusId(), 5).getIsDual();

		if (isDual.equals(1)) {
			if (tableID != EnmSysTable.NONE) {
				if (objDistDto.getSecStatus() == EnmSysStatus.First_Decline.getStatusId())
					enmNextStatus = EnmSysStatus.Declined;
				else
					// enmNextStatus = EnmSysStatus.Declined;
					enmNextStatus = EnmSysStatus.First_Decline;
			}
		}

		 dealActionTransDistribution.decline(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
				pviVersionNo, objDistDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Decline ? objDistDto.getLstActnStatus()
							: EnmSysStatus.Entered.getStatusId());


			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			//createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			if(pvbIsCallFromBatch)
			{
				createDistSystemLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			}
			else
			{
			
				createDistLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			}

			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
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
	 * @author Natesh Kumar
	 * @param objModel The model object (containing input distribution data) to be
	 *                 rebound.
	 * @return T The newly entered model object
	 * @see com.corrtec.corrrisk.common.distlog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rebound(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;

		if (tableID != EnmSysTable.NONE)
			enmNextStatus = EnmSysStatus.Rebounded;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		dealActionTransDistribution.rebound(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
				pviVersionNo, objDistDto.getLstActnStatus(),EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

		
			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unbound(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.UNBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;

		if (tableID != EnmSysTable.NONE)
			enmNextStatus = EnmSysStatus.Submitted;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		if(objDistDto.getIsResrvLmt() == 1)
		{
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId());
			return objModel;
		}

		dealActionTransDistribution.unbound(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
				pviVersionNo, objDistDto.getLstActnStatus(),EnmSysStatus.Submitted.getStatusId());
		System.out.println("after submit");


		bResult = true;
		if (bResult) {
			if (objDistDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					||objDistDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				distRepository.updateAllStatuses(pvlDistSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						 objDistDto.getLstActnStatus());
			} else {

				distRepository.updateAllStatuses(pvlDistSysSeq,
						(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
						EnmSysStatus.Submitted.getStatusId());
			}

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;

		taskID = EnmSysTask.ROLLBACK;

		Long enmNextStatus = objModel.getLongData().get("lstActnStatus");
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		Long[] values = commonRollBack.rollBackWork(pvlDistSysSeq,objDistDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];

		
		if (callWF == 1) {
			if (objDistDto.getSecStatus().equals(Long.valueOf(EnmSysStatus.Declined.getStatusId()))) {

				if (rollbackto == EnmSysStatus.Resubmitted.getStatusId()
						|| rollbackto == EnmSysStatus.Submitted.getStatusId()
						|| rollbackto == EnmSysStatus.First_Decline.getStatusId()) {

					dealActionTransDistribution.rollback(pvlDistSysSeq, pveDealType,
							objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
							pviVersionNo,rollBackStatus, EnmSysStatus.Submitted.getStatusId());
					
					distRepository.updateLstActnStatus(pvlDistSysSeq,
							EnmSysStatus.Submitted.getStatusId());
				}
			} 	else {
				     dealActionTransDistribution.rollback(pvlDistSysSeq, pveDealType,
						objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
						pviVersionNo, rollBackStatus,objDistDto.getLstActnStatus());
					 }
		}


		if (objDistDto.getLstActnStatus().equals(EnmSysStatus.Approved.getStatusId())
				|| objDistDto.getLstActnStatus().equals(EnmSysStatus.Booked.getStatusId())) {
			
			blockunBlockParentAppDistEffect(objDistDto ,true);
		}

		
		if (tableID != EnmSysTable.NONE)
			enmNextStatus = objDistDto.getLstActnStatus();

		bResult = true;
		if (bResult) {


			if (changeStatus == 1) {

				distRepository.updateAllStatuses(pvlDistSysSeq,
						(int) rollbackto.intValue(), rollbackto, rollbackto);
			} else {
				distRepository.updateStatus(pvlDistSysSeq,
						(int) rollbackto.intValue());
				distRepository.updateSecStatus(pvlDistSysSeq, rollbackto);
			}
			
			removeViolations(pvlDistSysSeq, objDistDto.getSecStatus());
			
			taskID = EnmSysTask.ROLLBACK;

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", EnmSysStatus.Rolled_Back);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(), enmNextStatus,
					dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}
	
	private void removeViolations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
			if(dealViolationSysSeq!=null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
		}
	}

	private void removeViolations(Long dealSysSeq) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
			if(dealViolationSysSeq!=null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
	}


	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel pullback(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.PULL_BACK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		DistBusVldtion.vldPullbackDist(objDistDto);
		dealActionTransDistribution.pullback(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
				pviVersionNo,objDistDto.getLstActnStatus(),
				EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		taskID = EnmSysTask.APPROVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;

		System.out.println("Dist SysSeq " + pvlDistSysSeq);

		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		System.out.println("parentdealType SysSeq " + objDistDto.getPrntDealTypeSysSeq());
		System.out.println("parentdeal SysSeq " + objDistDto.getPrntDealSysSeq());
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		Integer isDual = dealDualRuleRepository
				.findByStatusAndDlTypeSysSeq((long) EnmSysStatus.Approved.getStatusId(), 5).getIsDual();
		

		if (isDual.equals(1)) {

			if (tableID != EnmSysTable.NONE)
				if (objDistDto.getSecStatus() == (int) EnmSysStatus.First_Approve.getStatusId())
					enmNextStatus = EnmSysStatus.Approved;
				else
					enmNextStatus = EnmSysStatus.First_Approve;
		}

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objDistDto);
			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					objDistDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null,
						enmNextStatus == EnmSysStatus.Approved);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			System.out.println("SHD_A: prnt dealtype "+ objDistDto.getPrntDealTypeSysSeq() + " dist against sysseq " + objDistDto.getDistAgainstDealSysSeq());
			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(),objDistDto.getDistAgainstDealSysSeq(), (long) objDistDto.getStatus());
			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus,
					null, ConstDealType.D);
		}


			dealActionTransDistribution.approve(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),
				enmNextStatus.getStatusId());

//			Credit Detach Start - WF
		if ((!(objDistDto.getIsBidDeal() == null) && objDistDto.getIsBidDeal().equals(Integer.valueOf(0)))
				&& !(objDistDto.getBidTrxDistSysSeq() == null)
				&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
				&& (objDistDto.getIsDetached() == null || objDistDto.getIsDetached().equals(Integer.valueOf(0)))) {
			
			bidDetachWf(pvlDistSysSeq, objDistDto.getBidTrxDistSysSeq(),
					objDistDto.getBalAmount(), objDistDto.getBalAmountCv());

		}
//			Credit Detach End - WF		

		if (enmNextStatus.getStatusIdInt() == EnmSysStatus.Approved.getStatusIdInt()) {
			blockunBlockParentAppDistEffect(objDistDto ,true);
		}

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Approve ? objDistDto.getLstActnStatus()
							: enmNextStatus.getStatusId());
			
			if (enmNextStatus == EnmSysStatus.First_Approve) {
				taskID = EnmSysTask.FIRST_APPROVE;
			} else {
				taskID = EnmSysTask.APPROVE;
			}

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel book(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}
		
		DistBusVldtion.vldBookDist(objDistDto);

		 dealActionTransDistribution.book(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),
				pviVersionNo,objDistDto.getLstActnStatus(),	EnmSysStatus.Booked.getStatusId());

		bResult = true;
		if (bResult) {

		 distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			createDistLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel cancel(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel,boolean pvbIsCallFromBatch) {

		boolean bResult = false;
		taskID = EnmSysTask.CANCEL;
		EnmSysStatus enmNextStatus = EnmSysStatus.Cancelled;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		DistBusVldtion.vldCancelBidDist(objDistDto);

		
		 dealActionTransDistribution.cancel(pvlDistSysSeq, pveDealType,	objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),EnmSysStatus.Cancelled.getStatusId());
		

		blockunBlockParentAppDistEffect(objDistDto ,false);

		List<Long> statuses = new ArrayList<>();
		statuses.add(EnmSysStatus.Approved.getStatusId());
		statuses.add(EnmSysStatus.Booked.getStatusId());
		Long forRollBack = statuses.contains(objDistDto.getSecStatus())	? objDistDto.getLstActnStatus()	: enmNextStatus.getStatusId();

		bResult = true;
		if (bResult) {

			 distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), forRollBack);

			 if(pvbIsCallFromBatch)
				{
					createDistSystemLog(pvlDistSysSeq, "Distribution", enmNextStatus);
				}
				else
				{
				
					createDistLog(pvlDistSysSeq, "Distribution", enmNextStatus);
				}
			
			
			
			System.out.println("==========Start Message Generaion==========");
			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel paid(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel, boolean pvbIsCallFromBatch) {
		boolean bResult = false;
		taskID = EnmSysTask.Mature_Paid;// need to replace with paid
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Paid;
		}
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		dealActionTransDistribution.paid(pvlDistSysSeq, pveDealType,	objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),enmNextStatus.getStatusId());
		
		dealActionTransDistribution.updatePaymentExposures(pvlDistSysSeq,objDistDto.getBalAmount(),objDistDto.getBalAmountCv());
		
		distRepository.updateDealBalanceAndEffectsFromMature(pvlDistSysSeq);

		blockunBlockParentAppDistEffect(objDistDto ,false);

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					objDistDto.getLstActnStatus());

			if(pvbIsCallFromBatch)
			{
				createDistSystemLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			}
			else
			{
			
				createDistLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			}
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reserve(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		DistBusVldtion.vldReserveLimit(objModel);

		boolean bResult = false;
		taskID = EnmSysTask.RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Reserve_Limit;

		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}


		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			fillViolationDealInfoDto(violationDealInfoDto, objDistDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					objDistDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {

				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null,
						false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			// call override method.
			
			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(),  objDistDto.getPrntDealSysSeq(), (long) objDistDto.getStatus());

			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus,
					null, ConstDealType.D);
		}


		dealActionTransDistribution.reserve(pvlDistSysSeq, pveDealType,
				objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),
				EnmSysStatus.Reserve_Limit.getStatusId());
		
		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,
					(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			distRepository.updateIsReserveLmt(pvlDistSysSeq, 1);
			
			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");


			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unreserve(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.UNRESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		dealActionTransDistribution.unreserve(pvlDistSysSeq, pveDealType,objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,(int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Resubmitted.getStatusId(),(int) EnmSysStatus.Submitted.getStatusId());

			distRepository.updateIsReserveLmt(pvlDistSysSeq, 0);
			
			removeViolations(pvlDistSysSeq);
			
			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.RESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		dealActionTransDistribution.unboundWithUnReserve(pvlDistSysSeq, pveDealType,objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),EnmSysStatus.UnReserve_Limit.getStatusId());


		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,(int) EnmSysStatus.Resubmitted.getStatusId(), 
					(int) EnmSysStatus.Resubmitted.getStatusId(),(int) EnmSysStatus.Submitted.getStatusId());

			distRepository.updateIsReserveLmt(pvlDistSysSeq, 0);
			
			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(),taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(Long pvlDistSysSeq,EnumDealType pveDealType,int pviVersionNo,DAAdealRequestModel objModel) {

		DistBusVldtion.vldReserveLimit(objModel);

		boolean bResult = false;
		taskID = EnmSysTask.REBOUNDED_RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;
		
		DistributionOptimizedDetailDto objDistDto = getDistOptimizedDetailBySysSeq(pvlDistSysSeq);
		
		if(objDistDto == null || objDistDto.getVersionNo() != pviVersionNo)
		{
			throw new CorrCustomException("generic.ConcurrencyException",null);
		}

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
			fillViolationDealInfoDto(violationDealInfoDto, objDistDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
					violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null,false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(),  objDistDto.getPrntDealSysSeq(), (long) objDistDto.getStatus());

			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus,
					null, ConstDealType.D);
		}

		taskID = EnmSysTask.REBOUNDED_RESERVE;
		dealActionTransDistribution.reboundWithReserve(pvlDistSysSeq, pveDealType,objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(),pviVersionNo,objDistDto.getLstActnStatus(),EnmSysStatus.Reserve_Limit.getStatusId());

		taskID = EnmSysTask.REBOUNDED_RESERVE;
		bResult = true;
		if (bResult) {

			distRepository.updateAllStatuses(pvlDistSysSeq,	(int) enmNextStatus.getStatusId(), enmNextStatus.getStatusId(),
					(int) EnmSysStatus.Reserve_Limit.getStatusId());
			
			distRepository.updateReserveDate(pvlDistSysSeq,objModel.getReserveTimeStamp());
			
			distRepository.updateIsReserveLmt(pvlDistSysSeq, 1);

			createDistLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionMsgTokenDto distributionMsgTokenDto = distRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, distributionMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq,
					(int) pveDealType.getDealTypeSysSeq(),taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal( Long pvlDistSysSeq,EnumDealType pveDealType,Long pvlPrntSysSeq,Long pvlLeSysSeq,int pviVersionNo,Long pvlLstActnStatus , boolean isBlockDeal) {

		 dealActionTransDistribution.blockUnBlockDeal(pvlDistSysSeq,pveDealType, pvlPrntSysSeq,pvlLeSysSeq,pviVersionNo,
				pvlLstActnStatus,isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
	}

	/**
	 * This is the main method for deleting a Distribution record from the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param distID   The Distribution sys sequence to be deleted
	 * @param versioNo The current (client side) version of the transaction
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long distID, int versionNo) {

		taskID = EnmSysTask.DELETE;

		messageService.deleteEmailMsgsForDistribution(distID); // delete Distribution msgs of this sysseq from DB
																// (Table: CORRRISKADMIN.DL_ACTION_MSG)

		if (!distRepository.existsById(distID))
			throw new CorrCustomException("dist.DistNotFound", null);
		
		DistributionOptimizedDetailDto distributionOptimizedDetailDto = distRepository.getDistOptimizedDetailBySysSeq(distID);
		if(distributionOptimizedDetailDto.getReqstSysSeq() != null)
		{
			dlDistRequestRepository.updateDlDistRequestIsCmptd(0,distributionOptimizedDetailDto.getReqstSysSeq().longValue());
		}
		
		if(distributionOptimizedDetailDto.getIsResrvLmt() == 1)
		{
			dealActionTransDistribution.delete(distID, EnumDealType.D, distributionOptimizedDetailDto.getLeSysSeq(),
					distributionOptimizedDetailDto.getPrntDlType() == "T" ? distributionOptimizedDetailDto.getTrxSysSeq() : distributionOptimizedDetailDto.getTrxPbSysSeq() ,
							distributionOptimizedDetailDto.getVersionNo(), distributionOptimizedDetailDto.getLstActnStatus(), EnmSysStatus.None.getStatusId());
		}
		
		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
		daaDealInfoDto.setDealSysSeq(distID);
		Integer distType = distRepository.getDistType(distID);
		daaDealInfoDto.setContingentDist((distType.equals(EnumDistType.Contingent.getDistType())));
		
		distRepository.removeBidInProcess(distributionOptimizedDetailDto.getBidTrxDistSysSeq(), distributionOptimizedDetailDto.getBalAmount(),
				distributionOptimizedDetailDto.getBalAmountCv());

		daaTransDistribution.deleteDAA(daaDealInfoDto);

		// Delete Under writer
		uwPrtcpntService.delete(distID);

		// Deleting Transaction itself
		distRepository.deleteById(distID);

		// create the audit log entry
		// TODO: Change the "T" with a generic type of logic here
		createDistLog(distID, "Distribution", EnmSysStatus.Entered);

	}


	// This was done ONLY to temporarily allow UI/FE to by pass this field during
	// save / modify
	private void setStatus(DistributionModel objModel, int statusId) {
		objModel.setStatus(statusId); // This would set the Status of the model object)
		objModel.setSecStatus((long) statusId); // TEMP Code - This would set the Status of the model object)

	}

	private void setVersionNo(DistributionModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	private long getSysSeq(DistributionModel modelObject) {
		return modelObject.getSysSeq();
	}

	/**
	 * TODO:
	 * 
	 * @param sysSeq
	 * @param trxType
	 * @param statusID
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createDistLog(long sysSeq, String DistType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		dealLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.D);

	}
	
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createDistSystemLog(long sysSeq, String DistType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		dealLogger.addSystemLog(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.D);

	}


//	private String GetCurrentUserID() {
//
//		// For calls from postman a default currentUserID is set - sgd. This is for
//		// development purpose only.
//		String currentUserID = "sgd";
//		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//		// Check to confirm, if the user principle is (actually) authenticated or not
//		if (!(auth instanceof AnonymousAuthenticationToken)) {
//			currentUserID = auth.getName();
//		}
//		return currentUserID;
//
//	}

	/**
	 * This method would return the (consolidated) deal specific exposures of a
	 * deal. It internally invokes the fetchDealExposure (named) method for every
	 * actor type from the exposure repositories. And builds up the consolidated
	 * picture of exposures for all actor types involved in a deal (CB, DCR, ICR,
	 * etc).
	 * 
	 * @param dealSysSeq     The numeric sequence number of the deal, for which
	 *                       exposure needs to be fetched.
	 * @param dealTypeSysSeq The numeric sequence number of the deal type (T/PB/D
	 *                       etc).
	 * @return A List of Dtos containing the specific (and limited) data for the
	 *         limit exposures only.
	 * @see com.corrtec.corrrisk.daa.common.DAALimitExposureDto
	 */
	
	public List<DAALimitExposureDto> fetchDealExposureConslidated(long dealSysSeq, long uwid) {	
		
		// Two separate calls. One for DAATransDistributionCtryRepository, and the other
		// for DAATransDistributionCustRepository

		List<DAALimitExposureDto> dtoDAAExpCust = null;
		List<DAALimitExposureDto> dtoDAAExpCtry = null;
		List<DAALimitExposureDto> dtoDAAExposuresAll = null;
		List<DAAContingentAgreementLimitExposureDto> dtoContingentAgreement2 = null;
		
		// For all dist types except Contingent 
		if (uwid == -1) {
			// Customer exposure call
			dtoDAAExpCust = daaDistCustRepository.fetchDealExposures(dealSysSeq);
	
			// Country exposure call
			dtoDAAExpCtry = daaDistCtryRepository.fetchDealExposures(dealSysSeq);
			
			dtoDAAExposuresAll = distComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry,
					dtoDAAExpCust);
			
		}	
		//For contingent type distributions
		else {
			
			// Customer exposure call
			dtoDAAExpCust = daaDistCustRepository.fetchDealExposuresContingent(dealSysSeq, uwid);
	
			// Country exposure call
			dtoDAAExpCtry = daaDistCtryRepository.fetchDealExposuresContingent(dealSysSeq, uwid);
			
			dtoDAAExposuresAll = distComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry,
					dtoDAAExpCust);
			
			//FETCH - Agreement level exposures
			dtoContingentAgreement2 =  distRepository.getAgreementExposureData(dealSysSeq);
			
			//This is a special case of appending Agreement exposures to the Distribution exposure output
			if (dtoContingentAgreement2 != null) {
				
				if (dtoContingentAgreement2.size() > 0) {
					
					for (DAAContingentAgreementLimitExposureDto dtoContingentAgreementSingleRecord : dtoContingentAgreement2) {
						
						DAALimitExposureDto daaLimitExposureSingleRow = new DAALimitExposureDto();
						
						//Moving values from Contingent exposure Dto TO Normal limit exposure Dto
						daaLimitExposureSingleRow.setDealDAActorCode(dtoContingentAgreementSingleRecord.getDealDAActorCode());
						daaLimitExposureSingleRow.setDealDAActorName(dtoContingentAgreementSingleRecord.getDealDAActorName());
						daaLimitExposureSingleRow.setDealDAActorTypeCode(dtoContingentAgreementSingleRecord.getDealDAActorTypeCode());
						daaLimitExposureSingleRow.setDealDAActorTypeName(dtoContingentAgreementSingleRecord.getDealDAActorTypeName());
						daaLimitExposureSingleRow.setDealDAASysSeq(dtoContingentAgreementSingleRecord.getDealDAASysSeq());
						daaLimitExposureSingleRow.setDealSysSeq(dealSysSeq);
						daaLimitExposureSingleRow.setExposureAmount(dtoContingentAgreementSingleRecord.getExposureAmount());
						daaLimitExposureSingleRow.setExposureAmount2(dtoContingentAgreementSingleRecord.getExposureAmount2());
						daaLimitExposureSingleRow.setExposureAmountCv(dtoContingentAgreementSingleRecord.getExposureAmountCv());
						daaLimitExposureSingleRow.setExposureAmountCv2(dtoContingentAgreementSingleRecord.getExposureAmountCv2());
						daaLimitExposureSingleRow.setGridHeader(dtoContingentAgreementSingleRecord.getGridHeader());
						daaLimitExposureSingleRow.setIsGrossLmt(dtoContingentAgreementSingleRecord.getIsGrossLmt());
						daaLimitExposureSingleRow.setLimitTypeCode(dtoContingentAgreementSingleRecord.getLimitTypeCode());
						daaLimitExposureSingleRow.setLimitTypeName(dtoContingentAgreementSingleRecord.getLimitTypeName());
						
						dtoDAAExposuresAll.add(daaLimitExposureSingleRow);
					}
				}
				
			}	
			
					
		}
		
		return dtoDAAExposuresAll;

	}

	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	// Muhammad Muzzammil
	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, DistributionModel distributionModel,
			UWPrtcpntModel uw) {
		fillLimitEntitiesInfo(daaDealInfoDto, distributionModel, uw);
		fillActorsInfo(daaDealInfoDto, distributionModel, uw);
		daaDealInfoDto.setDealSysSeq(distributionModel.getSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.D, distributionModel.getStDate(),
				distributionModel.getMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);
		daaDealInfoDto.setDealType(EnumDealType.D.getDealTypeSysSeq());
		daaDealInfoDto.setLegalEntitySysSeq(distributionModel.getLeSysSeq());
		daaDealInfoDto.setDealBalanceAmt(distributionModel.getDistType() != EnumDistType.Contingent.getDistType()
				? distributionModel.getBalAmount()
				: uw.getUwAmount());
		daaDealInfoDto.setDealBalanceAmtCV(distributionModel.getDistType() != EnumDistType.Contingent.getDistType()
				? distributionModel.getBalAmountCv()
				: uw.getUwAmountCv());
		daaDealInfoDto.setCumCollateralAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumCollateralAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCuSysSeq(distributionModel.getCuSysSeq() == null ? 0 : distributionModel.getCuSysSeq());

		if (distributionModel.getDistType() == EnumDistType.Contingent.getDistType()) {

			daaDealInfoDto.setUwSysSeq(uw.getUwCpSysSeq());
			bindApplicableConditionsSets(daaDealInfoDto, distributionModel, uw);
		}

	}

	private void bindApplicableConditionsSets(DAADealInfoDto daaDealInfoDto, DistributionModel distributionModel,
			UWPrtcpntModel uw) {

		Long prntDealSysSeq = null;
		Long prntDealType = null;

		switch (distributionModel.getPrntDlType().toUpperCase()) {
		case "T":
			prntDealSysSeq = distributionModel.getTrxSysSeq();
			prntDealType = EnumDealType.T.getDealTypeSysSeq();
			break;
		case "PB":
			prntDealSysSeq = distributionModel.getTrxPbSysSeq();
			prntDealType = EnumDealType.PB.getDealTypeSysSeq();
			break;
		case "TA":
			prntDealSysSeq = distributionModel.getTrxAmdSysSeq();
			prntDealType = EnumDealType.TA.getDealTypeSysSeq();
			break;
		case "PBA":
			prntDealSysSeq = distributionModel.getTrxPbAmdSysSeq();
			prntDealType = EnumDealType.PBA.getDealTypeSysSeq();
			break;

		default:
			break;
		}

		daaDealInfoDto.setAgrLimitSysSeq(distributionModel.getAgrmtSysSeq());
		daaDealInfoDto.setContingentDist(
				(distributionModel.getDistType() == EnumDistType.Contingent.getDistType() ? true : false));
		List<ContingentConditionSetModel> conditionSets = (List<ContingentConditionSetModel>) distComputations
				.AssociateContingentExtConditionSet(prntDealSysSeq, prntDealType,
						distributionModel.getAgrmtSysSeq().longValue(), uw.getUwCpSysSeq());
		if (conditionSets == null) {
			throw new CorrCustomException("distribution.contingent.notmatched",
					new String[] { distributionModel.getAgrmtSysSeq().toString(), uw.getUwCpSysSeq().toString() });
		}
		daaDealInfoDto.setUwConditionSets(conditionSets);
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, DistributionModel distributionModel,
			UWPrtcpntModel uw) {

		Long prntDealSysSeq = null;
		Long prntDealType = null;
		Long prodSysSeq = null;
		Long lgdSysSeq = null;

		switch (distributionModel.getPrntDlType().toUpperCase()) {
		case "T":
			prntDealSysSeq = distributionModel.getTrxSysSeq();
			prntDealType = EnumDealType.T.getDealTypeSysSeq();
			prodSysSeq = transRepository.getTransProduct(prntDealSysSeq);
			lgdSysSeq = transRepository.getTransLgd(prntDealSysSeq);
			break;
		case "PB":
			prntDealSysSeq = distributionModel.getTrxPbSysSeq();
			prntDealType = EnumDealType.PB.getDealTypeSysSeq();
			prodSysSeq = pbRepository.getTransProduct(prntDealSysSeq);
			lgdSysSeq = pbRepository.getPartBoughtLgd(prntDealSysSeq);
			break;
		case "TA":
			prntDealSysSeq = distributionModel.getTrxAmdSysSeq();
			prntDealType = EnumDealType.TA.getDealTypeSysSeq();
			prodSysSeq = transactionAmendmentRepository.getTransAmendProduct(prntDealSysSeq);
			lgdSysSeq = transactionAmendmentRepository.getTransAmendLgd(prntDealSysSeq);
			break;
		case "PBA":
			prntDealSysSeq = distributionModel.getTrxPbAmdSysSeq();
			prntDealType = EnumDealType.PBA.getDealTypeSysSeq();
			prodSysSeq = partBoughtAmmendmentRepository.getPartBoughtAmendProduct(prntDealSysSeq);
			lgdSysSeq = partBoughtAmmendmentRepository.getPartBoughtAmendLgd(prntDealSysSeq);
			break;

		default:
			break;
		}

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		// limitEntity_PD.setEntityValue(distributionModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		if (distributionModel.getDistType() != EnumDistType.Contingent.getDistType()) {
			limitEntity_CT.setEntityValue_CP(distributionModel.getCpCbtierSysSeq());
			limitEntity_CT.setEntityValue_CUST(distributionModel.getCustCbtierSysSeq());
			limitEntity_CT.setEntityValue_PCP(distributionModel.getPcpCbtierSysSeq());
			limitEntity_CT.setEntityValue_DCR(distributionModel.getDcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR(distributionModel.getIcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR2(distributionModel.getIcr2CbtierSysSeq());
		} else {
			limitEntity_CT.setEntityValue_CP(uw.getCpCbtierSysSeq());
			limitEntity_CT.setEntityValue_CUST(uw.getCustCbtierSysSeq());
			limitEntity_CT.setEntityValue_PCP(uw.getPcpCbtierSysSeq());
			limitEntity_CT.setEntityValue_DCR(uw.getDcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR(uw.getIcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR2(uw.getIcr2CbtierSysSeq());

			// UW
			DealEntityValueBasedOnActor limitEntity_UW = new DealEntityValueBasedOnActor();
			limitEntity_UW.setActorBased(false);
			limitEntity_UW.setEntityValue(uw.getUwCpSysSeq());
			daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.UW.getLimitEntitySysSeq(), limitEntity_UW);

		}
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
		limitEntity_LG.setEntityValue(lgdSysSeq);
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(), limitEntity_LG);
		//
		// //PC
		// DealEntityValueBasedOnActor limitEntity_PC = new
		// DealEntityValueBasedOnActor();
		// limitEntity_PC.setActorBased(false);
		// limitEntity_PC.setEntityValue((long)transactionModel.getProduct().getProductCategory());
		// daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(),
		// limitEntity_PC);

		// PC
		// System.out.println("DAA-LimitEntity-PC: " +
		// productService.getProductTypeSysSeq(transactionModel.getProdSysSeq()));
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC.setEntityValue((long) productService.getProductTypeSysSeq(prodSysSeq));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);
//

		// needs further filling.
	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, DistributionModel distributionModel, UWPrtcpntModel uw) {

		if (distributionModel.getDistType() != EnumDistType.Contingent.getDistType()) {
			daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), distributionModel.getCpSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), distributionModel.getCustSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), distributionModel.getPcpSysSeq());

			daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), distributionModel.getDcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), distributionModel.getIcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), distributionModel.getIcr2SysSeq());

		} else {

			daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), uw.getCpSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), uw.getCustSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), uw.getPcpSysSeq());

			daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), uw.getDcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), uw.getIcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), uw.getIcr2SysSeq());

			daaDealInfoDto.getActors().put(EnumActorType.UW.getActorTypeSysSeq(), uw.getUwCpSysSeq());
		}
	}

	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto,
			DistributionOptimizedDetailDto pvoDistDto ) {

		violationDealInfoDto.setDealSysSeq(pvoDistDto.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.D.getDealTypeSysSeq());

		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
		violationDealInfoDto.setUserSysSeq(userObj.getId());

		violationDealInfoDto.setIsExternalApproval(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealStatus(pvoDistDto.getStatus());
		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setDealContrRefNo(pvoDistDto.getDistRefNo());
		violationDealInfoDto.setDealAmt(pvoDistDto.getAmount());
		violationDealInfoDto.setDealAmtCV(pvoDistDto.getAmountCv());
		violationDealInfoDto.setDealBalanceAmt(pvoDistDto.getBalAmount());
		violationDealInfoDto.setDealBalanceAmtCV(pvoDistDto.getBalAmountCv());
		violationDealInfoDto.setDealMatDate(pvoDistDto.getMatDate());
		violationDealInfoDto.setDealStartDate(pvoDistDto.getMatDate());
		violationDealInfoDto.setDealCcySysSeq(pvoDistDto.getCcySysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, pvoDistDto.getStDate(),
				pvoDistDto.getMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	public boolean blockunBlockParentAppDistEffect(DistributionOptimizedDetailDto pvodistDto,boolean isBlock) {
		//DistributionModel distModel = getDetail(objModel.getLongData().get("sysSeq"));
		switch (pvodistDto.getPrntDlType()) {
		case "T":
		case "t":
//				transService.blockUnBlockAppDistEffect(distModel.getTrxSysSeq(), distModel.getBalAmount(),
//						distModel.getBalAmountCv(), isBlock);
			if (isBlock) {
				transRepository.blockAppDistEffect(pvodistDto.getTrxSysSeq(), pvodistDto.getBalAmount(),
						pvodistDto.getBalAmountCv());
			} else {
				transRepository.unBlockAppDistEffect(pvodistDto.getTrxSysSeq(), pvodistDto.getBalAmount(),
						pvodistDto.getBalAmountCv());
			}
			break;
		case "PB":
		case "pb":
		case "Pb":
		case "pB":
			// System.out.println("AHD :" + distModel.getTrxPbSysSeq() + "getBalAmount" +
			// distModel.getBalAmount()
			// + "getAmountCv " + distModel.getAmountCv() + "isBlock :" + isBlock);
//				pbService.blockUnBlockAppDistEffect(distModel.getTrxPbSysSeq(), distModel.getBalAmount(),
//						distModel.getBalAmountCv(), isBlock);
			if (isBlock) {
				pbRepository.blockAppDistEffect(pvodistDto.getTrxSysSeq(), pvodistDto.getBalAmount(),
						pvodistDto.getBalAmountCv());
			} else {
				pbRepository.unBlockAppDistEffect(pvodistDto.getTrxSysSeq(), pvodistDto.getBalAmount(),
						pvodistDto.getBalAmountCv());
			}
			break;
		}
		return true;

	}

	public void bidDetachWf(Long creditSysSeq, Long bidSysSeq, BigDecimal detachAmt, BigDecimal detachAmtCV) {

		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();

		DistributionOptimizedDetailDto bidDealOptzDto = getDistOptimizedDetailBySysSeq(bidSysSeq);

		applyPaymentEffect(bidDealOptzDto.getSysSeq(),EnumDealType.D,bidDealOptzDto.getPrntDealSysSeq(),bidDealOptzDto.getPrntDealTypeSysSeq(),
				bidDealOptzDto.getLeSysSeq(),bidDealOptzDto.getVersionNo(),bidDealOptzDto.getLstActnStatus(),detachAmt,detachAmtCV,/*callFromPayment*/0,/*CallFromMature*/ 0);
		
		distRepository.setCreditDetached(creditSysSeq);

	}

	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void applyPaymentEffect(Long pvlDistSysSeq,EnumDealType pveDealType,Long pvlPrntDealSysSeq,Long PrntDealTypeSysSeq,
			Long pvlLeSysSeq,int pviVersionNo,Long pvlLstActnStatus ,BigDecimal pvbPaymentAmt,BigDecimal pvbPaymentAmtCV,
			int pviCallFromPayment,int pviCallFromMature ) {

		this.blockUnBlockDeal(pvlDistSysSeq ,pveDealType,pvlPrntDealSysSeq ,pvlLeSysSeq,pviVersionNo,pvlLstActnStatus,  false);

		if (pviCallFromPayment == 1) {

			dealActionTransDistribution.updatePaymentExposures(pvlDistSysSeq,pvbPaymentAmt, pvbPaymentAmtCV);
			
			distRepository.updateDealBalanceAndEffectsFromPayment(pvlDistSysSeq,pvbPaymentAmt, pvbPaymentAmtCV);

		} 
		else 
			{
				distRepository.updateBidDealBalanceAndDetachAmount(pvlDistSysSeq, pviVersionNo,pvbPaymentAmt,  pvbPaymentAmtCV);
			}

		if ( pvlPrntDealSysSeq.longValue() == EnumDealType.T.getDealTypeSysSeq()) 
		{
			transRepository.updateDealDistEffectsFromPayment(pvlPrntDealSysSeq,pvbPaymentAmt, pvbPaymentAmtCV);
		} 
		else if ( pvlPrntDealSysSeq.longValue() == EnumDealType.PB.getDealTypeSysSeq()) 
			{
				pbRepository.updateDealDistEffectsFromPayment(pvlPrntDealSysSeq,pvbPaymentAmt, pvbPaymentAmtCV);
			}

		this.blockUnBlockDeal(pvlDistSysSeq ,pveDealType,pvlPrntDealSysSeq ,pvlLeSysSeq,pviVersionNo,pvlLstActnStatus, true);

	}

	public int updateStatusToPaid(DistributionModel distributionModel) {
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;
		int i = distRepository.updateAllStatuses(distributionModel.getSysSeq(), enmNextStatus.getStatusIdInt(),
				enmNextStatus.getStatusId(), distributionModel.getLstActnStatus());
		return i;

	}

	public List<DistInfoDto> getDistByTransSysSeq(Long transSysSeq) {
		return distRepository.findAllDistInfoDtoByTrxSysSeq(transSysSeq);
	}

	public List<DistInfoDto> getDistByPBSysSeq(Long pbSysSeq) {
		return distRepository.findAllDistInfoDtoByTrxPbSysSeq(pbSysSeq);
	}

	public boolean callPaidActionOnDistFromPayment(List<DistInfoDto> distInfoDto, boolean pvbIsCallFromBatch) {
		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();
		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		distInfoDto.forEach(t -> {

			longData.clear();
			intData.clear();
			longData.put("sysSeq", t.getDealSysSeq());
			longData.put("trxSysSeq", t.getParentDealSysSeq());
			longData.put("leSysSeq", t.getLeSysSeq());
			longData.put("lstActnStatus", t.getLstActnStatus());
			longData.put("secStatus",t.getSecStatus());
			intData.put("versionNo", t.getVersionNo());
			dealActionReqModel.setLongData(longData);
			dealActionReqModel.setIntData(intData);

			switch (t.getLstActnStatus().intValue()) {
			case ConstSysStatus.Booked:
				paid(t.getDealSysSeq(),EnumDealType.D ,t.getVersionNo(),dealActionReqModel , pvbIsCallFromBatch);
				break;

			case ConstSysStatus.Approved:
				cancel(t.getDealSysSeq(),EnumDealType.D ,t.getVersionNo(),dealActionReqModel, pvbIsCallFromBatch);
				break;

			case ConstSysStatus.Submitted:
				decline(t.getDealSysSeq(),EnumDealType.D ,t.getVersionNo(),dealActionReqModel,pvbIsCallFromBatch);
				break;
			}
		});

		return true;
	}

	// Set DTO Value islock = 1 otherwise 0
	public int getIsLockExists(long sysSeq) {
		if (distRepository.isLockExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionLookupDto> fillDistributionLookupDto(long dealSysSeq, Pageable pageable) {
		
		//List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(10L, 600L, 180L, 400L, 410L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
//		Page<DistributionLookupDto> distributionLookupDto = distRepository.fetchDistributionLookupByDeal(dealSysSeq,
//				listOfStatusToFilterData, pageable);
		
		List<Integer> listOfStatusToFilterData ;
		listOfStatusToFilterData = statusModePolicyService.getStatusModelPolicyList(EnumStatusModePolicy.DistLookUpForPendingNotification.getStatusModePolicyCode());
		Page<DistributionLookupDto> distributionLookupDto = distRepository.fetchDistributionLookupByDeal(dealSysSeq,
				listOfStatusToFilterData, pageable);
		
		
		return distributionLookupDto;
	}
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DistributionLookupValChecksDto> lookupvalidationchecks(long leSysSeq, long policyCode) {
		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back, 650
		// First Decline
		List<DistributionLookupValChecksDto> DustributionLookupDto = distRepository.lookupvalidationchecks(leSysSeq, policyCode);
		return DustributionLookupDto;
	}	
	
	public Page<DistributionLookupDto> fillDistributionGridLookupDto(long leSysSeq, Pageable pageable) {

		List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(560L, 590L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
		Page<DistributionLookupDto> distributionLookupDto = distRepository.fillDistributionGridLookupDto(leSysSeq,
				listOfStatusToFilterData, pageable);
		return distributionLookupDto;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public EnmPrivType checkDistExists(Long prntDealSysSeq,long pvlDealType) {
		List<DistInfoDto> distributions = new ArrayList<DistInfoDto>();
		if (pvlDealType == EnumDealType.T.getDealTypeSysSeq()) {
			distributions = distRepository.findAllDistInfoDtoByTrxSysSeq(prntDealSysSeq);
		} else {
			distributions = distRepository.findAllDistInfoDtoByTrxPbSysSeq(prntDealSysSeq);
		}

		return DistBusVldtion.vldPaymentRecieve(prntDealSysSeq, distributions);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public DistributionPaymentDto getDistPaymentData(Long distSysSeq) {
		return distRepository.getDistPaymentData(distSysSeq);
	}
	
	public DistributionOptimizedDetailDto getDistOptimizedDetailBySysSeq( long  sysSeq){
		return distRepository.getDistOptimizedDetailBySysSeq(sysSeq);
	}
	
	
	public List<DistributionOptimizedDetailDto> getDistOptimizedDetailByTrxSysSeqAndStatusList( long  trxSysSeq, List<Integer> statusList){
		return distRepository.getDistOptimizedDetailByTrxSysSeqAndFilterStatus(trxSysSeq, statusList);
	}
	
	public List<DistributionOptimizedDetailDto> getDistOptimizedDetailByTrxPbSysSeqAndStatusList( long  trxSysSeq, List<Integer> statusList){
		return distRepository.getDistOptimizedDetailByTrxPbSysSeqAndFilterStatus(trxSysSeq, statusList);
	}
	
	public boolean CancellAll(List<DistributionOptimizedDetailDto> distOptDtlList)
	{
		if(!distOptDtlList.isEmpty())
		{
			distOptDtlList.forEach(t->{
				this.cancel(t.getSysSeq(),EnumDealType.D ,t.getVersionNo(),createDAAdealRequestModelForChildActions(t),false/*pvbIsCallFromBatch*/);
				
			});
		}
		
		return true;
	}
	
	public boolean bookAllApprovedDist(List<DistributionOptimizedDetailDto> distOptDtlList)
	{
		if(!distOptDtlList.isEmpty())
		{
			distOptDtlList.forEach(t->{
				this.book(t.getSysSeq(),EnumDealType.D ,t.getVersionNo(),createDAAdealRequestModelForChildActions(t));
				
			});
		}
		
		return true;
	}
	
	
	private DAAdealRequestModel createDAAdealRequestModelForChildActions(DistributionOptimizedDetailDto pvoDistOptDtl){
		
		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();
		
		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		Map<String, String> stringData = new HashMap<>();
		longData.put("sysSeq", pvoDistOptDtl.getSysSeq());
		longData.put("trxSysSeq", ConstDealType.getDealTypeIntConst(pvoDistOptDtl.getPrntDlType()) == ConstDealType.T ? pvoDistOptDtl.getTrxSysSeq() : pvoDistOptDtl.getTrxPbSysSeq());
		longData.put("prntDealSysSeq", ConstDealType.getDealTypeIntConst(pvoDistOptDtl.getPrntDlType()) == ConstDealType.T ? pvoDistOptDtl.getTrxSysSeq() : pvoDistOptDtl.getTrxPbSysSeq());
		//longData.put("prntDealSysSeq",ConstDealType.getDealTypeLongConst(pvoDistOptDtl.getPrntDlType()));
		stringData.put("prntDlType",pvoDistOptDtl.getPrntDlType());
		longData.put("leSysSeq", pvoDistOptDtl.getLeSysSeq());
		longData.put("secStatus", pvoDistOptDtl.getSecStatus());
		longData.put("lstActnStatus", pvoDistOptDtl.getLstActnStatus());
		intData.put("versionNo", pvoDistOptDtl.getVersionNo());
		dealActionReqModel.setLongData(longData);
		dealActionReqModel.setIntData(intData);
		dealActionReqModel.setBigDecimalData(bigData);
		dealActionReqModel.setStringData(stringData);
		
		return dealActionReqModel;
		
	}

	public Page<DistributionGridDto> getDistLookupOnParent(Long dealSysSeq,Long usrSysSeq, String dealType, Pageable pageable) {
		
		taskID = EnmSysTask.VIEW;
//		String dealTypeValue = dealType.getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq() ? "T" : "PB";
		Page<DistributionGridDto> modelObjects = distRepository.getDistLookupForParent(dealSysSeq,usrSysSeq,dealType,pageable);
		return modelObjects;
	}
	
	public Page<DistributionGridDto> getDistLookupOnParent(Long dealSysSeq,Long prntSysSeq,Long usrSysSeq, String dealType, Pageable pageable) {
		
		taskID = EnmSysTask.VIEW;
//		String dealTypeValue = dealType.getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq() ? "T" : "PB";
		String prntDealType = dealType.substring(0,dealType.lastIndexOf('A'));
		Page<DistributionGridDto> modelObjects = distRepository.getDistLookupForParentAmd	(dealSysSeq,prntSysSeq,usrSysSeq,dealType,prntDealType,pageable);
		return modelObjects;
	}
	
	public DistributionBidLookupDto getDistBidLookupDto(long sysSeq) {
		DistributionBidLookupDto distributionBidLookupDto = distRepository.getBidSummary(sysSeq);
		DetailScreenCountsDto dto = getDetailScreenCountsTrxDist(sysSeq);
		distributionBidLookupDto.setBidBalanceAmount(dto.getBalanceAmount());
		distributionBidLookupDto.setBidBalanceAmountCv(dto.getBalanceAmountCv());
		distributionBidLookupDto.setPostedPaymentAmount(dto.getPostedPaymentAmount());
		distributionBidLookupDto.setPostedPaymentAmountCv(dto.getPostedPaymentAmountCv());
		distributionBidLookupDto.setBidRiskReductionAmount(dto.getInProcessPaymentAmount().add(dto.getBidInProcessMatSchAmount()));
		distributionBidLookupDto.setBidRiskReductionAmountCv(dto.getInProcessPaymentAmountCv().add(dto.getBidInProcessMatSchAmountCv()));
		return distributionBidLookupDto;
	}
	
	
	 @Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionGridDto> getParentLookupGrid(Pageable pageable, Long userSysSeq, Long dealSysSeq,int isDetached) {
		EnmSysTask taskID = EnmSysTask.VIEW;
		
		Page<DistributionGridDto> modelObjects = distRepository.fetchDistributionGridByBidSysSeq(dealSysSeq, userSysSeq, isDetached, pageable);
		
		return modelObjects;
	}
	
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxDist(Long dealSysSeq) {

		DetailScreenCountsDto detailScreenCounts = distRepository.getDetailScreenCountsTrxDist(dealSysSeq);
		return detailScreenCounts;

	}	
	
	public void updateDistBalanceByCcyReval(Long distSysSeq,BigDecimal avgRate) {
		
		distRepository.updateDistBalanceByCcyReval(distSysSeq,avgRate);
		
	}
	
	
	
}
