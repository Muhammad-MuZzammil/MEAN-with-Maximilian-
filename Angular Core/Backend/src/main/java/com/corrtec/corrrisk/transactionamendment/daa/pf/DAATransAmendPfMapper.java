package com.corrtec.corrrisk.transactionamendment.daa.pf;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DAATransAmendPfMapper {
	@Mapping(target = "limitDetailSysSeq", source = "sysSeq")
	@Mapping(target = "limitKey", source = "lmtKey")
	@Mapping(target = "parentLimitDetailSysSeq", source = "prntDETSysSeq")
	DAALimitDetailDto pfLimitDetailModelToDAALimitDetailDto(final PortfolioLimitDetailModel pfLimitDetailModel);

	List<DAALimitDetailDto> pfLimitDetailModelsToDAALimitDetailDtos(
			final Iterable<PortfolioLimitDetailModel> pfLimitDetailModels);
	
	DAATransPfModel DAATransAmendPfModelToDAATransPfModel(DAATransAmendPfModel daaTransAmendPfModel);
	List<DAATransPfModel> DAATransAmendPfModelsToDAATransPfModels(Iterable<DAATransAmendPfModel> daaTransAmendPfModel);
}
