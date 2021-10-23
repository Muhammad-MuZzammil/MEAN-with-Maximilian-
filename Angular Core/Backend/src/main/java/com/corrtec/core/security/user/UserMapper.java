package com.corrtec.core.security.user;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.security.usergroup.UserGroupModel;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

	
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "siteName", source = "siteModel.siteName")
	@Mapping(target = "siteCode", source = "siteModel.siteCode")
	UserGridDto userModelToUserGridDto(final UserModel userModel);

	List<UserGridDto> userModelToUserGridDtos(final Iterable<UserModel> userModel);

	@Mapping(target = "siteCode", source = "siteModel.siteCode")
	@Mapping(target = "siteName", source = "siteModel.siteName")
	@Mapping(target = "city", source = "siteModel.cpModel.cpCode")
	@Mapping(target = "address", source = "siteModel.address")
	@Mapping(target = "country", source = "siteModel.country.ctryCode")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	UserDetailDto userModelToUserDetailDto(final UserModel userModel);

	UserModel userDetailDtoToUserModel(final UserDetailDto UserDetailDto);

/*	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "groupUserSysSeq", source = "sysSeq")	
	UserGroupDto usersGroupModelToUserGroupDto(final UserGroupModel usergroupModel);*/

	@Mapping(target = "sysSeq", source = "sysSeq")
	@Mapping(target = "groupCode", source = "userGroupModelPrnt.groupCode")
	@Mapping(target = "groupName", source = "userGroupModelPrnt.groupName")	
	UserGroupDto usersGroupModelToUserGroupDto(final UserGroupCascadeModel usergroupModel);
	
	//@Mapping(target = "statusDescr", source = "userGroupModelPrnt.statusModel.statusDescr")
	//@Mapping(target = "groupUserSysSeq", source = "sysSeq")
	//@Mapping(target = "groupCode", source = "userGroupModelPrnt.groupCode")
	//@Mapping(target = "groupName", source = "userGroupModelPrnt.groupName")	
	List<UserGroupDto> usersGroupCascadeModelsToUserGroupCascadeDtos(
			final Iterable<UserGroupCascadeModel> usergroupModels);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UserLookupDto userModelToUserLookupDto(final UserModel userModel);
	List<UserLookupDto> luserModelToUserLookupDtos(final Iterable<UserModel> userModel);

}
