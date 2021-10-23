package com.corrtec.core.setup.country;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.corrtec.core.setup.counterparty.CounterPartyLookupDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.region.RegionModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CountryMapper {

	  
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CountryGridDto countryModelToCountryGridDto(final CountryModel countryModel);
	List<CountryGridDto> countryModelToCountryGridDtos(final Iterable<CountryModel> countryModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CountryLookupDto countryModelToCountryLookupDto(final CountryModel countryModel);
	List<CountryLookupDto> countryModelToCountryLookupDtos(final Iterable<CountryModel> countryModel);
	
	@AfterMapping
    default void MappingCtryRsk(@MappingTarget CountryLookupDto target, CountryModel source) {
	
	    if (source.getIsRiskCountry()==1)
	    {
	    	target.setCtryRiskType("Risk");
	    }
	    else {
	    	target.setCtryRiskType("Non-Risk");
	    }
	}
	
	
	@Mapping(target="ucrDescr", source="ucrModel.ucrDescr")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="accountManagerName", source="userModelAccMgr.name")
	@Mapping(target="relationManagerName", source="userModelRelMgr.name")
	CountryDetailDto countryModelToCountryDetailDto(final CountryModel countryModel);
	
	
	CountryModel countryDetailDtoToCountryModel(final CountryDetailDto countryDetailDto);
	
	@Mapping(target="cuCode", source="cuCode")
	@Mapping(target="leCode", source="legalEntity.leCode")
	@Mapping(target="leName", source="legalEntity.leName")
	CountryCUGridDto cuModelToCountryCUGridDto(final CUModel cuModel);
	List<CountryCUGridDto> cuModelsToCountryCUGridDtos(final Iterable<CUModel> cuModels);
	
	
	List<CountryRegionDto> regionModelsToCountryRegionDtos(final Iterable<RegionModel> regionModels);
	List<CountryCurrencyDto> currencyModelsToCountryCurrencyDtos(final Iterable<CurrencyModel> cuurencyModels);
}
