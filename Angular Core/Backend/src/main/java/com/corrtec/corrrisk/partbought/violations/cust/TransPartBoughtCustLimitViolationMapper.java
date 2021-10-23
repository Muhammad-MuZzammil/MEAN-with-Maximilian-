package com.corrtec.corrrisk.partbought.violations.cust;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransPartBoughtCustLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransPartBoughtCustDetailModel")
	@Mapping(target = "actorSysSeq", source = "cbSysSeq")
	DAADealActorDto daaTransPartBoughtCustModelToDAADealActorDto(DAATransPartBoughtCustModel model);

	List<DAADealActorDto> daaTransPartBoughtCustModelsToDAADealActorDtos(Iterable<DAATransPartBoughtCustModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "cbLimitDetailSysSeq")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntCBLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "cbLimitDetailModel")
	DAADealActorDetailDto daaTransPartBoughtCustDetailModelToDAADealActorDetailDto(
			DAATransPartBoughtCustDetailModel source);

	List<DAADealActorDetailDto> daaTransPartBoughtCustDetailModelsToDAADealActorDetailDtos(
			List<DAATransPartBoughtCustDetailModel> source);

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
