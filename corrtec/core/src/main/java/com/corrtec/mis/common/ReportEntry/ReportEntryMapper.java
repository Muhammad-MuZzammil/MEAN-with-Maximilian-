package com.corrtec.mis.common.ReportEntry;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReportEntryMapper {

	@Mapping(target = "rptName", source = "sysReportModel.rptName")
	ReportEntryGridDto ConvertReportEntryModelToReportEntryGridDto(final ReportEntryModel reportEntryModel);
	List<ReportEntryGridDto> ConvertReportEntryModelToReportEntryGridDtos(final Iterable<ReportEntryModel> reportEntryModel);
}
