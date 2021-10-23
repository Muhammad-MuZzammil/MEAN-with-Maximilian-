package com.corrtec.corrrisk.partbought.violations.pf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfRepository;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationService;

@Service
public class TransPartBoughtPfLimitViolationService extends PfLimitViolationService<DAAPartBoughtPfModel> {

	private DAAPartBoughtPfRepository daaPartBoughtPfRepository;
	private DAAPartBoughtPfExposureRepository daaPfCustExposureRepository;
	private TransPartBoughtPfLimitViolationMapper transPartBoughtPfLimitViolationMapper;
	private PfLimitViolationMapper pfLimitViolationMapper;

	@Autowired
	public TransPartBoughtPfLimitViolationService(DAAPartBoughtPfRepository daaPartBoughtPfRepository,
			DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository,
			TransPartBoughtPfLimitViolationMapper transPartBoughtPfLimitViolationMapper,
			PfLimitViolationMapper pfLimitViolationMapper) {
		super(pfLimitViolationMapper);
		this.daaPartBoughtPfRepository = daaPartBoughtPfRepository;
		this.daaPfCustExposureRepository = daaPartBoughtPfExposureRepository;
		this.transPartBoughtPfLimitViolationMapper = transPartBoughtPfLimitViolationMapper;
		this.pfLimitViolationMapper = pfLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {
		List<DAAPartBoughtPfModel> daaPartBoughtPfModels = daaPartBoughtPfRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtPfLimitViolationMapper
				.daaPartBoughtPfModelsToDAADealActorDtos(daaPartBoughtPfModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaPfCustExposureRepository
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
