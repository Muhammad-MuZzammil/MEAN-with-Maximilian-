package com.corrtec.corrrisk.partboughtammendment.violations.cust;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransPartBoughtAmendCustLimitViolationService
		extends CustLimitViolationService<DAATransPartBoughtAmendCustModel> {

	private DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository;
	private DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository;
	private TransPartBoughtAmendCustLimitViolationMapper transPartBoughtAmendCustLimitViolationMapper;
	private CustLimitViolationMapper custLimitViolationMapper;

	@Autowired
	public TransPartBoughtAmendCustLimitViolationService(
			DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository,
			DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository,
			TransPartBoughtAmendCustLimitViolationMapper transPartBoughtAmendCustLimitViolationMapper,
			CustLimitViolationMapper custLimitViolationMapper) {
		super(custLimitViolationMapper);
		this.daaTransPartBoughtAmendCustRepository = daaTransPartBoughtAmendCustRepository;
		this.daaTransPartBoughtAmendCustExposureRepository = daaTransPartBoughtAmendCustExposureRepository;
		this.transPartBoughtAmendCustLimitViolationMapper = transPartBoughtAmendCustLimitViolationMapper;
		this.custLimitViolationMapper = custLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaTransPartBoughtAmendCustExposureRepository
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
		
		List<DAATransPartBoughtAmendCustModel> daaTransPartBoughtAmendActorModels = daaTransPartBoughtAmendCustRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtAmendCustLimitViolationMapper
				.daaTransPartBoughtAmendCustModelsToDAADealActorDtos(daaTransPartBoughtAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransPartBoughtAmendCustExposureRepository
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
