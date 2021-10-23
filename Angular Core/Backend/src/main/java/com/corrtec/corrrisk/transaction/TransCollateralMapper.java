/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * The mapped interface for transforming Collateral Model to Dto (and vice
 * versa)
 * 
 * @author Asad Sheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransCollateralMapper {

	@Mapping(target = "ccyName", source = "cltrlCurrency.ccyName")
	@Mapping(target = "cltrlName", source = "collateral.colName")
	@Mapping(target = "cltrlCode", source = "collateral.colCode")
	TransCollateralDetailDto TransCltrlModelToTransCltrlDetailDto(final TransCollateralModel transCollateralModel);
	TransCollateralModel TransCltrlDetailDtoToTransCltrlModel(final TransCollateralDetailDto transCollateralDetailDto);
	
	List<TransCollateralDetailDto> TransCltrlModelsToTransCltrlDetailDtos(
			Iterable<TransCollateralModel> transCollateralModel);

}
