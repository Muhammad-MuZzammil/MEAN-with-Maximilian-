package com.corrtec.corrrisk.violations.common.pf;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PfLimitViolationMapper {

	
	@Mapping(target = "pfLimitSysSeq", source = "sysSeq")
	//@Mapping(target = "ctrySysSeq", source = "actorSysSeq")
	//@Mapping(target="isUnlimited", source="isUnlmtd")
	//@Mapping(target="isAutoLiqd", source="isAutpLiqd")
	PfLimitViolationModel limitMasterDtoToPfLimitViolationModel(LimitMasterDto model);
	List<PfLimitViolationModel> limitMasterDtosToPfLimitViolationModels(Iterable<LimitMasterDto> model);	
	
	
	@Mapping(target = "pfLimitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "pfLimitSysSeq", source = "masterLmtSysSeq")
	//@Mapping(target = "ctryLimitTypeInfoSysSeq", source = "lmtTypeInfoSysSeq")
	PfLimitDetailViolationModel limitDetailDtoToPfLimitDetailViolationModel(LimitDetailDto model);
	Set<PfLimitDetailViolationModel> limitDetailDtosToPfLimitDetailViolationModels(Iterable<LimitDetailDto> model);
}
