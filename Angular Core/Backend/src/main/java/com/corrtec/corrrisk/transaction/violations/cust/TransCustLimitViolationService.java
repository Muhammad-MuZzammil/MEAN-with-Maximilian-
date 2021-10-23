package com.corrtec.corrrisk.transaction.violations.cust;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransCustLimitViolationService extends CustLimitViolationService<DAATransCustModel> {

	private DAATransCustRepository daaTransCustRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private TransCustLimitViolationMapper transCustLimitViolationMapper;
	private CustLimitViolationMapper custLimitViolationMapper;

	@Autowired
	public TransCustLimitViolationService(DAATransCustRepository daaTransCustRepository,
			DAATransCustExposureRepository daaTransCustExposureRepository,
			TransCustLimitViolationMapper transCustLimitViolationMapper,
			CustLimitViolationMapper custLimitViolationMapper) {
		super(custLimitViolationMapper);
		this.daaTransCustRepository = daaTransCustRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.transCustLimitViolationMapper = transCustLimitViolationMapper;
		this.custLimitViolationMapper = custLimitViolationMapper;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {
		List<DAATransCustModel> daaTransCustModels = daaTransCustRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transCustLimitViolationMapper
				.daaTransCustModelsToDAADealActorDtos(daaTransCustModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransCustExposureRepository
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
