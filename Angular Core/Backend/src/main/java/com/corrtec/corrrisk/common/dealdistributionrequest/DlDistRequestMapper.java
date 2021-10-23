package com.corrtec.corrrisk.common.dealdistributionrequest;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author Natesh Kumar
 *
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DlDistRequestMapper {


 @Mapping(target = "name", source = "userModel.name")
 //@Mapping(target = "balAmount", source = "transactionModel.balAmount")
 //@Mapping(target = "balAmountCv", source = "transactionModel.balAmountCv")
 DlDistRequestDetailDto DlDistRequestModelToDlDistRequestDetailDto(final  DlDistRequestModel  dlDistRequestModel);
 DlDistRequestModel DlDistRequestDetailDtoToDlDistRequestModel(final  DlDistRequestDetailDto  dlDistRequestDetailDto);
	
}
