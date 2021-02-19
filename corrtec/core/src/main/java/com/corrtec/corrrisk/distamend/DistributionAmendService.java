/**
 * 
 */
package com.corrtec.corrrisk.distamend;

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

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.CommonRollBack;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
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
import com.corrtec.corrrisk.daa.common.DAAContingentAgreementLimitExposureDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.dealaction.distribution.DealActionTransDistribution;
import com.corrtec.corrrisk.distamend.daa.DAATransDistributionAmend;
import com.corrtec.corrrisk.distribution.DistributionComputations;
import com.corrtec.corrrisk.distribution.daa.DAATransDistribution;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustRepository;
import com.corrtec.corrrisk.distamend.uw.prtcpnt.DistAmdUWPrtcpntModel;
import com.corrtec.corrrisk.distamend.uw.prtcpnt.DistAmdUWPrtcpntService;
import com.corrtec.corrrisk.distribution.violations.ViolationsDist;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.distribution.EffectCompareDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.distamend.DistributionAmendmentDetailGridDto;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@Service
public class DistributionAmendService {
	private MessageService messageService;
	private DistributionAmendRepository distAmendRepository;
	private DistAmdUWPrtcpntService uwPrtcpntService;
	private DistributionComputations distComputations;
	private TransLogService dealLogger;
	private CommonRollBack commonRollBack;
	private DealDualOprRuleRepository dealDualRuleRepository;

	private DAATransDistributionCtryRepository daaDistCtryRepository;
	private DAATransDistributionCustRepository daaDistCustRepository;

	private EnmSysTable tableID = null;
	private EnmSysTask taskID = null;
	private EnmSysTask secondaryTaskID = null; // This is for adding collateral, guarantor etc
	private DAATransDistributionAmend daaTransDistributionAmend;
	private DealActionTransDistribution dealActionTransDistribution;
	private ViolationsDist violationsDist;
	private DealViolationRepository dealViolationRepository;
	private DealViolationService dealViolationService;
	private DistributionAmendBusinessValidations DistAmendBusVldtion;
	private TransactionRepository transRepository;
	private PartBoughtRepository pbRepository;
	private DealLockService dealLockService;
	private ProductService productService;
	private StatusModePolicyService statusModePolicyService;
	private DlDistRequestRepository dlDistRequestRepository;
	@Autowired
	private Environment env;
	
//	@Autowired
//	private JobLauncher jobLauncher;
//	
//	@Autowired
//	@Qualifier("ccyreval")
//	Job ccyreval;

	@Autowired
	public DistributionAmendService(DAATransDistributionAmend daaTransDistributionAmend,
			DistributionAmendRepository distAmendRepository, DealDualOprRuleRepository dealDualRuleRepository,
			DistributionComputations distComputations,

			TransLogService dealLogger, DAATransDistributionCtryRepository daaCtryRepo, MessageService messageService,
			DAATransDistributionCustRepository daaCustRepo, DealActionTransDistribution dealActionTransDistribution,
			ViolationsDist violationsDist, DealViolationRepository dealViolationRepository,
			CommonRollBack commonRollBack, DealViolationService dealViolationService,
			DistributionAmendBusinessValidations DistAmendBusVldtion, PartBoughtRepository pbRepository,
			TransactionRepository transRepository, DistAmdUWPrtcpntService uwPrtcpntService,
			DlDistRequestRepository dlDistRequestRepository, DealLockService dealLockService,
			ProductService productService, StatusModePolicyService statusModePolicyService) {

		this.distAmendRepository = distAmendRepository;
		this.distComputations = distComputations;
		this.dealLogger = dealLogger;
		this.daaTransDistributionAmend = daaTransDistributionAmend;
		this.daaDistCtryRepository = daaCtryRepo;
		this.daaDistCustRepository = daaCustRepo;
		this.dealActionTransDistribution = dealActionTransDistribution;
		this.violationsDist = violationsDist;
		this.dealViolationRepository = dealViolationRepository;
		this.dealDualRuleRepository = dealDualRuleRepository;
		this.dealViolationService = dealViolationService;
		this.commonRollBack = commonRollBack;
		this.tableID = EnmSysTable.DISTRIBUTION_AMEND;
		this.DistAmendBusVldtion = DistAmendBusVldtion;
		this.pbRepository = pbRepository;
		this.transRepository = transRepository;
		this.uwPrtcpntService = uwPrtcpntService;
		this.messageService = messageService;
		this.dealLockService = dealLockService;
		this.productService = productService;
		this.statusModePolicyService = statusModePolicyService;
		this.dlDistRequestRepository = dlDistRequestRepository;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DistributionAmendModel getDetail(long id) {

		taskID = EnmSysTask.VIEW;

		Optional<DistributionAmendModel> trxModel = distAmendRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("distAmend.distAmendNotFound", null));

		return trxModel.get();
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public DistributionAmendModel getDetail2(long id) {

		taskID = EnmSysTask.VIEW;

		Optional<DistributionAmendModel> trxModel = distAmendRepository.findById(id);
		trxModel.orElseThrow(() -> new CorrCustomException("distAmend.distAmendNotFound", null));

		return trxModel.get();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionAmendGridDto> getGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq,
			Long dealSysSeq) {

		taskID = EnmSysTask.VIEW;

//		try {
//			jobLauncher.run(ccyreval, new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters());
//		} catch (JobExecutionAlreadyRunningException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} 
//		catch (JobRestartException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (JobInstanceAlreadyCompleteException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (JobParametersInvalidException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		Page<DistributionAmendGridDto> modelObjects = distAmendRepository
				.fetchDistributionAmendGridByFolderID(getStatusByID(MenuSysSeq), userSysSeq, pageable);

//		if (distAmendRepository.isLockExists(dealSysSeq)) {
//			dealLockService.releaseAutoLock(dealSysSeq, userSysSeq);
//		}
		return modelObjects;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionAmendGridDto> getLookupGrid(Pageable pageable, Integer MenuSysSeq, Long userSysSeq,
			Long dealSysSeq) {

		taskID = EnmSysTask.VIEW;

		
		Page<DistributionAmendGridDto> modelObjects = distAmendRepository
				.fetchDistributionAmendGridByDistId(dealSysSeq, userSysSeq, pageable);

		return modelObjects;

	}

	public List<Long> getStatusByID(Integer menuSysSeq) {

		DistributionAmendStatusListDto DistributionAmendStatusListDto = distAmendRepository
				.getStatusListByMenuSysSeq(menuSysSeq);

		List<Long> convertedRankList = Stream.of(DistributionAmendStatusListDto.getStatusList().split(","))
				.map(String::trim).map(Long::parseLong).collect(Collectors.toList());
		return convertedRankList;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DistributionAmendDetailGridDto> getdistAmendDetailGrid(Long prntSysSeq) {

		taskID = EnmSysTask.VIEW;

		List<DistributionAmendDetailGridDto> modelObjects = distAmendRepository
				.fetchDistributionAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<TransLACDto> getDistLAC(Long sysSeq, Long uwSysSeq) {

		// return distAmendRepository.getDistLAC(sysSeq, uwSysSeq);
		return null;

	}

//	List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(Long sysSeq, Long leSysSeq) {
//
//		return distAmendRepository.getDealLimitCommentRestriction(sysSeq, leSysSeq);
//
//	}

	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(Long sysSeq) {

		// return distAmendRepository.getLimitGlobalPosition(sysSeq);
		return null;

	}
	
	////////////////AMEND EFFECT
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DistributionAmendmentDetailGridDto> getDistAmendDetailGrid(Long prntSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		List<DistributionAmendmentDetailGridDto> modelObjects = distAmendRepository
				.fetchDistAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}

    ////////////////AMEND EFFECT COMPARE	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	List<EffectCompareDto> getAmendCompare(Long recordID) {
		return distAmendRepository.getAmendCompare(recordID);

	}	
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public LimitCheckWindowDto getLimitCheck(Long dealSysSeq, Long dealViolationSysSeq, boolean returnLastComments) {

		LimitCheckWindowDto limitCheckWindowDto = new LimitCheckWindowDto();
		if (dealViolationSysSeq == null) {
			dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
		}

		if (dealViolationSysSeq != null) {

			DealViolationModel dealViolationModel = dealViolationRepository.findById(dealViolationSysSeq).get();

//			List<LimitCheckMasterWindowDto> limitCheckMasterWindowDtos = distAmendRepository.getLimitCheckMaster(dealSysSeq,
//					dealViolationSysSeq);
//			List<LimitCheckDetailWindowDto> limitCheckDetailWindowDtos = distAmendRepository.getLimitCheckDetail(dealSysSeq,
//					dealViolationSysSeq);

//			limitCheckWindowDto.setLimitCheckMasterWindowDto(limitCheckMasterWindowDtos);
//			limitCheckWindowDto.setLimitCheckDetailWindowDtos(limitCheckDetailWindowDtos);
//			limitCheckWindowDto.setDealViolationSysSeq(dealViolationSysSeq);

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
	public DistributionAmendModel add(DistributionAmendModel objModel) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}
		objModel.setBidDetchAmount(BigDecimal.ZERO);
		objModel.setBidDetchAmountCv(BigDecimal.ZERO);
		objModel.setPostedPaymentAmount(BigDecimal.ZERO);
		objModel.setPostedPaymentAmountCv(BigDecimal.ZERO);

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		DistAmendBusVldtion.vldAmountExcess(objModel);

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}
		bResult = true;
		DistAmdUWPrtcpntModel uwmodelObject;
		if (bResult == true) {
			objModel.setLstActnStatus(10L);
			List<DistAmdUWPrtcpntModel> uwPrtcpntModel = objModel.getUwPrtcpnt();
			DistributionAmendModel modelObject = distAmendRepository.save(objModel);

			// 0 is Credit, 1 is Bid
			if (objModel.getIsBidDeal() == 0) {
				distAmendRepository.addBidInProcess(objModel.getBidTrxDistSysSeq(), modelObject.getBalAmount(),
						modelObject.getBalAmountCv());
			}
//
			if (uwPrtcpntModel != null) {
				for (int i = 0; i < uwPrtcpntModel.size(); i++) {
					uwPrtcpntModel.get(i).setTrxDistAmendSysSeq(modelObject.getSysSeq());
					uwPrtcpntModel.get(i).setDistUWPrtcpntSysSeq (modelObject.getUwPrtcpnt().get(i).getSysSeq());
					
					uwmodelObject = uwPrtcpntService.add(uwPrtcpntModel.get(i));
				}
			}
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = distComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.DA);
//DealActor Work not implmentted
			if (modelObject != null) {

				if (modelObject.getDistType() == EnumDistType.Contingent.getDistType()) {

					for (DistAmdUWPrtcpntModel uw : uwPrtcpntModel) {
						System.out.println("DAA-TRANSDistribution-START");
						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						fillDAADealInfoDto(daaDealInfoDto, modelObject, uw); //
						daaTransDistributionAmend.createDAA(daaDealInfoDto);
						System.out.println("DAA-TRANSDistribution-END");
					}

				} else {
					System.out.println("DAA-TRANSDistribution-START");
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, null); //
					daaTransDistributionAmend.createDAA(daaDealInfoDto);
					System.out.println("DAA-TRANSDistribution-END");
				}

			}

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
			// SMH createTransLog(sysSeq, modelObject.getTrxType(), EnmSysStatus.Entered);
			createDistAmendLog(sysSeq, "Distribution", EnmSysStatus.Entered);

			// appLogger.info("Transaction Record has been added successfully");

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// DistributionAmendModel DISTModel2 = getDetail2(objModel.getSysSeq());
			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(modelObject.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(modelObject.getSysSeq(), (int) EnumDealType.DA.getDealTypeSysSeq(),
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
			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto) {

		dealTokenValuesDto.setDistAmendSysSeq(DistributionAmendMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setDistAmendSiteCode(DistributionAmendMsgTokenDto.getSiteCode());
		dealTokenValuesDto.setDistAmendCcyRate(DistributionAmendMsgTokenDto.getCcyRate());
		dealTokenValuesDto.setDistAmendCtryName(DistributionAmendMsgTokenDto.getCtryName());
		dealTokenValuesDto.setDistAmendRefNo(DistributionAmendMsgTokenDto.getDistAmendRefNo());
		dealTokenValuesDto.setDistAmendBalAmount(DistributionAmendMsgTokenDto.getBalAmount());
//		dealTokenValuesDto.setDistGrossTotalMarginAmount(DistributionAmendMsgTokenDto.getGrossTotalMarginAmount());
		dealTokenValuesDto.setDistAmendMatDate(DistributionAmendMsgTokenDto.getMatDate());
//		dealTokenValuesDto.setDistNetTotalMarginAmount(DistributionAmendMsgTokenDto.getNetTotalMarginAmount());
		dealTokenValuesDto.setDistAmendTrxBalAmount(DistributionAmendMsgTokenDto.getTrxBalAmount());
		dealTokenValuesDto.setDistAmendStatus(DistributionAmendMsgTokenDto.getStatus());
		dealTokenValuesDto.setDistAmendBalAmountCv(DistributionAmendMsgTokenDto.getBalAmountCv());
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
	public DistributionAmendModel update(DistributionAmendModel objModel) {

		boolean bResult = false;
		
		DistAmdUWPrtcpntModel uwmodelObject;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside Distribution Service - Update");

		if (!distAmendRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("distAmend.distAmendNotFound", null);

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

		/// Amount fields should't be null in db
		// Done by NK on request AH
		objModel.setBidDetchAmount(BigDecimal.ZERO);
		objModel.setBidDetchAmountCv(BigDecimal.ZERO);
		objModel.setPostedPaymentAmount(BigDecimal.ZERO);
		objModel.setPostedPaymentAmountCv(BigDecimal.ZERO);

		if (bResult) {
			// System.out.print("Version " + objModel.getVersionNo() );
			// objModel.setVersionNo(objModel.getVersionNo() + 1);
			System.out.println("Version updated  " + objModel.getVersionNo());
			// For concurrency control - @VersionNo auto takes care of version increment
			// and checking for version updates.
			List<DistAmdUWPrtcpntModel> uwPrtcpntModel = objModel.getUwPrtcpnt();
//			DistributionAmendModel modelObject = distAmendRepository.save(objModel);

			uwPrtcpntService.delete(objModel.getSysSeq());

			DistributionAmendModel modelObject = distAmendRepository.save(objModel);

			// BID IN PROCESS AMOUNT UPDATE HERE
			// for bidinprocess amount
			if (objModel.getBidTrxDistSysSeq() != null) {
				DistributionAmendOptimizedDetailDto bidDistDto = distAmendRepository
						.getDistAmendOptimizedDetailBySysSeq(objModel.getBidTrxDistSysSeq());
				// for crd prev balance amount, for some reason im not able to get prev cred
				// amount
				DistributionAmendOptimizedDetailDto credDistDto = distAmendRepository
						.getDistAmendOptimizedDetailBySysSeq(objModel.getSysSeq());

				BigDecimal updatedBidInProcessAmount = (bidDistDto.getBidInprocessAmountCv()
						.subtract(credDistDto.getBalAmountCv())).add(modelObject.getAmountCv());

				BigDecimal updatedBidInProcessAmountCv = (bidDistDto.getBidInprocessAmountCv()
						.subtract(credDistDto.getBalAmountCv())).add(modelObject.getAmountCv());

				// this query will only run in-case of credit deal
				if (objModel.getIsBidDeal() == 0) {
					int result = distAmendRepository.updateBidInProcessAmount(modelObject.getBidTrxDistSysSeq(),
							updatedBidInProcessAmount, updatedBidInProcessAmountCv, bidDistDto.getVersionNo());
				}
			}
			// BID IN PROCESS AMOUNT UPDATE HERE

			if (uwPrtcpntModel != null) {
				for (int i = 0; i < uwPrtcpntModel.size(); i++) {
					uwPrtcpntModel.get(i).setTrxDistAmendSysSeq(modelObject.getSysSeq());
					uwmodelObject = uwPrtcpntService.add(uwPrtcpntModel.get(i));
				}
			}
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = distComputations
					.AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.D);

			// fetching the sysSeq of the newly added recordPB
			long sysSeq = this.getSysSeq(modelObject);

			if (modelObject != null) {
				if (modelObject.getIsResrvLmt() == 0) {
					if (modelObject.getDistType() == EnumDistType.Contingent.getDistType()) {

						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						daaDealInfoDto.setContingentDist(
								(modelObject.getDistType() == EnumDistType.Contingent.getDistType() ? true : false));
						daaDealInfoDto.setDealSysSeq(modelObject.getSysSeq());
						daaTransDistributionAmend.deleteDAA(daaDealInfoDto);

						for (DistAmdUWPrtcpntModel uw : uwPrtcpntModel) {
							System.out.println("DAA-TRANSDistributionUW-MODIFY-START");
							fillDAADealInfoDto(daaDealInfoDto, modelObject, uw);
							daaTransDistributionAmend.createDAA(daaDealInfoDto);
							System.out.println("DAA-TRANSDistributionUW-MODIFY-END");
						}

					} else {
						System.out.println("DAA-TRANSDistribution-MODIFY-START");
						DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
						fillDAADealInfoDto(daaDealInfoDto, modelObject, null);
						daaTransDistributionAmend.deleteDAA(daaDealInfoDto);
						daaTransDistributionAmend.createDAA(daaDealInfoDto);
						System.out.println("DAA-TRANSDistribution-MODIFY-END");
					}
				}

			}

			createDistAmendLog(sysSeq, "Distribution", EnmSysStatus.Modified);

			System.out.println("==========Start Message Generaion==========");

			// create and fill DealTokenValuesDto

			// DistributionAmendModel DISTModel2 = getDetail2(objModel.getSysSeq());
			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(objModel.getSysSeq());
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.DA.getDealTypeSysSeq(),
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
	public DAAdealRequestModel submit(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;
		taskID = EnmSysTask.SUBMIT;
		boolean retModel = false;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (tableID != EnmSysTable.NONE)
			if (objDistDto.getSecStatus() == EnmSysStatus.Entered.getStatusId()) {
				enmNextStatus = EnmSysStatus.Submitted;
				retModel = dealActionTransDistribution.submit(pvlDistSysSeq, pveDealType,
						objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(), pviVersionNo,
						EnmSysStatus.Entered.getStatusId(), enmNextStatus.getStatusId());
			} else {
				enmNextStatus = EnmSysStatus.Resubmitted;
				taskID = EnmSysTask.RE_SUBMIT;
				retModel = dealActionTransDistribution.resubmit(pvlDistSysSeq, pveDealType,
						objDistDto.getPrntDealSysSeq(), objDistDto.getLeSysSeq(), pviVersionNo,
						objDistDto.getLstActnStatus(), EnmSysStatus.Submitted.getStatusId());
			}

		bResult = true;

		if (bResult) {

			if (objDistDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objDistDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), objDistDto.getLstActnStatus());
			} else {
				distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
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

		return decline(objModel.getLongData().get("sysSeq"), EnumDealType.DA, objModel.getIntData().get("versionNo"),
				objModel);
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel decline(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.DECLINE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Declined;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		DistAmendBusVldtion.vldDeclineDist(objDistDto);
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

		dealActionTransDistribution.decline(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				enmNextStatus == EnmSysStatus.First_Decline ? enmNextStatus.getStatusId()
						: EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Decline ? objDistDto.getLstActnStatus()
							: EnmSysStatus.Entered.getStatusId());

			if (enmNextStatus == EnmSysStatus.First_Decline) {
				taskID = EnmSysTask.FIRST_DECLINE;
			}
			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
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
	public DAAdealRequestModel rebound(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.REBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded;

		if (tableID != EnmSysTable.NONE)
			enmNextStatus = EnmSysStatus.Rebounded;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}
		dealActionTransDistribution.rebound(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);

			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unbound(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.UNBOUND;
		EnmSysStatus enmNextStatus = EnmSysStatus.Submitted;

		if (tableID != EnmSysTable.NONE)
			enmNextStatus = EnmSysStatus.Submitted;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (objDistDto.getIsResrvLmt() == 1) {
			enmNextStatus = EnmSysStatus.Reserve_Limit;
			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());
			return objModel;
		}

		dealActionTransDistribution.unbound(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Submitted.getStatusId());
		System.out.println("after submit");

		bResult = true;
		if (bResult) {
			if (objDistDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId()
					|| objDistDto.getLstActnStatus() == EnmSysStatus.Rebounded_Reserved.getStatusId()) {
				distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), objDistDto.getLstActnStatus());
			} else {

				distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
						enmNextStatus.getStatusId(), EnmSysStatus.Submitted.getStatusId());
			}

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel rollback(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;

		taskID = EnmSysTask.ROLLBACK;

		Long enmNextStatus = objModel.getLongData().get("lstActnStatus");
		Long rollBackStatus = EnmSysStatus.Rolled_Back.getStatusId();

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		Long[] values = commonRollBack.rollBackWork(pvlDistSysSeq, objDistDto.getSecStatus());

		Long rollbackto = values[0];
		Long changeStatus = values[1];
		Long callWF = values[2];

		if (callWF == 1) {
			if (objDistDto.getSecStatus().equals(Long.valueOf(EnmSysStatus.Declined.getStatusId()))) {

				if (rollbackto == EnmSysStatus.Resubmitted.getStatusId()
						|| rollbackto == EnmSysStatus.Submitted.getStatusId()
						|| rollbackto == EnmSysStatus.First_Decline.getStatusId()) {

					dealActionTransDistribution.rollback(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
							objDistDto.getLeSysSeq(), pviVersionNo, rollBackStatus,
							EnmSysStatus.Submitted.getStatusId());

					distAmendRepository.updateLstActnStatus(pvlDistSysSeq, EnmSysStatus.Submitted.getStatusId());
				}
			} else {
				dealActionTransDistribution.rollback(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
						objDistDto.getLeSysSeq(), pviVersionNo, rollBackStatus, objDistDto.getLstActnStatus());
			}
		}

		if (objDistDto.getLstActnStatus().equals(EnmSysStatus.Approved.getStatusId())
				|| objDistDto.getLstActnStatus().equals(EnmSysStatus.Booked.getStatusId())) {

			blockunBlockParentAppDistEffect(objDistDto, true);
		}

		if (tableID != EnmSysTable.NONE)
			enmNextStatus = objDistDto.getLstActnStatus();

		bResult = true;
		if (bResult) {

			if (changeStatus == 1) {

				distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) rollbackto.intValue(), rollbackto,
						rollbackto);
			} else {
				distAmendRepository.updateStatus(pvlDistSysSeq, (int) rollbackto.intValue());
				distAmendRepository.updateSecStatus(pvlDistSysSeq, rollbackto);
			}

			removeViolations(pvlDistSysSeq, objDistDto.getSecStatus());

			taskID = EnmSysTask.ROLLBACK;

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", EnmSysStatus.Rolled_Back);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus, dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	private void removeViolations(Long dealSysSeq, Long secStatus) {
		if (secStatus.equals(EnmSysStatus.First_Approve.getStatusId())) {
			Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
			if (dealViolationSysSeq != null) {
				dealViolationService.deleteViolations(dealViolationSysSeq);
			}
		}
	}

	private void removeViolations(Long dealSysSeq) {
		Long dealViolationSysSeq = dealViolationRepository.findLatestViolationByTrxDistSysSeq(dealSysSeq);
		if (dealViolationSysSeq != null) {
			dealViolationService.deleteViolations(dealViolationSysSeq);
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel pullback(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.PULL_BACK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Pulled_Back;
		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		DistAmendBusVldtion.vldPullbackDist(objDistDto);
		dealActionTransDistribution.pullback(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Entered.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), EnmSysStatus.Entered.getStatusId());

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel approve(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		taskID = EnmSysTask.APPROVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Approved;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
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

			//fillViolationDealInfoDto(violationDealInfoDto, objDistDto);
			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					objDistDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null,
						enmNextStatus == EnmSysStatus.Approved);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(), objDistDto.getPrntDealSysSeq(), (long) objDistDto.getStatus());
			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus, null,
					ConstDealType.D);
		}

		dealActionTransDistribution.approve(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(), enmNextStatus.getStatusId());

//			Credit Detach Start - WF
		if ((!(objDistDto.getIsBidDeal() == null) && objDistDto.getIsBidDeal().equals(Integer.valueOf(0)))
				&& !(objDistDto.getBidTrxDistSysSeq() == null)
				&& enmNextStatus.getStatusId() == EnmSysStatus.Approved.getStatusId()
				&& (objDistDto.getIsDetached() == null || objDistDto.getIsDetached().equals(Integer.valueOf(0)))) {

			bidDetachWf(pvlDistSysSeq, objDistDto.getBidTrxDistSysSeq(), objDistDto.getBalAmount(),
					objDistDto.getBalAmountCv());

		}
//			Credit Detach End - WF		

		if (enmNextStatus.getStatusIdInt() == EnmSysStatus.Approved.getStatusIdInt()) {
			blockunBlockParentAppDistEffect(objDistDto, true);
		}

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(),
					enmNextStatus == EnmSysStatus.First_Approve ? objDistDto.getLstActnStatus()
							: enmNextStatus.getStatusId());

			if (enmNextStatus == EnmSysStatus.First_Approve) {
				taskID = EnmSysTask.FIRST_APPROVE;
			} else {
				taskID = EnmSysTask.APPROVE;
			}

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel book(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		boolean bDualAction = false;
		taskID = EnmSysTask.BOOK;
		EnmSysStatus enmNextStatus = EnmSysStatus.Booked;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		DistAmendBusVldtion.vldBookDist(objDistDto);

		dealActionTransDistribution.book(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Booked.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			createDistAmendLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel cancel(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		boolean bResult = false;
		taskID = EnmSysTask.CANCEL;
		EnmSysStatus enmNextStatus = EnmSysStatus.Cancelled;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		DistAmendBusVldtion.vldCancelBidDist(objDistDto);

		dealActionTransDistribution.cancel(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Cancelled.getStatusId());

		blockunBlockParentAppDistEffect(objDistDto, false);

		List<Long> statuses = new ArrayList<>();
		statuses.add(EnmSysStatus.Approved.getStatusId());
		statuses.add(EnmSysStatus.Booked.getStatusId());
		Long forRollBack = statuses.contains(objDistDto.getSecStatus()) ? objDistDto.getLstActnStatus()
				: enmNextStatus.getStatusId();

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), forRollBack);

			createDistAmendLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");
			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel paid(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.Mature_Paid;// need to replace with paid
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;

		if (tableID != EnmSysTable.NONE) {
			enmNextStatus = EnmSysStatus.Paid;
		}

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionTransDistribution.paid(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(), enmNextStatus.getStatusId());

		dealActionTransDistribution.updatePaymentExposures(pvlDistSysSeq, objDistDto.getBalAmount(),
				objDistDto.getBalAmountCv());

		distAmendRepository.updateDealBalanceAndEffectsFromMature(pvlDistSysSeq);

		blockunBlockParentAppDistEffect(objDistDto, false);

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), objDistDto.getLstActnStatus());

			createDistAmendLog(pvlDistSysSeq, "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reserve(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		DistAmendBusVldtion.vldReserveLimit(objModel);

		boolean bResult = false;
		taskID = EnmSysTask.RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Reserve_Limit;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

			//fillViolationDealInfoDto(violationDealInfoDto, objDistDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					objDistDto.getLstActnStatus(), enmNextStatus.getStatusId(), violationDealInfoDto);
			if (isViolation) {

				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null, false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {
			// call override method.

			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(), objDistDto.getPrntDealSysSeq(), (long) objDistDto.getStatus());

			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus, null,
					ConstDealType.D);
		}

		dealActionTransDistribution.reserve(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Reserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), enmNextStatus.getStatusId());

			distAmendRepository.updateIsReserveLmt(pvlDistSysSeq, 1);

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unreserve(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.UNRESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionTransDistribution.unreserve(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Submitted.getStatusId());

			distAmendRepository.updateIsReserveLmt(pvlDistSysSeq, 0);

			removeViolations(pvlDistSysSeq);

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel unboundWithUnReserve(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {
		boolean bResult = false;
		taskID = EnmSysTask.RESERVE; // task missing
		EnmSysStatus enmNextStatus = EnmSysStatus.UnReserve_Limit;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		dealActionTransDistribution.unboundWithUnReserve(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.UnReserve_Limit.getStatusId());

		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) EnmSysStatus.Resubmitted.getStatusId(),
					(int) EnmSysStatus.Resubmitted.getStatusId(), (int) EnmSysStatus.Submitted.getStatusId());

			distAmendRepository.updateIsReserveLmt(pvlDistSysSeq, 0);

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public DAAdealRequestModel reboundWithReserve(Long pvlDistSysSeq, EnumDealType pveDealType, int pviVersionNo,
			DAAdealRequestModel objModel) {

		DistAmendBusVldtion.vldReserveLimit(objModel);

		boolean bResult = false;
		taskID = EnmSysTask.REBOUNDED_RESERVE;
		EnmSysStatus enmNextStatus = EnmSysStatus.Rebounded_Reserved;

		DistributionAmendOptimizedDetailDto objDistDto = getDistAmendOptimizedDetailBySysSeq(pvlDistSysSeq);

		if (objDistDto == null || objDistDto.getVersionNo() != pviVersionNo) {
			throw new CorrCustomException("generic.ConcurrencyException", null);
		}

		if (objModel.getOverrideInfoDto() == null) {
			ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();
			//fillViolationDealInfoDto(violationDealInfoDto, objDistDto);

			boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(pveDealType,
					EnmSysStatus.Submitted.getStatusId(), EnmSysStatus.Reserve_Limit.getStatusId(),
					violationDealInfoDto);
			if (isViolation) {
				LimitCheckWindowDto limitCheckWindowDto = getLimitCheck(pvlDistSysSeq, null, false);
				objModel.setLimitCheckWindowDto(limitCheckWindowDto);
				return objModel;
			}
		} else {

			violationsDist.overrideViolations(objModel.getOverrideInfoDto(), pveDealType.getDealTypeSysSeq(),
					objDistDto.getPrntDealTypeSysSeq(), objDistDto.getPrntDealSysSeq(), (long) objDistDto.getStatus());

			dealLogger.add(pvlDistSysSeq, tableID, EnmSysTask.OVERRIDE_VIOLATIONS, enmNextStatus, null,
					ConstDealType.D);
		}

		taskID = EnmSysTask.REBOUNDED_RESERVE;
		dealActionTransDistribution.reboundWithReserve(pvlDistSysSeq, pveDealType, objDistDto.getPrntDealSysSeq(),
				objDistDto.getLeSysSeq(), pviVersionNo, objDistDto.getLstActnStatus(),
				EnmSysStatus.Reserve_Limit.getStatusId());

		taskID = EnmSysTask.REBOUNDED_RESERVE;
		bResult = true;
		if (bResult) {

			distAmendRepository.updateAllStatuses(pvlDistSysSeq, (int) enmNextStatus.getStatusId(),
					enmNextStatus.getStatusId(), (int) EnmSysStatus.Reserve_Limit.getStatusId());

			distAmendRepository.updateReserveDate(pvlDistSysSeq, objModel.getReserveTimeStamp());

			distAmendRepository.updateIsReserveLmt(pvlDistSysSeq, 1);

			createDistAmendLog(pvlDistSysSeq.longValue(), "Distribution", enmNextStatus);
			System.out.println("==========Start Message Generaion==========");

			DistributionAmendMsgTokenDto DistributionAmendMsgTokenDto = distAmendRepository
					.findDistFieldsForGenerateMsg(pvlDistSysSeq);
			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

			fillDealTokenValuesDto(dealTokenValuesDto, DistributionAmendMsgTokenDto);
			messageService.generateMessage(pvlDistSysSeq, (int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
					enmNextStatus.getStatusId(), dealTokenValuesDto);
			System.out.println("==========End Message Generaion==========");

			return objModel;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void blockUnBlockDeal(Long pvlDistSysSeq, EnumDealType pveDealType, Long pvlPrntSysSeq, Long pvlLeSysSeq,
			int pviVersionNo, Long pvlLstActnStatus, boolean isBlockDeal) {

//		dealActionTransDistribution.blockUnBlockDeal(pvlDistSysSeq, pveDealType, pvlPrntSysSeq, pvlLeSysSeq,
//				pviVersionNo, pvlLstActnStatus,
//				isBlockDeal == true ? EnmSysStatus.BlockWF.getStatusId() : EnmSysStatus.UnBlockWF.getStatusId());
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

		if (!distAmendRepository.existsById(distID))
			throw new CorrCustomException("distAmend.distAmendNotFound", null);

		DistributionAmendOptimizedDetailDto DistributionAmendDetailDto = distAmendRepository
				.getDistAmendOptimizedDetailBySysSeq(distID);
		if (DistributionAmendDetailDto.getReqstSysSeq() != null) {
			dlDistRequestRepository.updateDlDistRequestIsCmptd(0,
					DistributionAmendDetailDto.getReqstSysSeq().longValue());
		}

		if (DistributionAmendDetailDto.getIsResrvLmt() == 1) {
			dealActionTransDistribution.delete(distID, EnumDealType.DA, DistributionAmendDetailDto.getLeSysSeq(),
					DistributionAmendDetailDto.getPrntDlType() == "T" ? DistributionAmendDetailDto.getTrxSysSeq()
							: DistributionAmendDetailDto.getTrxPbSysSeq(),
					DistributionAmendDetailDto.getVersionNo(), DistributionAmendDetailDto.getLstActnStatus(),
					EnmSysStatus.None.getStatusId());
		}

		DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
		daaDealInfoDto.setDealSysSeq(distID);
		Integer distType = distAmendRepository.getDistType(distID);
		daaDealInfoDto.setContingentDist((distType.equals(EnumDistType.Contingent.getDistType())));

		distAmendRepository.removeBidInProcess(DistributionAmendDetailDto.getBidTrxDistSysSeq(),
				DistributionAmendDetailDto.getBalAmount(), DistributionAmendDetailDto.getBalAmountCv());

		daaTransDistributionAmend.deleteDAA(daaDealInfoDto);

		// Delete Under writer
		uwPrtcpntService.delete(distID);

		// Deleting Transaction itself
		distAmendRepository.deleteById(distID);

		// create the audit log entry
		// TODO: Change the "T" with a generic type of logic here
		createDistAmendLog(distID, "Distribution", EnmSysStatus.Entered);

	}

	// This was done ONLY to temporarily allow UI/FE to by pass this field during
	// save / modify
	private void setStatus(DistributionAmendModel objModel, int statusId) {
		objModel.setStatus(statusId); // This would set the Status of the model object)
		objModel.setSecStatus((long) statusId); // TEMP Code - This would set the Status of the model object)

	}

	private void setVersionNo(DistributionAmendModel objModel, int versionNo) {
		objModel.setVersionNo(versionNo);

	}

	private long getSysSeq(DistributionAmendModel modelObject) {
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
	private void createDistAmendLog(long sysSeq, String DistType, EnmSysStatus statusID) {

		Long parentRecordID = null;
		dealLogger.add(sysSeq, tableID, taskID, statusID, parentRecordID, ConstDealType.D);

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

			dtoDAAExposuresAll = distComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry, dtoDAAExpCust);

		}
		// For contingent type distributions
		else {

			// Customer exposure call
			dtoDAAExpCust = daaDistCustRepository.fetchDealExposuresContingent(dealSysSeq, uwid);

			// Country exposure call
			dtoDAAExpCtry = daaDistCtryRepository.fetchDealExposuresContingent(dealSysSeq, uwid);

			dtoDAAExposuresAll = distComputations.MergeCtryAndCustAndPfExposures(dtoDAAExpCtry, dtoDAAExpCust);

			// FETCH - Agreement level exposures
			// dtoContingentAgreement2 =
			// distAmendRepository.getAgreementExposureData(dealSysSeq);

			// This is a special case of appending Agreement exposures to the Distribution
			// exposure output
			if (dtoContingentAgreement2 != null) {

				if (dtoContingentAgreement2.size() > 0) {

					for (DAAContingentAgreementLimitExposureDto dtoContingentAgreementSingleRecord : dtoContingentAgreement2) {

						DAALimitExposureDto daaLimitExposureSingleRow = new DAALimitExposureDto();

						// Moving values from Contingent exposure Dto TO Normal limit exposure Dto
						daaLimitExposureSingleRow
								.setDealDAActorCode(dtoContingentAgreementSingleRecord.getDealDAActorCode());
						daaLimitExposureSingleRow
								.setDealDAActorName(dtoContingentAgreementSingleRecord.getDealDAActorName());
						daaLimitExposureSingleRow
								.setDealDAActorTypeCode(dtoContingentAgreementSingleRecord.getDealDAActorTypeCode());
						daaLimitExposureSingleRow
								.setDealDAActorTypeName(dtoContingentAgreementSingleRecord.getDealDAActorTypeName());
						daaLimitExposureSingleRow
								.setDealDAASysSeq(dtoContingentAgreementSingleRecord.getDealDAASysSeq());
						daaLimitExposureSingleRow.setDealSysSeq(dealSysSeq);
						daaLimitExposureSingleRow
								.setExposureAmount(dtoContingentAgreementSingleRecord.getExposureAmount());
						daaLimitExposureSingleRow
								.setExposureAmount2(dtoContingentAgreementSingleRecord.getExposureAmount2());
						daaLimitExposureSingleRow
								.setExposureAmountCv(dtoContingentAgreementSingleRecord.getExposureAmountCv());
						daaLimitExposureSingleRow
								.setExposureAmountCv2(dtoContingentAgreementSingleRecord.getExposureAmountCv2());
						daaLimitExposureSingleRow.setGridHeader(dtoContingentAgreementSingleRecord.getGridHeader());
						daaLimitExposureSingleRow.setIsGrossLmt(dtoContingentAgreementSingleRecord.getIsGrossLmt());
						daaLimitExposureSingleRow
								.setLimitTypeCode(dtoContingentAgreementSingleRecord.getLimitTypeCode());
						daaLimitExposureSingleRow
								.setLimitTypeName(dtoContingentAgreementSingleRecord.getLimitTypeName());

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


	private void fillDAADealInfoDto(DAADealInfoDto daaDealInfoDto, DistributionAmendModel distributionAmendModel,
			DistAmdUWPrtcpntModel uw) {
		fillLimitEntitiesInfo(daaDealInfoDto, distributionAmendModel, uw);
		fillActorsInfo(daaDealInfoDto, distributionAmendModel, uw);
		daaDealInfoDto.setDealSysSeq(distributionAmendModel.getSysSeq());

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.DA,
				distributionAmendModel.getStDate(), distributionAmendModel.getMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);
		daaDealInfoDto.setParentSysSeq(distributionAmendModel.getTrxDistSysSeq());
		daaDealInfoDto.setDealType(EnumDealType.DA.getDealTypeSysSeq());
		daaDealInfoDto.setLegalEntitySysSeq(distributionAmendModel.getLeSysSeq());
		daaDealInfoDto.setDealBalanceAmt(distributionAmendModel.getDistType() != EnumDistType.Contingent.getDistType()
				? distributionAmendModel.getBalAmount()
				: uw.getUwAmount());
		daaDealInfoDto.setDealBalanceAmtCV(distributionAmendModel.getDistType() != EnumDistType.Contingent.getDistType()
				? distributionAmendModel.getBalAmountCv()
				: uw.getUwAmountCv());
		daaDealInfoDto.setCumCollateralAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumCollateralAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);

		if (distributionAmendModel.getDistType() == EnumDistType.Contingent.getDistType()) {

			daaDealInfoDto.setUwSysSeq(uw.getUwCpSysSeq());
			bindApplicableConditionsSets(daaDealInfoDto, distributionAmendModel, uw);
		}

	}

	private void bindApplicableConditionsSets(DAADealInfoDto daaDealInfoDto,
			DistributionAmendModel DistributionAmendModel, DistAmdUWPrtcpntModel uw) {

		Long prntDealSysSeq = null;
		Long prntDealType = null;

		switch (DistributionAmendModel.getPrntDlType().toUpperCase()) {
		case "T":
			prntDealSysSeq = DistributionAmendModel.getTrxSysSeq();
			prntDealType = EnumDealType.T.getDealTypeSysSeq();
			break;
		case "PB":
			prntDealSysSeq = DistributionAmendModel.getTrxPbSysSeq();
			prntDealType = EnumDealType.PB.getDealTypeSysSeq();
			break;
		case "TA":
			prntDealSysSeq = DistributionAmendModel.getTrxAmdSysSeq();
			prntDealType = EnumDealType.TA.getDealTypeSysSeq();
			break;
		case "PBA":
			prntDealSysSeq = DistributionAmendModel.getTrxPbAmdSysSeq();
			prntDealType = EnumDealType.PBA.getDealTypeSysSeq();
			break;

		default:
			break;
		}

		daaDealInfoDto.setAgrLimitSysSeq(DistributionAmendModel.getAgrmtSysSeq());
		daaDealInfoDto.setContingentDist(
				(DistributionAmendModel.getDistType() == EnumDistType.Contingent.getDistType() ? true : false));
		List<ContingentConditionSetModel> conditionSets = (List<ContingentConditionSetModel>) distComputations
				.AssociateContingentExtConditionSet(prntDealSysSeq, prntDealType,
						DistributionAmendModel.getAgrmtSysSeq().longValue(), uw.getUwCpSysSeq());
		if (conditionSets == null) {
			throw new CorrCustomException("distAmend.contingent.notmatched",
					new String[] { DistributionAmendModel.getAgrmtSysSeq().toString(), uw.getUwCpSysSeq().toString() });
		}
		daaDealInfoDto.setUwConditionSets(conditionSets);
	}

	private void fillLimitEntitiesInfo(DAADealInfoDto daaDealInfoDto, DistributionAmendModel DistributionAmendModel,
			DistAmdUWPrtcpntModel uw) {

		Long prntDealSysSeq = null;
		Long prntDealType = null;
		Long prodSysSeq = null;
		Long lgdSysSeq = null;

		switch (DistributionAmendModel.getPrntDlType().toUpperCase()) {
		case "T":
			prntDealSysSeq = DistributionAmendModel.getTrxSysSeq();
			prntDealType = EnumDealType.T.getDealTypeSysSeq();
			prodSysSeq = transRepository.getTransProduct(prntDealSysSeq);
			lgdSysSeq = transRepository.getTransLgd(prntDealSysSeq);
			break;
		case "PB":
			prntDealSysSeq = DistributionAmendModel.getTrxPbSysSeq();
			prntDealType = EnumDealType.PB.getDealTypeSysSeq();
			prodSysSeq = pbRepository.getTransProduct(prntDealSysSeq);
			lgdSysSeq = pbRepository.getPartBoughtLgd(prntDealSysSeq);
			break;
		case "TA":
			prntDealSysSeq = DistributionAmendModel.getTrxAmdSysSeq();
			prntDealType = EnumDealType.TA.getDealTypeSysSeq();
			break;
		case "PBA":
			prntDealSysSeq = DistributionAmendModel.getTrxPbAmdSysSeq();
			prntDealType = EnumDealType.PBA.getDealTypeSysSeq();
			break;

		default:
			break;
		}

		// Product
		DealEntityValueBasedOnActor limitEntity_PD = new DealEntityValueBasedOnActor();
		limitEntity_PD.setActorBased(false);
		// limitEntity_PD.setEntityValue(DistributionAmendModel.getProdSysSeq());
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PD.getLimitEntitySysSeq(), limitEntity_PD);

		// CustomerTier
		DealEntityValueBasedOnActor limitEntity_CT = new DealEntityValueBasedOnActor();
		limitEntity_CT.setActorBased(true);
		if (DistributionAmendModel.getDistType() != EnumDistType.Contingent.getDistType()) {
			limitEntity_CT.setEntityValue_CP(DistributionAmendModel.getCpCbtierSysSeq());
			limitEntity_CT.setEntityValue_CUST(DistributionAmendModel.getCustCbtierSysSeq());
			limitEntity_CT.setEntityValue_PCP(DistributionAmendModel.getPcpCbtierSysSeq());
			limitEntity_CT.setEntityValue_DCR(DistributionAmendModel.getDcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR(DistributionAmendModel.getIcrCbtierSysSeq());
			limitEntity_CT.setEntityValue_ICR2(DistributionAmendModel.getIcr2CbtierSysSeq());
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

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, DistributionAmendModel DistributionAmendModel,
			DistAmdUWPrtcpntModel uw) {

		if (DistributionAmendModel.getDistType() != EnumDistType.Contingent.getDistType()) {
			daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), DistributionAmendModel.getCpSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(),
					DistributionAmendModel.getCustSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(),
					DistributionAmendModel.getPcpSysSeq());

			daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(),
					DistributionAmendModel.getDcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(),
					DistributionAmendModel.getIcrSysSeq());
			daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(),
					DistributionAmendModel.getIcr2SysSeq());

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

//	private void fillViolationDealInfoDto(ViolationDealInfoDto violationDealInfoDto,
//			DistributionAmendOptimizedDetailDto pvoDistDto) {
//
//		violationDealInfoDto.setDealSysSeq(pvoDistDto.getSysSeq());
//		violationDealInfoDto.setDealType(EnumDealType.DA.getDealTypeSysSeq());
//
//		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_TRUE);
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		UserPrinciple userObj = (UserPrinciple) authentication.getPrincipal();
//		violationDealInfoDto.setUserSysSeq(userObj.getId());
//
//		violationDealInfoDto.setIsExternalApproval(GlobalConstants.BYTE_FALSE);
//		violationDealInfoDto.setDealStatus(pvoDistDto.getStatus());
//		violationDealInfoDto.setIsOverride(GlobalConstants.BYTE_FALSE);
//		violationDealInfoDto.setDealContrRefNo(pvoDistDto.getDistAmendRefNo());
//		violationDealInfoDto.setDealAmt(pvoDistDto.getAmount());
//		violationDealInfoDto.setDealAmtCV(pvoDistDto.getAmountCv());
//		violationDealInfoDto.setDealBalanceAmt(pvoDistDto.getBalAmount());
//		violationDealInfoDto.setDealBalanceAmtCV(pvoDistDto.getBalAmountCv());
//		violationDealInfoDto.setDealMatDate(pvoDistDto.getMatDate());
//		violationDealInfoDto.setDealStartDate(pvoDistDto.getMatDate());
//		violationDealInfoDto.setDealCcySysSeq(pvoDistDto.getCcySysSeq());
//
//		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.T, pvoDistDto.getStDate(),
//				pvoDistDto.getMatDate());
//		violationDealInfoDto.setDealTenor(dealTenor);
//
//	}

	public boolean blockunBlockParentAppDistEffect(DistributionAmendOptimizedDetailDto pvodistDto, boolean isBlock) {
		// DistributionAmendModel distModel =
		// getDetail(objModel.getLongData().get("sysSeq"));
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

		DistributionAmendOptimizedDetailDto bidDealOptzDto = getDistAmendOptimizedDetailBySysSeq(bidSysSeq);

		applyPaymentEffect(bidDealOptzDto.getSysSeq(), EnumDealType.DA, bidDealOptzDto.getPrntDealSysSeq(),
				bidDealOptzDto.getPrntDealTypeSysSeq(), bidDealOptzDto.getLeSysSeq(), bidDealOptzDto.getVersionNo(),
				bidDealOptzDto.getLstActnStatus(), detachAmt, detachAmtCV, /* callFromPayment */0,
				/* CallFromMature */ 0);

		distAmendRepository.setCreditDetached(creditSysSeq);

	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void applyPaymentEffect(Long pvlDistSysSeq, EnumDealType pveDealType, Long pvlPrntDealSysSeq,
			Long PrntDealTypeSysSeq, Long pvlLeSysSeq, int pviVersionNo, Long pvlLstActnStatus,
			BigDecimal pvbPaymentAmt, BigDecimal pvbPaymentAmtCV, int pviCallFromPayment, int pviCallFromMature) {

		this.blockUnBlockDeal(pvlDistSysSeq, pveDealType, pvlPrntDealSysSeq, pvlLeSysSeq, pviVersionNo,
				pvlLstActnStatus, false);

		if (pviCallFromPayment == 1) {

			dealActionTransDistribution.updatePaymentExposures(pvlDistSysSeq, pvbPaymentAmt, pvbPaymentAmtCV);

			distAmendRepository.updateDealBalanceAndEffectsFromPayment(pvlDistSysSeq, pvbPaymentAmt, pvbPaymentAmtCV);

		} else {
			distAmendRepository.updateBidDealBalanceAndDetachAmount(pvlDistSysSeq, pvbPaymentAmt, pvbPaymentAmtCV);
		}

		if (pvlPrntDealSysSeq.longValue() == EnumDealType.T.getDealTypeSysSeq()) {
			transRepository.updateDealDistEffectsFromPayment(pvlPrntDealSysSeq, pvbPaymentAmt, pvbPaymentAmtCV);
		} else if (pvlPrntDealSysSeq.longValue() == EnumDealType.PB.getDealTypeSysSeq()) {
			pbRepository.updateDealDistEffectsFromPayment(pvlPrntDealSysSeq, pvbPaymentAmt, pvbPaymentAmtCV);
		}

		this.blockUnBlockDeal(pvlDistSysSeq, pveDealType, pvlPrntDealSysSeq, pvlLeSysSeq, pviVersionNo,
				pvlLstActnStatus, true);

	}

	public int updateStatusToPaid(DistributionAmendModel DistributionAmendModel) {
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;
		int i = distAmendRepository.updateAllStatuses(DistributionAmendModel.getSysSeq(),
				enmNextStatus.getStatusIdInt(), enmNextStatus.getStatusId(), DistributionAmendModel.getLstActnStatus());
		return i;

	}

	public List<DistInfoDto> getDistAmendByTransSysSeq(Long transSysSeq) {
		return distAmendRepository.findAllDistAmendInfoDtoByTrxSysSeq(transSysSeq);
	}

	public List<DistInfoDto> getDistByPBSysSeq(Long pbSysSeq) {
		return distAmendRepository.findAllDistAmendInfoDtoByTrxPbSysSeq(pbSysSeq);
	}

	public boolean callPaidActionOnDistFromPayment(List<DistInfoDto> distInfoDto) {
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
			longData.put("secStatus", t.getSecStatus());
			intData.put("versionNo", t.getVersionNo());
			dealActionReqModel.setLongData(longData);
			dealActionReqModel.setIntData(intData);

			switch (t.getLstActnStatus().intValue()) {
			case ConstSysStatus.Booked:
				paid(t.getDealSysSeq(), EnumDealType.DA, t.getVersionNo(), dealActionReqModel);
				break;

			case ConstSysStatus.Approved:
				cancel(t.getDealSysSeq(), EnumDealType.DA, t.getVersionNo(), dealActionReqModel);
				break;

			case ConstSysStatus.Submitted:
				decline(t.getDealSysSeq(), EnumDealType.DA, t.getVersionNo(), dealActionReqModel);
				break;
			}
		});

		return true;
	}

	// Set DTO Value islock = 1 otherwise 0
	public int getIsLockExists(long sysSeq) {
		if (distAmendRepository.isLockExists(sysSeq)) {
			return 1;
		}
		return 0;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DistributionAmendLookupDto> fillDistributionAmendLookupDto(long dealSysSeq, Pageable pageable) {

		// List<Long> listOfStatusToFilterData = new ArrayList<Long>(Arrays.asList(10L,
		// 600L, 180L, 400L, 410L));
		// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
//		Page<DistributionAmendLookupDto> DistributionAmendLookupDto = distAmendRepository.fetchDistributionLookupByDeal(dealSysSeq,
//				listOfStatusToFilterData, pageable);

		List<Integer> listOfStatusToFilterData;
		listOfStatusToFilterData = statusModePolicyService.getStatusModelPolicyList(
				EnumStatusModePolicy.DistLookUpForPendingNotification.getStatusModePolicyCode());
		Page<DistributionAmendLookupDto> DistributionAmendLookupDto = distAmendRepository
				.fetchDistributionAmendLookupByDeal(dealSysSeq, listOfStatusToFilterData, pageable);

		return DistributionAmendLookupDto;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public EnmPrivType checkDistAmendExists(Long prntDealSysSeq, long pvlDealType) {
		List<DistInfoDto> distributions = new ArrayList<DistInfoDto>();
		if (pvlDealType == EnumDealType.T.getDealTypeSysSeq()) {
			distributions = distAmendRepository.findAllDistAmendInfoDtoByTrxSysSeq(prntDealSysSeq);
		} else {
			distributions = distAmendRepository.findAllDistAmendInfoDtoByTrxPbSysSeq(prntDealSysSeq);
		}

		return DistAmendBusVldtion.vldPaymentRecieve(prntDealSysSeq, distributions);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public DistributionAmendPaymentDto getDistAmendPaymentData(Long distSysSeq) {
		return distAmendRepository.getDistAmendPaymentData(distSysSeq);
	}

	public DistributionAmendOptimizedDetailDto getDistAmendOptimizedDetailBySysSeq(long sysSeq) {
		return distAmendRepository.getDistAmendOptimizedDetailBySysSeq(sysSeq);
	}

	public List<DistributionAmendOptimizedDetailDto> getDistAmendOptimizedDetailByTrxSysSeqAndStatusList(long trxSysSeq,
			List<Integer> statusList) {
		return distAmendRepository.getDistAmendOptimizedDetailByTrxSysSeqAndFilterStatus(trxSysSeq, statusList);
	}

	public List<DistributionAmendOptimizedDetailDto> getDistAmendOptimizedDetailByTrxPbSysSeqAndStatusList(
			long trxSysSeq, List<Integer> statusList) {
		return distAmendRepository.getDistAmendOptimizedDetailByTrxPbSysSeqAndFilterStatus(trxSysSeq, statusList);
	}

	public boolean CancellAll(List<DistributionAmendOptimizedDetailDto> distOptDtlList) {
		if (!distOptDtlList.isEmpty()) {
			distOptDtlList.forEach(t -> {
				this.cancel(t.getSysSeq(), EnumDealType.DA, t.getVersionNo(),
						createDAAdealRequestModelForChildActions(t));

			});
		}

		return true;
	}

	public boolean bookAllApprovedDist(List<DistributionAmendOptimizedDetailDto> distOptDtlList) {
		if (!distOptDtlList.isEmpty()) {
			distOptDtlList.forEach(t -> {
				this.book(t.getSysSeq(), EnumDealType.DA, t.getVersionNo(),
						createDAAdealRequestModelForChildActions(t));

			});
		}

		return true;
	}

	private DAAdealRequestModel createDAAdealRequestModelForChildActions(
			DistributionAmendOptimizedDetailDto pvoDistOptDtl) {

		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();

		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		Map<String, String> stringData = new HashMap<>();
		longData.put("sysSeq", pvoDistOptDtl.getSysSeq());
		longData.put("trxSysSeq",
				ConstDealType.getDealTypeIntConst(pvoDistOptDtl.getPrntDlType()) == ConstDealType.T
						? pvoDistOptDtl.getTrxSysSeq()
						: pvoDistOptDtl.getTrxPbSysSeq());
		longData.put("prntDealSysSeq",
				ConstDealType.getDealTypeIntConst(pvoDistOptDtl.getPrntDlType()) == ConstDealType.T
						? pvoDistOptDtl.getTrxSysSeq()
						: pvoDistOptDtl.getTrxPbSysSeq());
		// longData.put("prntDealSysSeq",ConstDealType.getDealTypeLongConst(pvoDistOptDtl.getPrntDlType()));
		stringData.put("prntDlType", pvoDistOptDtl.getPrntDlType());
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

	public Page<DistributionAmendGridDto> getDistAmendLookupOnParent(Long dealSysSeq, Long usrSysSeq, String dealType,
			Pageable pageable) {

		taskID = EnmSysTask.VIEW;
//		String dealTypeValue = dealType.getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq() ? "T" : "PB";
		Page<DistributionAmendGridDto> modelObjects = distAmendRepository.getDistAmendLookupForParent(dealSysSeq,
				usrSysSeq, dealType, pageable);
		return modelObjects;
	}
	
	public void updateDistAmendBalanceByCcyReval(Long distAmendSysSeq,BigDecimal avgRate) {
		
		distAmendRepository.updateDistAmendBalanceByCcyReval(distAmendSysSeq,avgRate);
		
	}
	
	

}
