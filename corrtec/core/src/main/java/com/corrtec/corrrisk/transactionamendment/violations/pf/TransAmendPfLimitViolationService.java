package com.corrtec.corrrisk.transactionamendment.violations.pf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfRepository;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationService;

@Service
public class TransAmendPfLimitViolationService extends PfLimitViolationService<DAATransAmendPfModel> {

	private DAATransAmendPfRepository daaTransAmendPfRepository;
	private DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private TransAmendPfLimitViolationMapper transAmendPfLimitViolationMapper;
	private PfLimitViolationMapper pfLimitViolationMapper;

	@Autowired
	public TransAmendPfLimitViolationService(DAATransAmendPfRepository daaTransAmendPfRepository,
			DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository,
			TransAmendPfLimitViolationMapper transAmendPfLimitViolationMapper, PfLimitViolationMapper pfLimitViolationMapper, DAATransPfExposureRepository daaTransPfExposureRepository) {
		super(pfLimitViolationMapper);
		this.daaTransAmendPfRepository = daaTransAmendPfRepository;
		this.daaTransAmendPfExposureRepository = daaTransAmendPfExposureRepository;
		this.transAmendPfLimitViolationMapper = transAmendPfLimitViolationMapper;
		this.pfLimitViolationMapper = pfLimitViolationMapper;
		this.daaTransPfExposureRepository=daaTransPfExposureRepository;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaTransPfExposureRepository
				.getDAAExposureForLimitChecking(violationDealInfoDto.getParentDealSysSeq());
		Map<String, DAADealActorExposureDto> parentExposures = new HashMap<>();
		parentDaaDealActorExposureDtos.stream().forEach(row -> {
			parentExposures.put(row.getActorTypeSysSeq() + "." + row.getLimitTypeSysSeq(), row);
		});

		ViolationDealDataDto parentDealActorsData = new ViolationDealDataDto();
		parentDealActorsData.setDaaDealActorExposureMap(parentExposures);
		return parentDealActorsData;
	}

	private ViolationDealDataDto fillViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		ViolationDealDataDto dealActorsData = new ViolationDealDataDto();
		
		List<DAATransAmendPfModel> daaTransAmendActorModels = daaTransAmendPfRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transAmendPfLimitViolationMapper
				.daaTransAmendPfModelsToDAADealActorDtos(daaTransAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransAmendPfExposureRepository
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
