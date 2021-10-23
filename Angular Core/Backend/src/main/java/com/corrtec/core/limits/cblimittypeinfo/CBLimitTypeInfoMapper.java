package com.corrtec.core.limits.cblimittypeinfo;

import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimitdetail.CBLimitDetailDto;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CBLimitTypeInfoMapper {
	
	
	@Mapping(target="cbLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="sortOrder", source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	
	CBLimitTypeInfoGridDto CBLimitTypeInfoModelModeToCBLimitTypeInfoGridDto(final CBLimitTypeInfoModel cbLimitTypeInfoModel);
	List<CBLimitTypeInfoGridDto> CBLimitTypeInfoModelToCBLimitTypeInfoGridDtos(final Iterable<CBLimitTypeInfoModel>  cbLimitTypeInfoModel);
	
	@Mapping(target="cbLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="sortOrder", source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	
	CBLimitTypeInfoGridDto CBLimitTypeInfoUVModelToCBLimitTypeInfoGridDto(final CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	List<CBLimitTypeInfoGridDto> CBLimitTypeInfoUVModelToCBLimitTypeInfoGridDtos(final Iterable<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel);
	
	
	
	//@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	//@Mapping(target="lmtTypeName", source="sysLimitTypeModel.lmtTypeName")
	
	
	@Mapping(target="cbLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CBLimitTypeInfoDetailDto CBLimitTypeInfoModelToCBLimitTypeInfoModelDetailDto(final CBLimitTypeInfoModel cbLimitTypeInfoModel);
	List<CBLimitTypeInfoDetailDto> CBLimitTypeInfoModelToCBLimitTypeInfoModelDetailDtos(final Iterable<CBLimitTypeInfoModel> cbLimitTypeInfoModel);
	
	
	@Mapping(target="cbLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CBLimitTypeInfoDetailDto CBLimitTypeInfoUVModelToCBLimitTypeInfoModelDetailDto(final CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	List<CBLimitTypeInfoDetailDto> CBLimitTypeInfoUVModelToCBLimitTypeInfoModelDetailDtos(final Iterable<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel);
	
	
	@AfterMapping
	default void setTotalSharedAmt(@MappingTarget CBLimitTypeInfoDetailDto cbLimitTypeInfoDetailDto, CBLimitTypeInfoModel cbLimitTypeInfoModel)
	{
		cbLimitTypeInfoDetailDto.setTotalSharedAmt(cbLimitTypeInfoModel.getCbLimitDetailModel().stream().map(k -> k.getResAmtSum()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
		cbLimitTypeInfoDetailDto.setTotalSharedAmtCV(cbLimitTypeInfoModel.getCbLimitDetailModel().stream().map(k -> k.getResAmtCVSum()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
		
	}
	
	
	@AfterMapping
	default void setcbLmtAsMasterLmtUV(@MappingTarget CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel, CBLimitTypeInfoDetailDto  cbLimitTypeInfoDetailDto)
	{
			cbLimitTypeInfoUVModel.setMasterLmtSysSeq(cbLimitTypeInfoDetailDto.getCbLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setcbLmtAsMasterLmt(@MappingTarget CBLimitTypeInfoModel cbLimitTypeInfoModel, CBLimitTypeInfoDetailDto  cbLimitTypeInfoDetailDto)
	{
			cbLimitTypeInfoModel.setMasterLmtSysSeq(cbLimitTypeInfoDetailDto.getCbLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setcbLmtAsMasterLmtUVGrid(@MappingTarget CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel, CBLimitTypeInfoGridDto  cbLimitTypeInfoGridDto)
	{
			cbLimitTypeInfoUVModel.setMasterLmtSysSeq(cbLimitTypeInfoGridDto.getCbLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setcbLmtAsMasterLmtGrid(@MappingTarget CBLimitTypeInfoModel cbLimitTypeInfoModel, CBLimitTypeInfoGridDto  cbLimitTypeInfoGridDto)
	{
			cbLimitTypeInfoModel.setMasterLmtSysSeq(cbLimitTypeInfoGridDto.getCbLmtSysSeq());

	}

	
	
	
	
	
	CBLimitTypeInfoModel CBLimitTypeInfoDetailDtoToCBLimitTypeInfoModel(final CBLimitTypeInfoDetailDto cbLimitTypeInfoDetailDto);
	CBLimitTypeInfoUVModel CBLimitTypeInfoDetailDtoToCBLimitTypeInfoUVModel(final CBLimitTypeInfoDetailDto cbLimitTypeInfoDetailDto);
	
	
	CBLimitTypeInfoUVModel CBLimitTypeInfoModelToCBLimitTypeInfoUVModel(final CBLimitTypeInfoModel cbLimitTypeInfoModel);
	List<CBLimitTypeInfoUVModel> CBLimitTypeInfoModelToCBLimitTypeInfoUVModels(final Iterable<CBLimitTypeInfoModel> cbLimitTypeInfoModel);

	
	
	CBLimitTypeInfoModel CBLimitTypeInfoUVModelToCBLimitTypeInfoModel(final CBLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	List<CBLimitTypeInfoModel> CBLimitTypeInfoUVModelToCBLimitTypeInfoModels(final Iterable<CBLimitTypeInfoUVModel> cbLimitTypeInfoUVModel);

	
	

}
