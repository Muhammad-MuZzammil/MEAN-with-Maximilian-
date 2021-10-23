package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;

/**
 * @author SGD
 *
 */

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitShareMapper {

	@Mapping(target = "ctryLimitDetailCodeValueDescr", source = "ctryLimitDetailUVModel.codeValueDesc")
	@Mapping(target = "siteName", source = "siteModel.siteName")
	@Mapping(target = "amount", source = "resAmt")
	@Mapping(target = "amountCV", source = "resAmtCV")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	CtryLimitShareDto ctryLimitShareUVModelToCtryLimitShareDto(final CtryLimitReservationUVModel ctryLimitReservationUVModel);

	List<CtryLimitShareDto> ctryLimitShareUVModelsToCtryLimitShareDtos(
			final Iterable<CtryLimitReservationUVModel> ctryLimitReservationUVModels);

	@Mapping(source = "amount", target = "resAmt")
	@Mapping(source = "amountCV", target = "resAmtCV")
	CtryLimitReservationUVModel ctryLimitShareDtoToCtryLimitReservationUVModel(final CtryLimitShareDto ctryLimitShareDto);

	CtryLimitReservationModel ctryLimitShareUVModelToCtryLimitShareModel(
			final CtryLimitReservationUVModel ctryLimitReservationUVModel);

	CtryLimitReservationUVModel ctryLimitShareModelToCtryLimitShareUVModel(
			final CtryLimitReservationModel ctryLimitReservationModel);
}
