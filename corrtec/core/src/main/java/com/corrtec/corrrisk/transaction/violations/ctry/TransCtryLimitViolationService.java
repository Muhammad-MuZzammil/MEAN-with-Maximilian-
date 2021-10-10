package com.corrtec.corrrisk.transaction.violations.ctry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryRepository;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransCtryLimitViolationService extends CtryLimitViolationService<DAATransCtryModel> {

	private DAATransCtryRepository daaTransCtryRepository;
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private TransCtryLimitViolationMapper transCtryLimitViolationMapper;
	private CtryLimitViolationMapper ctryLimitViolationMapper;

	@Autowired
	public TransCtryLimitViolationService(DAATransCtryRepository daaTransCtryRepository,
			DAATransCtryExposureRepository daaTransCtryExposureRepository,
			TransCtryLimitViolationMapper transCtryLimitViolationMapper,
			CtryLimitViolationMapper ctryLimitViolationMapper) {
		super(ctryLimitViolationMapper);
		this.daaTransCtryRepository = daaTransCtryRepository;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.transCtryLimitViolationMapper = transCtryLimitViolationMapper;
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		List<DAATransCtryModel> daaTransActorModels = daaTransCtryRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transCtryLimitViolationMapper
				.daaTransCtryModelsToDAADealActorDtos(daaTransActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransCtryExposureRepository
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
