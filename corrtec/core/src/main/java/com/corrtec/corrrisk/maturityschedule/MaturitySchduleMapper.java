package com.corrtec.corrrisk.maturityschedule;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.payment.PaymentModel;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaturitySchduleMapper {
	
	
	//@Mapping(target = "dealTypeSysSeq", source = "sysDealtypeModel.sysSeq")
	@Mapping(target = "dealTypeCode", source = "sysDealtypeModel.dealTypeCode")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "productName", source = "productModel.productName")
	@Mapping(target = "productCode", source = "productModel.productCode")
	MaturityScheduleDto MaturityScheduleModelToMaturityScheduleDto(final MaturityScheduleModel maturityScheduleModel);
	List<MaturityScheduleDto> MaturityScheduleModelToMaturityScheduleDtos(final Iterable<MaturityScheduleModel> maturityScheduleModel);
	
	
	
	MaturityScheduleModel MaturityScheduleDtoToMaturityScheduleModel(final MaturityScheduleDto maturityScheduleDto);
	List<MaturityScheduleModel> MaturityScheduleDtosToMaturityScheduleModels(final  Iterable<MaturityScheduleDto> maturityScheduleDto);
	
	
	
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	@Mapping(target = "paymentAmt", source = "riskAmt")
//	@Mapping(target = "paymentAmtCV", source = "riskAmtCV")
//	@Mapping(target = "paymentDate", source = "maturityDate")
//	@Mapping(target = "maturitySysSeq", source = "sysSeq")
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	@Mapping(target = "paymentRefNo", source = "maturityRefNo")
//	PaymentModel MaturityScheduleModelToPartialPayment(MaturityScheduleModel model);

}
