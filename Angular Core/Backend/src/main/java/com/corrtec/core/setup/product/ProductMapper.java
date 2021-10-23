package com.corrtec.core.setup.product;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;
import com.corrtec.core.setup.currency.CurrencyLookupDto;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.feepriority.FeePriorityModel;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="lgdName", source="lgdModel.lgdName")
	@Mapping(target="lgdSysSeq", source="lgdModel.sysSeq")
	ProductLookupDto productModelToProductLookupDto(final ProductModel productModel);
	List<ProductLookupDto> productModelToProductLookupDtos(final Iterable<ProductModel> productModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	ProductGridDto productModelToProductGridDto(final ProductModel productModel);
	List<ProductGridDto> productModelToProductGridDtos(final Iterable<ProductModel> productModel);

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="productTypeName", source="productTypeModel.productTypeName")
	@Mapping(target="lgdName", source="lgdModel.lgdName")
	ProductDetailDto productModelToProductDetailDto(final ProductModel productModel);
	ProductModel ProductDetailDtoToProductModel(final ProductDetailDto ProductDetailDto);
	ProductModel productDetailDtoToRiskFeeTypeModel(final ProductDetailDto productDetailDto);
	
	
	@Mapping(target="riskFeeTypeName", source="riskFeeTypeModel.riskFeeTypeName")
	@Mapping(target="riskFeeTypeCode", source="riskFeeTypeModel.riskFeeTypeCode")
	@Mapping(target="isInterestFee", source="riskFeeTypeModel.isInterestFee")
	ProductApplFeeDto applicableFeeModelToProductApplFeeDto(final ApplicableFeeModel applicableFeeModel);
	List<ProductApplFeeDto> applicableFeeModelToProductApplFeeDtos(final Iterable<ApplicableFeeModel> applicableFeeModel);
	ApplicableFeeModel productApplFeeDtoToApplicableFeeModel(final 	ProductApplFeeDto productApplFeeDto);
	
	
	List<ProductFeePriorityDto> feePriorityModelToProductFeePriorityDto(final Iterable<FeePriorityModel> feePriorityModel);
}
