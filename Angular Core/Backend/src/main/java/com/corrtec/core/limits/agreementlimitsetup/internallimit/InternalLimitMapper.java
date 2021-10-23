package com.corrtec.core.limits.agreementlimitsetup.internallimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitDto;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVModel;
import com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InternalLimitMapper {

	
	InternalLimitDto InternalLimitModelToInternalLimitDto(final InternalLimitUVModel internalLimitModel);
	List<InternalLimitDto> InternalLimitUVModelToInternalLimitGridDtos(final Iterable<InternalLimitUVModel> internalLimitModel);
	
	InternalLimitModel internalLimitUVModelToInternalLimitModel(final InternalLimitUVModel internalLimitUVModel);
	List<InternalLimitModel> internalLimitUVModelToInternalLimitModels(final Iterable<InternalLimitUVModel> internalLimitUVModel);
	
	InternalLimitUVModel internalLimitModelToInternalLimitUVModel(final InternalLimitModel internalLimitModel);
	List<InternalLimitUVModel> internalLimitModelToInternalLimitUVModels(final Iterable<InternalLimitModel> internalLimitModel);
	
	InternalLimitUVModel InternalLimitDetailDtoToInternalLimitUVModel(final InternalLimitDto internalLimitDto);
	List<InternalLimitUVModel> InternalLimitDtoToInternalLimitUVModels(final Iterable<InternalLimitDto> internalLimitDto);
	
	CounterPartyLookupForCBLimitDto counterPartyModelToCounterPartyLookupForCBLimitDto(final CounterPartyModel cpModel);
	List<CounterPartyLookupForCBLimitDto> counterPartyModelsToCounterPartyLookupForCBLimitDtos(final Iterable<CounterPartyModel> cpModel);
	
	
	
}
