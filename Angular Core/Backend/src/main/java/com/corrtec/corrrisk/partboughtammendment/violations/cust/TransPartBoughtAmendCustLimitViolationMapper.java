package com.corrtec.corrrisk.partboughtammendment.violations.cust;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransPartBoughtAmendCustLimitViolationMapper {

	@Mapping(target = "daaDealActorDetails", source = "daaTransPartBoughtAmendCustDetailModel")
	@Mapping(target = "actorSysSeq", source = "cbSysSeq")
	DAADealActorDto daaTransPartBoughtAmendCustModelToDAADealActorDto(DAATransPartBoughtAmendCustModel model);

	List<DAADealActorDto> daaTransPartBoughtAmendCustModelsToDAADealActorDtos(
			Iterable<DAATransPartBoughtAmendCustModel> model);

	@Mapping(target = "limitDetailSysSeq", source = "cbLimitDetailSysSeq")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntCBLimitDetailSysSeq")
	@Mapping(target = "limitDetailDto", source = "cbLimitDetailModel")
	@Mapping(target = "isLimitChange", source = "isLimitChange")
	DAADealActorDetailDto daaTransPartBoughtAmendCustDetailModelToDAADealActorDetailDto(
			DAATransPartBoughtAmendCustDetailModel source);

	List<DAADealActorDetailDto> daaTransPartBoughtAmendCustDetailModelsToDAADealActorDetailDtos(
			List<DAATransPartBoughtAmendCustDetailModel> source);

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
