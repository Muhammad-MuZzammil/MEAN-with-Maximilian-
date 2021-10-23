/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition.AutoApprovalConditionRepository;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition.AutoApprovalConditionSetRepository;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.autoapprovalrule.dealautoapprovalaudit.DealAutoApprovalAuditModel;
import com.corrtec.corrrisk.autoapprovalrule.dealautoapprovalaudit.DealAutoApprovalAuditRepository;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.dealaction.partbought.DealActionPartBought;
import com.corrtec.corrrisk.dealaction.transaction.DealActionTrans;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtMsgTokenDto;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationService;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * Portfolio Limit - Service class for performing CRUD operations as well as
 * invoking rule engine classes.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.AutoApprovalRuleUVModel
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.AutoApprovalRuleModel
 * @see com.corrtec.core.limits.base.LimitBaseService
 */

@Service
public class AutoApprovalRuleService extends BaseService<AutoApprovalRuleModel> {
	
	
	private TransactionService transactionService;
	private MessageService messageService;
	private AutoApprovalRuleRepository autoAppRuleRepository;
	private AutoApprovalRuleMapper autoAppRuleMapper;
	private RuleEngineExecutorRepository ruleEngineExecutorRepository;
	private TransactionRepository transRepository;
	private PartBoughtRepository partBoughtRepository;
	private DealAutoApprovalAuditRepository dealAutoAppAuditRepository;
	private AutoApprovalRoutineRepository autoApprovalRoutineRepository;
	

	private DealViolationService dealViolationService;
	private DealActionTrans dealActionTrans;
	private DealActionPartBought dealActionPartBought;
	
	private AutoApprovalConditionSetRepository autoApprovalConditionSetRepository;
	private AutoApprovalConditionRepository autoApprovalConditionRepository;
	
	private TransactionService transService;
	private PartBoughtService partBoughtService;

	private TransLogService transLogger;

	@Autowired
	public AutoApprovalRuleService(AutoApprovalRuleRepository autoAppRuleRepository,
			AutoApprovalRuleMapper autoAppRuleMapper, @Qualifier("setupLogService") ILoggerService logger,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo,
			DealViolationService dealViolationService, DealActionTrans dealActionTrans,
			DealActionPartBought dealActionPartBought, TransactionRepository trxRepository,
			PartBoughtRepository pBoughtRepository, TransLogService trxLogger,
			DealAutoApprovalAuditRepository dealAutoAppAuditRepository,
			TransactionService transService, PartBoughtService partBoughtService,
			AutoApprovalConditionSetRepository autoApprovalConditionSetRepository,
			AutoApprovalConditionRepository autoApprovalConditionRepository,
			AutoApprovalRoutineRepository autoApprovalRoutineRepository,MessageService messageService,
			TransactionService transactionService
			) {

		super(autoAppRuleRepository, logger);
		this.autoApprovalConditionRepository =autoApprovalConditionRepository;
		this.autoApprovalConditionSetRepository =autoApprovalConditionSetRepository;
		this.autoAppRuleRepository = autoAppRuleRepository;
		this.autoAppRuleMapper = autoAppRuleMapper;
		this.ruleEngineExecutorRepository = ruleExecutorRepo;
		this.dealActionTrans = dealActionTrans;
		this.dealActionPartBought = dealActionPartBought;
		this.transRepository = trxRepository;
		this.partBoughtRepository = pBoughtRepository;
		this.transLogger = trxLogger;
		this.dealAutoAppAuditRepository = dealAutoAppAuditRepository;
		this.dealViolationService = dealViolationService;
		this.transService = transService;
		this.partBoughtService = partBoughtService;
		this.autoApprovalRoutineRepository = autoApprovalRoutineRepository;
		this.messageService=messageService;
		this.transactionService=transactionService;
		this.tableID = EnmSysTable.AUTO_APPROVAL; // Setting base class's TableID / ModuleID for audit logging
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<AutoApprovalRuleGridDto> getAutoApprovalRuleGrid(Pageable pageable) {

		taskID = EnmSysTask.VIEW;
		Page<AutoApprovalRuleGridDto> retObject = autoAppRuleRepository.getAutoApprovalRuleModelGrid(pageable);

		return retObject;
	}

	/**
	 * This method has been specially written because the base class has no verify
	 * method and this STP / Auto Approval rule requires special logic to be
	 * implemented (generation of where clause) which is not found anywhere in the
	 * system.
	 * 
	 * @param sysSeq
	 * @param versionNo
	 * @return
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AutoApprovalRuleModel verify(long sysSeq, int versionNo) {

		AutoApprovalRuleModel returnedModel = super.updateStatus(sysSeq, versionNo, EnmSysTask.VERIFY,
				EnmSysStatus.Verified);

		// A private method call to generate and update Auto Approval Where Clause
		// through, Rule Engine DB procedures
		GenerateAndUpdateAutoApprovalWhereClause(sysSeq);

		return returnedModel;

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long id, int versionNo) {

		// TODO: Add code to delete stp routine and stp conditions and condition sets.
		AutoApprovalRuleModel autoAppRule = this.getDetail(id);
		if(autoAppRule.getStatus() == EnmSysStatus.Entered.getStatusId()) {
			

			
			List<Long> conditionSetSysSequences = (List<Long>)autoApprovalConditionSetRepository.findAllIdsByAutoApprovalRuleSysSeq(id);
			
			autoApprovalRoutineRepository.deleteByAutoApprovalRuleSysSeq(id);
			autoApprovalConditionRepository.deleteByCondSetSysSeq(conditionSetSysSequences);
			
			autoApprovalConditionSetRepository.deleteByAutoApprovalRuleSysSeq(id);
			super.delete(id, versionNo);
		}
//		else {
//			throw new CorrCustomException("Email parameters for protocol / port not set properly", null);
//		}

	}

	private void GenerateAndUpdateAutoApprovalWhereClause(long autoAppRuleSysSeq) {

		String whereClause = ruleEngineExecutorRepository.GenerateAutoApprovalRuleWhereClause(autoAppRuleSysSeq);

		@SuppressWarnings("unused")
		int ret = autoAppRuleRepository.updateAutoApprovalRuleModelWhereClause(autoAppRuleSysSeq, whereClause);

	}

	@Override
	public long getSysSeq(AutoApprovalRuleModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)

	}

	@Override
	public void setStatus(AutoApprovalRuleModel objModel, int s) {
		objModel.setStatus(s); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(AutoApprovalRuleModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(AutoApprovalRuleModel objModel) {
		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(AutoApprovalRuleModel objModel, int v) {
		objModel.setVersionNo(v); // This would set the versionNo of the model object)

	}

	/**
	 * This method adds trans log entries for operations records. (Transaction)
	 * 
	 * @param sysSeq   Transaction's numeric system sequence number.
	 * @param trxType  Always T here
	 * @param statusID Current status of the parent deal (Transaction)
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransSystemLog(long sysSeq, int dealTypeSysSeq, EnmSysStatus statusID) {

		Long parentRecordID = null;
		transLogger.addSystemLog(sysSeq, tableID, taskID, statusID, parentRecordID, dealTypeSysSeq);

	}

	/**
	 * This method is the master / main method for the execution of auto approval
	 * workflow. <br>
	 * For Credit Applications (i.e. which are linked to Bid Applications), it auto approves these
	 * deals because the parent Bid deal has been approved already.
	 * For normal transactions, It performs the following steps and returns a boolean 
	 * (TRUE / FALSE) based on the outcome of the auto approval process. <br>
	 * 1) Execute Auto Approval rule engine and check for at least one matching auto
	 * approval rule. <br>
	 * 2) If (1) returns any matching rule Then Execute the Limit Check workflow
	 * based on Entered --> Approved. <br>
	 * 3) If (2) is successful Then Execute Limit Blocking Workflow on Entered -->
	 * Approved. <br>
	 * 4) If (3) is successful Then Approve the deal by invoking the repository
	 * methods directly. <br>
	 * 5) If (4) is successful Then Register the entries in the
	 * (AUTO_APP_RULE_DEAL_LNK) table. <br>
	 * 6) Update isApprStp flag in the T/PB repository foe future reference.
	 * <b> IMPORTANT </b> The caller needs to skip all other routine steps if the
	 * auto approval is successful (result = TRUE). <br>
	 * <br>
	 * <b> It also throws an exception if it is encountered in any of the internal /
	 * called methods </b>
	 * 
	 * @param dealTypeSysSeq The deal type system sequence number.
	 * @param objModel       The Dto containing some crucial fields of the T/PB
	 *                       data.
	 * @param dealObjModel   Third parameter should be passed from the caller (it is
	 *                       the model object of the calling entity).
	 * @return A boolean representing the outcome of the Auto Approval / STP
	 *         process.
	 */
	private void generateMsgForTrxAutoApproval(Long dealTypeSysSeq,long dealSysSeq,EnmSysStatus enmToStatus ) {
		TransactionMsgTokenDto transactionMsgTokenDto = transRepository
				.findTrxFieldsForGenerateMsg(dealSysSeq);
		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//		
		this.transactionService.fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
		messageService.generateMessage(dealSysSeq,
				dealTypeSysSeq, taskID.getTaskID(),
				enmToStatus.getStatusId(), dealTokenValuesDto);
	}

	private void generateMsgForPbAutoApproval(Long dealTypeSysSeq,long dealSysSeq,EnmSysStatus enmToStatus ) {
		PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository
				.findPbFieldsForGenerateMsg(dealSysSeq);

		DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
//		(int) EnumDealType.PB.getDealTypeSysSeq(),
		this.partBoughtService.fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
		messageService.generateMessage(dealSysSeq,
				dealTypeSysSeq, taskID.getTaskID(),
				enmToStatus.getStatusId(), dealTokenValuesDto);
	}
	
	
	
	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public boolean executeAutoApprovalWorkflow(int dealTypeSysSeq, DAAdealRequestModel objModel, Object dealObjModel) {

		// By default, assuming that the STP / Auto Approval is not going to happen.
		boolean bFinalResult = false;
		boolean bBusinessCheckOk = false;
		boolean bAutoApprovalRuleMatchOk = false;
		boolean bExcessCheckOk = false;
		boolean bLimitBlockOk = false;
		boolean bUpdateStatusOk = false;
		boolean bAutoApprovalAuditLogOk = false;
		boolean bUpdateStpFlagOrAdjustParentBidLimit = false;

		Long autoApprovalRuleSysSeq = null;
		Long bidTrxSysSeq = null;
		
		EnumDealType dealType = null;
		EnmSysStatus enmFromStatus = EnmSysStatus.Entered;
		EnmSysStatus enmToStatus = EnmSysStatus.Approved;

		long dealSysSeq = objModel.getLongData().get("sysSeq");
		int isBidDeal = objModel.getIntData().get("isBidDeal");
		bidTrxSysSeq = objModel.getLongData().get("bidTrxSysSeq");
		
		taskID = EnmSysTask.APPROVE; // Setting taskID for auto approve logging in TransLog repository

		if (dealTypeSysSeq == ConstDealType.T) {
			dealType = EnumDealType.T;
			tableID = EnmSysTable.TRANSACTION; // Setting tableID for auto approve logging in TransLog repository
		} else if (dealTypeSysSeq == ConstDealType.PB) {
			dealType = EnumDealType.PB;
			tableID = EnmSysTable.PARTICIPATION; // Setting tableID for auto approve logging in TransLog repository
		}

		
		// 0 - 	Perform basic checks whether a deal is eligible for Auto approval / STP 
		// 		These are the preliminary checks to be performed even before matching any stp rule
		bBusinessCheckOk = performPreAutoApprovalBusinessChecks(objModel, bidTrxSysSeq, dealType, isBidDeal);
		

		// 1) FOR non-credit deal - Invoke Rule engine for selecting best applicable auto approval rule.
		if (bBusinessCheckOk) {
			
			if (bidTrxSysSeq == null) {
				autoApprovalRuleSysSeq = selectBestMatchAutoApprovalRule(dealTypeSysSeq, dealSysSeq);
				if (!autoApprovalRuleSysSeq.equals(-1L)) {
					bAutoApprovalRuleMatchOk = true;
				}
			}
			else {
				bAutoApprovalRuleMatchOk = true; //Assume this check is okay for Credit Type deals
			}
			
		}
		
		// 2) FOR non-credit deal - Invoke limit check / excess check module only 
		// in the case of a Best Match Auto Approval Rule
		if (bBusinessCheckOk) {
			
			if (bidTrxSysSeq == null) {
				if (bAutoApprovalRuleMatchOk) {
					bExcessCheckOk = executeAutoApprovalLimitCheckingWorkflow(dealObjModel, dealType, autoApprovalRuleSysSeq,
							enmFromStatus, enmToStatus);
				}
			}	
			else {
				bExcessCheckOk = true; //Assume this check is okay for Credit Type deals
			}
			
		}
		
		// 3) Invoke Limit Blocking Workflow on None --> Approved only in the case of
		// successful excess check OR in the case of a Credit deal (for which flag is forcibly set to TRUE).
		// In case of any single excess violation, stop the entire auto approval
		// process.
		if (bExcessCheckOk) {
			bLimitBlockOk = executeAutoApprovalLimitBlockingWorkflow(objModel, dealType, enmFromStatus, enmToStatus);
		}

		// 4) Invoke deal Approve by calling the repository methods directly and
		// updating the TransLog repository with appropriate taskID.
		if (bLimitBlockOk) {

			int rowCountSts;
			
			if (dealTypeSysSeq == ConstDealType.T) {

				//SET Status, Sec_Status, and LSTACTNSTATUS; all as Approved. (Just like a manual approval case scenario)
				rowCountSts = transRepository.updateAllStatuses(dealSysSeq, (int) enmToStatus.getStatusId(),
						enmToStatus.getStatusId(),enmToStatus.getStatusId()); 

				createTransSystemLog(dealSysSeq, ConstDealType.T, enmToStatus);
				generateMsgForTrxAutoApproval( (long) dealTypeSysSeq,dealSysSeq,enmToStatus);
				bUpdateStatusOk = true;
			} else if (dealTypeSysSeq == ConstDealType.PB) {
				//SET Status, Sec_Status, and LSTACTNSTATUS; all as Approved. (Just like a manual approval case scenario)	
				rowCountSts = partBoughtRepository.updateAllStatuses(dealSysSeq, (int) enmToStatus.getStatusId(),
						enmToStatus.getStatusId(), enmToStatus.getStatusId());

				createTransSystemLog(dealSysSeq, ConstDealType.PB, enmToStatus);
				generateMsgForPbAutoApproval( (long) dealTypeSysSeq,dealSysSeq,enmToStatus);
				bUpdateStatusOk = true;
			}

		}

		// 5) FOR non-credit deal - Invoke the Auto Approval Audit log, in case of 
		// successful status update in the repository. (T or PB)
		if (bBusinessCheckOk) {
			if (bidTrxSysSeq == null) {
				if (bUpdateStatusOk) {
					bAutoApprovalAuditLogOk = createAutoApprovalAuditEntry(dealTypeSysSeq, autoApprovalRuleSysSeq, dealSysSeq);
				}
			}
			else {
				bAutoApprovalAuditLogOk = true; //Assume this check is okay for Credit Type deals
			}
		}	
				
		// 6a) FOR non-credit deal - Update isApprStp flag in the T/PB repository foe future reference.
		if (bBusinessCheckOk) {	
			
			if (bidTrxSysSeq == null) {
				if (bAutoApprovalAuditLogOk) {
					
					int rowCountStp = 0;
					
					if (dealTypeSysSeq == ConstDealType.T) {
						
						rowCountStp = transRepository.updateAutoAppFlagAndValidityDate(dealSysSeq);
						
						//Adding SYSTEM User's log for Validity of Approval Date
						taskID = EnmSysTask.VALIDITY_OF_APPROVAL;
						createTransSystemLog(dealSysSeq, ConstDealType.T, enmToStatus);

						
					} else if (dealTypeSysSeq == ConstDealType.PB) {
						
						rowCountStp = partBoughtRepository.updateAutoAppFlagAndValidityDate(dealSysSeq);
						
						//Adding SYSTEM User's log for Validity of Approval Date
						taskID = EnmSysTask.VALIDITY_OF_APPROVAL;
						createTransSystemLog(dealSysSeq, ConstDealType.PB, enmToStatus);
						
					}
					
					if (rowCountStp > 0) {
						bUpdateStpFlagOrAdjustParentBidLimit = true;
					}
				}
			}
		
			// 6b) For credit deals, update the Detached Amount and other fields which are re-calculated and 
			// updated in the DETACH workflow 
			else { //if (bidTrxSysSeq !== null) 
				
				int rowCountStp = 0;
				
				if (dealTypeSysSeq == ConstDealType.T) {
					
					TransactionModel transactionModel = (TransactionModel) dealObjModel;
					transService.bidDetachWf(dealSysSeq, bidTrxSysSeq, transactionModel.getBalAmount(), transactionModel.getBalAmountCv());
					// this is related to bug 1892, with discussion Asad Bhai.
					rowCountStp = transRepository.updateAutoAppFlagAndValidityDate(dealSysSeq);
					bUpdateStpFlagOrAdjustParentBidLimit = true; //Assume this check is okay for Credit Type deals
					
				}
				else if (dealTypeSysSeq == ConstDealType.PB) {
					
					PartBoughtModel partBoughtModel = (PartBoughtModel) dealObjModel;
					partBoughtService.bidDetachWf(dealSysSeq, bidTrxSysSeq, partBoughtModel.getBalAmount(), partBoughtModel.getBalAmountCv());
					// this is related to bug 1892, with discussion Asad Bhai.
					rowCountStp = partBoughtRepository.updateAutoAppFlagAndValidityDate(dealSysSeq);
					bUpdateStpFlagOrAdjustParentBidLimit = true; //Assume this check is okay for Credit Type deals
					
				}
							
			}
		} // End of if (bBusinessCheckOk) 
		
		// FINALLY - Set the final result Ok if all steps are successful.
		if (bUpdateStpFlagOrAdjustParentBidLimit) {
			bFinalResult = true;
		}

		return bFinalResult;
	}

	/**
	 * This method performs basic business checks (like UOL check etc), Linked Distribution check etc
	 * before even applying the STP / Auto Approval rules matching.
	 * @param objModel
	 * @param bidTrxSysSeq
	 * @param dealType
	 * @param isBidDeal
	 */
	private boolean performPreAutoApprovalBusinessChecks(DAAdealRequestModel objModel, Long bidTrxSysSeq, EnumDealType dealType, int isBidDeal) {
		
		boolean bBusinessCheckOk;
		bBusinessCheckOk = true; //Assuming there is NO blocking business condition in first place
		
		// Business Check #1 - If it is Credit deal and the parent Bid deal has associated distributions
		if (dealType == EnumDealType.T) {
			if (!Objects.isNull(bidTrxSysSeq) && isBidDeal == 0 && transRepository.isDistExists(bidTrxSysSeq)) {
				bBusinessCheckOk = false;
			}
		}	
	
		// Business Check #1 - If it is Credit deal and the parent Bid deal has associated distributions
		else if (dealType == EnumDealType.PB ) {
			if (!Objects.isNull(bidTrxSysSeq) && isBidDeal == 0 && partBoughtRepository.isDistExists(bidTrxSysSeq)) {
				bBusinessCheckOk = false;
			}
		}
		
		return bBusinessCheckOk;
	}

	/**
	 * Add the auto approval audit entry in the DealAutoApprovalAuditRepository
	 * @param dealTypeSysSeq T or PB
	 * @param autoApprovalRuleSysSeq The applicable rule's system sequence number.
	 * @param dealSysSeq The deal (T or PB) system sequence number.
	 */
	private boolean createAutoApprovalAuditEntry(int dealTypeSysSeq, Long autoApprovalRuleSysSeq, long dealSysSeq) {

		boolean bAutoApprovalAuditLogOk = false;

		DealAutoApprovalAuditModel dealAutoAppAuditRowToBeAdded = new DealAutoApprovalAuditModel();
		AutoApprovalRuleModel autoAppRuleModel = autoAppRuleRepository.findById(autoApprovalRuleSysSeq).get();
		Date currentDate = new Date();

		// Setting appropriate values for the audit entry.
		dealAutoAppAuditRowToBeAdded.setActionDate(currentDate);

		dealAutoAppAuditRowToBeAdded.setDealSysSeq(dealSysSeq);
		dealAutoAppAuditRowToBeAdded.setDealTypeSysSeq(dealTypeSysSeq);

		dealAutoAppAuditRowToBeAdded.setAutoApprovalRuleSysSeq(autoAppRuleModel.getSysSeq());
		dealAutoAppAuditRowToBeAdded.setAutoApprovalRuleCode(autoAppRuleModel.getAutoApprovalRuleCode());
		dealAutoAppAuditRowToBeAdded.setAutoApprovalRuleDescr(autoAppRuleModel.getAutoApprovalRuleDescr());
		dealAutoAppAuditRowToBeAdded.setWhereClause(autoAppRuleModel.getWhereClause());
		dealAutoAppAuditRowToBeAdded.setWhereClauseDescr(autoAppRuleModel.getWhereClauseDescr());

		dealAutoAppAuditRowToBeAdded.setRoutinesListCodes("ALL");
		dealAutoAppAuditRowToBeAdded.setRoutinesListNames("ALL EXCESS CHECK ROUTINES EXECUTED");

		DealAutoApprovalAuditModel dealAutoAppAuditNewRow = dealAutoAppAuditRepository
				.save(dealAutoAppAuditRowToBeAdded);

		// In case of successful, audit entry - set the return value as true.
		if ((Long) dealAutoAppAuditNewRow.getSysSeq() != null) {
			bAutoApprovalAuditLogOk = true;
		}

		return bAutoApprovalAuditLogOk;
	}

	/**
	 * This method executes Limit Blocking Workflow on Entered --> Approved.
	 * 
	 * @param objModel
	 * @param dealType
	 * @param enmToStatus
	 */
	private boolean executeAutoApprovalLimitBlockingWorkflow(DAAdealRequestModel objModel, EnumDealType dealType,
			EnmSysStatus enmFromStatus, EnmSysStatus enmToStatus) {

		boolean bLimitBlockOk = false;

		// CODE TO INVOKE limit blocking workflow (From Entered --> Approved)
		if (dealType == EnumDealType.T) {
			bLimitBlockOk = dealActionTrans.doDealAction(objModel.getLongData().get("sysSeq"), dealType,
					objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
					enmFromStatus.getStatusId(), enmToStatus.getStatusId());
		} else if (dealType == EnumDealType.PB) {
			bLimitBlockOk = dealActionPartBought.approve(objModel.getLongData().get("sysSeq"), EnumDealType.PB,
					objModel.getLongData().get("leSysSeq"), objModel.getIntData().get("versionNo"),
					enmFromStatus.getStatusId(), enmToStatus.getStatusId());
		}

		return bLimitBlockOk;
	}

	/**
	 * @param dealObjModel
	 * @param bFinalResult
	 * @param autoApprovalRuleSysSeq
	 * @param enmFromStatus
	 * @param enmToStatus
	 * @return
	 */
	private boolean executeAutoApprovalLimitCheckingWorkflow(Object dealObjModel, EnumDealType eDealType,
			Long autoApprovalRuleSysSeq, EnmSysStatus enmFromStatus, EnmSysStatus enmToStatus) {

		boolean bExcessCheckOk = false;

		ViolationDealInfoDto violationDealInfoDto = new ViolationDealInfoDto();

		if (eDealType == EnumDealType.T) {
			TransactionModel transModel = (TransactionModel) dealObjModel;

			fillViolationDealInfoDtoTransactionStp(violationDealInfoDto, transModel, autoApprovalRuleSysSeq);
		} else if (eDealType == EnumDealType.PB) {
			PartBoughtModel transModel = (PartBoughtModel) dealObjModel;

			fillViolationDealInfoDtoPartBoughtStp(violationDealInfoDto, transModel, autoApprovalRuleSysSeq);
		}

		boolean isViolation = dealViolationService.executeLimitCheckingWorkflow(eDealType, enmFromStatus.getStatusId(),
				enmToStatus.getStatusId(), violationDealInfoDto);

		bExcessCheckOk = !isViolation; // This is an exclusive (NOT) boolean assignment.
		return bExcessCheckOk;
	}

	/**
	 * STP / Auto Approval process Step 1. 1) Execute Auto Approval rule engine and
	 * check for at least one matching auto approval rule.
	 * 
	 * @param dealTypeSysSeq Deal type system sequence number.
	 * @param dealSysSeq     Deal system sequence number.
	 * @return the system sequence of the the Best Match STP rule (in case of no
	 *         match, returns -1)
	 */
	private long selectBestMatchAutoApprovalRule(int dealTypeSysSeq, long dealSysSeq) {

		long autoApprovalRuleSysSeq = -1L;

		List<AutoApprovalRuleModel> applicableAutoAppRules = ruleEngineExecutorRepository
				.SearchApplicableAutoApprovalRuleBestMatch(dealSysSeq, dealTypeSysSeq);
		// At least one auto approval rule should match.
		if (applicableAutoAppRules.size() >= 1) {
			// The result set is ordered as per the rule priority and auto approval rule sys
			// seq (arbitrary selection).
			// Therefore, set the first rule as the applicable rule. (index = 0)
			autoApprovalRuleSysSeq = applicableAutoAppRules.get(0).getSysSeq();
		}

		return autoApprovalRuleSysSeq;
	}

	private void fillViolationDealInfoDtoTransactionStp(ViolationDealInfoDto violationDealInfoDto,
			TransactionModel transactionModel, long autoApprovalSysSeq) {

		violationDealInfoDto.setDealSysSeq(transactionModel.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.T.getDealTypeSysSeq());

		// IMPORTANT STEP - Set the applicable auto approval rule's system sequence
		// number
		violationDealInfoDto.setAutoApprovalRuleSysSeq(autoApprovalSysSeq);

		// The dealActionSysSeq as None --> Entered wf system sequence number would be
		// set the dealViolationService's main method
		// violationDealInfoDto.setDealActionSysSeq(dealActionSysSeq);

		violationDealInfoDto.setDealSysSeq(transactionModel.getSysSeq()); // 66429L
		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setUserSysSeq(2L); // TODO - fetch userid
		violationDealInfoDto.setDealStatus(transactionModel.getStatus());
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

	private void fillViolationDealInfoDtoPartBoughtStp(ViolationDealInfoDto violationDealInfoDto,
			PartBoughtModel partBoughtModel, long autoApprovalSysSeq) {

		violationDealInfoDto.setDealSysSeq(partBoughtModel.getSysSeq());
		violationDealInfoDto.setDealType(EnumDealType.PB.getDealTypeSysSeq());

		// IMPORTANT STEP - Set the applicable auto approval rule's system sequence
		// number
		violationDealInfoDto.setAutoApprovalRuleSysSeq(autoApprovalSysSeq);

		// The dealActionSysSeq as None --> Entered wf system sequence number would be
		// set the dealViolationService's main method
		// violationDealInfoDto.setDealActionSysSeq(dealActionSysSeq);

		violationDealInfoDto.setIsReport(GlobalConstants.BYTE_FALSE);
		violationDealInfoDto.setUserSysSeq(2L); // TODO - fetch userid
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

		final long dealTenor = CommonComputations.CalculateDealTenor(EnumDealType.PB, partBoughtModel.getStDate(),
				partBoughtModel.getMatDate());
		violationDealInfoDto.setDealTenor(dealTenor);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public DealAutoApprovalAuditModel getAutoApprovalAudit(long dealtypeid, long id) {
		
		DealAutoApprovalAuditModel dealAutoAppAuditModel = dealAutoAppAuditRepository.findByDealSysSeq(id); 
		return dealAutoAppAuditModel;
	}
	
	private String GetCurrentUserID() {

		// For calls from postman a default currentUserID is set - sgd. This is for
		// development purpose only.
		String currentUserID = "TAB";
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		// Check to confirm, if the user principle is (actually) authenticated or not
		if (!(auth instanceof AnonymousAuthenticationToken)) {
			currentUserID = auth.getName();
		}
		return currentUserID;

	}

	
}
