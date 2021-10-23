package com.corrtec.corrrisk.violations.common.pf;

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

public abstract class PfLimitViolationService<T extends DAADealActorModel>
		extends DealViolationBaseService<T, PfLimitViolationModel, PfLimitDetailViolationModel> {

	private PfLimitViolationMapper pfLimitViolationMapper;

	public PfLimitViolationService(PfLimitViolationMapper pfLimitViolationMapper) {
		this.pfLimitViolationMapper = pfLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto filterByActorType(ViolationDealDataDto violationDealDataDto) {

		ViolationDealDataDto filteredViolationDealDataDto = new ViolationDealDataDto();

		filteredViolationDealDataDto.setDaaDealActorExposureMap(violationDealDataDto.getDAADealActorExposureMap());
		filteredViolationDealDataDto.setDaaDealActorDtos(violationDealDataDto.getDaaDealActorDtos().stream()
				.filter(actor -> actor.getActorTypeSysSeq() == EnumActorType.CAP.getActorTypeSysSeq())
				.collect(Collectors.toList()));
		filteredViolationDealDataDto.setParentViolationDealDataDto(violationDealDataDto.getParentViolationDealDataDto());
		return filteredViolationDealDataDto;
	}

	@Override
	public DealViolationModel createOrUpdateLimitMasterViolation(CheckViolationResultDto checkViolationResultDto,
			DealViolationModel dealViolationModel, DAADealActorDto actor, LimitMasterDto limitMasterDto, WfLimitCheckRuleModel rule, Byte isRestrictionsIsReport) {

		PfLimitViolationModel actorLimitViolationModel = dealViolationModel.getDealViolationPfLimits().stream()
				.filter(v -> v.getPfLimitSysSeq() == limitMasterDto.getSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst()
				.orElseGet(() -> {
					PfLimitViolationModel actorLimitViolationModelNew = this.pfLimitViolationMapper.limitMasterDtoToPfLimitViolationModel(limitMasterDto);
					//actorLimitViolationModelNew.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
					//actorLimitViolationModelNew.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelNew.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					return actorLimitViolationModelNew;
				});

		
		actorLimitViolationModel.setActorTypeSysSeq(actor.getActorTypeSysSeq());
		actorLimitViolationModel.setIsReport(isRestrictionsIsReport);
		setActorLimitViolationFlags(checkViolationResultDto, actorLimitViolationModel);
		dealViolationModel.addPfLimitViolationRow(actorLimitViolationModel);
		return dealViolationModel;
	}

	private void setActorLimitViolationFlags(CheckViolationResultDto checkViolationResultDto,
			PfLimitViolationModel actorLimitViolationCreated) {
//		actorLimitViolationCreated.setIsExcRestrictionViolation(
//				checkViolationResultDto.getIsActorLimitRestrictionsViolations().equals(GlobalConstants.BYTE_TRUE)
//						? GlobalConstants.BYTE_TRUE
//						: actorLimitViolationCreated.getIsExcRestrictionViolation());
//		actorLimitViolationCreated.setIsRestrictedViolation(
//				checkViolationResultDto.getIsActorLimitIsRestrictedViolation().equals(GlobalConstants.BYTE_TRUE)
//						? GlobalConstants.BYTE_TRUE
//						: actorLimitViolationCreated.getIsRestrictedViolation());
//		actorLimitViolationCreated.setIsExpiryDateViolation(
//				checkViolationResultDto.getIsActorLimitExpiryViolation().equals(GlobalConstants.BYTE_TRUE)
//						? GlobalConstants.BYTE_TRUE
//						: actorLimitViolationCreated.getIsExpiryDateViolation());
		actorLimitViolationCreated.setIsStatusViolation(
				checkViolationResultDto.getIsActorStatusViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: actorLimitViolationCreated.getIsStatusViolation());
	}

	@Override
	public DealViolationModel createOrUpdateLimitDetailViolation(LimitDetailDto limitDetailDto,
			CheckViolationResultDto checkViolationResultDto, DealViolationModel dealViolationModel,
			DAADealActorDto actor, LimitMasterDto limitMasterDto, List<LimitDetailDto> limitDetailDtos, WfLimitCheckRuleModel rule, Byte isAmountExcessIsReport) {

		PfLimitViolationModel actorLimitViolationModel = dealViolationModel.getDealViolationPfLimits().stream()
				.filter(v -> v.getPfLimitSysSeq() == limitDetailDto.getMasterLmtSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst().orElseGet(() -> {

					PfLimitViolationModel actorLimitViolationModelCreated = this.pfLimitViolationMapper
							.limitMasterDtoToPfLimitViolationModel(limitMasterDto);
//					actorLimitViolationModelCreated.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
//					actorLimitViolationModelCreated.setIsExpiryDateViolation(GlobalConstants.BYTE_FALSE);
//					actorLimitViolationModelCreated.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					actorLimitViolationModelCreated.setActorTypeSysSeq(actor.getActorTypeSysSeq());
					actorLimitViolationModelCreated.setIsReport(GlobalConstants.BYTE_FALSE);
					dealViolationModel.addPfLimitViolationRow(actorLimitViolationModelCreated);
					return actorLimitViolationModelCreated;

				});

		if (actorLimitViolationModel.getDealViolationPfLimitDetails().isEmpty()) {
			Set<PfLimitDetailViolationModel> actorLimitDetailViolationModelsCreated = this.pfLimitViolationMapper
					.limitDetailDtosToPfLimitDetailViolationModels(limitDetailDtos);

			for (PfLimitDetailViolationModel row : actorLimitDetailViolationModelsCreated) {
				row.setIsParentOfOrphan(true);
				row.setIsAmountExcess(GlobalConstants.BYTE_FALSE);
				row.setAmountExcess(BigDecimal.ZERO);
				row.setIsTenorExcess(GlobalConstants.BYTE_FALSE);
				row.setTenorExcess(0L);
				actorLimitViolationModel.addPfLimitDetailViolationRow(row);
			}

		}

		PfLimitDetailViolationModel actorLimitDetailViolationModel = actorLimitViolationModel
				.getDealViolationPfLimitDetails().stream()
				.filter(row -> row.getPfLimitDetailSysSeq() == limitDetailDto.getSysSeq()).findFirst()
				.orElseGet(() -> {

					PfLimitDetailViolationModel actorLimitDetailViolationModelCreated = this.pfLimitViolationMapper
							.limitDetailDtoToPfLimitDetailViolationModel(limitDetailDto);

					return actorLimitDetailViolationModelCreated;
				});

		actorLimitViolationModel.removePfLimitDetailViolationRow(actorLimitDetailViolationModel);
		setActorLimitDetailViolationFlags(checkViolationResultDto, actorLimitDetailViolationModel);
		actorLimitDetailViolationModel.setIsReport(isAmountExcessIsReport);
		actorLimitViolationModel.addPfLimitDetailViolationRow(actorLimitDetailViolationModel);
		return dealViolationModel;
	}

	private void setActorLimitDetailViolationFlags(CheckViolationResultDto checkViolationResultDto,
			PfLimitDetailViolationModel actorLimitDetailViolationModel) {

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

		actorLimitDetailViolationModel.setIsParentOfOrphan(false);

	}

	public void removeUnnecessaryParentsHierarchy(DAADealActorDto actor, DealViolationModel dealViolationModel,
			LimitMasterDto limitMasterDto) {
		Optional<PfLimitViolationModel> actorLimitViolationModel = dealViolationModel.getDealViolationPfLimits()
				.stream().filter(p -> p.getPfLimitSysSeq() == limitMasterDto.getSysSeq()
						&& p.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst();

		Set<PfLimitDetailViolationModel> actorLimitDetailViolationModel = null;

		if (actorLimitViolationModel.isPresent()) {
			actorLimitDetailViolationModel = actorLimitViolationModel.get().getDealViolationPfLimitDetails();

			Set<PfLimitDetailViolationModel> actorLimitDetailViolationModelForExcess = actorLimitDetailViolationModel
					.stream().filter(p -> !p.getIsParentOfOrphan()).collect(Collectors.toSet());

			List<Long> recordsToRemove = new ArrayList<>();
			for (PfLimitDetailViolationModel row : actorLimitDetailViolationModel) {
				String limitTypeCode;
				String limitTypeCodeValueSysSeq;

				limitTypeCode = getLimitTypeCodeOrCodeValue(row.getCode());
				limitTypeCodeValueSysSeq = getLimitTypeCodeOrCodeValue(row.getCodeValueSysSeq());

				if (!actorLimitDetailViolationModelForExcess.stream()
						.anyMatch(p -> getLimitTypeCodeOrCodeValue(p.getCode()).startsWith(limitTypeCode)

								&& getLimitTypeCodeOrCodeValue(p.getCodeValueSysSeq())
										.startsWith(limitTypeCodeValueSysSeq))) {

					recordsToRemove.add(row.getPfLimitDetailSysSeq());

				}
			}

			PfLimitViolationModel currentActorLimitViolationModel = null;
			for (PfLimitViolationModel actorLimitViolationModelRow : dealViolationModel
					.getDealViolationPfLimits()) {
				if (actorLimitViolationModelRow.getPfLimitSysSeq() == limitMasterDto.getSysSeq()
						&& actorLimitViolationModelRow.getActorTypeSysSeq() == actor.getActorTypeSysSeq()) {
					currentActorLimitViolationModel = actorLimitViolationModelRow;
					break;
				}
			}

			for (Long actorLimitDetailSysSeq : recordsToRemove) {

				PfLimitDetailViolationModel unnecessaryCtryLimitDetailViolationModel = actorLimitDetailViolationModel
						.stream().filter(p -> p.getPfLimitDetailSysSeq() == actorLimitDetailSysSeq).findFirst().get();
				currentActorLimitViolationModel.getDealViolationPfLimitDetails()
						.remove(unnecessaryCtryLimitDetailViolationModel);
			}
		}
	}

}
