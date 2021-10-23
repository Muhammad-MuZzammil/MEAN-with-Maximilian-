package com.corrtec.core.configuration.scheduling.manualprocess;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.process.ProcessModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ManualProcessMapper {

//	 @Mapping(target = "isExecuting", source = "scheduleModel.isExecuting")
//	 @Mapping(target = "isQueued", source = "scheduleModel.isQueued")
//	 @Mapping(target = "isManual", source = "scheduleModel.isManual")
//	 ManualProcessGridDto processModelToManualProcessGridDto(final ProcessModel processModel);
//
//	 List<ManualProcessGridDto> processModelToManualProcessGridDtos(final Iterable<ProcessModel> processModel);
}
