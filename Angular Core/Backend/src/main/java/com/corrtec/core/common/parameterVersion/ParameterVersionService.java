package com.corrtec.core.common.parameterVersion;

import com.corrtec.core.configuration.workflow.wfDealActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.corrtec.ParameterVersionClass;
import com.corrtec.core.base.BaseObject;
import com.corrtec.core.configuration.businessPolicy.actorlimittype.SysActorLimitTypeService;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeService;
import com.corrtec.core.configuration.businessPolicy.dcricrRule.SysDcrIcrRuleService;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorService;
import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaService;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeService;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeService;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleService;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityService;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayService;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService;

@Service
public class ParameterVersionService extends BaseObject {

	@Autowired
	ParameterVersionRepository parameterVersionRepository;
	@Autowired
	SysParamsService sysParamsService;
	@Autowired
	LimitParamsService limitParamsService;
	@Autowired
	wfDealActionService wfDealActionService;
	@Autowired
	wfDealActionDetailService wfDealActionDetailService;
	@Autowired
	LimittypeDisplayService limittypeDisplayService;
	@Autowired
	SysLimittypeService sysLimittypeService;
	@Autowired
	SysLimitHierarchyService sysLimitHierarchyService;
	@Autowired
	SysLimitEntityService sysLimitEntityService;
	@Autowired
	SysLimitCategoryService sysLimitCategoryService;
	@Autowired
	SysLimitBlockingRuleService sysLimitBlockingRuleService;
	@Autowired
	SysDealtypeService sysDealtypeService;
	@Autowired
	SysDealLimitTypeService sysDealLimitTypeService;
	@Autowired
	SysDealExpFormulaService sysDealExpFormulaService;
	@Autowired
	SysDealActorService sysDealActorService;
	@Autowired
	SysDcrIcrRuleService sysDcrIcrRuleService;
	@Autowired
	SysActortypeService sysActortypeService;
	@Autowired
	SysActorLimitTypeService sysActorLimitTypeService;

	public ParameterVersionModel getDetail() {
		return parameterVersionRepository.findBySysSeq(1L);
	}

	public void update(String param) {
		ParameterVersionModel model = parameterVersionRepository.findBySysSeq(1L);
		if (param.equals("sysParameterVersion")) {
			ParameterVersionClass.sysParameterVersion = model.getSysParameterVersion();
		}
		if (param.equals("limitPolicyVersion")) {
			ParameterVersionClass.limitPolicyVersion = model.getLimitPolicyVersion();
		}
		if (param.equals("wfDealActionVersion")) {
			ParameterVersionClass.wfDealActionVersion = model.getWfDealAction();
			ParameterVersionClass.wfDealActionDetailVersion = model.getWfDealActionDetail();
		}
		if (param.equals("limitMetaVersion")) {
			ParameterVersionClass.limitBlockingRuleVersion = model.getLimitBlockingRuleVersion();
			ParameterVersionClass.limitCategoryVersion = model.getLimitCategoryVersion();
			ParameterVersionClass.limitEntityVersion = model.getLimitEntityVersion();
			ParameterVersionClass.limitHierarchyVersion = model.getLimitHierarchyVersion();
			ParameterVersionClass.limitTypeVersion = model.getLimitTypeVersion();
			ParameterVersionClass.limitTypeDisplayVersion = model.getLimitTypeDisplayVersion();
		}
		if (param.equals("actorMetaVersion")) {
			ParameterVersionClass.sysDealtypeVersion = model.getSysDealtypeVersion();
			ParameterVersionClass.sysDealLimitTypeVersion = model.getSysDealLimitTypeVersion();
			ParameterVersionClass.sysDealExpFormulaVersion = model.getSysDealExpFormulaVersion();
			ParameterVersionClass.sysDealActorVersion = model.getSysDealActorVersion();
			ParameterVersionClass.sysDcrIcrRuleVersion = model.getSysDcrIcrRuleVersion();
			ParameterVersionClass.sysActortypeVersion = model.getSysActortypeVersion();
			ParameterVersionClass.sysActorLimitTypeVersion = model.getSysActorLimitTypeVersion();
		}

	}

	public void getParameterVersion() {
		ParameterVersionModel parameterVersionModel = getDetail();
		if (parameterVersionModel.getSysParameterVersion() != ParameterVersionClass.sysParameterVersion) {
			sysParamsService.clearCache();
			update("sysParameterVersion");
		}
		if (parameterVersionModel.getLimitPolicyVersion() != ParameterVersionClass.limitPolicyVersion) {
			limitParamsService.clearCache();
			update("limitPolicyVersion");
		}
		if (parameterVersionModel.getWfDealAction() != ParameterVersionClass.wfDealActionVersion
				|| parameterVersionModel.getWfDealActionDetail() != ParameterVersionClass.wfDealActionDetailVersion) {
			wfDealActionService.clearCache();
			update("wfDealActionVersion");
		}
		if (parameterVersionModel.getLimitBlockingRuleVersion() != ParameterVersionClass.limitBlockingRuleVersion
				|| parameterVersionModel.getLimitCategoryVersion() != ParameterVersionClass.limitCategoryVersion
				|| parameterVersionModel.getLimitEntityVersion() != ParameterVersionClass.limitEntityVersion
				|| parameterVersionModel.getLimitHierarchyVersion() != ParameterVersionClass.limitHierarchyVersion
				|| parameterVersionModel.getLimitTypeVersion() != ParameterVersionClass.limitTypeVersion
				|| parameterVersionModel.getLimitTypeDisplayVersion() != ParameterVersionClass.limitTypeDisplayVersion) {
			limittypeDisplayService.clearCache();
			update("limitMetaVersion");
		}
		if (parameterVersionModel.getSysDealtypeVersion() != ParameterVersionClass.sysDealtypeVersion
		 || parameterVersionModel.getSysDealLimitTypeVersion() != ParameterVersionClass.sysDealLimitTypeVersion
		 || parameterVersionModel.getSysDealExpFormulaVersion() != ParameterVersionClass.sysDealExpFormulaVersion
		 || parameterVersionModel.getSysDealActorVersion() != ParameterVersionClass.sysDealActorVersion
		 || parameterVersionModel.getSysDcrIcrRuleVersion() != ParameterVersionClass.sysDcrIcrRuleVersion
		 || parameterVersionModel.getSysActortypeVersion() != ParameterVersionClass.sysActortypeVersion
		 || parameterVersionModel.getSysActorLimitTypeVersion() != ParameterVersionClass.sysActorLimitTypeVersion) {
			sysDealtypeService.clearCache();
			update("actorMetaVersion");
		}
	}

	public void getCachedOnStart() {
		ParameterVersionModel model = parameterVersionRepository.findBySysSeq(1L);
		ParameterVersionClass.sysParameterVersion = model.getSysParameterVersion();
		ParameterVersionClass.limitPolicyVersion = model.getLimitPolicyVersion();
		ParameterVersionClass.wfDealActionVersion = model.getWfDealAction();
		ParameterVersionClass.wfDealActionDetailVersion = model.getWfDealActionDetail();
		ParameterVersionClass.limitBlockingRuleVersion = model.getLimitBlockingRuleVersion();
		ParameterVersionClass.limitCategoryVersion = model.getLimitCategoryVersion();
		ParameterVersionClass.limitEntityVersion = model.getLimitEntityVersion();
		ParameterVersionClass.limitHierarchyVersion = model.getLimitHierarchyVersion();
		ParameterVersionClass.limitTypeVersion = model.getLimitTypeVersion();
		ParameterVersionClass.limitTypeDisplayVersion = model.getLimitTypeDisplayVersion();
		ParameterVersionClass.sysDealtypeVersion = model.getSysDealtypeVersion();
		ParameterVersionClass.sysDealLimitTypeVersion = model.getSysDealLimitTypeVersion();
		ParameterVersionClass.sysDealExpFormulaVersion = model.getSysDealExpFormulaVersion();
		ParameterVersionClass.sysDealActorVersion = model.getSysDealActorVersion();
		ParameterVersionClass.sysDcrIcrRuleVersion = model.getSysDcrIcrRuleVersion();
		ParameterVersionClass.sysActortypeVersion = model.getSysActortypeVersion();
		ParameterVersionClass.sysActorLimitTypeVersion = model.getSysActorLimitTypeVersion();
		
		sysParamsService.getDetail(1L);
		limitParamsService.getDetail(1L);
		wfDealActionService.getDealActionList();
		wfDealActionDetailService.getDealAction();
		limittypeDisplayService.getAll();
		sysLimittypeService.getAll();
		sysLimitHierarchyService.getAll();
		sysLimitEntityService.getAll();
		sysLimitCategoryService.getAll();
		sysLimitBlockingRuleService.getAll();
		sysDealtypeService.getAll();
		sysDealLimitTypeService.getAll();
		sysDealExpFormulaService.getAll();
		sysDealActorService.getAll();
		sysDcrIcrRuleService.getAll();
		sysActortypeService.getAll();
		sysActorLimitTypeService.getAll();
	}

}
