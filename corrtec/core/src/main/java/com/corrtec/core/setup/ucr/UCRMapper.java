package com.corrtec.core.setup.ucr;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


import com.corrtec.core.setup.product.ProductDetailDto;
import com.corrtec.core.setup.product.ProductGridDto;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.core.setup.ucrappfor.UCRappForModel;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UCRMapper {
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UCRLookupDto ucrModelToUCRLookupDto(final UCRModel ucrModel);
	List<UCRLookupDto> ucrModelToUCRLookupDtos(final Iterable<UCRModel> ucrModel);

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UcrDetailDto ucrModelToUCRDetailDto(final UCRModel UCRModel);
	UCRModel ucrDetailDtoToUCRModel(final UcrDetailDto UCRDetailDto);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	UCRGridDto ucrModelToUCRGridDto(final UCRModel uCRModel);
	List<UCRGridDto> ucrModelToUCRGridDtos(final Iterable<UCRModel> uCRModel);

	
	List<UCRappForDto> ucrAppforModelToUCRappforDto(final List<UCRappForModel> UCRappForModel);
	List<UcrDetailDto> ucrModelToUcrDetailDto(Iterable<UCRModel> modelList);

}
