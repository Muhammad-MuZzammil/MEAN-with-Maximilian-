package com.corrtec.corrrisk.dealaction;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.configuration.workflow.wfDealActionService;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.configuration.businessPolicy.actorlimittype.SysActorLimitTypeModel;
import com.corrtec.core.configuration.businessPolicy.actorlimittype.SysActorLimitTypeService;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeService;
import com.corrtec.core.configuration.businessPolicy.dcricrRule.SysDcrIcrRuleModel;
import com.corrtec.core.configuration.businessPolicy.dcricrRule.SysDcrIcrRuleService;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorService;
import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaModel;
import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaService;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeModel;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeService;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeService;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleModel;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleService;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityService;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayModel;
import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayService;
import com.corrtec.core.configuration.workflow.wfDealActionModel;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailModel;

@Service
public class DealCommon {

	@Autowired
	private wfDealActionDetailService wfDealActionDetailService;
	@Autowired
	private wfDealActionService wfDealActionService;
	@Autowired
	private LimittypeDisplayService limittypeDisplayService;
	@Autowired
	private SysLimittypeService sysLimittypeService;
	@Autowired
	private SysLimitHierarchyService sysLimitHierarchyService;
	@Autowired
	private SysLimitEntityService sysLimitEntityService;
	@Autowired
	private SysLimitCategoryService sysLimitCategoryService;
	@Autowired
	private SysLimitBlockingRuleService sysLimitBlockingRuleService;
	@Autowired
	private SysDealtypeService sysDealtypeService;
	@Autowired
	private SysDealLimitTypeService sysDealLimitTypeService;
	@Autowired
	private SysDealExpFormulaService sysDealExpFormulaService;
	@Autowired
	private SysDealActorService sysDealActorService;
	@Autowired
	private SysDcrIcrRuleService sysDcrIcrRuleService;
	@Autowired
	private SysActortypeService sysActortypeService;
	@Autowired
	private SysActorLimitTypeService sysActorLimitTypeService;
//	public DealCommon()
//	{
//		
//	}
//	
//	@Autowired
//	public DealCommon(
//			com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailService wfDealActionDetailService,
//			com.corrtec.core.configuration.workflow.wfDealActionService wfDealActionService,
//			LimittypeDisplayService limittypeDisplayService, SysLimittypeService sysLimittypeService,
//			SysLimitHierarchyService sysLimitHierarchyService, SysLimitEntityService sysLimitEntityService,
//			SysLimitCategoryService sysLimitCategoryService, SysLimitBlockingRuleService sysLimitBlockingRuleService,
//			SysDealtypeService sysDealtypeService, SysDealLimitTypeService sysDealLimitTypeService,
//			SysDealExpFormulaService sysDealExpFormulaService, SysDealActorService sysDealActorService,
//			SysDcrIcrRuleService sysDcrIcrRuleService, SysActortypeService sysActortypeService,
//			SysActorLimitTypeService sysActorLimitTypeService) {
//		super();
//		this.wfDealActionDetailService = wfDealActionDetailService;
//		this.wfDealActionService = wfDealActionService;
//		this.limittypeDisplayService = limittypeDisplayService;
//		this.sysLimittypeService = sysLimittypeService;
//		this.sysLimitHierarchyService = sysLimitHierarchyService;
//		this.sysLimitEntityService = sysLimitEntityService;
//		this.sysLimitCategoryService = sysLimitCategoryService;
//		this.sysLimitBlockingRuleService = sysLimitBlockingRuleService;
//		this.sysDealtypeService = sysDealtypeService;
//		this.sysDealLimitTypeService = sysDealLimitTypeService;
//		this.sysDealExpFormulaService = sysDealExpFormulaService;
//		this.sysDealActorService = sysDealActorService;
//		this.sysDcrIcrRuleService = sysDcrIcrRuleService;
//		this.sysActortypeService = sysActortypeService;
//		this.sysActorLimitTypeService = sysActorLimitTypeService;
//	}

	public List<wfDealActionDetailModel> GetDealActionDetailList(long fromStatus, long toStatus, long dealType) {

		//System.out.println("wfDealActionDetailhadi deal type " + dealType);
		List<wfDealActionDetailModel> dealActionAll = wfDealActionDetailService.getDealAction();
		//System.out.println("deal action count" + dealActionAll.size());
		return (dealActionAll.stream()
				.filter(t -> t.getWfdealactionmodel().getFromStatus() == fromStatus
						&& t.getWfdealactionmodel().getToStatus() == toStatus
						&& t.getWfdealactionmodel().getDlType() == dealType)
				.sorted(Comparator.comparingInt(wfDealActionDetailModel::getActionSequence))
				.collect(Collectors.toList()));
	}

	public Long getDealActionSysSeq(long fromStatus, long toStatus, long dealType) {
		List<wfDealActionModel> lstDealAction = wfDealActionService.getDealActionList();

		lstDealAction = lstDealAction.stream().filter(
				t -> t.getFromStatus() == fromStatus && t.getToStatus() == toStatus && t.getDlType() == dealType)
				.collect(Collectors.toList());

		if (lstDealAction != null && !lstDealAction.isEmpty())
			return lstDealAction.get(0).getSysSeq();
		else
			return null;
	}

	public LimittypeDisplayModel getLimittypeDisplayDetail(long id) {

		List<LimittypeDisplayModel> lstAll = limittypeDisplayService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysLimittypeModel getSysLimittypeDetail(long id) {

		List<SysLimittypeModel> lstAll = sysLimittypeService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysLimitHierarchyModel getSysLimitHierarchyDetail(long id) {

		List<SysLimitHierarchyModel> lstAll = sysLimitHierarchyService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysLimitEntityModel getSysLimitEntityDetail(long id) {

		List<SysLimitEntityModel> lstAll = sysLimitEntityService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysLimitCategoryModel getSysLimitCategoryDetail(long id) {

		List<SysLimitCategoryModel> lstAll = sysLimitCategoryService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysLimitBlockingRuleModel getSysLimitBlockingRuleDetail(long id) {

		List<SysLimitBlockingRuleModel> lstAll = sysLimitBlockingRuleService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysDealtypeModel getSysDealtypeDetail(long id) {

		List<SysDealtypeModel> lstAll = sysDealtypeService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysDealLimitTypeModel getSysDealLimitTypeDetail(long id) {

		List<SysDealLimitTypeModel> lstAll = sysDealLimitTypeService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysDealExpFormulaModel getSysDealExpFormulaDetail(long id) {

		List<SysDealExpFormulaModel> lstAll = sysDealExpFormulaService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysDealActorModel getSysDealActorDetail(long id) {

		List<SysDealActorModel> lstAll = sysDealActorService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysDcrIcrRuleModel getSysDcrIcrRuleDetail(long id) {

		List<SysDcrIcrRuleModel> lstAll = sysDcrIcrRuleService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysActortypeModel getSysActortypeDetail(long id) {

		List<SysActortypeModel> lstAll = sysActortypeService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}

	public SysActorLimitTypeModel getSysActorLimitTypeDetail(long id) {

		List<SysActorLimitTypeModel> lstAll = sysActorLimitTypeService.getAll();

		lstAll = lstAll.stream().filter(t -> t.getSysSeq() == id).collect(Collectors.toList());

		if (lstAll != null && !lstAll.isEmpty())
			return lstAll.get(0);
		else
			return null;
	}
}
