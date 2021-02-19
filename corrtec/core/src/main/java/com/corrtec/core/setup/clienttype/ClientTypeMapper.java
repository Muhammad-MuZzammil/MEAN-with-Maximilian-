package com.corrtec.core.setup.clienttype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClientTypeMapper {
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	ClientTypeLookupDto clientTypeModelToClientTypeLookupDto(final ClientTypeModel clientTypeModel);

	List<ClientTypeLookupDto> clientTypeModelToClientTypeLookupDtos(final Iterable<ClientTypeModel> clientTypeModel);
}
