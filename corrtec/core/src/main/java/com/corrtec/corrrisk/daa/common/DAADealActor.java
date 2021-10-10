package com.corrtec.corrrisk.daa.common;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeModel;
import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.ConstActorType;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public abstract class DAADealActor<T extends DAADealActorModel, U extends DAADealActorDetailModel, V extends DAADealActorExposureModel> {

	protected JpaRepository<T, Long> dealActorRepository;
	protected JpaRepository<U, Long> dealActorDetailRepository;
	protected JpaRepository<V, Long> dealActorExposureRepository;
	protected DAADealActorRepository daaDealActorRepository;
	private SysLimitCategoryService sysLimitCategoryService;

	@Autowired
	protected MetaInfo metaInfo; // TODO - metaInfo object should be created at DAABase level and then passed to
									// DAA through daaDealInfoDto.

	public DAADealActor() {

	}
@Autowired
	public DAADealActor(JpaRepository<T, Long> dealActorRepository, JpaRepository<U, Long> dealActorDetailRepository,
			JpaRepository<V, Long> dealActorExposureRepository, DAADealActorRepository daaDealActorRepository,
			SysLimitCategoryService sysLimitCategoryService) {

		this.dealActorRepository = dealActorRepository;
		this.dealActorDetailRepository = dealActorDetailRepository;
		this.dealActorExposureRepository = dealActorExposureRepository;
		this.daaDealActorRepository = daaDealActorRepository;
		this.sysLimitCategoryService = sysLimitCategoryService;
	}

	public void generateAndSaveAllRows(DAADealInfoDto daaDealInfoDto) {
		List<T> daaCompleteRows = null;

		// GENERATE ROWS IN DAATRANS , DTL , EXP
		daaCompleteRows = generateDAARows(daaDealInfoDto);

		// SAVE DEALACTOR => ALL ROWS
		this.dealActorRepository.saveAll(daaCompleteRows);
	}

	protected List<T> generateDAARows(DAADealInfoDto daaDealInfoDto) {
		List<T> daaActorRows = new ArrayList<>();

		getActors(daaDealInfoDto).forEach(row -> {
			// Create A Row In => DAATRANS .
			T daaActorRow = createDAARow(daaDealInfoDto, row);

			// Create A Row In => DTL , EXP
			daaActorRow = generateDAAChildRows(daaDealInfoDto, daaActorRow);
			daaActorRows.add(daaActorRow);

		});
		return daaActorRows;
	}

	protected T generateDAADetailRows(DAADealInfoDto daaDealInfoDto, T daaActorRow) {

		List<DAAApplicableLimitHierarchyDto> applicablLimitHierarchies = findApplicableLimitHierarchies(daaActorRow,
				daaDealInfoDto, getActorTypeSysSeq(daaActorRow));

		autoCreateLimitsIfRequired(daaDealInfoDto, daaActorRow);

		List<DAALimitDetailDto> limitDetailsForThisActor = loadLimitDetailsForActorAndLegalEntity(
				getActorSysSeq(daaActorRow), getActorTypeSysSeq(daaActorRow), daaDealInfoDto);

		List<DAAApplicableLimitHierarchyDto> applicableLimitTypes = applicablLimitHierarchies.stream()
				.filter(node -> node.getEnumLimitEntity() == EnumLimitEntity.LT.getLimitEntitySysSeq())
				.collect(Collectors.toList());

		int traversedRecords = 0;

		List<ActorLimitsNotDefinedException> limitsNotDefinedExceptions = new ArrayList<>();
		for (DAAApplicableLimitHierarchyDto lt : applicableLimitTypes) {
			traversedRecords++;
			List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitType = determineOrderedLimitHierarchyForThisLimitType(
					applicablLimitHierarchies, lt);

			List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitTypeWithCodeValues = setCodeAndCodeValueForHierarchy(
					daaDealInfoDto, daaActorRow, orderedLimitHierarchyForThisLimitType);

			TenorLimitInfo tenorLimitInfo = null;
			if (getActorTypeSysSeq(daaActorRow) != EnumActorType.UW.getActorTypeSysSeq()) {
				tenorLimitInfo = determineCodeAndCodeValueForTenorLimitToBeMatched(
						orderedLimitHierarchyForThisLimitTypeWithCodeValues);
			}

			try {
				createDAADetailRowConsideringOptionalLimits(daaDealInfoDto, daaActorRow, limitDetailsForThisActor, lt,
						orderedLimitHierarchyForThisLimitTypeWithCodeValues, tenorLimitInfo);
			} catch (ActorLimitsNotDefinedException ex) {
				limitsNotDefinedExceptions.add(ex);
			}

			if (traversedRecords == applicableLimitTypes.size() && !limitsNotDefinedExceptions.isEmpty()) {
				throw new ActorLimitsNotDefinedException(limitsNotDefinedExceptions);
			}

		}

		return daaActorRow;

	}

	private boolean isLimitDefinedForUW(List<DAALimitDetailDto> limitDetailsForThisActor,
			DAAApplicableLimitHierarchyDto lt,
			List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitTypeWithCodeValues) {

		String codeValueSysSeq = orderedLimitHierarchyForThisLimitTypeWithCodeValues.stream()
				.filter(p -> p.getCode().equals("LT,UW")).findFirst().get().getCodeValueSysSeq();
		if (lt.getLimitTypeSysSeq() == AgreementConst.EXTERNAL_LIMITTYPE) {
			return limitDetailsForThisActor.stream()
					.anyMatch(ld -> ld.getCode().equals("LT,UW") && ld.getCodeValueSysSeq().equals(codeValueSysSeq));
		} else if (lt.getLimitTypeSysSeq() == AgreementConst.INTERNAL_LIMITTYPE) {
			return limitDetailsForThisActor.stream()
					.anyMatch(ld -> ld.getCode().equals("LT,UW") && ld.getCodeValueSysSeq().equals(codeValueSysSeq));
		} else {
			return false;
		}
	}

	private void createDAADetailRowConsideringOptionalLimits(DAADealInfoDto daaDealInfoDto, T daaActorRow,
			List<DAALimitDetailDto> limitDetailsForThisActor, DAAApplicableLimitHierarchyDto lt,
			List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitTypeWithCodeValues,
			TenorLimitInfo tenorLimitInfo) throws CorrCustomException {

		boolean isLimitDefined = false;
		if (getActorTypeSysSeq(daaActorRow) == EnumActorType.UW.getActorTypeSysSeq()) {

			isLimitDefined = isLimitDefinedForUW(limitDetailsForThisActor, lt,
					orderedLimitHierarchyForThisLimitTypeWithCodeValues);

		} else {
			isLimitDefined = isLimitDefined(limitDetailsForThisActor, tenorLimitInfo);
		}

		if (isLimitDefined) {
			orderedLimitHierarchyForThisLimitTypeWithCodeValues.forEach(lhl -> {
				DAALimitDetailDto matchedLimitDetailRecord = determineMatchingLimitDetailRecord(daaDealInfoDto, lhl,
						limitDetailsForThisActor, tenorLimitInfo);

				createDAADetailRow(matchedLimitDetailRecord, daaActorRow);
			});
		} else {

			if (metaInfo.getLimitTypesMap().get(lt.getLimitTypeSysSeq()).getIsMandatoryLmt()
					.equals(GlobalConstants.BYTE_FALSE)) {

				for (DAAApplicableLimitHierarchyDto lhl : orderedLimitHierarchyForThisLimitTypeWithCodeValues) {
					createDAADetailRow(lhl, daaActorRow);
				}
				return;

			}

			throw new ActorLimitsNotDefinedException(getActorTypeSysSeq(daaActorRow), getActorSysSeq(daaActorRow),
					lt.getLimitTypeSysSeq());
		}
	}

	private void autoCreateLimitsIfRequired(DAADealInfoDto daaDealInfoDto, T daaActorRow) {
		if (!isLimitMasterExists(getActorSysSeq(daaActorRow), daaDealInfoDto)) {
			SysLimitCategoryModel sysLimitCategoryModel = sysLimitCategoryService
					.getDetail(getLimitCategory().getEnumLimitCategory());
			if (sysLimitCategoryModel.getIsAutoCreationAllowed().equals(GlobalConstants.BYTE_TRUE)) {
				autoCreateLimits(getActorSysSeq(daaActorRow), daaDealInfoDto);

			}
		}
	}

	private List<DAAApplicableLimitHierarchyDto> setCodeAndCodeValueForHierarchy(DAADealInfoDto daaDealInfoDto,
			T daaActorRow, List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitType) {

		List<DAAApplicableLimitHierarchyDto> orderedLimitHierarchyForThisLimitTypeWithCodeValues = new ArrayList<>();
		String parentCode = "";
		String parentCodeValueSysSeq = "";

		if (getActorTypeSysSeq(daaActorRow) == EnumActorType.UW.getActorTypeSysSeq()) {
			for (DAAApplicableLimitHierarchyDto lh : orderedLimitHierarchyForThisLimitType) {
				if (lh.getEnumLimitEntity() != EnumLimitEntity.CS.getLimitEntitySysSeq()) {
					DAAApplicableLimitHierarchyDto limitHierarchyLevelWithCodeValues = setCodeAndCodeValueForThisLimitHierarchyLevel(
							daaDealInfoDto, lh, parentCode, parentCodeValueSysSeq, getActorTypeSysSeq(daaActorRow));
					orderedLimitHierarchyForThisLimitTypeWithCodeValues.add(limitHierarchyLevelWithCodeValues);
					parentCode = limitHierarchyLevelWithCodeValues.getCode();
					parentCodeValueSysSeq = limitHierarchyLevelWithCodeValues.getCodeValueSysSeq();

				} else {

					Iterator<ContingentConditionSetModel> iteratorCS = daaDealInfoDto.getUwConditionSets().iterator();
					ContingentConditionSetModel cs;
					if (iteratorCS.hasNext()) {
						cs = iteratorCS.next();
						lh.setCode(cs.getCode());
						lh.setCodeValueSysSeq(cs.getCodeValueSysSeq());
						orderedLimitHierarchyForThisLimitTypeWithCodeValues.add(lh);
					}

					while (iteratorCS.hasNext()) {
						cs = iteratorCS.next();
						DAAApplicableLimitHierarchyDto limitHierarchyLevelWithCodeValues = new DAAApplicableLimitHierarchyDto();
						limitHierarchyLevelWithCodeValues.setCode(cs.getCode());
						limitHierarchyLevelWithCodeValues.setCodeValueSysSeq(cs.getCodeValueSysSeq());
						limitHierarchyLevelWithCodeValues.setEnumLimitEntity(lh.getEnumLimitEntity());
						limitHierarchyLevelWithCodeValues.setLimitHierarchyOrder(lh.getLimitHierarchyOrder());
						limitHierarchyLevelWithCodeValues.setLimitTypeSysSeq(lh.getLimitTypeSysSeq());
						orderedLimitHierarchyForThisLimitTypeWithCodeValues.add(limitHierarchyLevelWithCodeValues);
					}
				}
			}

		} else {
			for (DAAApplicableLimitHierarchyDto lh : orderedLimitHierarchyForThisLimitType) {
				DAAApplicableLimitHierarchyDto limitHierarchyLevelWithCodeValues = setCodeAndCodeValueForThisLimitHierarchyLevel(
						daaDealInfoDto, lh, parentCode, parentCodeValueSysSeq, getActorTypeSysSeq(daaActorRow));
				orderedLimitHierarchyForThisLimitTypeWithCodeValues.add(limitHierarchyLevelWithCodeValues);
				parentCode = limitHierarchyLevelWithCodeValues.getCode();
				parentCodeValueSysSeq = limitHierarchyLevelWithCodeValues.getCodeValueSysSeq();
			}
		}

		parentCode = "";
		parentCodeValueSysSeq = "";
		return orderedLimitHierarchyForThisLimitTypeWithCodeValues;
	}

	protected T generateDAAExposureRows(DAADealInfoDto daaDealInfoDto, T actorRow) {

		createDAAExposureRow(daaDealInfoDto, actorRow);
		return actorRow;
	}

	private T generateDAAChildRows(DAADealInfoDto daaDealInfoDto, T actorRow) {
		if (isBlockLimit(actorRow) == GlobalConstants.BYTE_TRUE) {
			try {
				actorRow = generateDAADetailRows(daaDealInfoDto, actorRow);
			} catch (ActorLimitsNotDefinedException ex) {
				for (ActorLimitsNotDefinedException row : ex.getInnerExceptions()) {
					row.setLimitTypeName(metaInfo.getLimitTypesMap().get(row.getLimitTypeSysSeq()).getLmtTypeName());
					row.setActorTypeName(metaInfo.getActorTypesMap().get(row.getActorTypeSysSeq()).getActorName());
					row.setActorCode(getActorCode(getActorSysSeq(actorRow)));
				}
				throw ex;
			}
			actorRow = generateDAAExposureRows(daaDealInfoDto, actorRow);
		}
		return actorRow;
	}

	private List<DAAApplicableLimitHierarchyDto> determineOrderedLimitHierarchyForThisLimitType(
			List<DAAApplicableLimitHierarchyDto> applicableLimitHierarchies, DAAApplicableLimitHierarchyDto limitType) {

		return applicableLimitHierarchies.stream()
				.filter(node -> node.getLimitTypeSysSeq() == limitType.getLimitTypeSysSeq())
				.sorted(java.util.Comparator.comparing(DAAApplicableLimitHierarchyDto::getLimitHierarchyOrder))
				.collect(Collectors.toList());

	}

	private DAALimitDetailDto determineMatchingLimitDetailRecord(DAADealInfoDto daaDealInfoDto,
			DAAApplicableLimitHierarchyDto limitHierarchyLevelForThisLimitTypeWithCodeValues,
			List<DAALimitDetailDto> limitDetailsForThisActor, TenorLimitInfo tenorLimitInfo) {

		DAALimitDetailDto matchedLimitDetail;
		if (limitHierarchyLevelForThisLimitTypeWithCodeValues.getEnumLimitEntity() == EnumLimitEntity.TN
				.getLimitEntitySysSeq()) {
			Supplier<Stream<DAALimitDetailDto>> parentOfTenorSupplier = () -> {
				return limitDetailsForThisActor.stream()
						.filter(ld -> ld.getCode().equals(limitHierarchyLevelForThisLimitTypeWithCodeValues.getCode())
								&& ld.getCodeValueSysSeq()
										.startsWith(tenorLimitInfo.getParentOfTenorLimitCodeValue() + ","));
			};

			DAALimitDetailDto tenorLimitWithMaximumTenor = parentOfTenorSupplier.get()
					.sorted((t1, t2) -> Integer.parseInt(t2.getLimitKey()) - Integer.parseInt(t1.getLimitKey()))
					.findFirst().get();

			matchedLimitDetail = parentOfTenorSupplier.get()
					.filter(tenor -> Long.parseLong(tenor.getLimitKey()) >= daaDealInfoDto.getDealTenor())
					.sorted((t1, t2) -> Integer.parseInt(t1.getLimitKey()) - Integer.parseInt(t2.getLimitKey()))
					.findFirst().orElseGet(() -> {
						return tenorLimitWithMaximumTenor;
					});

		} else {
			matchedLimitDetail = limitDetailsForThisActor.stream()
					.filter(ld -> ld.getCode().equals(limitHierarchyLevelForThisLimitTypeWithCodeValues.getCode())
							&& ld.getCodeValueSysSeq()
									.equals(limitHierarchyLevelForThisLimitTypeWithCodeValues.getCodeValueSysSeq()))
					.findFirst()
					.orElseThrow(() -> new CorrCustomException("daa.nonTenorlimitDetailSysSeqDeterminationError",
							new String[] { limitHierarchyLevelForThisLimitTypeWithCodeValues.getCode(),
									limitHierarchyLevelForThisLimitTypeWithCodeValues.getCodeValueSysSeq() }));
		}
		return matchedLimitDetail;
	}

	private boolean isLimitDefined(List<DAALimitDetailDto> limitDetailsForThisActor, TenorLimitInfo tenorLimitInfo) {

		return limitDetailsForThisActor.stream().anyMatch(ld -> ld.getCode().equals(tenorLimitInfo.getTenorLimitCode())
				&& ld.getCodeValueSysSeq().startsWith(tenorLimitInfo.getParentOfTenorLimitCodeValue() + ","));
	}

	private TenorLimitInfo determineCodeAndCodeValueForTenorLimitToBeMatched(
			List<DAAApplicableLimitHierarchyDto> limitHierarchyForThisLimitTypeWithCodeValues) {

		TenorLimitInfo tenorLimitInfo = new TenorLimitInfo();

		tenorLimitInfo.setTenorLimitCode(limitHierarchyForThisLimitTypeWithCodeValues.stream()
				.filter(lhl -> lhl.getEnumLimitEntity() == EnumLimitEntity.TN.getLimitEntitySysSeq()).findFirst()
				.orElseThrow(() -> new CorrCustomException("daa.targetTenorLimitDeterminationError", null)).getCode());

		tenorLimitInfo.setTenorLimitCodeValue(limitHierarchyForThisLimitTypeWithCodeValues.stream()
				.filter(lhl -> lhl.getEnumLimitEntity() == EnumLimitEntity.TN.getLimitEntitySysSeq()).findFirst()
				.orElseThrow(() -> new CorrCustomException("daa.targetTenorLimitDeterminationError", null))
				.getCodeValueSysSeq());

		tenorLimitInfo.setParentOfTenorLimitCodeValue(tenorLimitInfo.getTenorLimitCodeValue().substring(0,
				tenorLimitInfo.getTenorLimitCodeValue().lastIndexOf(',')));

		return tenorLimitInfo;
	}

	private DAAApplicableLimitHierarchyDto setCodeAndCodeValueForThisLimitHierarchyLevel(DAADealInfoDto daaDealInfoDto,
			DAAApplicableLimitHierarchyDto limitHierarchyLevel, String parentCode, String parentCodeValueSysSeq,
			long actorTypeSysSeq) {

		Long dealEntityValue;

		if (limitHierarchyLevel.getEnumLimitEntity() == EnumLimitEntity.LT.getLimitEntitySysSeq()) {
			dealEntityValue = limitHierarchyLevel.getLimitTypeSysSeq();
		} else if (limitHierarchyLevel.getEnumLimitEntity() == EnumLimitEntity.TN.getLimitEntitySysSeq()) {
			dealEntityValue = daaDealInfoDto.getDealTenor();
		} else {
			dealEntityValue = determineDealEntityValue(daaDealInfoDto, actorTypeSysSeq, limitHierarchyLevel);
		}

		String code = this.metaInfo.getLimitEntitiesMap().get(limitHierarchyLevel.getEnumLimitEntity());

		limitHierarchyLevel.setCode((parentCode.isEmpty()) ? String.valueOf(code) : parentCode + "," + code);
		limitHierarchyLevel.setCodeValueSysSeq((parentCodeValueSysSeq.isEmpty()) ? String.valueOf(dealEntityValue)
				: parentCodeValueSysSeq + "," + dealEntityValue);

		return limitHierarchyLevel;
	}

	private Long determineDealEntityValue(DAADealInfoDto daaDealInfoDto, long actorTypeSysSeq,
			DAAApplicableLimitHierarchyDto limitHierarchyLevel) {

		Long dealEntityValue = null;
		DealEntityValueBasedOnActor dealEntity = daaDealInfoDto.getDealLimitEntities()
				.get(limitHierarchyLevel.getEnumLimitEntity());

		if (dealEntity.isActorBased()) {

			switch ((int) actorTypeSysSeq) {

			case ConstActorType.DCR:
			case ConstActorType.GDCR:
				dealEntityValue = dealEntity.getEntityValue_DCR();
				break;

			case ConstActorType.ICR:
			case ConstActorType.GICR:
				dealEntityValue = dealEntity.getEntityValue_ICR();
				break;

			case ConstActorType.ICR2:
			case ConstActorType.GICR2:
				dealEntityValue = dealEntity.getEntityValue_ICR2();
				break;

			case ConstActorType.PCP:
			case ConstActorType.GPCP:
				dealEntityValue = dealEntity.getEntityValue_PCP();
				break;

			case ConstActorType.CP:
			case ConstActorType.GCP:
				dealEntityValue = dealEntity.getEntityValue_CP();
				break;

			case ConstActorType.CUST:
			case ConstActorType.GCUST:
				dealEntityValue = dealEntity.getEntityValue_CUST();
				break;

			default:
				break;

			}

			if (dealEntityValue == null) {
				throw new CorrCustomException("daa.dealEntityValueBasedOnActorIsNull", new String[] {
						String.valueOf(limitHierarchyLevel.getEnumLimitEntity()), String.valueOf(actorTypeSysSeq) });
			}

		} else {

			dealEntityValue = dealEntity.getEntityValue();
			if (dealEntityValue == null) {
				throw new CorrCustomException("daa.dealEntityValueIsNull",
						new String[] { String.valueOf(limitHierarchyLevel.getEnumLimitEntity()) });
			}
		}

		return dealEntityValue;
	}

	private List<DAAApplicableLimitHierarchyDto> findApplicableLimitHierarchies(T daaActorRow,
			DAADealInfoDto daaDealInfoDto, long enumActorType) {

		Iterable<SysDealLimitTypeModel> dealLimitTypes = metaInfo.getDealLimitTypes(daaDealInfoDto);

		Iterable<SysLimitBlockingRuleModel> limitBlockingRules = metaInfo.getLimitBlockingRules(enumActorType,
				daaDealInfoDto);
		List<SysLimitBlockingRuleModel> applicableLimitBlockingRules = new ArrayList<>();

		dealLimitTypes.forEach(dlt -> limitBlockingRules.forEach(lbr -> {
			if (dlt.getLmtTypeSysSeq() == lbr.getLmtTypeSysSeq()) {
				applicableLimitBlockingRules.add(lbr);
			}
		}));

		Iterable<SysLimitHierarchyModel> applicableLimitHierarchyModels;
		List<DAAApplicableLimitHierarchyDto> daaApplicableLimitHierarchyDto = new ArrayList<>();

		applicableLimitHierarchyModels = metaInfo.getLimitHierarchiesForActor(applicableLimitBlockingRules);

		applicableLimitHierarchyModels.forEach(alh -> {
			DAAApplicableLimitHierarchyDto limitHierarchy = new DAAApplicableLimitHierarchyDto();
			limitHierarchy.setLimitTypeSysSeq(alh.getLmtTypeSysSeq());
			limitHierarchy.setEnumLimitEntity(alh.getLmtEntitySysSeq());
			limitHierarchy.setLimitHierarchyOrder(alh.getLmtHrchyOrder());

			daaApplicableLimitHierarchyDto.add(limitHierarchy);
		});

		if (daaApplicableLimitHierarchyDto.isEmpty()) {
			throw new CorrCustomException("daa.noApplicableLimitHierarchies",
					new String[] { String.valueOf(getActorTypeSysSeq(daaActorRow)) });
		}

		return daaApplicableLimitHierarchyDto;
	}

	public abstract long getActorTypeSysSeq(T actorRow);

	public abstract long getActorSysSeq(T actorRow);

	public abstract byte isBlockLimit(T actorRow);

	public abstract List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq,
			long actorTypeSysSeq, DAADealInfoDto daaDealInfoDto);

	public abstract T createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel);

	public abstract void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, T actorRow);

	public abstract void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto, T actorRow);

	public abstract void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, T actorRow);

	public abstract Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto);

	public abstract boolean isLimitMasterExists(long actorSysSeq, DAADealInfoDto daaDealInfoDto);

	public abstract void autoCreateLimits(long actorSysSeq, DAADealInfoDto daaDealInfoDto);
	
	public abstract void updateIsLimitChange(DAADealInfoDto daaDealInfoDto);

	public abstract EnumLimitCategory getLimitCategory();

	public abstract void deleteAllRows(DAADealInfoDto daaDealInfoDto);

	public abstract String getActorCode(Long actorSysSeq);

	/**
	 * This method would and actor type specific exposures of a deal from the
	 * respective repositories (DAA, DAAD, and DAADEx)
	 * 
	 * @param dealSysSeq The numeric sequence number of the deal, for which exposure
	 *                   needs to be fetched.
	 * @return A List of Dtos containing the specific (and limited) data for the
	 *         limit exposures only.
	 * @see com.corrtec.corrrisk.daa.common.DAALimitExposureDto
	 */
	public abstract List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq);
	

}
