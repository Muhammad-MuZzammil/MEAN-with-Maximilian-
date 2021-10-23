package com.corrtec.corrrisk.transactionamendment.violations.pf;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransAmendPfLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransAmendPfDetailModel")
	@Mapping(target = "actorSysSeq", source = "pfSysSeq")
	DAADealActorDto daaTransAmendPfModelToDAADealActorDto(DAATransAmendPfModel model);

	List<DAADealActorDto> daaTransAmendPfModelsToDAADealActorDtos(Iterable<DAATransAmendPfModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "pfLimitDetailSysSeq")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntPFLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "pfLimitDetailModel")
	@Mapping(target = "isLimitChange", source = "isLimitChange")
	DAADealActorDetailDto daaTransAmendPfDetailModelToDAADealActorDetailDto(DAATransAmendPfDetailModel source);

	List<DAADealActorDetailDto> daaTransAmendPfDetailModelsToDAADealActorDetailDtos(List<DAATransAmendPfDetailModel> source);

	@Mapping(target = "limitMasterDto", source = "portfolioLimitModel")
	@Mapping(target = "mtgAmtCV", source = "mtgAmtCv")
	LimitDetailDto pfLimitDetailModelToLimitDetailDto(PortfolioLimitDetailModel source);

	List<LimitDetailDto> pfLimitDetailModelsToLimitDetailDtos(List<PortfolioLimitDetailModel> source);

	@Mapping(target = "actorSysSeq", source = "sysSeq")
	LimitMasterDto pfLimitModelToLimitMasterDto(PortfolioLimitModel source);

	List<LimitMasterDto> pfLimitModelsToLimitMasterDtos(List<PortfolioLimitModel> source);
}
