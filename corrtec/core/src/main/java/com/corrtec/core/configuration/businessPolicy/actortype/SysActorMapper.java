package com.corrtec.core.configuration.businessPolicy.actortype;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


/**
 * @author Natesh Kumar
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysActorMapper {

	
	SysActorGridDto sysActorModelToSysActorGridDto(final SysActortypeModel actorModel);

	List<SysActorGridDto> sysActorModelToSysActorGridDtos(final Iterable<SysActortypeModel> actorModel);
	
	
	@Mapping(target="systemName", source="systemModel.systemName")
	@Mapping(target="lmtCategoryName", source="lmtCategoryModel.lmtCategoryName")
	SysActorDetailDto sysActortypeModelToSysActorDetailDto(final SysActortypeModel actorModel);
	
	SysActortypeModel SysActorDetailDtoToSysActortypeModel (final SysActorDetailDto actorDetailDto);
	
}
