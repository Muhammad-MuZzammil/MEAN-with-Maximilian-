package com.corrtec.corrrisk.common.excessapprovalrequest;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto;
import com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestModel;

/**
 * @author Natesh Kumar
 *
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExcessApprovalRequestMapper {
	
	

	 @Mapping(target = "balAmount", source = "transactionModel.balAmount")
	 @Mapping(target = "balAmountCv", source = "transactionModel.balAmountCv")
	 ExcessApprovalRequestDto ExcessApprovalRequestModelToExcessApprovalRequestDto (final   ExcessApprovalRequestModel  excessAppReqModel);
	 //ExcessApprovalRequestModel DlDistRequestDetailDtoToDlDistRequestModel(final  ExcessApprovalRequestDto  excessApprovalRequestDto);
	 ExcessApprovalRequestModel ExcessApprovalRequestDetailDtoToExcessApprovalRequestModel(final  ExcessApprovalRequestDto  excessApprovalRequestDto);
		

}
