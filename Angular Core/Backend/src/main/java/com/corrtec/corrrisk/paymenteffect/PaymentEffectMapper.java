package com.corrtec.corrrisk.paymenteffect;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.payment.PaymentDto;
import com.corrtec.corrrisk.payment.PaymentModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaymentEffectMapper {

	
	
	//@Mapping(target = "dealTypeSysSeq", source = "sysDealtypeModel.sysSeq")
	//@Mapping(target = "dealTypeCode", source = "sysDealtypeModel.dealTypeCode")
	//@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	PaymentEffectDto PaymentEffectModelToPaymentEffectDto(final PaymentEffectModel paymentEffectModel);
	List<PaymentEffectDto> PaymentEffectModelToPaymentEffectDtos(final Iterable<PaymentEffectModel> paymentEffectModel);
	
	
	
	PaymentEffectModel PaymentEffectDtoToPaymentEffectModel(final PaymentEffectDto paymentEffectDto);
	List<PaymentEffectModel> PaymentEffectDtosToPaymentEffectModels(final  Iterable<PaymentEffectDto> paymentEffectDto);
}
