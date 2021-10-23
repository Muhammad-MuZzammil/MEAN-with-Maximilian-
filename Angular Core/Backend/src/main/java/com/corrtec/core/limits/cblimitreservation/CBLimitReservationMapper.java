package com.corrtec.core.limits.cblimitreservation;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoGridDto;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoModel;
import com.corrtec.core.limits.cblimitdetail.*;
import com.corrtec.core.limits.cblimit.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CBLimitReservationMapper {

	
	
	@Mapping(target="lmtName", source="cbLimitDetailUVModel.lmtName")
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
	CBLimitReservationGridDto CBLimitReservationModelToCBLimitReservationGridDto(final CBLimitReservationUVModel cbLimitReservationModel);
	List<CBLimitReservationGridDto> CBLimitReservationUVModelToCBLimitReservationGridDtos(final Iterable<CBLimitReservationUVModel> cbLimitReservationModel);
	
	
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
	CBLimitReservationDetailDto CBLimitReservationUVModelToCBLimitReservationDto(final CBLimitReservationUVModel cbLimitReservationModel);
	List<CBLimitReservationDetailDto> CBLimitReservationUVModelToCBLimitReservationDtos(final Iterable<CBLimitReservationUVModel> cbLimitReservationModel);
	
	
	
	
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
	CBLimitReservationModel cbLimitReservationUVModelToCBLimitReservationModel(final CBLimitReservationUVModel cbLimitReservationUVModel);
	List<CBLimitReservationModel> cbLimitReservationUVModelToCBLimitReservationModels(final Iterable<CBLimitReservationUVModel> cbLimitReservationUVModel);
	
	
	
	CBLimitReservationUVModel cbLimitReservationModelToCBLimitReservationUVModel(final CBLimitReservationModel cbLimitReservationModel);
	List<CBLimitReservationUVModel> cbLimitReservationModelToCBLimitReservationUVModels(final Iterable<CBLimitReservationModel> cbLimitReservationModel);
	
	
	
	
	CBLimitReservationUVModel CBLimitReservationDetailDtoToCBLimitReservationUVModel(final CBLimitReservationDetailDto cbLimitReservationDetailDto);
	List<CBLimitReservationUVModel> CBLimitReservationDetailDtoToCBLimitReservationUVModels(final Iterable<CBLimitReservationDetailDto> cbLimitReservationDetailDto);
	
	
	
	
	
}
