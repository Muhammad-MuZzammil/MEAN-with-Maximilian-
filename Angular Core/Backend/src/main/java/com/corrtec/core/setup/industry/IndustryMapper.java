package com.corrtec.core.setup.industry;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IndustryMapper {
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	IndustryLookupDto industryModelToIndustryLookupDto(final IndustryModel industryModel);

	List<IndustryLookupDto> industryModelToIndustryLookupDtos(final Iterable<IndustryModel> industryModel);
}
