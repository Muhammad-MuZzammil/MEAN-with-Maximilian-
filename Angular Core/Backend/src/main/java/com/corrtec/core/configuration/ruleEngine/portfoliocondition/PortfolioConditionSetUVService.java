package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.base.LimitDetailBaseRepository;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVRepository;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetDetailDto;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetMapper;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetModel;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetRepository;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetUVModel;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetUVRepository;
import com.corrtec.core.exception.CorrCustomException;
/**
 * @author m. ali
 *
 */
@Service
public class PortfolioConditionSetUVService extends LimitBaseService<PortfolioConditionSetUVModel, PortfolioConditionSetModel> {

	@Autowired
	PortfolioConditionSetUVRepository portfolioConditionSetUVRepository;
	PortfolioConditionSetRepository portfolioConditionSetRepository;
	PortfolioConditionSetMapper portfolioConditionSetMapper;
	
	PortfolioLimitService portfolioService;
	
	@Autowired
	PortfolioLimitUVRepository portfolioLimitUVRepository;
	
	@Autowired
	public PortfolioConditionSetUVService(PortfolioConditionSetUVRepository portfolioConditionSetUVRepository,
			PortfolioConditionSetRepository portfolioConditionSetRepository,
			PortfolioConditionSetMapper portfolioConditionSetMapper, @Qualifier("limitLogService") ILoggerService logger,
			PortfolioLimitService portfolioService) {
		
		super(portfolioConditionSetUVRepository, portfolioConditionSetRepository, logger);
		
		this.portfolioConditionSetUVRepository = portfolioConditionSetUVRepository;
		this.portfolioConditionSetRepository = portfolioConditionSetRepository;
		this.portfolioConditionSetMapper = portfolioConditionSetMapper;
		this.portfolioService  = portfolioService;
		
		this.tableID = EnmSysTable.PORTFOLIO_LIMIT; // Setting base class's TableID / ModuleID for audit logging

	}
	
	
	
	@Override
	public long getSysSeq(PortfolioConditionSetUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PortfolioConditionSetUVModel objModel, int s) {
		
	}

	@Override
	public int getStatus(PortfolioConditionSetUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(PortfolioConditionSetUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(PortfolioConditionSetUVModel objModel, int v) {
		
	}

	@Override
	public void incrementVersionOfUnverifiedModel(PortfolioConditionSetUVModel unverifiedModel) {
		
	}

	@Override
	public void incrementVersionOfVerifiedModel(PortfolioConditionSetModel verifiedModel) {
		
	}

	@Override
	public void setStatusOfVerifiedModel(PortfolioConditionSetModel objModel, int status) {
		
	}

	@Override
	public Long getSysSeqOfVerifiedModel(PortfolioConditionSetModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public PortfolioConditionSetModel mapUnverifiedModelToVerifiedModel(PortfolioConditionSetUVModel unverifiedModel) {
		return portfolioConditionSetMapper.portfolioConditionSetUVModelToPortfolioConditionSetModel(unverifiedModel);
	}

	@Override
	public PortfolioConditionSetUVModel mapVerifiedModelToUnverifiedModel(PortfolioConditionSetModel verifiedModel) {
		return portfolioConditionSetMapper.portfolioConditionSetModelToPortfolioConditionSetUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public PortfolioConditionSetUVModel update(long id, PortfolioConditionSetUVModel objModel) {
		secondaryTaskID = EnmSysTask.Modify_Rule_Condition;
		Optional<PortfolioLimitUVModel> portfolioLimitUVModel = portfolioLimitUVRepository.findById(objModel.getPortfolioSysSeq());
		if(portfolioLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(portfolioLimitUVModel.get().getSysSeq(), portfolioLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public PortfolioConditionSetUVModel add(PortfolioConditionSetUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		Optional<PortfolioLimitUVModel> portfolioLimitUVModel = portfolioLimitUVRepository.findById(objModel.getPortfolioSysSeq());
		if(portfolioLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(portfolioLimitUVModel.get().getSysSeq(), portfolioLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.add(objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		
		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;
		
		PortfolioConditionSetUVModel portfolioConditionSetUVModel = portfolioConditionSetUVRepository.findById(pvlsysSeq).get();
		long portfolioSysSeq = portfolioConditionSetUVModel.getPortfolioSysSeq();
		
		// IMPORTANT NOTE:The specific call PortfolioConditionSetUVRepository.delete() might NOT be needed at all
		// because, the super.delete() handles authorization and logging as well, and is used all across
		// the system, including the cblimit and ctrylimit as well.
		//PortfolioConditionSetUVRepository.delete(portfolioConditionSetUVModel);

		Optional<PortfolioLimitUVModel> portfolioLimitUVModel = portfolioLimitUVRepository.findById(portfolioConditionSetUVModel.getPortfolioSysSeq());
		if(portfolioLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(portfolioLimitUVModel.get().getSysSeq(), portfolioLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
				super.delete(pvlsysSeq, pviversionNo + 1);
		// After deleting a Condition Set, the WHERE Clause Description of the parent  
		// record must also be updated.
		updatePortfolioConditionDescription(portfolioSysSeq);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_RULE_CONDITION;
		Optional<PortfolioLimitUVModel> portfolioLimitUVModel = portfolioLimitUVRepository.findById(sysSeq);
		if(portfolioLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(portfolioLimitUVModel.get().getSysSeq(), portfolioLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.revertChanges(sysSeq, versionNo);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.VERIFY_RULE_CONDITION;
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);

		return returnedSysSeq;

	}

	/**
	 * This method updates the overall condition and condition description of a portfolio limit record.
	 * It does so by fetching the already stored (individual) condition and condition description from the repository.
	 * @param portfolioSysSeq The portfolio limit record to be updated.
	 * @author Asad Sheikh
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updatePortfolioConditionDescription(long  portfolioSysSeq) {

	
		PortfolioLimitUVModel portfolioLimitUVModel = portfolioService.getDetail(portfolioSysSeq);
		List<PortfolioConditionSetUVModel> portfolioConditionSetUVModels = portfolioConditionSetUVRepository.findAllByPortfolioLimitModelSysSeq(portfolioSysSeq);
		
		String PortfolioDescr = "";
		int i=0;
		for(PortfolioConditionSetUVModel condSet : portfolioConditionSetUVModels) {
			
			//Only if the condition set is left with any valid condition then append the condition where clause string
			if (condSet.getCondDescr().trim() != "") {
				//For first condition set, append an empty string; Otherwise use the next Condition Set's description.
				PortfolioDescr = PortfolioDescr + ((i==0) ? "" : " " + portfolioLimitUVModel.getConditionSetOperator() + " ") +  condSet.getCondDescr();
				i++;
			}	
		}
		
		PortfolioDescr = ((PortfolioDescr.trim() == "") ? "" : " ( " + PortfolioDescr + " ) ");
		portfolioLimitUVModel.setWhereClauseDescr(PortfolioDescr);
		
		portfolioService.update(portfolioSysSeq, portfolioLimitUVModel);
		

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<PortfolioConditionSetUVModel> getGrid(Long sysSeq) {
	
	
		List<PortfolioConditionSetUVModel> modelObjects = portfolioConditionSetUVRepository.findAllByPortfolioLimitModelSysSeq(sysSeq);
		return modelObjects;
	}
	
	public PortfolioConditionSetUVModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		PortfolioConditionSetUVModel tretModel = null;
		PortfolioLimitUVModel tmodelObject = portfolioLimitUVRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = portfolioLimitUVRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
}
