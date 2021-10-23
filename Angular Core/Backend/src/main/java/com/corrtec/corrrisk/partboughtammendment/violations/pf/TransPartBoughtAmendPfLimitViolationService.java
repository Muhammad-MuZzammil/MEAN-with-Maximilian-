package com.corrtec.corrrisk.partboughtammendment.violations.pf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfRepository;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationService;

@Service
public class TransPartBoughtAmendPfLimitViolationService extends PfLimitViolationService<DAAPartBoughtAmendPfModel> {

	private DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository;
	private DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository;
	private TransPartBoughtAmendPfLimitViolationMapper transPartBoughtAmendPfLimitViolationMapper;
	private PfLimitViolationMapper pfLimitViolationMapper;

	@Autowired
	public TransPartBoughtAmendPfLimitViolationService(DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository,
			DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository,
			TransPartBoughtAmendPfLimitViolationMapper transPartBoughtAmendPfLimitViolationMapper,
			PfLimitViolationMapper pfLimitViolationMapper) {
		super(pfLimitViolationMapper);
		this.daaPartBoughtAmendPfRepository = daaPartBoughtAmendPfRepository;
		this.daaPartBoughtAmendPfExposureRepository = daaPartBoughtAmendPfExposureRepository;
		this.transPartBoughtAmendPfLimitViolationMapper = transPartBoughtAmendPfLimitViolationMapper;
		this.pfLimitViolationMapper = pfLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaPartBoughtAmendPfExposureRepository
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
		
		List<DAAPartBoughtAmendPfModel> daaTransPartBoughtAmendActorModels = daaPartBoughtAmendPfRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtAmendPfLimitViolationMapper
				.daaPartBoughtAmendPfModelsToDAADealActorDtos(daaTransPartBoughtAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaPartBoughtAmendPfExposureRepository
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
