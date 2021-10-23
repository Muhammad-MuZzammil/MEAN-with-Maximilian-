package com.corrtec.corrrisk.partboughtammendment.violations.ctry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransPartBoughtAmendCtryLimitViolationService
		extends CtryLimitViolationService<DAATransPartBoughtAmendCtryModel> {

	private DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository;
	private DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository;
	private TransPartBoughtAmendCtryLimitViolationMapper transPartBoughtAmendCtryLimitViolationMapper;
	private CtryLimitViolationMapper ctryLimitViolationMapper;

	@Autowired
	public TransPartBoughtAmendCtryLimitViolationService(
			DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository,
			DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository,
			TransPartBoughtAmendCtryLimitViolationMapper transPartBoughtAmendCtryLimitViolationMapper,
			CtryLimitViolationMapper ctryLimitViolationMapper) {
		super(ctryLimitViolationMapper);
		this.daaTransPartBoughtAmendCtryRepository = daaTransPartBoughtAmendCtryRepository;
		this.daaTransPartBoughtAmendCtryExposureRepository = daaTransPartBoughtAmendCtryExposureRepository;
		this.transPartBoughtAmendCtryLimitViolationMapper = transPartBoughtAmendCtryLimitViolationMapper;
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaTransPartBoughtAmendCtryExposureRepository
				.getDAAExposureForLimitChecking(violationDealInfoDto.getParentDealSysSeq());
		Map<String, DAADealActorExposureDto> parentExposures = new HashMap<>();
		parentDaaDealActorExposureDtos.stream().forEach(row -> {
			parentExposures.put(row.getActorTypeSysSeq() + "." + row.getLimitTypeSysSeq(), row);
		});

		ViolationDealDataDto parentDealActorsData = new ViolationDealDataDto();
		//parentDealActorsData.setDaaDealActorDtos(daaDealActorDtos);
		parentDealActorsData.setDaaDealActorExposureMap(parentExposures);
		return parentDealActorsData;
	}

	private ViolationDealDataDto fillViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		ViolationDealDataDto dealActorsData = new ViolationDealDataDto();
		
		List<DAATransPartBoughtAmendCtryModel> daaTransPartBoughtAmendActorModels = daaTransPartBoughtAmendCtryRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtAmendCtryLimitViolationMapper
				.daaTransPartBoughtAmendCtryModelsToDAADealActorDtos(daaTransPartBoughtAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransPartBoughtAmendCtryExposureRepository
				.getDAAExposureForLimitChecking(violationDealInfoDto.getDealSysSeq());
		Map<String, DAADealActorExposureDto> exposures = new HashMap<>();
		daaDealActorExposureDtos.stream().forEach(row -> {
			exposures.put(row.getActorTypeSysSeq() + "." + row.getLimitTypeSysSeq(), row);
		});

	
		dealActorsData.setDaaDealActorDtos(daaDealActorDtos);
		dealActorsData.setDaaDealActorExposureMap(exposures);
		return dealActorsData;
	}

}
