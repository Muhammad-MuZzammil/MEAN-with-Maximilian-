package com.corrtec.corrrisk.partbought.violations.cust;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransPartBoughtCustLimitViolationService extends CustLimitViolationService<DAATransPartBoughtCustModel> {

	private DAATransPartBoughtCustRepository daaTransPartBoughtCustRepository;
	private DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository;
	private TransPartBoughtCustLimitViolationMapper transPartBoughtCustLimitViolationMapper;
	private CustLimitViolationMapper custLimitViolationMapper;

	@Autowired
	public TransPartBoughtCustLimitViolationService(DAATransPartBoughtCustRepository daaTransPartBoughtCustRepository,
			DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository,
			TransPartBoughtCustLimitViolationMapper transPartBoughtCustLimitViolationMapper,
			CustLimitViolationMapper custLimitViolationMapper) {
		super(custLimitViolationMapper);
		this.daaTransPartBoughtCustRepository = daaTransPartBoughtCustRepository;
		this.daaTransPartBoughtCustExposureRepository = daaTransPartBoughtCustExposureRepository;
		this.transPartBoughtCustLimitViolationMapper = transPartBoughtCustLimitViolationMapper;
		this.custLimitViolationMapper = custLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {
		List<DAATransPartBoughtCustModel> daaTransPartBoughtCustModels = daaTransPartBoughtCustRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transPartBoughtCustLimitViolationMapper
				.daaTransPartBoughtCustModelsToDAADealActorDtos(daaTransPartBoughtCustModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransPartBoughtCustExposureRepository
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
