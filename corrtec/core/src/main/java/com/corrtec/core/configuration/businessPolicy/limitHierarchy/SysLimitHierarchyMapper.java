package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysLimitHierarchyMapper {
	
	
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="lmtTypeCode", source="sysLimitTypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimitTypeModel.lmtTypeName")
	
	SysLimitHierarchyGridDto SysLimitHierarchyModeToSysLimitHierarchyGridDto(final SysLimitHierarchyModel sysLimithierarchyModel);
	
	//@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	//@Mapping(target="lmtTypeName", source="sysLimitTypeModel.lmtTypeName")
	List<SysLimitHierarchyGridDto> SysLimitHierarchyModeToSysLimitHierarchyGridDtos(final Iterable<SysLimitHierarchyModel>  SysLimitHierarchyModel);
	
	
	
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="lmtTypeCode", source="sysLimitTypeModel.lmtTypeCode")
	@Mapping(target="lmtTypeName", source="sysLimitTypeModel.lmtTypeName")
	SysLimitHierarchyDetailDto SysLimitHierarchyModeToSysLimitHierarchyDetailDto(final SysLimitHierarchyModel sysLimithierarchyModel);
	
	
	SysLimitHierarchyModel SysLimitHierarchyDetailDtoToSysLimitHierarchyModel(final SysLimitHierarchyDetailDto sysLimithierarchyDetailDto);
	
	
	
	
	
	
	
	

}
