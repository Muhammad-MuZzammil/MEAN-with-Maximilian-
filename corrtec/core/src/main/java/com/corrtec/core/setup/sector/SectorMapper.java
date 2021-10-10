package com.corrtec.core.setup.sector;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SectorMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	SectorLookupDto sectorModelToSectorLookupDto(final SectorModel sectorModel);

	List<SectorLookupDto> sectorModelToSectorLookupDtos(final Iterable<SectorModel> sectorModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	SectorGridDto sectorModelToSectorGridDto(final SectorModel sectorModel);

	List<SectorGridDto> sectorModelToSectorGridDtos(final Iterable<SectorModel> sectorModel);

}
