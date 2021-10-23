package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoGridDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo.CtryLimitTypeInfoModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.*;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitReservationMapper {

	
	
	//@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	//@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	//@Mapping(target="cbCode",source="cbLimitModel.counterPartyModel.cbcode")
	//@Mapping(target="cbName",source="cbLimitModel.counterPartyModel.cbname")
	//@Mapping(target="cummAlloc",source="cbLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="cbLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="cbLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="cbLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="cbLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	//@Mapping(target="utlzAmtCV",source="cbLimitReservationModel.utlzAmtCV",defaultValue = "0.00")
	//@Mapping(target="blkAmtCV",source="cbLimitReservationModel.blkAmtCV",defaultValue = "0.00")
	//@Mapping(target="mtgAmtCv",source="cbLimitReservationModel.mtgAmtCU",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="cbLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="cbLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="cbLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	CtryLimitReservationGridDto CtryLimitReservationModelToCtryLimitReservationGridDto(final CtryLimitReservationUVModel ctryLimitReservationModel);
	List<CtryLimitReservationGridDto> CtryLimitReservationUVModelToCtryLimitReservationGridDtos(final Iterable<CtryLimitReservationUVModel> ctryLimitReservationModel);
	
	
	//@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	//@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	//@Mapping(target="cbCode",source="cbLimitModel.counterPartyModel.cbcode")
	//@Mapping(target="cbName",source="cbLimitModel.counterPartyModel.cbname")
	//@Mapping(target="cummAlloc",source="cbLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="cbLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="cbLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="cbLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="cbLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	//@Mapping(target="mtgCBAmtCv",source="cbLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	//@Mapping(target="borrowCBAmtCV",source="cbLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	//@Mapping(target="utlzCBAmtCV",source="cbLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	//@Mapping(target="blkCBAmtCV",source="cbLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	//@Mapping(target="submitCBAmtCV",source="cbLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="cbLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="cbLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="cbLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	CtryLimitReservationDetailDto CtryLimitReservationUVModelToCtryLimitReservationDto(final CtryLimitReservationUVModel ctryLimitReservationModel);
	List<CtryLimitReservationDetailDto> CtryLimitReservationUVModelToCtryLimitReservationDtos(final Iterable<CtryLimitReservationUVModel> ctryLimitReservationModel);
	
	
	
	
	//@Mapping(target="cummAlloc",source="cbLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="cbLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="cbLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="cbLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="cbLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	//@Mapping(target="mtgCBAmtCv",source="cbLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	//@Mapping(target="borrowAmtCV",source="cbLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	//@Mapping(target="utlzCBAmtCV",source="cbLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	//@Mapping(target="blkCBAmtCV",source="cbLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	//@Mapping(target="submitCBAmtCV",source="cbLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="cbLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="cbLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="cbLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	CtryLimitReservationModel ctryLimitReservationUVModelToCtryLimitReservationModel(final CtryLimitReservationUVModel ctryLimitReservationUVModel);
	List<CtryLimitReservationModel> ctryLimitReservationUVModelToCtryLimitReservationModels(final Iterable<CtryLimitReservationUVModel> ctryLimitReservationUVModel);
	
	
	
	CtryLimitReservationUVModel ctryLimitReservationModelToCtryLimitReservationUVModel(final CtryLimitReservationModel ctryLimitReservationModel);
	List<CtryLimitReservationUVModel> ctryLimitReservationModelToCtryLimitReservationUVModels(final Iterable<CtryLimitReservationModel> ctryLimitReservationModel);
	
	
	
	
	CtryLimitReservationUVModel CtryLimitReservationDetailDtoToCtryLimitReservationUVModel(final CtryLimitReservationDetailDto ctryLimitReservationDetailDto);
	List<CtryLimitReservationUVModel> CtryLimitReservationDetailDtoToCtryLimitReservationUVModels(final Iterable<CtryLimitReservationDetailDto> ctryLimitReservationDetailDto);
	
	
	
	
	
}
