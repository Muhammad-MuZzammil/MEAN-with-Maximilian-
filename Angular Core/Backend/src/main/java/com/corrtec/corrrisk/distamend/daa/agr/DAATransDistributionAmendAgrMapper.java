package com.corrtec.corrrisk.distamend.daa.agr;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.distribution.daa.agr.AgreementLimitDetailDto;

/**
 * @author Syed Ghulam Dastagir
 */


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DAATransDistributionAmendAgrMapper {
	@Mapping(target="limitDetailSysSeq", source="limitDetailSysSeq")
	@Mapping(target="parentLimitDetailSysSeq", source="parentLimitDetailSysSeq")
	@Mapping(target="limitKey", source="limitKey")
	@Mapping(target="code", source="code")
	@Mapping(target="codeValue", source="codeValue")
	@Mapping(target="codeValueSysSeq", source="codeValueSysSeq")
	DAALimitDetailDto agrLimitDetailDtoToDAALimitDetailDto(final AgreementLimitDetailDto agreementLimitDetailDto);
	List<DAALimitDetailDto> agrLimitDetailDtosToDAALimitDetailDtos(final Iterable<AgreementLimitDetailDto> agreementLimitDetailDto);
}
