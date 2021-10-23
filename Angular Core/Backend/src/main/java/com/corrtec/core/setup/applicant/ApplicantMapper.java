package com.corrtec.core.setup.applicant;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ApplicantMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	ApplicantLookupDto applicantModelToApplicantLookupDto(final ApplicantModel applicantModel);

	List<ApplicantLookupDto> applicantModelToApplicantLookupDtos(final Iterable<ApplicantModel> applicantModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "siteName", source = "site.siteName")
	ApplicantGridDto ConvertApplModelToApplGridDto(final ApplicantModel applModel);

	List<ApplicantGridDto> ConvertApplModelToApplGridDtos(final Iterable<ApplicantModel> applModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "siteCode", source = "site.siteCode")
	@Mapping(target = "siteName", source = "site.siteName")
	//@Mapping(target = "cuCode", source = "site.country.ctrycus")
	@Mapping(target = "ctryCode", source = "ctry.ctryCode")
	@Mapping(target = "ctryName", source = "ctry.ctryName")
	@Mapping(target = "ucrCode", source = "ucr.ucrCode")
	@Mapping(target = "ucrName", source = "ucr.ucrDescr")
	@Mapping(target = "cpName", source = "cpModel.cpName") 
	@Mapping(target = "cpCode", source = "cpModel.cpCode")
	@Mapping(target = "cpProvince", source = "cpModel.province")
	ApplicantDetailDto ConvertApplModelToApplDetailDto(final ApplicantModel applModel);

	// IMP - The <b> @InheritInverseConfiguration </b> should never be used while
	// updating the child entities
	// Which, in this case, is Applicant entity. By doing so, the parent entities's
	// fields would be
	// auto populated (Ctry, site, and UCR) and would result in Hibernate's
	// TransientPropertyValueException

	ApplicantModel ConvertApplDetailDtoToApplModel(final ApplicantDetailDto applDetailDto);

}