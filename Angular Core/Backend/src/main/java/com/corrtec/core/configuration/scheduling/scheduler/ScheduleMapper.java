package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ScheduleMapper {
	
//	@Mapping(target = "status", source = "statusModel.status")
//	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
//	ScheduleGridDto scheduleModelToScheduleGridDto(final ScheduleModel scheduleModel);
//
//	List<ScheduleGridDto> scheduleModelToScheduleGridDtos(
//			final Iterable<ScheduleModel> scheduleModel);
	
	@Mapping(target = "status", source = "statusModel.sysSeq")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "processSysSeq", source = "processModel.sysSeq")
	@Mapping(target = "processCode", source = "processModel.processCode")
	@Mapping(target = "processName", source = "processModel.processName")
	ScheduleDetailDto scheduleModelToScheduleDetailDto(
			final ScheduleModel scheduleModel);
	
	List<ScheduleDetailDto> scheduleModelToScheduleDetailDtos(
			final Iterable<ScheduleModel> scheduleModel);
	
	ScheduleModel scheduleDetailDtoToScheduleModel(
			final ScheduleDetailDto scheduleDetailDto);
	
	
	
	
//	@Mapping(target = "status", source = "statusModel.status")
//	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
//	ScheduleDetailDto scheduleModelToScheduleDetailDto(final ScheduleModel scheduleModel);

	
}
