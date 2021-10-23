package com.corrtec.corrrisk.partbought.violations.ctry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryRepository;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransPartBoughtCtryLimitViolationService extends CtryLimitViolationService<DAATransPartBoughtCtryModel> {

	private DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository;
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private TransPartBoughtCtryLimitViolationMapper transPartBoughtCtryLimitViolationMapper;
	private CtryLimitViolationMapper ctryLimitViolationMapper;

	@Autowired
	public TransPartBoughtCtryLimitViolationService(DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,
			TransPartBoughtCtryLimitViolationMapper transPartBoughtCtryLimitViolationMapper,
			CtryLimitViolationMapper ctryLimitViolationMapper) {
		super(ctryLimitViolationMapper);
		this.daaTransPartBoughtCtryRepository = daaTransPartBoughtCtryRepository;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.transPartBoughtCtryLimitViolationMapper = transPartBoughtCtryLimitViolationMapper;
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		List<DAATransPartBoughtCtryModel> daaTransPartBoughtActorModels = daaTransPartBoughtCtryRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtCtryLimitViolationMapper
				.daaTransPartBoughtCtryModelsToDAADealActorDtos(daaTransPartBoughtActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransPartBoughtCtryExposureRepository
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
