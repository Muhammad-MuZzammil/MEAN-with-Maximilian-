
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.menu.MenuService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.setup.product.ProductService;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.StatusListDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.partboughtammendment.daa.DAATransPartBoughtAmend;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentDetailGridDto;
import com.corrtec.corrrisk.partbought.EffectCompareDto;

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
	@Autowired
	private Environment env;
	@Autowired
	public PartBoughtAmmendmentService(PartBoughtAmmendmentRepository partBoughtAmmendmentRepository
			,TransLogService transLogger,ProductService productService,PartBoughtAmmendmentBusinessValidations partBoughtAmmendmentBusinessValidations
			,PartBoughtAmmendmentComputations partBoughtAmmendmentComputations,PartBoughtAmmendmentDataValidations partBoughtAmmendmentDataValidations
			,MenuService menuService,DAATransPartBoughtAmend daaTransPartBoughtAmend
			) {
		this.partBoughtAmmendmentRepository = partBoughtAmmendmentRepository;
		this.transLogger = transLogger;
		this.productService = productService;
		this.partBoughtAmmendmentBusinessValidations = partBoughtAmmendmentBusinessValidations;
		this.partBoughtAmmendmentComputations = partBoughtAmmendmentComputations;
		this.partBoughtAmmendmentDataValidations = partBoughtAmmendmentDataValidations;
		this.menuService = menuService;
		this.daaTransPartBoughtAmend=daaTransPartBoughtAmend;
		tableID= EnmSysTable.PARTICIPATION_AMEND;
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
	
    ////////////////AMEND EFFECT COMPARE	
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
		
		if(objModel.getIsBidDeal() == 0 && objModel.getBidTrxSysSeq() != null)
		{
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
			 * COMMENT ADDED BY - Asad Sheikh
			 * IMPORTANT - Please don't remove the following call to .updateTempDataInPartBought()
			 * method. This method does not alter the state of the Trx record, it is only a dummy
			 * update in database (through JPQL) which will force Hibernate to write the data into 
			 * the database. (Although the DB Transaction would be committed later at the end of method).
			 * ---
			 * This is a MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this newly
			 * added / updated Trx record. 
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
			 * COMMENT ADDED BY - Asad Sheikh
			 * IMPORTANT - Please don't remove the following call to .updateTempDataInPartBought()
			 * method. This method does not alter the state of the Trx record, it is only a dummy
			 * update in database (through JPQL) which will force Hibernate to write the data into 
			 * the database. (Although the DB Transaction would be committed later at the end of method).
			 * ---
			 * This is a MUST-TO-DO step otherwise, the Rule Engine DB procedures (which are called
			 * through .AssociatePortfolioCaps() method below would not be able to see this newly
			 * added / updated Trx record. 
			 */
			int iRecords = partBoughtAmmendmentRepository.updateTempDataInPartBought(objModel.getSysSeq());
			
			// Using Rule Engine to bind Portfolio Caps with the deal (using Rule Engine)
			Iterable<PortfolioLimitModel> dealPortfolioLimit = partBoughtAmmendmentComputations
			 .AssociatePortfolioCaps(modelObject.getSysSeq(), (int) ConstDealType.PBA);

			// fetching the sysSeq of the newly added record
			long sysSeq = this.getSysSeq(modelObject);
//			List<PortfolioLimitModel> pfModel = portfolioLimitRepository.findAllBySysSeq(Long.valueOf("195215"));
			if (modelObject != null) {
				if(modelObject.getIsResrvLmt() == 0) {
					System.out.println("DAA-TRANSPB-MODIFY-START");
					DAADealInfoDto daaDealInfoDto = new DAADealInfoDto();
					fillDAADealInfoDto(daaDealInfoDto, modelObject, (List<PortfolioLimitModel>) dealPortfolioLimit);
					daaTransPartBoughtAmend.deleteDAA(daaDealInfoDto);
					daaTransPartBoughtAmend.createDAA(daaDealInfoDto);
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
//			PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtAmmendmentRepository.findPbFieldsForGenerateMsg(objModel.getSysSeq());
//			DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//
//			fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
//			messageService.generateMessage(objModel.getSysSeq(), (int) EnumDealType.PB.getDealTypeSysSeq(),
//					taskID.getTaskID(), EnmSysStatus.Modified.getStatusId(), dealTokenValuesDto);
//			System.out.println("==========End Message Generaion==========");
			return modelObject;
		} else {
			return null;
		}
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(long partBoughtId, int versionNo) {
		taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//		messageService.deleteEmailMsgsForPartBought(partBoughtId); // delete partbought msgs of this sysseq from DB
																	// (Table: CORRRISKADMIN.DL_ACTION_MSG)

		if (!partBoughtAmmendmentRepository.existsById(partBoughtId))
			throw new CorrCustomException("partBought.PartBoughtNotFound", null);

		PartBoughtAmmendmentModel pbModel = getDetail(partBoughtId);
		
		if(pbModel.getIsResrvLmt() == 1)
		{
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

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PB, partBoughtAmmendmentModel.getPurchaseDate(),
				partBoughtAmmendmentModel.getPurchaseMatDate());
		daaDealInfoDto.setDealTenor(dealTenor);
		
		daaDealInfoDto.setDealType(EnumDealType.PB.getDealTypeSysSeq());
		daaDealInfoDto.setIncidentalDealIndicator(partBoughtAmmendmentModel.getIncdntDlIndctr());
		daaDealInfoDto.setLegalEntitySysSeq(partBoughtAmmendmentModel.getLeSysSeq());
		daaDealInfoDto.setCuSysSeq(partBoughtAmmendmentModel.getCuSysSeq() == null ? 0 : partBoughtAmmendmentModel.getCuSysSeq());
		daaDealInfoDto.setDealBalanceAmt(partBoughtAmmendmentModel.getPurchaseAmount());
		daaDealInfoDto.setDealBalanceAmtCV(partBoughtAmmendmentModel.getPurchaseAmountCv());
		daaDealInfoDto.setMaxDealAmt(partBoughtAmmendmentModel.getPurchaseAmount());
		daaDealInfoDto.setMaxDealAmtCV(partBoughtAmmendmentModel.getPurchaseAmountCv());

		daaDealInfoDto.setCumCollateralAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumCollateralAmtCV(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmt(BigDecimal.ZERO);
		daaDealInfoDto.setCumGuarantorAmtCV(BigDecimal.ZERO);

	}

	private void fillActorsInfo(DAADealInfoDto daaDealInfoDto, PartBoughtAmmendmentModel partBoughtAmmendmentModel,
			List<PortfolioLimitModel> dealPortfolioLimit) {
		daaDealInfoDto.getActors().put(EnumActorType.CP.getActorTypeSysSeq(), partBoughtAmmendmentModel.getCpSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.CUST.getActorTypeSysSeq(), partBoughtAmmendmentModel.getCustSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.PCP.getActorTypeSysSeq(), partBoughtAmmendmentModel.getPcpSysSeq());

		daaDealInfoDto.getActors().put(EnumActorType.DCR.getActorTypeSysSeq(), partBoughtAmmendmentModel.getDcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR.getActorTypeSysSeq(), partBoughtAmmendmentModel.getIcrSysSeq());
		daaDealInfoDto.getActors().put(EnumActorType.ICR2.getActorTypeSysSeq(), partBoughtAmmendmentModel.getIcr2SysSeq());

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
		 DealEntityValueBasedOnActor limitEntity_LG = new
		 DealEntityValueBasedOnActor();
		 limitEntity_LG.setActorBased(false);
		 limitEntity_LG.setEntityValue(partBoughtAmmendmentModel.getLgdSysSeq());
		 daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.LG.getLimitEntitySysSeq(),
		 limitEntity_LG);
		//
		DealEntityValueBasedOnActor limitEntity_PC = new DealEntityValueBasedOnActor();
		limitEntity_PC.setActorBased(false);
		limitEntity_PC.setEntityValue((long) productService.getProductTypeSysSeq(partBoughtAmmendmentModel.getProdSysSeq()));
		daaDealInfoDto.getDealLimitEntities().put(EnumLimitEntity.PC.getLimitEntitySysSeq(), limitEntity_PC);

		// needs further filling.

		
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DetailScreenCountsDto getDetailScreenCountsTrxPbAmd(Long dealSysSeq) {
		PartBoughtAmmendmentOptimizedDetailDto optimizedDto = partBoughtAmmendmentRepository.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(dealSysSeq);
		DetailScreenCountsDto detailScreenCounts = partBoughtAmmendmentRepository.getDetailScreenCountsTrxPbAmd(dealSysSeq, optimizedDto.getParentPbSysSeq());
		return detailScreenCounts;

	}
	
	public List<PartBoughtAmmendmentOptimizedDetailDto> getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(
	Long pvlTrxSysSeq, List<Integer> unApprovedStatusList) {
		return partBoughtAmmendmentRepository.getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(pvlTrxSysSeq,
		unApprovedStatusList);

		}

	public Page<PartBoghtAmmendmentGridDto> getParentGrid(Pageable pageable, Integer menuSysSeq, Long userSysSeq,
			Long dealSysSeq) {
		return this.partBoughtAmmendmentRepository.fetchPartBoughtAmmendmentGridByParentID(dealSysSeq, userSysSeq, pageable);
	}
	
	
	public void updatePBAmendBalanceByPBSysSeqCcyReval(Long pbSysSeq,BigDecimal avgRate) {
		
		partBoughtAmmendmentRepository.updatePBAmendBalanceByPBSysSeqCcyReval(pbSysSeq,avgRate);
		
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransactionAmendmentDetailGridDto> getPbAmendDetailGrid(Long prntSysSeq) {

		EnmSysTask taskID = EnmSysTask.VIEW;

		List<TransactionAmendmentDetailGridDto> modelObjects = partBoughtAmmendmentRepository
				.fetchPartBoughtAmendDetailGridByPrntSysSeq(prntSysSeq);

		return modelObjects;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<DealLookupGrid> getParentLookupGrid(Pageable pageable, Long parentSysSeq, Long dealSysSeq,int isDetached) {
		
		Page<DealLookupGrid> modelObjects = partBoughtAmmendmentRepository.getParentLookupGrid(dealSysSeq, parentSysSeq, isDetached,pageable);

		return modelObjects;
	}
	
}
