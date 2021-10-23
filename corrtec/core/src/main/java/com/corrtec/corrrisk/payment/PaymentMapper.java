package com.corrtec.corrrisk.payment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.applicant.ApplicantDetailDto;
import com.corrtec.core.setup.applicant.ApplicantModel;




@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaymentMapper {
	
	//@Mapping(target = "dealTypeSysSeq", source = "sysDealtypeModel.sysSeq")
	@Mapping(target = "dealTypeCode", source = "sysDealtypeModel.dealTypeCode")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	PaymentDto PaymentModelToPaymentDto(final PaymentModel paymentModel);
	List<PaymentDto> PaymentModelToPaymentDtos(final Iterable<PaymentModel> paymentModel);
	
	
	
	PaymentModel PaymentDtoToPaymentModel(final PaymentDto paymentDto);
	List<PaymentModel> PaymentDtosToPaymentModels(final  Iterable<PaymentDto> paymentDto);

}
