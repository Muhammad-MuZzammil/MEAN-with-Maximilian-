package com.corrtec.core.setup.goods;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GoodsMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	GoodsLookupDto goodsModelToGoodsLookupDto(final GoodsModel goodsModel);

	List<GoodsLookupDto> goodsModelToGoodsLookupDtos(final Iterable<GoodsModel> goodsModel);

}
