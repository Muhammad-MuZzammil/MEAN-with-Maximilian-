package com.corrtec.corrrisk.distribution.violations.cust;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransDistributionCustLimitViolationService
		extends CustLimitViolationService<DAATransDistributionCustModel> {

	private DAATransDistributionCustRepository daaTransDistributionCustRepository;
	private DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository;
	private TransDistributionCustLimitViolationMapper transDistributionCustLimitViolationMapper;
	private CustLimitViolationMapper custLimitViolationMapper;

	@Autowired
	public TransDistributionCustLimitViolationService(
			DAATransDistributionCustRepository daaTransDistributionCustRepository,
			DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository,
			TransDistributionCustLimitViolationMapper transDistributionCustLimitViolationMapper,
			CustLimitViolationMapper custLimitViolationMapper) {
		super(custLimitViolationMapper);
		this.daaTransDistributionCustRepository = daaTransDistributionCustRepository;
		this.daaTransDistributionCustExposureRepository = daaTransDistributionCustExposureRepository;
		this.transDistributionCustLimitViolationMapper = transDistributionCustLimitViolationMapper;
		this.custLimitViolationMapper = custLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {
		List<DAATransDistributionCustModel> daaTransDistributionCustModels = daaTransDistributionCustRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transDistributionCustLimitViolationMapper
				.daaTransDistributionCustModelsToDAADealActorDtos(daaTransDistributionCustModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransDistributionCustExposureRepository
				.getDAAExposureForLimitChecking(violationDealInfoDto.getDealSysSeq());
		Map<String, DAADealActorExposureDto> exposures = new HashMap<>();
		daaDealActorExposureDtos.stream().forEach(row -> {
			exposures.put(row.getActorTypeSysSeq() + "." + row.getLimitTypeSysSeq(), row);
		});
		ViolationDealDataDto dealActorsData = new ViolationDealDataDto();
		dealActorsData.setDaaDealActorDtos(daaDealActorDtos);
		dealActorsData.setDaaDealActorExposureMap(exposures);

		return dealActorsData;
	}

}
