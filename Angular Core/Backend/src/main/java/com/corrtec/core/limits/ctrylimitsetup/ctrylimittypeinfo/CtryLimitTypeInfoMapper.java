package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;




@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitTypeInfoMapper {
	
	
	@Mapping(target="ctryLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="sortOrder", source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	
	CtryLimitTypeInfoGridDto CtryLimitTypeInfoModelModeToCtryLimitTypeInfoGridDto(final CtryLimitTypeInfoModel ctryLimitTypeInfoModel);
	List<CtryLimitTypeInfoGridDto> CtryLimitTypeInfoModelToCtryLimitTypeInfoGridDtos(final Iterable<CtryLimitTypeInfoModel>  ctryLimitTypeInfoModel);
	
	@Mapping(target="ctryLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="sortOrder", source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	
	CtryLimitTypeInfoGridDto CtryLimitTypeInfoUVModelToCtryLimitTypeInfoGridDto(final CtryLimitTypeInfoUVModel cbLimitTypeInfoUVModel);
	List<CtryLimitTypeInfoGridDto> CtryLimitTypeInfoUVModelToCtryLimitTypeInfoGridDtos(final Iterable<CtryLimitTypeInfoUVModel> cbLimitTypeInfoUVModel);
	
	
	
	//@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	//@Mapping(target="lmtTypeName", source="sysLimitTypeModel.lmtTypeName")
	
	
	@Mapping(target="ctryLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CtryLimitTypeInfoDetailDto CtryLimitTypeInfoModelToCtryLimitTypeInfoModelDetailDto(final CtryLimitTypeInfoModel ctryLimitTypeInfoModel);
	List<CtryLimitTypeInfoDetailDto> CtryLimitTypeInfoModelToCtryLimitTypeInfoModelDetailDtos(final Iterable<CtryLimitTypeInfoModel> ctryLimitTypeInfoModel);
	
	
	@Mapping(target="ctryLmtSysSeq", source="masterLmtSysSeq")
	@Mapping(target="lmtTypeCode", source="sysLimittypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimittypeModel.lmtTypeName")
	@Mapping(target="secLmtTypeCode", source="secLimittypeModel.lmtTypeCode")
	@Mapping(target="secLmtTypeName", source="secLimittypeModel.lmtTypeName")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	@Mapping(target="ccyName", source="currencyModel.ccyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CtryLimitTypeInfoDetailDto CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModelDetailDto(final CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel);
	List<CtryLimitTypeInfoDetailDto> CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModelDetailDtos(final Iterable<CtryLimitTypeInfoUVModel> ctryLimitTypeInfoUVModel);
	
	
	@AfterMapping
	default void setTotalSharedAmt(@MappingTarget CtryLimitTypeInfoDetailDto ctryLimitTypeInfoDetailDto, CtryLimitTypeInfoModel ctryLimitTypeInfoModel)
	{
		//TODO AFTER SHARING
		//ctryLimitTypeInfoDetailDto.setTotalSharedAmt(ctryLimitTypeInfoModel.getCtryLimitDetailModel().stream().map(k -> k.getResAmtSum()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
		//ctryLimitTypeInfoDetailDto.setTotalSharedAmtCV(ctryLimitTypeInfoModel.getCtryLimitDetailModel().stream().map(k -> k.getResAmtCVSum()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
		
	}
	
	
	@AfterMapping
	default void setCtryLmtAsMasterLmtUV(@MappingTarget CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel, CtryLimitTypeInfoDetailDto  ctryLimitTypeInfoDetailDto)
	{
			ctryLimitTypeInfoUVModel.setMasterLmtSysSeq(ctryLimitTypeInfoDetailDto.getCtryLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setCtryLmtAsMasterLmt(@MappingTarget CtryLimitTypeInfoModel ctryLimitTypeInfoModel, CtryLimitTypeInfoDetailDto  ctryLimitTypeInfoDetailDto)
	{
			ctryLimitTypeInfoModel.setMasterLmtSysSeq(ctryLimitTypeInfoDetailDto.getCtryLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setCtryLmtAsMasterLmtUVGrid(@MappingTarget CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel, CtryLimitTypeInfoGridDto  ctryLimitTypeInfoGridDto)
	{
			ctryLimitTypeInfoUVModel.setMasterLmtSysSeq(ctryLimitTypeInfoGridDto.getCtryLmtSysSeq());

	}
	
	
	@AfterMapping
	default void setCtryLmtAsMasterLmtGrid(@MappingTarget CtryLimitTypeInfoModel ctryLimitTypeInfoModel, CtryLimitTypeInfoGridDto  ctryLimitTypeInfoGridDto)
	{
			ctryLimitTypeInfoModel.setMasterLmtSysSeq(ctryLimitTypeInfoGridDto.getCtryLmtSysSeq());

	}

	
	
	
	
	
	CtryLimitTypeInfoModel CtryLimitTypeInfoDetailDtoToCtryLimitTypeInfoModel(final CtryLimitTypeInfoDetailDto ctryLimitTypeInfoDetailDto);
	CtryLimitTypeInfoUVModel CtryLimitTypeInfoDetailDtoToCtryLimitTypeInfoUVModel(final CtryLimitTypeInfoDetailDto ctryLimitTypeInfoDetailDto);
	
	
	CtryLimitTypeInfoUVModel CtryLimitTypeInfoModelToCtryLimitTypeInfoUVModel(final CtryLimitTypeInfoModel ctryLimitTypeInfoModel);
	List<CtryLimitTypeInfoUVModel> CtryLimitTypeInfoModelToCtryLimitTypeInfoUVModels(final Iterable<CtryLimitTypeInfoModel> ctryLimitTypeInfoModel);

	
	
	CtryLimitTypeInfoModel CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModel(final CtryLimitTypeInfoUVModel ctryLimitTypeInfoUVModel);
	List<CtryLimitTypeInfoModel> CtryLimitTypeInfoUVModelToCtryLimitTypeInfoModels(final Iterable<CtryLimitTypeInfoUVModel> ctryLimitTypeInfoUVModel);

	
	

}
