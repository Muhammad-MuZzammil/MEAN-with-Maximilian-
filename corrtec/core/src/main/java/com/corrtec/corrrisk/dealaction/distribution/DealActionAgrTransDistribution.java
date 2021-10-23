package com.corrtec.corrrisk.dealaction.distribution;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitService;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockAgrLimit;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrDetailModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrDetailRepository;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureRepository;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrRepository;

@Service
public class DealActionAgrTransDistribution extends BlockUnBlockAgrLimit{
	
	
	private DAATransDistributionAgrRepository  daaTransDistributionAgrRepository;
	private DAATransDistributionAgrDetailRepository daaTransDistributionAgrDetailRepository;
	private DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository;
	private List<DAATransDistributionAgrModel> lstDAATransDistributionAgrModel;
	private List<DAATransDistributionAgrDetailModel> lstDAATransDistributionAgrDetailModel;
	private List<DAATransDistributionAgrExposureModel> lstDAATransDistributionAgrExposureModel;
	private DistributionRepository distRepository;
	private ContingentConditionSetRepository contingentConditionSetRepository;
	private ExternalLimitRepository externalLimitRepository;
	private InternalLimitRepository internalLimitRepository; 
	
	@Autowired
	public DealActionAgrTransDistribution(DAATransDistributionAgrRepository  daaTransDistributionAgrRepository,DAATransDistributionAgrDetailRepository daaTransDistributionAgrDetailRepository,
		DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository,ExternalLimitRepository externalLimitRepository,
		InternalLimitRepository internalLimitRepository,ContingentConditionSetRepository contingentConditionSetRepository,
		DistributionRepository distRepository) {
		super();
		this.daaTransDistributionAgrRepository = daaTransDistributionAgrRepository;
		this.daaTransDistributionAgrDetailRepository = daaTransDistributionAgrDetailRepository;
		this.daaTransDistributionAgrExposureRepository = daaTransDistributionAgrExposureRepository;
		this.externalLimitRepository = externalLimitRepository;
		this.internalLimitRepository = internalLimitRepository;
		this.contingentConditionSetRepository =contingentConditionSetRepository;
		this.distRepository = distRepository;
		
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
	
		loadTransDistributionAgrData(pvlDealSysSeq);
		if (lstDAATransDistributionAgrModel.isEmpty())
		{
			return;
		}

		List<ExternalLimitModel> lstExternalLimitModel =  new ArrayList<ExternalLimitModel>();
		List<InternalLimitModel> lstInternalLimitModel =  new ArrayList<InternalLimitModel>();
		List<ContingentConditionSetModel> lstContingentConditionSetModel = new ArrayList<ContingentConditionSetModel>();
		
		Long agrSysSeq = distRepository.getAgreementSysSeq(pvlDealSysSeq);
		
		lstExternalLimitModel.addAll(externalLimitRepository.findAllByAgreementSysSeq(agrSysSeq));
		lstInternalLimitModel.addAll(internalLimitRepository.findAllByAgreementSysSeq(agrSysSeq));
		lstContingentConditionSetModel.addAll(contingentConditionSetRepository.findAllByAgreementSysSeq(agrSysSeq));

		blockUnBlockAgrLimitDetail(lstExternalLimitModel,lstInternalLimitModel,lstContingentConditionSetModel,
				lstDAATransDistributionAgrModel,lstDAATransDistributionAgrDetailModel,lstDAATransDistributionAgrExposureModel,
				pvlLegalEntitySysSeq,pvlActionCode,pvlActionPrfmLmt);
		
		externalLimitRepository.saveAll(lstExternalLimitModel);
		internalLimitRepository.saveAll(lstInternalLimitModel);
		contingentConditionSetRepository.saveAll(lstContingentConditionSetModel);
		daaTransDistributionAgrExposureRepository.saveAll(lstDAATransDistributionAgrExposureModel);
	}
	
	public void loadTransDistributionAgrData(Long pvlDealSysSeq) {
		
		lstDAATransDistributionAgrModel = daaTransDistributionAgrRepository.findAllByDealSysSeq(pvlDealSysSeq);
		if (lstDAATransDistributionAgrModel.isEmpty())
		{
			return;
		}

		lstDAATransDistributionAgrDetailModel = daaTransDistributionAgrDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransDistributionAgrExposureModel = daaTransDistributionAgrExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransDistributionAgrModel = lstDAATransDistributionAgrModel.stream()
																		 .filter(a-> a.getIsBlockLimit() == 1)
																		 .collect(Collectors.toList());
	}
}
