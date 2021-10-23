package com.corrtec.corrrisk.daa.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeService;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorService;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeModel;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeService;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeService;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleModel;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityService;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.rule.DealActorRoutine;
import com.corrtec.corrrisk.common.rule.DealLimitTypeRoutine;
import com.corrtec.corrrisk.common.rule.LimitBlockingRoutine;

/**
 * @author Syed Ghulam Dastagir
 */

@Component
public class MetaInfo {

	private final Iterable<SysActortypeModel> actorTypes;
	private final Iterable<SysDealtypeModel> dealTypes;
	private final Iterable<SysDealActorModel> dealActors;
	private final Iterable<SysLimittypeModel> limitTypes;
	private final Iterable<SysLimitHierarchyModel> limitHierarchies;
	private final Iterable<SysLimitEntityModel> limitEntities;
	private final Iterable<SysDealLimitTypeModel> dealLimitTypes;
	private final Iterable<SysLimitBlockingRuleModel> limitBlockingRule;
	private final HashMap<Long, String> limitEntitiesMap;
	private final HashMap<Long, SysLimittypeModel> limitTypesMap;
	private final HashMap<Long, SysActortypeModel> actorTypesMap;
	

	private SysActortypeService sysActortypeService;
	private SysDealActorService sysDealActorService;
	private SysDealtypeService sysDealTypeService;
	private SysLimittypeService sysLimittypeService;
	private SysLimitHierarchyService sysLimitHierarchyService;
	private SysLimitEntityService sysLimitEntityService;
	private SysDealLimitTypeService sysDealLimitTypeService;
	private SysLimitBlockingRuleService sysLimitBlockingRuleService;

	@Autowired
	public MetaInfo(SysActortypeService sysActortypeService, SysDealActorService sysDealActorService,
			SysDealtypeService sysDealTypeService, SysLimitHierarchyService sysLimitHierarchyService,
			SysLimitEntityService sysLimitEntityService, SysDealLimitTypeService sysDealLimitTypeService,
			SysLimitBlockingRuleService sysLimitBlockingRuleService, SysLimittypeService sysLimittypeService) {

		this.sysActortypeService = sysActortypeService;
		this.sysDealActorService = sysDealActorService;
		this.sysDealTypeService = sysDealTypeService;
		this.sysLimittypeService = sysLimittypeService;
		this.sysLimitHierarchyService = sysLimitHierarchyService;
		this.sysLimitEntityService = sysLimitEntityService;
		this.sysDealLimitTypeService = sysDealLimitTypeService;
		this.sysLimitBlockingRuleService = sysLimitBlockingRuleService;

		this.actorTypes = this.sysActortypeService.getAll();
		this.dealTypes = this.sysDealTypeService.getAll();
		this.dealActors = this.sysDealActorService.getAll();
		this.limitTypes = this.sysLimittypeService.getAll();
		this.limitHierarchies = this.sysLimitHierarchyService.getAll();
		this.limitEntities = this.sysLimitEntityService.getAll();
		this.dealLimitTypes = this.sysDealLimitTypeService.getAll();
		this.limitBlockingRule = this.sysLimitBlockingRuleService.getAll();

		this.limitEntitiesMap = new HashMap<>();
		this.limitEntities.forEach(row -> this.limitEntitiesMap.put((Long) row.getSysSeq(), row.getLmtEntityCode()));

		this.limitTypesMap = new HashMap<>();
		this.limitTypes.forEach(row -> this.limitTypesMap.put((Long) row.getSysSeq(), row));

		this.actorTypesMap = new HashMap<>();
		this.actorTypes.forEach(row -> this.actorTypesMap.put((Long) row.getSysSeq(), row));

	}

	
	
	public HashMap<Long, SysActortypeModel> getActorTypesMap() {
		return actorTypesMap;
	}


	public HashMap<Long, SysLimittypeModel> getLimitTypesMap() {
		return limitTypesMap;
	}

	public Iterable<SysLimittypeModel> getLimitTypes() {
		return limitTypes;
	}

	public Iterable<SysActortypeModel> getActorTypes() {
		return actorTypes;
	}

	public Iterable<SysDealtypeModel> getDealTypes() {
		return dealTypes;
	}

	public Iterable<SysDealActorModel> getDealActors() {
		return dealActors;
	}

	public Iterable<SysLimitHierarchyModel> getLimitHierarchies() {
		return limitHierarchies;
	}

	public Iterable<SysLimitEntityModel> getLimitEntities() {
		return limitEntities;
	}

	public Iterable<SysDealLimitTypeModel> getDealLimitTypes() {
		return dealLimitTypes;
	}

	public Iterable<SysLimitBlockingRuleModel> getLimitBlockingRule() {
		return limitBlockingRule;
	}

	public Iterable<SysDealActorModel> getActorsForCustomer(Map<Long, Long> dealActors,
			DAADealInfoDto daadDealInfoDto) {

		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();
		this.dealActors.forEach(d -> {
			if (d.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& ((d.getActorTypeSysSeq() == EnumActorType.CP.getActorTypeSysSeq()
							&& dealActors.get(EnumActorType.CP.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.CUST.getActorTypeSysSeq()
									&& dealActors.get(EnumActorType.CUST.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.PCP.getActorTypeSysSeq())
									&& dealActors.get(EnumActorType.PCP.getActorTypeSysSeq()) != null)) {
				dealActorsForThisDealType.add(d);
			}
		});

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();
		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);
		return dealActorsForThisDealTypeAfterRule;
	}

	public Iterable<SysDealActorModel> getActorsForCaps(DAADealInfoDto daadDealInfoDto) {

		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();

		SysDealActorModel dealActorCAP = null;

		for (SysDealActorModel row : this.dealActors) {
			if (row.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& row.getActorTypeSysSeq() == EnumActorType.CAP.getActorTypeSysSeq()) {
				dealActorCAP = row;
				break;
			}
		}

		if (dealActorCAP == null) {
			throw new CorrCustomException("daa.dealActorMetaForCAPNotDefined", null);
		}

		if (daadDealInfoDto.getCaps() != null) {
			for (int i = 1; i <= daadDealInfoDto.getCaps().size(); i++) {
				SysDealActorModel dealActorNew = new SysDealActorModel(dealActorCAP);
				dealActorNew.setActorTypeSysSeq(EnumActorType.CAP.getActorTypeSysSeq());
				dealActorNew.setIsBlockLimit(dealActorCAP.getIsBlockLimit());
				dealActorNew.setIsMandatory(dealActorCAP.getIsMandatory());
				dealActorNew.setDealActorRule(dealActorCAP.getDealActorRule());

				dealActorsForThisDealType.add(dealActorNew);

			}
		}

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();

		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);
		return dealActorsForThisDealTypeAfterRule;

	}

	public Iterable<SysDealActorModel> getActorsForAgreement(DAADealInfoDto daadDealInfoDto) {

		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();

		SysDealActorModel dealActorAgreement = null;

		for (SysDealActorModel row : this.dealActors) {
			if (row.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& row.getActorTypeSysSeq() == EnumActorType.UW.getActorTypeSysSeq()) {
				dealActorAgreement = row;
				break;
			}
		}

		if (dealActorAgreement == null) {
			throw new CorrCustomException("daa.dealActorMetaForAGRNotDefined", null);
		}

//		SysDealActorModel dealActorNew = new SysDealActorModel();
//		
//		dealActorNew.setActorTypeSysSeq(EnumActorType.UW.getActorTypeSysSeq());
//		dealActorNew.setIsBlockLimit(dealActorAgreement.getIsBlockLimit());
//		dealActorNew.setIsMandatory(dealActorAgreement.getIsMandatory());
//		dealActorNew.setDealActorRule(dealActorAgreement.getDealActorRule());

		dealActorAgreement.setActorTypeSysSeq(EnumActorType.UW.getActorTypeSysSeq());
		dealActorsForThisDealType.add(dealActorAgreement);

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();

		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);
		return dealActorsForThisDealTypeAfterRule;

	}

	public Iterable<SysDealActorModel> getActorsForGuarantorCustomer(Map<Long, Long> dealActors,
			DAADealInfoDto daadDealInfoDto) {
		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();

		this.dealActors.forEach(d -> {
			if (d.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& ((d.getActorTypeSysSeq() == EnumActorType.GCP.getActorTypeSysSeq()
							&& dealActors.get(EnumActorType.GCP.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.GCUST.getActorTypeSysSeq()
									&& dealActors.get(EnumActorType.GCUST.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.GPCP.getActorTypeSysSeq())
									&& dealActors.get(EnumActorType.GPCP.getActorTypeSysSeq()) != null)) {
				dealActorsForThisDealType.add(d);
			}
		});

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();

		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);
		return dealActorsForThisDealTypeAfterRule;
	}

	public Iterable<SysDealActorModel> getActorsForCountry(Map<Long, Long> dealActors, DAADealInfoDto daadDealInfoDto) {
		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();

		this.dealActors.forEach(d -> {
			if (d.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& ((d.getActorTypeSysSeq() == EnumActorType.DCR.getActorTypeSysSeq()
							&& dealActors.get(EnumActorType.DCR.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.ICR.getActorTypeSysSeq()
									&& dealActors.get(EnumActorType.ICR.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.ICR2.getActorTypeSysSeq())
									&& dealActors.get(EnumActorType.ICR2.getActorTypeSysSeq()) != null)) {
				dealActorsForThisDealType.add(d);
			}
		});

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();
		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);
		return dealActorsForThisDealTypeAfterRule;

	}

	public Iterable<SysDealActorModel> getActorsForGuarantorCountry(Map<Long, Long> dealActors,
			DAADealInfoDto daadDealInfoDto) {

		List<SysDealActorModel> dealActorsForThisDealType = new ArrayList<>();

		this.dealActors.forEach(d -> {
			if (d.getDealTypeSysSeq() == daadDealInfoDto.getDealType()
					&& ((d.getActorTypeSysSeq() == EnumActorType.GDCR.getActorTypeSysSeq()
							&& dealActors.get(EnumActorType.GDCR.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.GICR.getActorTypeSysSeq()
									&& dealActors.get(EnumActorType.GICR.getActorTypeSysSeq()) != null)
							|| (d.getActorTypeSysSeq() == EnumActorType.GICR2.getActorTypeSysSeq())
									&& dealActors.get(EnumActorType.GICR2.getActorTypeSysSeq()) != null)) {
				dealActorsForThisDealType.add(d);
			}
		});

		List<SysDealActorModel> dealActorsForThisDealTypeAfterRule = new ArrayList<>();

		dealActorsForThisDealTypeAfterRule = DealActorRoutine.executeRule(dealActorsForThisDealType, daadDealInfoDto);

		return dealActorsForThisDealTypeAfterRule;

	}

	public Iterable<SysDealLimitTypeModel> getDealLimitTypes(DAADealInfoDto daadDealInfoDto) {

		List<SysDealLimitTypeModel> dealLimitTypesList = new ArrayList<>();

		this.dealLimitTypes.forEach(d -> {
			if (d.getDealTypeSysSeq() == daadDealInfoDto.getDealType()) {
				if (DealLimitTypeRoutine.executeRule(d, daadDealInfoDto) == 1) {
					dealLimitTypesList.add(d);
				}
			}
		});

		return dealLimitTypesList;

	}

	public Iterable<SysLimitBlockingRuleModel> getLimitBlockingRules(long enumActorType,
			DAADealInfoDto daadDealInfoDto) {

		List<SysLimitBlockingRuleModel> limitBlockingRules = new ArrayList<>();
		this.limitBlockingRule.forEach(row -> {
			if (row.getActorTypeSysSeq() == enumActorType) {
				if (LimitBlockingRoutine.executeRule(row, daadDealInfoDto) == 1) {
					limitBlockingRules.add(row);
				}
			}
		});

		return limitBlockingRules;
	}

	public Iterable<SysLimitHierarchyModel> getLimitHierarchiesForActor(
			Iterable<SysLimitBlockingRuleModel> sysLimitBlockingRuleModels) {

		List<SysLimitHierarchyModel> limitHierarchiesForActor = new ArrayList<>();

		sysLimitBlockingRuleModels.forEach(rule -> limitHierarchies.forEach(h -> {
			if (rule.getLmtTypeSysSeq() == h.getLmtTypeSysSeq()) {
				limitHierarchiesForActor.add(h);
			}
		})

		);
		return limitHierarchiesForActor;
	}

	public Map<Long, String> getLimitEntitiesMap() {
		return limitEntitiesMap;
	}
}
