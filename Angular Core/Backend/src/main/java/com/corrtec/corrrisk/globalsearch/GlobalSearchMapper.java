package com.corrtec.corrrisk.globalsearch;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * The mapped interface for transforming Transaction Detail Model to Dto (and vice
 * versa)
 * @author Asad Sheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GlobalSearchMapper {

	
//	@Mapping(target = "beneCode", source = "beneficiary.beneCode")
//	@Mapping(target = "branchCode", source = "bookingBranch.siteCode")
//	@Mapping(target = "cpCode", source = "counterParty.cbcode")
//	@Mapping(target = "prodCode", source = "product.productCode")
//	@Mapping(target = "beneName", source = "beneficiary.beneName")
//	@Mapping(target = "branchName", source = "bookingBranch.siteName")
//	@Mapping(target = "ccyName", source = "currency.ccyCode") //Code should be mapped to name here in the case of currency
//	@Mapping(target = "cpName", source = "counterParty.cbname")
//	@Mapping(target = "prodName", source = "product.productName")
//List<GlobalSearchDto> TransactionModelToGlobalSearchDto(final List<TransactionModel> transModel);
//	TransactionModel GlobalSearchDtoToTransactionModel(final GlobalSearchDto globalSearchDto);
//	

	
}
