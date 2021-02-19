package com.corrtec.core.setup.legalentity;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LegalEntityMapper {

		@Mapping(target="statusDescr", source="statusModel.statusDescr")
		LegalEntityLookupDto leModelToLegalEntityLookupDto(final LegalEntityModel leModel);
		List<LegalEntityLookupDto> leModelToLegalEntityLookupDtos(final Iterable<LegalEntityModel> leModel);
		
		@Mapping(target="statusDescr", source="statusModel.statusDescr")
		LegalEntityForLimitDto leModelToLegalEntityForLimitDto(final LegalEntityModel leModel);
		List<LegalEntityForLimitDto> leModelToLegalEntityForLimitDtos(final Iterable<LegalEntityModel> leModel);
}
