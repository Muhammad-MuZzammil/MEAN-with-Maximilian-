package com.corrtec.core.configuration.ruleEngine.portfoliocondition;


import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel;

/**
 * @author m. ali
 *
 */
@Service
public class PortfolioConditionUVService  extends LimitBaseService<PortfolioConditionUVModel, PortfolioConditionModel> {

	@Autowired
	PortfolioConditionUVRepository portfolioConditionUVRepository;
	PortfolioConditionSetUVRepository portfolioConditionSetUVRepository;
	PortfolioConditionRepository portfolioConditionRepository;
	PortfolioConditionMapper portfolioConditionMapper;
	 
	PortfolioConditionSetUVService portfolioConditionSetUVService;
	private static final HashMap<String, String> conditionOperator;
	
	static {
		conditionOperator = new HashMap<String, String>();
		conditionOperator.put(ConstConditionOps.OPEQUAL, ConstConditionOps.DESCREQUAL);
		conditionOperator.put(ConstConditionOps.OPNOTEQUAL, ConstConditionOps.DESCRNOTEQUAL);
		conditionOperator.put(ConstConditionOps.OPGREATERTHAN, ConstConditionOps.DESCRGREATERTHAN);
		conditionOperator.put(ConstConditionOps.OPGREATERTHANEQUAL, ConstConditionOps.DESCRGREATERTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPLESSTHAN, ConstConditionOps.DESCRLESSTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPLESSTHANEQUAL, ConstConditionOps.DESCRLESSTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPIN, ConstConditionOps.DESCRIN);
	}
	
	
	@Autowired
	public PortfolioConditionUVService(PortfolioConditionUVRepository portfolioConditionUVRepository,
			PortfolioConditionRepository portfolioConditionRepository,
			PortfolioConditionMapper portfolioConditionMapper, @Qualifier("limitLogService") ILoggerService logger, 
			PortfolioConditionSetUVService portfolioConditionSetUVService,
			PortfolioConditionSetUVRepository portfolioConditionSetUVRepository)
			 
	{
		
		super(portfolioConditionUVRepository, portfolioConditionRepository, logger);
		this.tableID = EnmSysTable.PORTFOLIO_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.portfolioConditionUVRepository = portfolioConditionUVRepository;
		this.portfolioConditionSetUVRepository = portfolioConditionSetUVRepository;
		this.portfolioConditionRepository = portfolioConditionRepository;
		this.portfolioConditionMapper = portfolioConditionMapper;
		this.portfolioConditionSetUVService = portfolioConditionSetUVService;
		
	}
	
	@Override
	public long getSysSeq(PortfolioConditionUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PortfolioConditionUVModel objModel, int s) {
		
	}

	@Override
	public int getStatus(PortfolioConditionUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(PortfolioConditionUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(PortfolioConditionUVModel objModel, int v) {
		
	}

	@Override
	public void incrementVersionOfUnverifiedModel(PortfolioConditionUVModel unverifiedModel) {
		
	}

	@Override
	public void incrementVersionOfVerifiedModel(PortfolioConditionModel verifiedModel) {
		
	}

	@Override
	public void setStatusOfVerifiedModel(PortfolioConditionModel objModel, int status) {
		
	}

	@Override
	public Long getSysSeqOfVerifiedModel(PortfolioConditionModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public PortfolioConditionModel mapUnverifiedModelToVerifiedModel(PortfolioConditionUVModel unverifiedModel) {
		return portfolioConditionMapper.portfolioConditionUVModelToPortfolioConditionModel(unverifiedModel);
	}

	@Override
	public PortfolioConditionUVModel mapVerifiedModelToUnverifiedModel(PortfolioConditionModel verifiedModel) {
		return portfolioConditionMapper.portfolioConditionModelToPortfolioConditionUVModel(verifiedModel);
	}

	
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public PortfolioConditionUVModel update(long id, PortfolioConditionUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public PortfolioConditionUVModel add(PortfolioConditionUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		
		objModel.setCondDescription(getConditionDescr(objModel));
		PortfolioConditionUVModel portfolioConditionUVModel = super.add(objModel);
		long condSetSysSeq = 0; 
		condSetSysSeq = objModel.getCondSetSysSeq();

		updateConditionDescription(condSetSysSeq);
	
		return portfolioConditionUVModel;
		/////////////////////////////////////////////////
		
		////////////////////////////////////////////////////////

		
	}
	
	/**
	 * This method updates the overall condition set description of a Condition Set record.
	 * It does so by fetching the already stored (individual) condition description from the repository.
	 * It also invoke another method to update the overall Porfolio limit's where clause description. 
	 * @param condSetSysSeq The condition set to be updated.
	 * @author Asad Sheikh
	 * @see PortfolioConditionUVService#updatePortfolioConditionDescription(long)
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updateConditionDescription(long condSetSysSeq) {

		PortfolioConditionSetUVModel portfolioConditionSetUVModel = portfolioConditionSetUVService.getDetail(condSetSysSeq);
		List<PortfolioConditionUVModel> portfolioConditionUVModels = getGrid(condSetSysSeq);
		
		String CondSetDescr="";
		int i=0;
		for(PortfolioConditionUVModel cond : portfolioConditionUVModels) {
			
			//Only if the condition has a valid condition then append the condition where clause string
			if (cond.getCondDescription().trim() !="") 
			{
				CondSetDescr = CondSetDescr + ((i==0) ? "" : " " + portfolioConditionSetUVModel.getCondOperator() + " ") +  cond.getCondDescription();
				i++;
			}
		}
		CondSetDescr =   ((CondSetDescr.trim() == "") ? "" : " ( " + CondSetDescr + " ) ");
		CondSetDescr =   ((CondSetDescr.trim() =="") ? "" : (portfolioConditionSetUVModel.getIsExclusive() == 1 ) ? " NOT " + CondSetDescr : CondSetDescr  );
		portfolioConditionSetUVModel.setCondDescr(CondSetDescr);
		
		portfolioConditionSetUVService.update(portfolioConditionSetUVModel.getSysSeq(), portfolioConditionSetUVModel);

		//Updates the parent Portfolio limit's where clause description 
		portfolioConditionSetUVService.updatePortfolioConditionDescription(portfolioConditionSetUVModel.getPortfolioSysSeq());

	}
	
	
	
	private String getConditionDescr(PortfolioConditionUVModel model) {
		
		//////////////////////////////////////////////////////////////////////////////
		////////////////MAKING CONDITION DESCRIPTION/////////////////////////////////
		//////////////////////////////////////////////////////////////////////////////
		String sCondDescr = "";

		// // // // FIELD VS FIELD // // // //
		if(model.getCondType() == EnmPfConditionType.FIELDVSFIELD.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getRightFieldCaption();
			
		}
		// // // // FIELD VS VALUE // // // //
		else if(model.getCondType() == EnmPfConditionType.FIELDVSVALUE.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueDescription();
		}
		// // // // DIFF. BETWEEN // // // //
		else if(model.getCondType() ==  EnmPfConditionType.DIFFBETWEEN.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " Diff. " + model.getRightFieldCaption() + " " + model.getCompareValueDescription() + " " +  ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueForDiff(); 
		}
	
		return sCondDescr;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;
		
		long condSetSysSeq = 0; 
		PortfolioConditionUVModel portfolioConditionUVModel = super.getDetail(pvlsysSeq);
		condSetSysSeq = portfolioConditionUVModel.getCondSetSysSeq();
		Optional<PortfolioConditionModel> portfolioConditionModel = portfolioConditionRepository.findById(pvlsysSeq);
		
		

		super.delete(pvlsysSeq, pviversionNo);
		if(portfolioConditionModel.isPresent())
			portfolioConditionRepository.delete(portfolioConditionModel.get());

		updateConditionDescription(condSetSysSeq);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_RULE_CONDITION;
		return super.revertChanges(sysSeq, versionNo);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.VERIFY_RULE_CONDITION;
		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);

		return returnedSysSeq;

	}


	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<PortfolioConditionUVModel> getGrid(Long sysSeq) {
	
	
		List<PortfolioConditionUVModel> modelObjects = portfolioConditionUVRepository.findAllBypfConditionSetModelSysSeq(sysSeq);
		return modelObjects;
	}

}



/////////////////////////////////////////////////////////////////////////////////


	

	


	


/////////////////////////////////////////////////////////////////////////////////