package com.corrtec.corrrisk.transaction.violations.pf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfRepository;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationService;

@Service
public class TransPfLimitViolationService extends PfLimitViolationService<DAATransPfModel> {

	private DAATransPfRepository daaTransPfRepository;
	private DAATransPfExposureRepository daaPfCustExposureRepository;
	private TransPfLimitViolationMapper transPfLimitViolationMapper;
	private PfLimitViolationMapper pfLimitViolationMapper;

	@Autowired
	public TransPfLimitViolationService(DAATransPfRepository daaTransPfRepository,
			DAATransPfExposureRepository daaTransPfExposureRepository,
			TransPfLimitViolationMapper transPfLimitViolationMapper, PfLimitViolationMapper pfLimitViolationMapper) {
		super(pfLimitViolationMapper);
		this.daaTransPfRepository = daaTransPfRepository;
		this.daaPfCustExposureRepository = daaTransPfExposureRepository;
		this.transPfLimitViolationMapper = transPfLimitViolationMapper;
		this.pfLimitViolationMapper = pfLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {
		List<DAATransPfModel> daaTransPfModels = daaTransPfRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPfLimitViolationMapper
				.daaTransPfModelsToDAADealActorDtos(daaTransPfModels);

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
