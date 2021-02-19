package com.corrtec.core.configuration.businessPolicy.dealtype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;



/**
 * @author Natesh Kumar
 *
 */


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDealtypeMapper {

	SysDealtypeGridDto sysDealModelToSysActorGridDto(final SysDealtypeModel dealModel);

	List<SysDealtypeGridDto> sysDealModelToSysDealGridDtos(final Iterable<SysDealtypeModel> dealModel);
	
	
	@Mapping(target="systemName", source="systemModel.systemName")
	SysDealtypeDetailDto sysDealtypeModelToSysDealtypeDetailDto(final SysDealtypeModel dealDetailModel);
	
	SysDealtypeModel SysDealtypeDetailDtoToSysDealtypeModel (final SysDealtypeDetailDto dealDetailDto);
	
}
