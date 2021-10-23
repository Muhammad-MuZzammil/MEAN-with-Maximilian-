package com.corrtec.core.setup.lgd;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LGDMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	LGDLookupDto lgdModelToLGDLookupDto(final LGDModel lgdModel);
	List<LGDLookupDto> lgdModelToLGDLookupDtos(final Iterable<LGDModel> lgdModel);

}
