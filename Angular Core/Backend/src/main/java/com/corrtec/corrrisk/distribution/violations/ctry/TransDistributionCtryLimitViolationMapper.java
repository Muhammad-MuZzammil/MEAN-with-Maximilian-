package com.corrtec.corrrisk.distribution.violations.ctry;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransDistributionCtryLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransDistributionCtryDetailModel")
	@Mapping(target = "actorSysSeq", source = "ctrySysSeq")
	DAADealActorDto daaTransDistributionCtryModelToDAADealActorDto(DAATransDistributionCtryModel model);

	List<DAADealActorDto> daaTransDistributionCtryModelsToDAADealActorDtos(
			Iterable<DAATransDistributionCtryModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "ctryLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "ctryLimitDetailModel")
	@Mapping(target = "parentLimitDetailSysSeq", source = "parentLimitDetailSysSeq")
	DAADealActorDetailDto daaTransDistributionCtryDetailModelToDAADealActorDetailDto(
			DAATransDistributionCtryDetailModel source);

	List<DAADealActorDetailDto> daaTransDistributionCtryDetailModelsToDAADealActorDetailDtos(
			List<DAATransDistributionCtryDetailModel> source);

	@Mapping(target = "limitMasterDto", source = "ctryLimitModel")
	@Mapping(target = "mtgAmtCV", source = "mtgAmtCv")
	@Mapping(target = "thersholdPercnt", source = "ctryLimitTypeInfoModel.thersholdPercnt")
	@Mapping(target = "thersholdType", source = "ctryLimitTypeInfoModel.thersholdType")
	LimitDetailDto ctryLimitDetailModelToLimitDetailDto(CtryLimitDetailModel source);

	List<LimitDetailDto> ctryLimitDetailModelsToLimitDetailDtos(List<CtryLimitDetailModel> source);

	@Mapping(target = "actorSysSeq", source = "ctrySysSeq")
	LimitMasterDto ctryLimitModelToLimitMasterDto(CtryLimitModel source);

	List<LimitMasterDto> ctryLimitModelsToLimitMasterDtos(List<CtryLimitModel> source);
}
