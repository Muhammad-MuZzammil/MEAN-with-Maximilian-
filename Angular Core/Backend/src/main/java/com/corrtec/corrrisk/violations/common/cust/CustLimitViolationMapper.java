package com.corrtec.corrrisk.violations.common.cust;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustLimitViolationMapper {

	@Mapping(target = "cbLimitSysSeq", source = "sysSeq")
	@Mapping(target = "cbSysSeq", source = "actorSysSeq")
	@Mapping(target = "isUnlimited", source = "isUnlmtd")
	@Mapping(target = "isAutoLiqd", source = "isAutpLiqd")
	CustLimitViolationModel limitMasterDtoToCustLimitViolationModel(LimitMasterDto model);

	List<CustLimitViolationModel> limitMasterDtosToCustLimitViolationModels(Iterable<LimitMasterDto> model);

	@Mapping(target = "cbLimitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "cbLimitSysSeq", source = "masterLmtSysSeq")
	@Mapping(target = "cbLimitTypeInfoSysSeq", source = "lmtTypeInfoSysSeq")
	@Mapping(target = "thresholdExcessPcnt", source = "thersholdPercnt")
	CustLimitDetailViolationModel limitDetailDtoToCustLimitDetailViolationModel(LimitDetailDto model);

	Set<CustLimitDetailViolationModel> limitDetailDtosToCustLimitDetailViolationModels(Iterable<LimitDetailDto> model);
}
