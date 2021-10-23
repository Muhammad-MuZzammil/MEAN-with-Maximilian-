package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExternalLimitMapper {

	
	ExternalLimitDto ExternalLimitModelToExternalLimitDto(final ExternalLimitUVModel externalLimitModel);
	List<ExternalLimitDto> ExternalLimitUVModelToExternalLimitGridDtos(final Iterable<ExternalLimitUVModel> externalLimitModel);
	
	ExternalLimitModel externalLimitUVModelToExternalLimitModel(final ExternalLimitUVModel externalLimitUVModel);
	List<ExternalLimitModel> externalLimitUVModelToExternalLimitModels(final Iterable<ExternalLimitUVModel> externalLimitUVModel);
	
	ExternalLimitUVModel externalLimitModelToExternalLimitUVModel(final ExternalLimitModel externalLimitModel);
	List<ExternalLimitUVModel> externalLimitModelToExternalLimitUVModels(final Iterable<ExternalLimitModel> externalLimitModel);
	
	ExternalLimitUVModel ExternalLimitDetailDtoToExternalLimitUVModel(final ExternalLimitDto externalLimitDto);
	List<ExternalLimitUVModel> ExternalLimitDtoToExternalLimitUVModels(final Iterable<ExternalLimitDto> externalLimitDto);
	
	ExternalUWLimitGridDto ExternalLimitModelToExternalUWLimitGridDto(final ExternalLimitModel externalLimitModel);
	List<ExternalUWLimitGridDto> ExternalLimitModelToExternalUWLimitGridDtos(final Iterable<ExternalLimitModel> externalLimitModel);
	
}
