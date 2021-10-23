/**
 * 
 */
package com.corrtec.core.configuration.ruleEngine.ruleExecution;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;

import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetUVModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel;

/**
 * This is the implementation of {@link RuleEngineExecutorRepository
 * RuleEngineExecutorRepository} interface.
 * 
 * @author Asad Sheikh
 *
 */
@Component("RuleEngineExecutorRepositoryImpl")
public class RuleEngineExecutorRepositoryImpl implements RuleEngineExecutorRepository {

	@PersistenceContext
	EntityManager em;

	public RuleEngineExecutorRepositoryImpl() {
		
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public Iterable<PortfolioLimitModel> SearchApplicablePortfolioCaps(Long dealSysSeq, int dealTypeSysSeq) {

		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(PortfolioLimitModel.SEARCH_APPLICABLE_CAPS);

		query.setParameter("V_TRX_SYS_SEQ", dealSysSeq);
		query.setParameter("V_DL_TYPE_SYS_SEQ", dealTypeSysSeq);

		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		List<PortfolioLimitModel> pfLimitsTemp = (List<PortfolioLimitModel>) query.getResultList();
		
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.portfolio.dealBindingFailure", null);
		}
				
		// Converting to Iterable, as the return type for the UI / Web project
		Iterable<PortfolioLimitModel> pfLimits = (Iterable<PortfolioLimitModel>) pfLimitsTemp;

		return pfLimits;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public String GeneratePortfolioCapsWhereClause(Long portfolioSysSeq) {
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(PortfolioLimitUVModel.GENERATE_PCAPS_WHERE_CLAUSE);
				
		query.setParameter("V_PF_LMT_SYS_SEQ", portfolioSysSeq);
		query.execute();
		
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		String whereClause = (String) query.getOutputParameterValue("V_WHEREOUT");
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.whereClauseGenFailure", null);
		}
				
		return whereClause;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public String GenerateContingentWhereClause(Long contingentCondSetSysSeq) {
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(ContingentConditionSetUVModel.GENERATE_WHERE_CLAUSE);
				
		query.setParameter("V_CONDSET_SYS_SEQ", contingentCondSetSysSeq);
		query.execute();
		
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		String whereClause = (String) query.getOutputParameterValue("V_WHEREOUT");
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.whereClauseGenFailure", null);
		}
				
		return whereClause;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public Iterable<ContingentConditionSetModel> SearchApplicableContingentExtLimit(
			Long dealSysSeq, Long dealTypeSysSeq, Long agreementSysSeq,
			Long underWriterSysSeq) 
	{
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(ContingentConditionSetModel.SEARCH_APP_CONTINGENT_LIMIT);

		query.setParameter("V_TRX_SYS_SEQ", dealSysSeq);
		query.setParameter("V_DL_TYPE_SYS_SEQ", dealTypeSysSeq);
		query.setParameter("V_AGR_SYS_SEQ", agreementSysSeq);
		query.setParameter("V_UW_SYS_SEQ", underWriterSysSeq);


		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		List<ContingentConditionSetModel> resultTemp = (List<ContingentConditionSetModel>) query.getResultList();
		
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.portfolio.dealBindingFailure", null);
		}
				
		// Converting to Iterable, as the return type for the UI / Web project
		Iterable<ContingentConditionSetModel> result = (Iterable<ContingentConditionSetModel>) resultTemp;

		return result;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public String GenerateAutoApprovalRuleWhereClause(Long autoApprovalRuleSysSeq) {
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(AutoApprovalRuleModel.GENERATE_WHERE_CLAUSE);
				
		query.setParameter("V_AUTOAPP_SYS_SEQ", autoApprovalRuleSysSeq);
		query.execute();
		
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		String whereClause = (String) query.getOutputParameterValue("V_WHEREOUT");
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.whereClauseGenFailure", null);
		}
				
		return whereClause;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public Iterable<AgreementLimitModel> SearchApplicableAgreementForLookUp(Long dealSysSeq, int dealTypeSysSeq) {
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(AgreementLimitModel.SEARCH_APP_AGREEMENT_LOOKUP);

		query.setParameter("V_TRX_SYS_SEQ", dealSysSeq);
		query.setParameter("V_DL_TYPE_SYS_SEQ", dealTypeSysSeq);
	
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		List<AgreementLimitModel> resultTemp = (List<AgreementLimitModel>) query.getResultList();
		
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.portfolio.dealBindingFailure", null);
		}
				
		// Converting to Iterable, as the return type for the UI / Web project
		Iterable<AgreementLimitModel> result = (Iterable<AgreementLimitModel>) resultTemp;

		return result;
	}

	@SuppressWarnings("unchecked")	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public List<AutoApprovalRuleModel> SearchApplicableAutoApprovalRuleBestMatch(Long dealSysSeq,
			int dealTypeSysSeq) {
		
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(AutoApprovalRuleModel.SEARCH_APP_AUTO_APP_RULE);

		query.setParameter("V_TRX_SYS_SEQ", dealSysSeq);
		query.setParameter("V_DL_TYPE_SYS_SEQ", dealTypeSysSeq);
	
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		List<AutoApprovalRuleModel> resultTemp = (List<AutoApprovalRuleModel>) query.getResultList();
		
		
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.portfolio.dealBindingFailure", null);
		}
				
		// Converting to Iterable, as the return type for the UI / Web project
		//Iterable<AutoApprovalRuleModel> result = (Iterable<AutoApprovalRuleModel>) resultTemp;

		List<AutoApprovalRuleModel> result = resultTemp;
		
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public Iterable<ExternalLimitModel> SearchApplicableUnderwriterForLookUp(Long dealSysSeq, 
			int dealTypeSysSeq, Long agreementSysSeq) {
	
		// Using Entity Manager (Hibernate) to create a custom Stored Procedure Query
		StoredProcedureQuery query = em.createNamedStoredProcedureQuery(ExternalLimitModel.SEARCH_APP_UNDERWRITER_LOOKUP);

		query.setParameter("V_TRX_SYS_SEQ", dealSysSeq);
		query.setParameter("V_DL_TYPE_SYS_SEQ", dealTypeSysSeq);
		query.setParameter("V_AGR_SYS_SEQ", agreementSysSeq);
	
		Long returnValue = (Long) query.getOutputParameterValue("V_ORETVAL");
		List<ExternalLimitModel> resultTemp = (List<ExternalLimitModel>) query.getResultList();
				
		//TODO: ASAD SHEIKH - Change it with a proper enumerated returned code (V. IMP TASK TO DO)
		if (returnValue != 101 ) {
			throw new CorrCustomException("ruleEngine.portfolio.dealBindingFailure", null);
		}
				
		// Converting to Iterable, as the return type for the UI / Web project
		Iterable<ExternalLimitModel> result = (Iterable<ExternalLimitModel>) resultTemp;

		return result;
		
	}

	

}


