package com.corrtec.core.setup.producttype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface ProductTypeMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	ProductTypeLookupDto producttypeModelToProductTypeLookupDto(final ProductTypeModel producttypeModel);
	List<ProductTypeLookupDto> producttypeModelToProductTypeLookupDtos(final Iterable<ProductTypeModel> producttypeModel);
}
