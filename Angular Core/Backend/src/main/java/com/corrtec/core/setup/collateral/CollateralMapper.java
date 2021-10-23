package com.corrtec.core.setup.collateral;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CollateralMapper {
	
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CollateralLookupDto collateralModelToCollateralLookupDto(final CollateralModel collateralModel);
	List<CollateralLookupDto> collateralModelToCollateralLookupDtos(final Iterable<CollateralModel> collateralModel);

}
