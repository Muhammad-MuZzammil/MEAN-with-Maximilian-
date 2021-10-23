package com.corrtec.core.security.usergroup;

import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.country.CountryDetailDto;
import com.corrtec.core.setup.country.CountryModel;


@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserGroupMapper {
	
//	if("policyModel.policyName"==null) 
//		{@Mapping(target="policyName", source="siteModel.policy.policyName")}
//	else 
//		{@Mapping(target="policyName", source="policyModel.policyName")}
		
	
	
	
	// @BeforeMapping
	//    default void beforeMapping(@MappingTarget UserGroupGridDto target, UserGroupModel source) {
	       // if (source.getPolicyModel().getPolicyName().equals("")) {
	    //        target.setPolicyName(source.getSiteModel().getPolicy().getPolicyName());
	      //  }
	       // else {
	       // 	target.setPolicyName(source.getPolicyModel().getPolicyName());
	       // };
	   // }
	 
	 
	//@Mapping(target="policyName", source="siteModel.policy.policyName")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="policyName", source="policyModel.policyName")
	//@Mapping(target="policyName",  ignore = true)
	@Mapping(target="siteName", source="siteModel.siteName")
	UserGroupGridDto userGroupModelToUserGroupGridDto(final UserGroupModel userGroupModel);
	List<UserGroupGridDto> userGroupModelToUserGroupGridDtos(final Iterable<UserGroupModel> userGroupModel);
	
	@Mapping(target="policyName", source="policyModel.policyName")
	@Mapping(target="siteCode", source="siteModel.siteCode")
	@Mapping(target="siteName", source="siteModel.siteName")
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UserGroupDetailDto userGroupModelToUserGroupDetailDto(final UserGroupModel userGroupModel);
	
	UserGroupModel userGroupDetailDtoToUserGroupModel(final UserGroupDetailDto userGroupDetailDto);

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UserGroupLookupDto userGroupModelToUserGroupLookupDto(final UserGroupModel userGroupModel);
	List<UserGroupLookupDto> userGroupModelToUserGroupLookupDtos(final Iterable<UserGroupModel> userGroupModel);
}
