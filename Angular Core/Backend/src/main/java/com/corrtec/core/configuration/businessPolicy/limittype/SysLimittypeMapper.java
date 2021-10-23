package com.corrtec.core.configuration.businessPolicy.limittype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryGridDto;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysLimittypeMapper {
	
	@Mapping(target="sortOrder", source="limittypeDisplayModel.sortOrder")
	SysLimittypeGridDto SysLimittypeModelToSysLimittypeGridDto(final SysLimittypeModel sysLimitTypeModel);

	List<SysLimittypeGridDto> SysLimittypeModelToSysLimittypeGridDtos(final Iterable<SysLimittypeModel> sysLimitTypeModel);

	
	@Mapping(target="systemName", source="systemModel.systemName")
	@Mapping(target="lmtCategoryName", source="sysLmtCatModel.lmtCategoryName")
	
	SysLimittypeDetailDto SysLimittypeModelToSysLimitTypeDetailDto(final SysLimittypeModel sysLimittypeModel);
	
	
	SysLimittypeModel SysLimittypeDetailDtoToSysLimitTypeModel(final SysLimittypeDetailDto sysLimittypeDetailDto);
	
}
