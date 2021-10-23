package com.corrtec.corrrisk.partboughtammendment.violations.pf;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransPartBoughtAmendPfLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaPartBoughtAmendPfDetailModel")
	@Mapping(target = "actorSysSeq", source = "pfSysSeq")
	DAADealActorDto daaPartBoughtAmendPfModelToDAADealActorDto(DAAPartBoughtAmendPfModel model);

	List<DAADealActorDto> daaPartBoughtAmendPfModelsToDAADealActorDtos(Iterable<DAAPartBoughtAmendPfModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "pfLimitDetailSysSeq")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntPFLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "pfLimitDetailModel")
	@Mapping(target = "isLimitChange", source = "isLimitChange")
	DAADealActorDetailDto daaPartBoughtAmendPfDetailModelToDAADealActorDetailDto(DAAPartBoughtAmendPfDetailModel source);

	List<DAADealActorDetailDto> daaPartBoughtmendPfDetailModelsToDAADealActorDetailDtos(
			List<DAAPartBoughtAmendPfDetailModel> source);

	@Mapping(target = "limitMasterDto", source = "portfolioLimitModel")
	@Mapping(target = "mtgAmtCV", source = "mtgAmtCv")
	LimitDetailDto pfLimitDetailModelToLimitDetailDto(PortfolioLimitDetailModel source);

	List<LimitDetailDto> pfLimitDetailModelsToLimitDetailDtos(List<PortfolioLimitDetailModel> source);

	@Mapping(target = "actorSysSeq", source = "sysSeq")
	LimitMasterDto pfLimitModelToLimitMasterDto(PortfolioLimitModel source);

	List<LimitMasterDto> pfLimitModelsToLimitMasterDtos(List<PortfolioLimitModel> source);
}
