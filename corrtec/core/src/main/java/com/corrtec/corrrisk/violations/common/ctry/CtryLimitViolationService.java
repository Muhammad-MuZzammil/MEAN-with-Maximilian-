package com.corrtec.corrrisk.violations.common.ctry;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationBaseService;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.violationcheckers.CheckViolationResultDto;

public abstract class CtryLimitViolationService<T extends DAADealActorModel>
		extends DealViolationBaseService<T, CtryLimitViolationModel, CtryLimitDetailViolationModel> {

	private CtryLimitViolationMapper ctryLimitViolationMapper;

	public CtryLimitViolationService(CtryLimitViolationMapper ctryLimitViolationMapper) {
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto filterByActorType(ViolationDealDataDto violationDealDataDto) {

		ViolationDealDataDto filteredViolationDealDataDto = new ViolationDealDataDto();

		filteredViolationDealDataDto.setDaaDealActorExposureMap(violationDealDataDto.getDAADealActorExposureMap());
		filteredViolationDealDataDto.setDaaDealActorDtos(violationDealDataDto.getDaaDealActorDtos().stream()
				.filter(actor -> actor.getActorTypeSysSeq() == EnumActorType.DCR.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.ICR.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.ICR2.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GDCR.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GICR.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GICR2.getActorTypeSysSeq())
				.collect(Collectors.toList()));
		filteredViolationDealDataDto.setParentViolationDealDataDto(violationDealDataDto.getParentViolationDealDataDto());
		return filteredViolationDealDataDto;
	}

	@Override
	public DealViolationModel createOrUpdateLimitMasterViolation(CheckViolationResultDto checkViolationResultDto,
			DealViolationModel dealViolationModel, DAADealActorDto actor, LimitMasterDto limitMasterDto,
			WfLimitCheckRuleModel rule, Byte isRestrictionsIsReport) {

		CtryLimitViolationModel actorLimitViolationModel = dealViolationModel.getDealViolationCtryLimits().stream()
				.filter(v -> v.getCtryLimitSysSeq() == limitMasterDto.getSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst().orElseGet(() -> {
					CtryLimitViolationModel actorLimitViolationModelNew = this.ctryLimitViolationMapper
							.limitMasterDtoToCtryLimitViolationModel(limitMasterDto);
					actorLimitViolationModelNew.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelNew.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelNew.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelNew.setIsExpiryDateViolation(GlobalConstants.BYTE_FALSE);
					return actorLimitViolationModelNew;
				});

		actorLimitViolationModel.setActorTypeSysSeq(actor.getActorTypeSysSeq());
		actorLimitViolationModel.setIsReport(isRestrictionsIsReport);
		setActorLimitViolationFlags(checkViolationResultDto, actorLimitViolationModel);
		dealViolationModel.addCtryLimitViolationRow(actorLimitViolationModel);
		return dealViolationModel;
	}

	private void setActorLimitViolationFlags(CheckViolationResultDto checkViolationResultDto,
			CtryLimitViolationModel actorLimitViolationCreated) {
		actorLimitViolationCreated.setIsExcRestrictionViolation(
				checkViolationResultDto.getIsActorLimitRestrictionsViolations().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitViolationCreated.getIsExcRestrictionViolation());
		actorLimitViolationCreated.setIsRestrictedViolation(
				checkViolationResultDto.getIsActorLimitIsRestrictedViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitViolationCreated.getIsRestrictedViolation());
		actorLimitViolationCreated.setIsExpiryDateViolation(
				checkViolationResultDto.getIsActorLimitExpiryViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitViolationCreated.getIsExpiryDateViolation());
		actorLimitViolationCreated.setIsStatusViolation(
				checkViolationResultDto.getIsActorStatusViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitViolationCreated.getIsStatusViolation());
	}

	@Override
	public DealViolationModel createOrUpdateLimitDetailViolation(LimitDetailDto limitDetailDto,
			CheckViolationResultDto checkViolationResultDto, DealViolationModel dealViolationModel,
			DAADealActorDto actor, LimitMasterDto limitMasterDto, List<LimitDetailDto> limitDetailDtos,
			WfLimitCheckRuleModel rule, Byte isAmountExcessIsReport) {

		// get the CtryLimitViolationModel record if already exists for the actor.
		CtryLimitViolationModel actorLimitViolationModel = dealViolationModel.getDealViolationCtryLimits().stream()
				.filter(v -> v.getCtryLimitSysSeq() == limitDetailDto.getMasterLmtSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst().orElseGet(() -> {

					// create CtryLimitViolationModel record if its violation is being generated for
					// the first time.
					CtryLimitViolationModel actorLimitViolationModelCreated = this.ctryLimitViolationMapper
							.limitMasterDtoToCtryLimitViolationModel(limitMasterDto);
					actorLimitViolationModelCreated.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setIsExpiryDateViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setActorTypeSysSeq(actor.getActorTypeSysSeq());
					actorLimitViolationModelCreated.setIsReport(GlobalConstants.BYTE_FALSE);
					dealViolationModel.addCtryLimitViolationRow(actorLimitViolationModelCreated);
					return actorLimitViolationModelCreated;

				});

		if (actorLimitViolationModel.getDealViolationCtryLimitDetails().isEmpty()) {
			// if there are no CtryLimitDetailViolations for this actor,
			// then create CtryLimitDetailViolation for every limitDetail record marking it
			// with isParentOfOrphan=1
			Set<CtryLimitDetailViolationModel> actorLimitDetailViolationModelsCreated = this.ctryLimitViolationMapper
					.limitDetailDtosToCtryLimitDetailViolationModels(limitDetailDtos);

			for (CtryLimitDetailViolationModel row : actorLimitDetailViolationModelsCreated) {
				row.setIsParentOfOrphan(true);
				row.setIsAmountExcess(GlobalConstants.BYTE_FALSE);
				row.setAmountExcess(BigDecimal.ZERO);
				row.setIsTenorExcess(GlobalConstants.BYTE_FALSE);
				row.setTenorExcess(0L);
				row.setIsThresholdExcess(GlobalConstants.BYTE_FALSE);
				actorLimitViolationModel.addCtryLimitDetailViolationRow(row);
			}

		}

		// get CtryLimitDetailViolation record for the current limitDetail record that
		// is being processed for violation.
		CtryLimitDetailViolationModel actorLimitDetailViolationModel = actorLimitViolationModel
				.getDealViolationCtryLimitDetails().stream()
				.filter(row -> row.getCtryLimitDetailSysSeq() == limitDetailDto.getSysSeq()).findFirst()
				.orElseGet(() -> {

					CtryLimitDetailViolationModel actorLimitDetailViolationModelCreated = this.ctryLimitViolationMapper
							.limitDetailDtoToCtryLimitDetailViolationModel(limitDetailDto);

					return actorLimitDetailViolationModelCreated;
				});

		actorLimitViolationModel.removeCtryLimitDetailViolationRow(actorLimitDetailViolationModel);
		setActorLimitDetailViolationFlags(checkViolationResultDto, actorLimitDetailViolationModel); // update flags for
																									// violation types.
		actorLimitDetailViolationModel.setIsReport(isAmountExcessIsReport);
		actorLimitViolationModel.addCtryLimitDetailViolationRow(actorLimitDetailViolationModel);
		return dealViolationModel;
	}

	private void setActorLimitDetailViolationFlags(CheckViolationResultDto checkViolationResultDto,
			CtryLimitDetailViolationModel actorLimitDetailViolationModel) {

		actorLimitDetailViolationModel.setIsAmountExcess(
				checkViolationResultDto.getIsLimitAmountExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitDetailViolationModel.getIsAmountExcess());

		actorLimitDetailViolationModel.setAmountExcess(
				checkViolationResultDto.getIsLimitAmountExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? checkViolationResultDto.getExcesAmountCV()
						: actorLimitDetailViolationModel.getAmountExcess());

		actorLimitDetailViolationModel.setIsTenorExcess(
				checkViolationResultDto.getIsLimitTenorExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitDetailViolationModel.getIsTenorExcess());

		actorLimitDetailViolationModel.setTenorExcess(
				checkViolationResultDto.getIsLimitTenorExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? checkViolationResultDto.getTenorExcess()
						: actorLimitDetailViolationModel.getTenorExcess());

		actorLimitDetailViolationModel.setIsThresholdExcess(
				checkViolationResultDto.getIsThresholdExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitDetailViolationModel.getIsThresholdExcess());

		actorLimitDetailViolationModel.setIsParentOfOrphan(false);

	}

	public void removeUnnecessaryParentsHierarchy(DAADealActorDto actor, DealViolationModel dealViolationModel,
			LimitMasterDto limitMasterDto) {
		Optional<CtryLimitViolationModel> actorLimitViolationModel = dealViolationModel.getDealViolationCtryLimits()
				.stream().filter(p -> p.getCtryLimitSysSeq() == limitMasterDto.getSysSeq()
						&& p.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst();

		Set<CtryLimitDetailViolationModel> actorLimitDetailViolationModel = null;

		if (actorLimitViolationModel.isPresent()) {
			actorLimitDetailViolationModel = actorLimitViolationModel.get().getDealViolationCtryLimitDetails();

			Set<CtryLimitDetailViolationModel> actorLimitDetailViolationModelForExcess = actorLimitDetailViolationModel
					.stream().filter(p -> !p.getIsParentOfOrphan()).collect(Collectors.toSet());

			List<Long> recordsToRemove = new ArrayList<>();
			for (CtryLimitDetailViolationModel row : actorLimitDetailViolationModel) {
				String limitTypeCode;
				String limitTypeCodeValueSysSeq;

				limitTypeCode = getLimitTypeCodeOrCodeValue(row.getCode());
				limitTypeCodeValueSysSeq = getLimitTypeCodeOrCodeValue(row.getCodeValueSysSeq());

				if (!actorLimitDetailViolationModelForExcess.stream()
						.anyMatch(p -> getLimitTypeCodeOrCodeValue(p.getCode()).startsWith(limitTypeCode)

								&& getLimitTypeCodeOrCodeValue(p.getCodeValueSysSeq())
										.startsWith(limitTypeCodeValueSysSeq))) {

					recordsToRemove.add(row.getCtryLimitDetailSysSeq());

				}
			}

			CtryLimitViolationModel currentActorLimitViolationModel = null;
			for (CtryLimitViolationModel actorLimitViolationModelRow : dealViolationModel
					.getDealViolationCtryLimits()) {
				if (limitMasterDto.getSysSeq().equals(actorLimitViolationModelRow.getCtryLimitSysSeq())
						&& actorLimitViolationModelRow.getActorTypeSysSeq().equals(actor.getActorTypeSysSeq())) {
					currentActorLimitViolationModel = actorLimitViolationModelRow;
					break;
				}
			}

			for (Long actorLimitDetailSysSeq : recordsToRemove) {

				CtryLimitDetailViolationModel unnecessaryCtryLimitDetailViolationModel = actorLimitDetailViolationModel
						.stream().filter(p -> actorLimitDetailSysSeq.equals(p.getCtryLimitDetailSysSeq())).findFirst()
						.get();

				currentActorLimitViolationModel.getDealViolationCtryLimitDetails()
						.remove(unnecessaryCtryLimitDetailViolationModel);
			}
		}
	}

}
