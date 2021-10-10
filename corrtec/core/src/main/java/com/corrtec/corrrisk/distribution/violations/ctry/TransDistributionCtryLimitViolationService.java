package com.corrtec.corrrisk.distribution.violations.ctry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryRepository;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransDistributionCtryLimitViolationService
		extends CtryLimitViolationService<DAATransDistributionCtryModel> {

	private DAATransDistributionCtryRepository daaTransDistributionCtryRepository;
	private DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository;
	private TransDistributionCtryLimitViolationMapper transDistributionCtryLimitViolationMapper;
	private CtryLimitViolationMapper ctryLimitViolationMapper;

	@Autowired
	public TransDistributionCtryLimitViolationService(
			DAATransDistributionCtryRepository daaTransDistributionCtryRepository,
			DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository,
			TransDistributionCtryLimitViolationMapper transDistributionCtryLimitViolationMapper,
			CtryLimitViolationMapper ctryLimitViolationMapper) {
		super(ctryLimitViolationMapper);
		this.daaTransDistributionCtryRepository = daaTransDistributionCtryRepository;
		this.daaTransDistributionCtryExposureRepository = daaTransDistributionCtryExposureRepository;
		this.transDistributionCtryLimitViolationMapper = transDistributionCtryLimitViolationMapper;
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		List<DAATransDistributionCtryModel> daaTransDistributionActorModels = daaTransDistributionCtryRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transDistributionCtryLimitViolationMapper
				.daaTransDistributionCtryModelsToDAADealActorDtos(daaTransDistributionActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransDistributionCtryExposureRepository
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
