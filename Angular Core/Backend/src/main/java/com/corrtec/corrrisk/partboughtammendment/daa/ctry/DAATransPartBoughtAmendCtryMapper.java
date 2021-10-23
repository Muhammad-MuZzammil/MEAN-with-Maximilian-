package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DAATransPartBoughtAmendCtryMapper {
	@Mapping(target = "limitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "limitKey", source = "lmtKey")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntDETSysSeq")
	DAALimitDetailDto ctryLimitDetailModelToDAALimitDetailDto(final CtryLimitDetailModel ctryLimitDetailModel);

	List<DAALimitDetailDto> ctryLimitDetailModelsToDAALimitDetailDtos(
			final Iterable<CtryLimitDetailModel> ctryLimitDetailModels);
	
	DAATransPartBoughtCtryModel DAATransPartBoughtAmendCtryModelToDAATransPartBoughtCtryModel(DAATransPartBoughtAmendCtryModel daaTransPartBoughtAmendCtryModel);
	List<DAATransPartBoughtCtryModel> DAATransPartBoughtAmendCtryModelsToDAATransCtryModels(Iterable<DAATransPartBoughtAmendCtryModel> daaTransPartBoughtAmendCtryModel);
}
