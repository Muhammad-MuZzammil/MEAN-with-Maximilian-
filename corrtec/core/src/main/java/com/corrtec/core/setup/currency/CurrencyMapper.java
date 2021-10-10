package com.corrtec.core.setup.currency;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CurrencyMapper {

		@Mapping(target="statusDescr", source="statusModel.statusDescr")
		
		CurrencyLookupDto ccyModelToCurrencyLookupDto(final CurrencyModel ccyModel);
		List<CurrencyLookupDto> ccyModelToCurrencyLookupDtos(final Iterable<CurrencyModel> ccyModel);

}




