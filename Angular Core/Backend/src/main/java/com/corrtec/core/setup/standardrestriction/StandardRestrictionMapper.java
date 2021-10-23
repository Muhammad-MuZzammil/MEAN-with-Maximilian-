package com.corrtec.core.setup.standardrestriction;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

import com.corrtec.core.setup.standardcomment.StandardCommentGridDto;
import com.corrtec.core.setup.standardcomment.StandardCommentModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StandardRestrictionMapper {
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	StandardRestrictionGridDto StandardRestrictionModelToStandardRestrictionGridDto(final StandardRestrictionModel standardrestriction);

	List<StandardRestrictionGridDto> StandardRestrictionModelToStandardRestrictionGridDtos(final Iterable<StandardRestrictionModel> standardrestrictionModel);

}
