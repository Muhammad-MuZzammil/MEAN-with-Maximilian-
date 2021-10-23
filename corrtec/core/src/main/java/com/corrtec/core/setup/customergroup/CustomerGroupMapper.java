package com.corrtec.core.setup.customergroup;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerGroupMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CustomerGroupLookupDto customerGroupModelToCustomerGroupLookupDto(final CustomerGroupModel customerGroupModel);
	List<CustomerGroupLookupDto> customerGroupModelToCustomerGroupLookupDtos(final Iterable<CustomerGroupModel> customerGroupModel);

}