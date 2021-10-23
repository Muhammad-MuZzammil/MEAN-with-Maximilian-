package com.corrtec.core.setup.beneficiary;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BeneficiaryMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "hoCtryName", source = "ctry.ctryName")
	BeneficiaryLookupDto beneficiaryModelToBeneficiaryLookupDto(final BeneficiaryModel beneficiaryModel);
List<BeneficiaryLookupDto> beneficiaryModelToBeneficiaryLookupDtos(
			final Iterable<BeneficiaryModel> beneficiaryModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "siteName", source = "site.siteName")
	@Mapping(target = "ctryName", source = "ctry.ctryName")
	BeneficiaryGridDto ConvertBeneModelToBeneGridDto(final BeneficiaryModel BeneModel);

	List<BeneficiaryGridDto> ConvertBeneModelToBeneGridDto(final Iterable<BeneficiaryModel> BeneModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "siteCode", source = "site.siteCode")
	@Mapping(target = "siteName", source = "site.siteName")
	@Mapping(target = "ctryCode", source = "ctry.ctryCode")
	@Mapping(target = "ctryName", source = "ctry.ctryName")
	@Mapping(target = "ucrCode", source = "ucr.ucrCode")
	@Mapping(target = "ucrName", source = "ucr.ucrDescr")
	@Mapping(target = "cpName", source = "cpModel.cpName")
	@Mapping(target = "cpCode", source = "cpModel.cpCode")
	@Mapping(target = "cpProvince", source = "cpModel.province")
	@Mapping(target = "hoCtryName", source = "hoCtry.ctryName")
//	@Mapping(target="cuName", source="cuModel.cuName")
//	@Mapping(target="cuCode", source="cuModel.cuCode")
	BeneficiaryDetailDto ConvertBeneModelToBeneDetailDto(final BeneficiaryModel BeneModel);

	// IMP - The <b> @InheritInverseConfiguration </b> should never be used while
	// updating the child entities
	// Which, in this case, is Applicant entity. By doing so, the parent entities's
	// fields would be
	// auto populated (Ctry, site, and UCR) and would result in Hibernate's
	// TransientPropertyValueException

	BeneficiaryModel ConvertBeneDetailDtoToBeneModel(final BeneficiaryDetailDto BeneDetailDto);

}