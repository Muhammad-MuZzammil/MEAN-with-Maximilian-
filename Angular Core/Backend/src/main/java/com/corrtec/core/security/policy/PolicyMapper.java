package com.corrtec.core.security.policy;


import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(componentModel = "spring")
public interface PolicyMapper {
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	PolicyGridDto policyModelToPolicyGridDto(final PolicyModel policyModel);
	List<PolicyGridDto> policyModelToPolicyGridDtos(final Iterable<PolicyModel> policyModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	PolicyLookupDto policyModelToPolicyLookupDto(final PolicyModel policyModel);
	List<PolicyLookupDto> policyModelToPolicyLookupDtos(final Iterable<PolicyModel> policyModel);
	
}

