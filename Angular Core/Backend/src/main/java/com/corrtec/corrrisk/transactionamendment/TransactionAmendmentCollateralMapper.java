package com.corrtec.corrrisk.transactionamendment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.transaction.TransCollateralModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransactionAmendmentCollateralMapper {

	@Mapping(target = "ccyName", source = "cltrlCurrency.ccyName")
	@Mapping(target = "cltrlName", source = "collateral.colName")
	@Mapping(target = "cltrlCode", source = "collateral.colCode")
	TransactionAmendmentCollateralDetailDto TransAmendCltrlModelToTransAmendCltrlDetailDto(
			final TransactionAmendmentCollateralModel transAmendCollateralModel);

	TransactionAmendmentCollateralModel TransAmendCltrlDetailDtoToTransAmendCltrlModel(
			final TransactionAmendmentCollateralDetailDto transAmendCollateralDetailDto);

	List<TransactionAmendmentCollateralDetailDto> TransAmendCltrlModelsToTransAmendCltrlDetailDtos(
			Iterable<TransactionAmendmentCollateralModel> transAmendCollateralModel);
	
	List<TransactionAmendmentCollateralModel> TransAmendCltrlDetailDtosToTransAmendCltrlModels(
			Iterable<TransactionAmendmentCollateralDetailDto> transAmendCollateralDetailDtos);
	

	TransCollateralModel TransAmendCltrlModelToTransCollateralModel(
			final TransactionAmendmentCollateralModel transAmendCollateralModel);
	
	List<TransCollateralModel> TransAmendCltrlModelsToTransCollateralModels(
			Iterable<TransactionAmendmentCollateralModel> transAmendCollateralModel);
	
}
