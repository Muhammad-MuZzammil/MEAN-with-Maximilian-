package com.corrtec.corrrisk.transactionamendment.violations.ctry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryRepository;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransAmendCtryLimitViolationService extends CtryLimitViolationService<DAATransAmendCtryModel> {

	private DAATransAmendCtryRepository daaTransAmendCtryRepository;
	private DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository;
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private TransAmendCtryLimitViolationMapper transAmendCtryLimitViolationMapper;
	private CtryLimitViolationMapper ctryLimitViolationMapper;

	@Autowired
	public TransAmendCtryLimitViolationService(DAATransAmendCtryRepository daaTransAmendCtryRepository,
			DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository,
			TransAmendCtryLimitViolationMapper transAmendCtryLimitViolationMapper,
			CtryLimitViolationMapper ctryLimitViolationMapper, DAATransCtryExposureRepository daaTransCtryExposureRepository) {
		super(ctryLimitViolationMapper);
		this.daaTransAmendCtryRepository = daaTransAmendCtryRepository;
		this.daaTransAmendCtryExposureRepository = daaTransAmendCtryExposureRepository;
		this.transAmendCtryLimitViolationMapper = transAmendCtryLimitViolationMapper;
		this.ctryLimitViolationMapper = ctryLimitViolationMapper;
		this.daaTransCtryExposureRepository=daaTransCtryExposureRepository;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaTransCtryExposureRepository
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
		
		List<DAATransAmendCtryModel> daaTransAmendActorModels = daaTransAmendCtryRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transAmendCtryLimitViolationMapper
				.daaTransAmendCtryModelsToDAADealActorDtos(daaTransAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransAmendCtryExposureRepository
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
