package com.corrtec.corrrisk.violations.common.ctry;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitViolationMapper {

	@Mapping(target = "ctryLimitSysSeq", source = "sysSeq")
	@Mapping(target = "ctrySysSeq", source = "actorSysSeq")
	@Mapping(target = "isUnlimited", source = "isUnlmtd")
	@Mapping(target = "isAutoLiqd", source = "isAutpLiqd")
	CtryLimitViolationModel limitMasterDtoToCtryLimitViolationModel(LimitMasterDto model);

	List<CtryLimitViolationModel> limitMasterDtosToCtryLimitViolationModels(Iterable<LimitMasterDto> model);

	@Mapping(target = "ctryLimitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "ctryLimitSysSeq", source = "masterLmtSysSeq")
	@Mapping(target = "ctryLimitTypeInfoSysSeq", source = "lmtTypeInfoSysSeq")
	@Mapping(target = "thresholdExcessPcnt", source = "thersholdPercnt")
	CtryLimitDetailViolationModel limitDetailDtoToCtryLimitDetailViolationModel(LimitDetailDto model);

	Set<CtryLimitDetailViolationModel> limitDetailDtosToCtryLimitDetailViolationModels(Iterable<LimitDetailDto> model);
}
