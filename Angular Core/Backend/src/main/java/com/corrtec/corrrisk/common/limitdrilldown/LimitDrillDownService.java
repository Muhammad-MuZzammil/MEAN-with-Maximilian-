package com.corrtec.corrrisk.common.limitdrilldown;

import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.common.constants.ConstLimitHead;

/**
 * 
 * @author asadsheikh
 *
 */

@Service
public class LimitDrillDownService {

	private TransactionRepository transRepository;
	private PartBoughtRepository partBoughtRepository;
	private DistributionRepository distRepository;

	@Autowired
	public LimitDrillDownService(TransactionRepository transRepository, PartBoughtRepository partBoughtRepository,
			DistributionRepository distRepository) {

		this.transRepository = transRepository;
		this.partBoughtRepository = partBoughtRepository;
		this.distRepository = distRepository;

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.NOT_SUPPORTED)
	public List<LimitDrillDownDto> getLimitDrillDownData(LimitDrillDownRequestObject requestModel) {

		List<LimitDrillDownDto> limitDrillDownDataConsolidated = new ArrayList<LimitDrillDownDto>();
		List<LimitDrillDownDto> limitDrillDownDataTrx = null;
		List<LimitDrillDownDto> limitDrillDownDataTrx_Pb = null;
		List<LimitDrillDownDto> limitDrillDownDataTrx_Dist = null;
		List<LimitDrillDownDto> limitDrillDownDataTrx_DistContingent = null;

		// 1. Customer Limits Drilldown
		if (requestModel.getActorType() == EnumLimitCategory.CustLimit.getEnumLimitCategory()) {

			if (requestModel.getDrillDownType() != ConstLimitHead.Mitigation) 
			{
				limitDrillDownDataTrx = transRepository.getTrxDrillDownForCB(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
	
				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownForCB(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
				
				limitDrillDownDataTrx_Dist = distRepository.getDistDrillDownForCB(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
				
				limitDrillDownDataTrx_DistContingent = distRepository.getContingentDistDrillDownForCB(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
			}
			
			//Mitigated has separate nature of output therefore the native queries for mitigated 
			// are different than that of utilized, blocked, and submitted.
			else if (requestModel.getDrillDownType() == ConstLimitHead.Mitigation) 
			{
				
				limitDrillDownDataTrx = transRepository.getTrxDrillDownMitigatedForCB(requestModel.getLimitDetailSysSeq());
				
				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownMitigatedForCB(requestModel.getLimitDetailSysSeq());
				
			}
			
		}

		// 2. Country Limits Drilldown
		if (requestModel.getActorType() == EnumLimitCategory.CtryLimit.getEnumLimitCategory()) {
			
			if (requestModel.getDrillDownType() != ConstLimitHead.Mitigation) 
			{
				limitDrillDownDataTrx = transRepository.getTrxDrillDownForCtry(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
	
				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownForCtry(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
				
				limitDrillDownDataTrx_Dist = distRepository.getDistDrillDownForCtry(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
				
				limitDrillDownDataTrx_DistContingent = distRepository.getContingentDistDrillDownForCtry(requestModel.getLimitDetailSysSeq(),
						requestModel.getDrillDownType());
			}
			
			//Mitigated has separate nature of output therefore the native queries for mitigated 
			// are different than that of utilized, blocked, and submitted.
			else if (requestModel.getDrillDownType() == ConstLimitHead.Mitigation) 
			{
				
				limitDrillDownDataTrx = transRepository.getTrxDrillDownMitigatedForCtry(requestModel.getLimitDetailSysSeq());
				
				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownMitigatedForCtry(requestModel.getLimitDetailSysSeq());
				
			}
			
		}
		
		// 3. Portfolio Limits Drilldown - ONLY for T (and TA) and PB (and PBA)
		if (requestModel.getActorType() == EnumLimitCategory.CapLimit.getEnumLimitCategory()) {
			
			if (requestModel.getDrillDownType() != ConstLimitHead.Mitigation) 
			{
			
				limitDrillDownDataTrx = transRepository.getTrxDrillDownForPortfolio(requestModel.getLimitDetailSysSeq(),
					requestModel.getDrillDownType());

				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownForPortfolio(requestModel.getLimitDetailSysSeq(),
					requestModel.getDrillDownType());
				
			}
			
			//Mitigated has separate nature of output therefore the native queries for mitigated 
			// are different than that of utilized, blocked, and submitted.
			else if (requestModel.getDrillDownType() == ConstLimitHead.Mitigation) 
			{
				
				limitDrillDownDataTrx = transRepository.getTrxDrillDownMitigatedForPortfolio(requestModel.getLimitDetailSysSeq());
				
				limitDrillDownDataTrx_Pb = partBoughtRepository.getTrxPbDrillDownMitigatedForPortfolio(requestModel.getLimitDetailSysSeq());
				
			}
			
		}
		
		// 4. Agreement / Underwriter Limits Drilldown
		if (requestModel.getActorType() == EnumLimitCategory.UWLimit.getEnumLimitCategory()) {
			//TODO: Write code to fetch				
		}
		
		// 5. Finally, regardless of the EnumLimitCategory; add the Drilldown outputs from
		// 		T, PB, and D (and other deal types)
		// 		into the final List (containing all deal type data)
		
		if (limitDrillDownDataTrx != null) {
			if (limitDrillDownDataTrx.size() > 0) {
				for (LimitDrillDownDto drillDownSingleRecordTrx : limitDrillDownDataTrx) {
					limitDrillDownDataConsolidated.add(drillDownSingleRecordTrx);
				}
			}
		}
		
		if (limitDrillDownDataTrx_Pb != null) {
			if (limitDrillDownDataTrx_Pb.size() > 0) {
				for (LimitDrillDownDto drillDownSingleRecordTrx_Pb : limitDrillDownDataTrx_Pb) {
					limitDrillDownDataConsolidated.add(drillDownSingleRecordTrx_Pb);
				}
			}
		}
		
		if (limitDrillDownDataTrx_Dist != null) {
			if (limitDrillDownDataTrx_Dist.size() > 0) {
				for (LimitDrillDownDto drillDownSingleRecordTrx_Dist : limitDrillDownDataTrx_Dist) {
					limitDrillDownDataConsolidated.add(drillDownSingleRecordTrx_Dist);
				}
			}
		}	
		
		if (limitDrillDownDataTrx_DistContingent != null) {
			if (limitDrillDownDataTrx_DistContingent.size() > 0) {
				for (LimitDrillDownDto drillDownSingleRecordTrx_DistContingent : limitDrillDownDataTrx_DistContingent) {
					limitDrillDownDataConsolidated.add(drillDownSingleRecordTrx_DistContingent);
				}
			}
		}
		
		return limitDrillDownDataConsolidated;

	}

}
