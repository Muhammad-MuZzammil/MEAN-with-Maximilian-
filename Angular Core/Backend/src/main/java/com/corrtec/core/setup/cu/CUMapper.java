package com.corrtec.core.setup.cu;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.counterparty.CounterPartyGridDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CUMapper {

	   
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CUGridDto ConvertCUModelToCUGridDto(final CUModel CuModel);
	
	List<CUGridDto> ConvertCUModelToCUGridDto(final Iterable<CUModel> CuModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="leCode", source="legalEntity.leCode")
	@Mapping(target="leName", source="legalEntity.leName")
	CUDetailDto ConvertCUModelToCUDetailDto(final CUModel CuModel);
	
	// IMP - The <b> @InheritInverseConfiguration </b> should never be used while updating the child entities
	// Which, in this case, is Applicant entity. By doing so, the parent entities's fields would be
	// auto populated (Ctry, site, and le) and would result in Hibernate's TransientPropertyValueException
	CUModel ConvertCUDetailDtoToCUModel(final CUDetailDto CUDetailDto);

	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	CULookupDto ConvertCUModelToCUlookupDto(final CUModel CuModel);
	List<CULookupDto> ConvertCUModelToCUlookupDtos(final Iterable<CUModel> CuModel);
}