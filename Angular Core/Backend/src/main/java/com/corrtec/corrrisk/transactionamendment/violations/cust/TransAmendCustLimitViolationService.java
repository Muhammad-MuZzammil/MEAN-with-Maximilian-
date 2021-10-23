package com.corrtec.corrrisk.transactionamendment.violations.cust;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationMapper;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class TransAmendCustLimitViolationService extends CustLimitViolationService<DAATransAmendCustModel> {

	private DAATransAmendCustRepository daaTransAmendCustRepository;
	private DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private TransAmendCustLimitViolationMapper transAmendCustLimitViolationMapper;
	private CustLimitViolationMapper custLimitViolationMapper;

	@Autowired
	public TransAmendCustLimitViolationService(DAATransAmendCustRepository daaTransAmendCustRepository,
			DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository,
			TransAmendCustLimitViolationMapper transAmendCustLimitViolationMapper,
			CustLimitViolationMapper custLimitViolationMapper, DAATransCustExposureRepository daaTransCustExposureRepository) {
		super(custLimitViolationMapper);
		this.daaTransAmendCustRepository = daaTransAmendCustRepository;
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository;
		this.transAmendCustLimitViolationMapper = transAmendCustLimitViolationMapper;
		this.custLimitViolationMapper = custLimitViolationMapper;
		this.daaTransCustExposureRepository=daaTransCustExposureRepository;
	}

	@Override
	public ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto) {

		ViolationDealDataDto dealActorsData = fillViolationDealDataDto(violationDealInfoDto);

		ViolationDealDataDto parentDealActorsData = fillParentViolationDealDataDto(violationDealInfoDto);
		dealActorsData.setParentViolationDealDataDto(parentDealActorsData);
		return dealActorsData;
	}

	private ViolationDealDataDto fillParentViolationDealDataDto(ViolationDealInfoDto violationDealInfoDto) {
		List<DAADealActorExposureDto> parentDaaDealActorExposureDtos = daaTransCustExposureRepository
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
		
		List<DAATransAmendCustModel> daaTransAmendActorModels = daaTransAmendCustRepository
				.getDAADetailForLimitChecking(violationDealInfoDto.getDealSysSeq());
		List<DAADealActorDto> daaDealActorDtos = transAmendCustLimitViolationMapper
				.daaTransAmendCustModelsToDAADealActorDtos(daaTransAmendActorModels);

		List<DAADealActorExposureDto> daaDealActorExposureDtos = daaTransAmendCustExposureRepository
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
