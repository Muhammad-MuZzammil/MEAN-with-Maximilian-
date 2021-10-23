package com.corrtec.core.configuration.businessPolicy.dealActor;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDealActorMapper {

	
	
	@Mapping(target="actorName", source="actorTypeModel.actorName")
	SysDealActorGridDto sysDealActorModelToSysDealActorGridDto(final SysDealActorModel dealActorModel);

	//@Mapping(target="dealTypeName", source="dealTypeModel.dealTypeName")
	
	List<SysDealActorGridDto> sysDealActorModelToSysDealActorGridDtos(final Iterable<SysDealActorModel> DealActorModel);
	
	
	@Mapping(target="dealTypeName", source="dealTypeModel.dealTypeName")
	@Mapping(target="actorName", source="actorTypeModel.actorName")
	SysDealActorDetailDto sysDealActorModelToSysDealActorDetailDto(final SysDealActorModel dealActorModel);
	
	
	//@Mapping(target="dealTypeName", source="dealTypeModel.dealTypeName")
	//@Mapping(target="actorName", source="actorTypeModel.actorName")
	SysDealActorModel SysDealActorDetailDtoToSysdealActorModel (final SysDealActorDetailDto dealActorDetailDto);
	
	
	
	
}
