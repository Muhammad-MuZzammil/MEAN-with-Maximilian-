package com.corrtec.core.setup.counterpartytier;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.country.CountryCurrencyDto;
import com.corrtec.core.setup.currency.CurrencyModel;




@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CounterPartyTierMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CounterPartyTierLookupDto counterPartyTierModelToCounterPartyTierLookupDto(final CounterPartyTierModel counterPartyTierModel);
	List<CounterPartyTierLookupDto> counterPartyTierModelToCounterPartyTierLookupDtos(final Iterable<CounterPartyTierModel> counterPartyTierModel);
	
	List<CounterPartyTierCounterPartyDto> counterPartyModelsToCounterPartyTierCounterPartyDtos(final Iterable<CounterPartyModel> counterPartyModel);

}