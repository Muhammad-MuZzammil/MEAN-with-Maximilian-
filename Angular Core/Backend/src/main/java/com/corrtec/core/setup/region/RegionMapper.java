package com.corrtec.core.setup.region;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RegionMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	RegionLookupDto regionModelToRegionLookupDto(final RegionModel regionModel);
	List<RegionLookupDto> regionModelToRegionLookupDtos(final Iterable<RegionModel> regionModel);
}
