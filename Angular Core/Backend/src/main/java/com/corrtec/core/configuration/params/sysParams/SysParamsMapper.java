package com.corrtec.core.configuration.params.sysParams;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysParamsMapper {
	
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="sbcCode", source="currencyModel.ccyCode")
	@Mapping(target="sbcName", source="currencyModel.ccyName")
	@Mapping(target="avgRate", source="currencyModel.avgRate")
//	@Mapping(target="host", source="host", defaultValue = "smtp.gmail.com")
//	@Mapping(target="isAuth", source="isAuth", defaultValue = "1")
//	@Mapping(target="username", source="username", defaultValue = "muzzammil@corrtec.com")
//	@Mapping(target="password", source="password", defaultValue = "mm12")
//	@Mapping(target="isTls", source="isTls", defaultValue = "1")
//	@Mapping(target="tlsPort", source="tlsPort", defaultValue = "587")
//	@Mapping(target="isSSL", source="isSSL", defaultValue = "0")
//	@Mapping(target="isEmailSent", source="isEmailSent", defaultValue = "1")
	SysParamsDetailDto sysParamsModelToParamsDetailDto(final SysParamsModel sysParamsModel);
	SysParamsModel sysParamsDetailDtoToParamsModel(final SysParamsDetailDto sysParamsDetailDto);
	
}
