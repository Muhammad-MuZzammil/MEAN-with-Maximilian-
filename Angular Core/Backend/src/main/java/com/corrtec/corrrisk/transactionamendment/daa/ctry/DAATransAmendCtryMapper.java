package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DAATransAmendCtryMapper {
	@Mapping(target = "limitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "limitKey", source = "lmtKey")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntDETSysSeq")
	DAALimitDetailDto ctryLimitDetailModelToDAALimitDetailDto(final CtryLimitDetailModel ctryLimitDetailModel);

	List<DAALimitDetailDto> ctryLimitDetailModelsToDAALimitDetailDtos(
			final Iterable<CtryLimitDetailModel> ctryLimitDetailModels);
	
	DAATransCtryModel DAATransAmendCtryModelToDAATransCtryModel(DAATransAmendCtryModel daaTransAmendCtryModel);
	List<DAATransCtryModel> DAATransAmendCtryModelsToDAATransCtryModels(Iterable<DAATransAmendCtryModel> daaTransAmendCtryModel);
}
