package com.corrtec.corrrisk.transaction.violations.cust;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransCustLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransCustDetailModel")
	@Mapping(target = "actorSysSeq", source = "cbSysSeq")
	DAADealActorDto daaTransCustModelToDAADealActorDto(DAATransCustModel model);

	List<DAADealActorDto> daaTransCustModelsToDAADealActorDtos(Iterable<DAATransCustModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "cbLimitDetailSysSeq")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntCBLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "cbLimitDetailModel")
	DAADealActorDetailDto daaTransCustDetailModelToDAADealActorDetailDto(DAATransCustDetailModel source);

	List<DAADealActorDetailDto> daaTransCustDetailModelsToDAADealActorDetailDtos(List<DAATransCustDetailModel> source);

	@Mapping(target = "limitMasterDto", source = "cbLimitModel")
	@Mapping(target = "mtgAmtCV", source = "mtgAmtCv")
	@Mapping(target = "thersholdPercnt", source = "cbLimitTypeInfoModel.thersholdPercnt")
	@Mapping(target = "thersholdType", source = "cbLimitTypeInfoModel.thersholdType")
	LimitDetailDto cbLimitDetailModelToLimitDetailDto(CBLimitDetailModel source);

	List<LimitDetailDto> cbLimitDetailModelsToLimitDetailDtos(List<CBLimitDetailModel> source);

	@Mapping(target = "actorSysSeq", source = "cbSysSeq")
	LimitMasterDto cbLimitModelToLimitMasterDto(CBLimitModel source);

	List<LimitMasterDto> cbLimitModelsToLimitMasterDtos(List<CBLimitModel> source);
}
