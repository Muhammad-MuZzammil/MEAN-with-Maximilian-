package com.corrtec.corrrisk.partboughtammendment.violations.ctry;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransPartBoughtAmendCtryLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransPartBoughtAmendCtryDetailModel")
	@Mapping(target = "actorSysSeq", source = "ctrySysSeq")
	DAADealActorDto daaTransPartBoughtAmendCtryModelToDAADealActorDto(DAATransPartBoughtAmendCtryModel model);

	List<DAADealActorDto> daaTransPartBoughtAmendCtryModelsToDAADealActorDtos(Iterable<DAATransPartBoughtAmendCtryModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "ctryLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "ctryLimitDetailModel")
	@Mapping(target = "parentLimitDetailSysSeq", source = "parentLimitDetailSysSeq")
	@Mapping(target = "isLimitChange", source = "isLimitChange")
	DAADealActorDetailDto daaTransPartBoughtAmendCtryDetailModelToDAADealActorDetailDto(
			DAATransPartBoughtAmendCtryDetailModel source);

	List<DAADealActorDetailDto> daaTransPartBoughtAmendCtryDetailModelsToDAADealActorDetailDtos(
			List<DAATransPartBoughtAmendCtryDetailModel> source);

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
