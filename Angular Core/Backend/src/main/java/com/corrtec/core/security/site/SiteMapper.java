package com.corrtec.core.security.site;

import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

/**
 * @author Natesh Kumar
 *
 */

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SiteMapper {

	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	SiteGridDto siteModelToSiteGridDto(final SiteModel siteModel);

	List<SiteGridDto> siteModelToSiteGridDtos(final Iterable<SiteModel> siteModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ctryCode", source="country.ctryCode")
	@Mapping(target="ctryName", source="country.ctryName")
	@Mapping(target="leCode", source="leModel.leCode")
	@Mapping(target="leName", source="leModel.leName")
	@Mapping (target="cpCode", source="cpModel.cpCode")
	@Mapping (target="cpName", source="cpModel.cpName")
	@Mapping (target="policyName", source= "policy.policyName")
	SiteDetailDto siteModelToSiteDetailDto(final SiteModel siteModel);
	
	
	@BeforeMapping
    default void beforeMapping(@MappingTarget SiteModel target, SiteDetailDto source) {
        if (source.getSiteActAsN()==0) {
            target.setSiteActAs("BR");
        } else if(source.getSiteActAsN()==1) {
            target.setSiteActAs("HO");
        }
    }
	@Mapping(target = "siteActAs", ignore = true)
	SiteModel siteDetailDtoToSiteModel(final SiteDetailDto siteDetailDto);

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ctryCode", source="country.ctryCode")
	@Mapping(target="ctryName", source="country.ctryName")
	@Mapping (target="cpCode", source="cpModel.cpCode")
	@Mapping (target="cpName", source="cpModel.cpName")
	SiteLookupDto siteModelToSiteLookupDto (final SiteModel siteModel);
	
//	List<SiteLookupDto> siteModelToSiteLookupDtos(final Iterable<SiteModel> siteModel);
	
	
	//@Mapping(target="statusDescr", source="statusModel.statusDescr")
	//SiteLookupDto siteModelToSiteLookupDto(final SiteModel siteModel);
	List<SiteLookupDto> siteModelToSiteLookupDtos(final Iterable<SiteModel> siteModel);
}