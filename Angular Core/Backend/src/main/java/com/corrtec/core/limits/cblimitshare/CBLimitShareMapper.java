package com.corrtec.core.limits.cblimitshare;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationUVModel;

/**
 * @author SGD
 *
 */

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CBLimitShareMapper {

	@Mapping(target = "cbLimitDetailCodeValueDescr", source = "cbLimitDetailUVModel.codeValueDesc")
	@Mapping(target = "siteName", source = "siteModel.siteName")
	@Mapping(target = "amount", source = "resAmt")
	@Mapping(target = "amountCV", source = "resAmtCV")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	CBLimitShareDto cbLimitShareUVModelToCBLimitShareDto(final CBLimitReservationUVModel cbLimitReservationUVModel);

	List<CBLimitShareDto> cbLimitShareUVModelsToCBLimitShareDtos(
			final Iterable<CBLimitReservationUVModel> cbLimitReservationUVModels);

	@Mapping(source = "amount", target = "resAmt")
	@Mapping(source = "amountCV", target = "resAmtCV")
	CBLimitReservationUVModel cbLimitShareDtoToCBLimitReservationUVModel(final CBLimitShareDto cbLimitShareDto);

	CBLimitReservationModel cbLimitShareUVModelToCBLimitShareModel(
			final CBLimitReservationUVModel cbLimitReservationUVModel);

	CBLimitReservationUVModel cbLimitShareModelToCBLimitShareUVModel(
			final CBLimitReservationModel cbLimitReservationModel);
}
