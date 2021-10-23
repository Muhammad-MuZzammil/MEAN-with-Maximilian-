package com.corrtec.corrrisk.violations.common;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.cu.CUService;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.comment.CommentModel;
import com.corrtec.corrrisk.common.comment.CommentService;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationBaseService;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationRepository;
import com.corrtec.corrrisk.violations.common.dtos.OverrideInfoDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Component
public class ViolationsBase<T extends DAADealActorModel, U extends LimitMasterViolationModel, V extends LimitDetailViolationModel, X extends DAADealActorModel, Y extends LimitMasterViolationModel, Z extends LimitDetailViolationModel> {

	private DealViolationBaseService<T, U, V> custLimitViolationService;
	private DealViolationBaseService<X, Y, Z> ctryLimitViolationService;

	@Autowired
	private CUService cuService;

	@Autowired
	private CommentService commentService;
	
	@Autowired
	private DealViolationRepository dealViolationRepository;

	@Autowired
	protected WfLimitCheckRuleService wfLimitCheckRuleService;
	
	@Autowired
	protected AutoApprovalRoutineRepository autoAppRoutineRepository;

	public ViolationsBase() {

	}

	public ViolationsBase(DealViolationBaseService<T, U, V> custLimitViolationService,
			DealViolationBaseService<X, Y, Z> ctryLimitViolationService,
			AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		this.custLimitViolationService = custLimitViolationService;
		this.ctryLimitViolationService = ctryLimitViolationService;
		this.autoAppRoutineRepository = autoAppRoutineRepository;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public boolean checkAndSaveViolations(ViolationDealInfoDto violationDealInfoDto,
			DealViolationModel dealViolationModel) {

		Long userCUSysSeq = cuService.getCUSysSeqForUser(violationDealInfoDto.getUserSysSeq());
		violationDealInfoDto.setUserCUSysSeq(userCUSysSeq);

		List<WfLimitCheckRuleModel> wfLimitCheckRuleModels = wfLimitCheckRuleService
				.findLimitCheckRules(violationDealInfoDto.getDealActionSysSeq());

		// If the Excess checking workflow is invoked from the Auto Approval service then fetch the
		// Auto Approval routines (which would be INTESECT with the Wf Limit check routine)
		//if (violationDealInfoDto.getAutoApprovalRuleSysSeq() != null) {
			
		//	List<AutoApprovalRoutineModel> autoAppRuleRoutines = autoAppRoutineRepository.findAllByAutoApprovalRuleSysSeq(violationDealInfoDto.getAutoApprovalRuleSysSeq());
			
			// If there is at least one rule defined for the current stp / auto approaval rule 
		//	if (autoAppRuleRoutines.size() >= 1) {
				//TODO: Apply the filter to reduce the routines in wfLimitCheckRuleModels as per the autoAppRuleRoutines
				
				//wfLimitCheckRuleModels.removeIf(filter);
				/*
				//Dummy code to check each member of the WfLimitCheckRuleModel List with the first (0th) member of the AutoApprovalRoutine List 
				List<WfLimitCheckRuleModel> wfLimitCheckRuleModelsFiltered = wfLimitCheckRuleModels
							.stream()
							.filter(s -> s.getWfLmtCheckRoutine().getLcRoutineDescr().contains(autoAppRuleRoutines.get(0).getWfLimitCheckRoutineModel().getLcRoutineDescr()))
							.collect(Collectors.toList());
				*/
				
		//	}
			
			// If there is no rule defined for the current stp / auto approaval rule then delete / remove
			// ALL the routines from the wfLimitCheckRuleModels
			//else if (autoAppRuleRoutines.size() == 0) {
				//TODO: Apply the filter to reduce the routines in wfLimitCheckRuleModels as per the autoAppRuleRoutines  
			//}
		//}
		
		// set properties for dealViolationModel.
		dealViolationModel.setApprComments(violationDealInfoDto.getComments());
		dealViolationModel.setActionDate(new Date());
		dealViolationModel.setDealActionSysSeq(violationDealInfoDto.getDealActionSysSeq());
		dealViolationModel.setDealAmount(violationDealInfoDto.getDealAmt());
		dealViolationModel.setDealAmountCv(violationDealInfoDto.getDealAmtCV());
		dealViolationModel.setDealBalAmount(violationDealInfoDto.getDealBalanceAmt());
		dealViolationModel.setDealBalAmountCv(violationDealInfoDto.getDealBalanceAmtCV());
		dealViolationModel.setDealCcySysSeq(violationDealInfoDto.getDealCcySysSeq());
		dealViolationModel.setDealContrRefNo(violationDealInfoDto.getDealContrRefNo());
		dealViolationModel.setDealMatDate(violationDealInfoDto.getDealMatDate());
		dealViolationModel.setDealStartDate(violationDealInfoDto.getDealStartDate());
		dealViolationModel.setDealStatus(violationDealInfoDto.getDealStatus());
		dealViolationModel.setUserSysSeq(violationDealInfoDto.getUserSysSeq());
		dealViolationModel.setIsExtAppr(violationDealInfoDto.getIsExternalApproval());
		dealViolationModel.setExtApprComments(violationDealInfoDto.getExtApprComments());
		dealViolationModel.setIsOverride(violationDealInfoDto.getIsOverride());
		dealViolationModel.setIsReport(violationDealInfoDto.getIsReport());

		dealViolationModel = this.custLimitViolationService.checkViolations(violationDealInfoDto, dealViolationModel,
				wfLimitCheckRuleModels);
		dealViolationModel = this.ctryLimitViolationService.checkViolations(violationDealInfoDto, dealViolationModel,
				wfLimitCheckRuleModels);

		if (dealViolationModel.getDealViolationCustLimits().size() > 0
				|| dealViolationModel.getDealViolationCtryLimits().size() > 0
				|| dealViolationModel.getDealViolationPfLimits().size() > 0) {
			
			// Save the violations ONLY in the case of direct workflow call (i.e. NOT FROM the auto approval / stp module)
			if (violationDealInfoDto.getAutoApprovalRuleSysSeq() == null) {
				dealViolationRepository.save(dealViolationModel);
			}
			
			return true;
		} else {
			return false;
		}

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void overrideViolations(OverrideInfoDto overrideInfoDto, Long dealType, Long parentDealType, Long parentDealSysSeq, Long parentDealStatus) {

		Optional<DealViolationModel> dealViolationModel = dealViolationRepository
				.findById(overrideInfoDto.getDealViolationSysSeq());

		if (dealViolationModel.isPresent()) {
			dealViolationModel.get().setApprComments(overrideInfoDto.getComments());
			dealViolationModel.get().setIsOverride(overrideInfoDto.getOverride());
			dealViolationModel.get().setIsExtAppr(overrideInfoDto.getExtApprover());
			dealViolationModel.get().setExtApprComments(overrideInfoDto.getExternalComments());

			dealViolationRepository.save(dealViolationModel.get());

			CommentModel commentModel = new CommentModel();
			
			switch(dealType.intValue()) {
			case ConstDealType.T:
				commentModel.setParentDealSysSeq(dealViolationModel.get().getTrxSysSeq());
				commentModel.setParentDealType("T");
				commentModel.setParentDealStatus(dealViolationModel.get().getDealStatus());
				break;
			case ConstDealType.TA:
				commentModel.setChildDealType("TA");
				commentModel.setChildDealSysSeq(dealViolationModel.get().getTrxAmendSysSeq());
				commentModel.setChildDealStatus(dealViolationModel.get().getDealStatus());
				
				commentModel.setParentDealType("T");
				commentModel.setParentDealSysSeq(parentDealSysSeq);
				commentModel.setParentDealStatus(parentDealStatus);
				break;				
			case ConstDealType.PB:
				commentModel.setParentDealSysSeq(dealViolationModel.get().getTrxPbSysSeq());
				commentModel.setParentDealType("PB");
				commentModel.setParentDealStatus(dealViolationModel.get().getDealStatus());
				break;
			case ConstDealType.PBA:
				commentModel.setChildDealType("PBA");
				commentModel.setChildDealSysSeq(dealViolationModel.get().getTrxPbAmendSysSeq());
				commentModel.setChildDealStatus(dealViolationModel.get().getDealStatus());
				
				commentModel.setParentDealType("PB");
				commentModel.setParentDealSysSeq(parentDealSysSeq);
				commentModel.setParentDealStatus(parentDealStatus);
				break;				
				
			case ConstDealType.D:
				commentModel.setChildDealSysSeq(dealViolationModel.get().getTrxDistSysSeq());
				commentModel.setChildDealStatus(dealViolationModel.get().getDealStatus());
				commentModel.setChildDealType("D");
				
				if(parentDealType.equals(EnumDealType.T.getDealTypeSysSeq())) {
					commentModel.setParentDealSysSeq(parentDealSysSeq);
					commentModel.setParentDealType("T");
					commentModel.setParentDealStatus(parentDealStatus);

				} else if(parentDealType.equals(EnumDealType.PB.getDealTypeSysSeq())) {
					commentModel.setParentDealSysSeq(parentDealSysSeq);
					commentModel.setParentDealType("PB");
					commentModel.setParentDealStatus(parentDealStatus);
				} else if(parentDealType.equals(EnumDealType.TA.getDealTypeSysSeq())) {
					commentModel.setParentDealSysSeq(parentDealSysSeq);
					commentModel.setParentDealType("TA");
					commentModel.setParentDealStatus(parentDealStatus);
				}
					else if(parentDealType.equals(EnumDealType.PBA.getDealTypeSysSeq())) {
						commentModel.setParentDealSysSeq(parentDealSysSeq);
						commentModel.setParentDealType("PBA");
						commentModel.setParentDealStatus(parentDealStatus);
				}
				
				break;
			default:
				break;
			}

			commentModel.setCommentStatus(EnmSysStatus.Entered.getStatusId());
			commentModel.setCommentText("Approver Comments: " + overrideInfoDto.getComments() + ", External Approver Comments :" + overrideInfoDto.getExternalComments());
			commentModel.setCommentTimeStamp(dealViolationModel.get().getActionDate());
			commentModel.setCommentType(1); 
			commentModel.setCommentUserSysSeq(dealViolationModel.get().getUserSysSeq());
			commentService.addCommentFromViolationOverride(commentModel);

		} else {
			throw new CorrCustomException("lc.violationNotFound",
					new String[] { String.valueOf(overrideInfoDto.getDealViolationSysSeq()) });
		}

	}

}
