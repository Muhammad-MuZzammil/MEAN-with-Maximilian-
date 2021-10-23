package com.corrtec.core.setup.counterpartytype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CounterPartyTypeMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CounterPartyTypeLookupDto counterPartyTypeModelToCounterPartyTypeLookupDto(final CounterPartyTypeModel counterPartyTypeModel);
	List<CounterPartyTypeLookupDto> counterPartyTypeModelToCounterPartyTypeLookupDtos(final Iterable<CounterPartyTypeModel> counterPartyTypeModel);

}