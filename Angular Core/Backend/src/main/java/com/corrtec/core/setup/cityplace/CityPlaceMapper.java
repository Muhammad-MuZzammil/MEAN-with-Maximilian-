package com.corrtec.core.setup.cityplace;

import java.util.List;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CityPlaceMapper {

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ctrySysSeq", source="ctry.sysSeq")
	@Mapping(target="ctryCode", source="ctry.ctryCode")
	@Mapping(target="ctryName", source="ctry.ctryName")
	CityPlaceLookupDto cityPlaceModelToCityPlaceLookupDto(final CityPlaceModel cityplaceModel);
	List<CityPlaceLookupDto> cityPlaceModelToCityPlaceLookupDtos(final Iterable<CityPlaceModel> cityplaceModel);
	
	
	
}
