package com.corrtec.corrrisk.violations.common.cust;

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

public abstract class CustLimitViolationService<T extends DAADealActorModel>
		extends DealViolationBaseService<T, CustLimitViolationModel, CustLimitDetailViolationModel> {

	private CustLimitViolationMapper custLimitViolationMapper;

	public CustLimitViolationService(CustLimitViolationMapper custLimitViolationMapper) {
		this.custLimitViolationMapper = custLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto filterByActorType(ViolationDealDataDto violationDealDataDto) {

		ViolationDealDataDto filteredViolationDealDataDto = new ViolationDealDataDto();

		filteredViolationDealDataDto.setDaaDealActorExposureMap(violationDealDataDto.getDAADealActorExposureMap());
		filteredViolationDealDataDto.setDaaDealActorDtos(violationDealDataDto.getDaaDealActorDtos().stream()
				.filter(actor -> actor.getActorTypeSysSeq() == EnumActorType.CP.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.CUST.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.PCP.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GCP.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GCUST.getActorTypeSysSeq()
						|| actor.getActorTypeSysSeq() == EnumActorType.GPCP.getActorTypeSysSeq())
				.collect(Collectors.toList()));

		filteredViolationDealDataDto.setParentViolationDealDataDto(violationDealDataDto.getParentViolationDealDataDto());
		return filteredViolationDealDataDto;
	}

	@Override
	public DealViolationModel createOrUpdateLimitMasterViolation(CheckViolationResultDto checkViolationResultDto,
			DealViolationModel dealViolationModel, DAADealActorDto actor, LimitMasterDto limitMasterDto,
			WfLimitCheckRuleModel rule, Byte isRestrictionsIsReport) {

		CustLimitViolationModel cbViolation = dealViolationModel.getDealViolationCustLimits().stream()
				.filter(v -> v.getCbLimitSysSeq() == limitMasterDto.getSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst().orElseGet(() -> {
					CustLimitViolationModel cbViolationNew = this.custLimitViolationMapper
							.limitMasterDtoToCustLimitViolationModel(limitMasterDto);
					cbViolationNew.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
					cbViolationNew.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					cbViolationNew.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					cbViolationNew.setIsExpiryDateViolation(GlobalConstants.BYTE_FALSE);
					return cbViolationNew;
				});

		cbViolation.setActorTypeSysSeq(actor.getActorTypeSysSeq());
		cbViolation.setIsReport(isRestrictionsIsReport);
		setCustLimitViolationFlags(checkViolationResultDto, cbViolation);
		dealViolationModel.addCustLimitViolationRow(cbViolation);
		return dealViolationModel;
	}

	private void setCustLimitViolationFlags(CheckViolationResultDto checkViolationResultDto,
			CustLimitViolationModel cbViolationCreated) {

		cbViolationCreated.setIsExcRestrictionViolation(
				checkViolationResultDto.getIsActorLimitRestrictionsViolations().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: cbViolationCreated.getIsExcRestrictionViolation());
		cbViolationCreated.setIsRestrictedViolation(
				checkViolationResultDto.getIsActorLimitIsRestrictedViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: cbViolationCreated.getIsRestrictedViolation());
		cbViolationCreated.setIsExpiryDateViolation(
				checkViolationResultDto.getIsActorLimitExpiryViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: cbViolationCreated.getIsExpiryDateViolation());
		cbViolationCreated.setExpiryDate(
				checkViolationResultDto.getIsActorLimitExpiryViolation().equals(GlobalConstants.BYTE_TRUE)
						? checkViolationResultDto.getActorLimitExpiry()
						: cbViolationCreated.getExpiryDate());
		cbViolationCreated.setIsStatusViolation(
				checkViolationResultDto.getIsActorStatusViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: cbViolationCreated.getIsStatusViolation());
	}

	@Override
	public DealViolationModel createOrUpdateLimitDetailViolation(LimitDetailDto limitDetailDto,
			CheckViolationResultDto checkViolationResultDto, DealViolationModel dealViolationModel,
			DAADealActorDto actor, LimitMasterDto limitMasterDto, List<LimitDetailDto> limitDetailDtos,
			WfLimitCheckRuleModel rule, Byte isAmountExcessIsReport) {

		CustLimitViolationModel custLimitViolationModel = dealViolationModel.getDealViolationCustLimits().stream()
				.filter(v -> v.getCbLimitSysSeq() == limitDetailDto.getMasterLmtSysSeq()
						&& v.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst().orElseGet(() -> {

					CustLimitViolationModel cbViolationCreated = this.custLimitViolationMapper
							.limitMasterDtoToCustLimitViolationModel(limitMasterDto);
					cbViolationCreated.setIsExcRestrictionViolation(GlobalConstants.BYTE_FALSE);
					cbViolationCreated.setIsExpiryDateViolation(GlobalConstants.BYTE_FALSE);
					cbViolationCreated.setIsRestrictedViolation(GlobalConstants.BYTE_FALSE);
					cbViolationCreated.setIsStatusViolation(GlobalConstants.BYTE_FALSE);
					cbViolationCreated.setActorTypeSysSeq(actor.getActorTypeSysSeq());
					cbViolationCreated.setIsReport(GlobalConstants.BYTE_FALSE);
					dealViolationModel.addCustLimitViolationRow(cbViolationCreated);
					return cbViolationCreated;

				});

		if (custLimitViolationModel.getDealViolationCustLimitDetails().isEmpty()) {
			Set<CustLimitDetailViolationModel> custLimitDetailViolationModelsCreated = this.custLimitViolationMapper
					.limitDetailDtosToCustLimitDetailViolationModels(limitDetailDtos);

			for (CustLimitDetailViolationModel row : custLimitDetailViolationModelsCreated) {
				row.setIsParentOfOrphan(true);
				row.setIsAmountExcess(GlobalConstants.BYTE_FALSE);
				row.setAmountExcess(BigDecimal.ZERO);
				row.setIsTenorExcess(GlobalConstants.BYTE_FALSE);
				row.setIsReport(GlobalConstants.BYTE_TRUE);
				row.setTenorExcess(0L);
				row.setIsThresholdExcess(GlobalConstants.BYTE_FALSE);

				custLimitViolationModel.addCustLimitDetailViolationRow(row);
			}

		}

		CustLimitDetailViolationModel custLimitDetailViolationModel = custLimitViolationModel
				.getDealViolationCustLimitDetails().stream()
				.filter(row -> row.getCbLimitDetailSysSeq() == limitDetailDto.getSysSeq()).findFirst().orElseGet(() -> {

					CustLimitDetailViolationModel custLimitDetailViolationModelCreated = this.custLimitViolationMapper
							.limitDetailDtoToCustLimitDetailViolationModel(limitDetailDto);

					return custLimitDetailViolationModelCreated;
				});

		custLimitViolationModel.removeCustLimitDetailViolationRow(custLimitDetailViolationModel);
		setCustLimitDetailViolationFlags(checkViolationResultDto, custLimitDetailViolationModel);
		custLimitDetailViolationModel.setIsReport(isAmountExcessIsReport);
		custLimitViolationModel.addCustLimitDetailViolationRow(custLimitDetailViolationModel);
		return dealViolationModel;
	}

	private void setCustLimitDetailViolationFlags(CheckViolationResultDto checkViolationResultDto,
			CustLimitDetailViolationModel custLimitDetailViolationModel) {

		custLimitDetailViolationModel.setIsAmountExcess(
				checkViolationResultDto.getIsLimitAmountExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: custLimitDetailViolationModel.getIsAmountExcess());

		custLimitDetailViolationModel.setAmountExcess(
				checkViolationResultDto.getIsLimitAmountExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? checkViolationResultDto.getExcesAmountCV()
						: custLimitDetailViolationModel.getAmountExcess());

		custLimitDetailViolationModel.setIsTenorExcess(
				checkViolationResultDto.getIsLimitTenorExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: custLimitDetailViolationModel.getIsTenorExcess());

		custLimitDetailViolationModel.setTenorExcess(
				checkViolationResultDto.getIsLimitTenorExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? checkViolationResultDto.getTenorExcess()
						: custLimitDetailViolationModel.getTenorExcess());

		custLimitDetailViolationModel.setIsThresholdExcess(
				checkViolationResultDto.getIsThresholdExcessViolation().equals(GlobalConstants.BYTE_TRUE)
						? GlobalConstants.BYTE_TRUE
						: custLimitDetailViolationModel.getIsThresholdExcess());

		custLimitDetailViolationModel.setIsParentOfOrphan(false);

	}

	public void removeUnnecessaryParentsHierarchy(DAADealActorDto actor, DealViolationModel dealViolationModel,
			LimitMasterDto limitMasterDto) {
		Optional<CustLimitViolationModel> custLimitViolationModel = dealViolationModel.getDealViolationCustLimits()
				.stream().filter(p -> p.getCbLimitSysSeq() == limitMasterDto.getSysSeq()
						&& p.getActorTypeSysSeq() == actor.getActorTypeSysSeq())
				.findFirst();

		Set<CustLimitDetailViolationModel> custLimitDetailViolationModel = null;

		if (custLimitViolationModel.isPresent()) {
			custLimitDetailViolationModel = custLimitViolationModel.get().getDealViolationCustLimitDetails();

			Set<CustLimitDetailViolationModel> custLimitDetailViolationModelForExcess = custLimitDetailViolationModel
					.stream().filter(p -> !p.getIsParentOfOrphan()).collect(Collectors.toSet());

			List<Long> recordsToRemove = new ArrayList<>();
			for (CustLimitDetailViolationModel row : custLimitDetailViolationModel) {
				String limitTypeCode;
				String limitTypeCodeValueSysSeq;

				limitTypeCode = getLimitTypeCodeOrCodeValue(row.getCode());
				limitTypeCodeValueSysSeq = getLimitTypeCodeOrCodeValue(row.getCodeValueSysSeq());

				if (!custLimitDetailViolationModelForExcess.stream()
						.anyMatch(p -> getLimitTypeCodeOrCodeValue(p.getCode()).startsWith(limitTypeCode)

								&& getLimitTypeCodeOrCodeValue(p.getCodeValueSysSeq())
										.startsWith(limitTypeCodeValueSysSeq))) {

					recordsToRemove.add(row.getCbLimitDetailSysSeq());

				}
			}

			CustLimitViolationModel currentCustLimitViolationModel = null;
			for (CustLimitViolationModel custLimit : dealViolationModel.getDealViolationCustLimits()) {
				if (custLimit.getCbLimitSysSeq() == limitMasterDto.getSysSeq()
						&& custLimit.getActorTypeSysSeq() == actor.getActorTypeSysSeq()) {
					currentCustLimitViolationModel = custLimit;
					break;
				}
			}

			for (Long cbLimitDetailSysSeq : recordsToRemove) {

				CustLimitDetailViolationModel toRemove = custLimitDetailViolationModel.stream()
						.filter(p -> p.getCbLimitDetailSysSeq() == cbLimitDetailSysSeq).findFirst().get();
				currentCustLimitViolationModel.getDealViolationCustLimitDetails().remove(toRemove);
			}
		}
	}

}
