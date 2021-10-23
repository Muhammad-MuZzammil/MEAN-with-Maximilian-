package com.corrtec.core.configuration.businessPolicy.limitCategory;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysLimitCategoryMapper {
	

//@Mapping(target="systemName",source="systemModel.systemName")	
SysLimitCategoryGridDto SysLimitCategoryModelToSysLimitCategoryGridDto(final SysLimitCategoryModel sysLimitCategoryModel);

//@Mapping(target="systemName", source = "systemModel.systemName")
List<SysLimitCategoryGridDto> SysLimitCategoryModelToSysLimitCategoryGridDtos(final Iterable<SysLimitCategoryModel> sysLimitCategoryModel);


@Mapping(target="systemName", source="systemModel.systemName")
SysLimitCategoryDetailDto SysLimitCategoryModelToSysLimitCategoryDetailDto(final SysLimitCategoryModel sysLimitCategoryModel);


SysLimitCategoryModel SysLimitCategoryDetailDtoToSysLimitCategoryModel(final SysLimitCategoryDetailDto sysLimitCategoryDetailDto);



	

}
