package com.corrtec.core.setup.standardcomment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StandardCommentMapper {
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	StandardCommentGridDto StandardCommentModelToStandardCommentGridDto(final StandardCommentModel standardcomment);

	List<StandardCommentGridDto> StandardCommentModelToStandardCommentGridDtos(final Iterable<StandardCommentModel> standardcommentModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="siteCode", source="site.siteCode")
	@Mapping(target="siteName", source="site.siteName")
	StandardCommentDetailDto ConvertStandardCommentModelToStandardCommentDetailDto(final StandardCommentModel standardCommentModel);
	
	// IMP - The <b> @InheritInverseConfiguration </b> should never be used while updating the child entities
	// Which, in this case, is Applicant entity. By doing so, the parent entities's fields would be
	// auto populated (Ctry, site, and le) and would result in Hibernate's TransientPropertyValueException
	StandardCommentModel ConvertStandardCommentDetailDtoToStandardCommentModel(final StandardCommentDetailDto standardCommentDetailDto);
}