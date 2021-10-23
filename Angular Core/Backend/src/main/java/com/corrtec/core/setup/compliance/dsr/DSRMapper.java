package com.corrtec.core.setup.compliance.dsr;

import java.util.List;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryRegionDto;
import com.corrtec.core.setup.region.RegionModel;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DSRMapper {
    
    @Mapping(target= "statusDescr", source= "dsrModel.statusModel.statusDescr")
    DSRGridDto dsrModelToDsrGridDto(final DSRModel dsrModel);
   
    List<DSRGridDto> dsrModelToDsrGridDtos(final Iterable<DSRModel> dsrModel);
    
    @Mapping(target= "statusDescr", source= "dsrModel.statusModel.statusDescr")
    DSRDetailDto dsrModelToDsrDetailDto(final DSRModel dsrModel);
    
    DSRModel dsrDetailDtoToDsrModel (final DSRDetailDto dsrDetailDto);
 
    /*
     * This method is used in DSRController
     */
    @Mapping(target="restCode", source="dsrModel.restCode")
    @Mapping(target="restDesc", source="dsrModel.restDesc")
    @Mapping(target="statusDescr", source="dsrModel.statusModel.statusDescr")
    DSRDetailDto ConvertDsrModelToDsrDetailDto(final DSRModel dsrModel);
    
    List<DSRCountryDto> countryModelToDsrCountryDtos(final Iterable<CountryModel> countryModels);
    
    List<DSRGridDto> dsrCtryModelToDsrGridDtos(final Iterable<DSRCtryModel> dsrCtryModel);


}
