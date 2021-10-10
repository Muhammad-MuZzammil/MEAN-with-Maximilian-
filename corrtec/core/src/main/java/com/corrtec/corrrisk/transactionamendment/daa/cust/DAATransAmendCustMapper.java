package com.corrtec.corrrisk.transactionamendment.daa.cust;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DAATransAmendCustMapper {
	@Mapping(target = "limitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "limitKey", source = "lmtKey")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntDETSysSeq")
	DAALimitDetailDto cbLimitDetailModelToDAALimitDetailDto(final CBLimitDetailModel cbLimitDetailModel);

	List<DAALimitDetailDto> cbLimitDetailModelsToDAALimitDetailDtos(
			final Iterable<CBLimitDetailModel> cbLimitDetailModels);
	
	DAATransCustModel DAATransAmendCustModelToDAATransCustModel(DAATransAmendCustModel daaTransAmendCustModel);
	List<DAATransCustModel> DAATransAmendCustModelsToDAATransCustModels(Iterable<DAATransAmendCustModel> daaTransAmendCustModel);
}
