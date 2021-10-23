package com.corrtec.corrrisk.violations.common.dtos;

import java.util.List;
import java.util.Map;

public class ViolationDealDataDto {

	List<DAADealActorDto> daaDealActorDtos;
	Map<String, DAADealActorExposureDto> daaDealActorExposureMap;
	ViolationDealDataDto parentViolationDealDataDto;
	
	public ViolationDealDataDto() {
		super();
	}

	public List<DAADealActorDto> getDaaDealActorDtos() {
		return daaDealActorDtos;
	}

	public void setDaaDealActorDtos(List<DAADealActorDto> daaDealActorDtos) {
		this.daaDealActorDtos = daaDealActorDtos;
	}

	public Map<String, DAADealActorExposureDto> getDAADealActorExposureMap() {
		return daaDealActorExposureMap;
	}

	public void setDaaDealActorExposureMap(Map<String, DAADealActorExposureDto> daaDealActorExposureMap) {
		this.daaDealActorExposureMap = daaDealActorExposureMap;
	}

	public ViolationDealDataDto getParentViolationDealDataDto() {
		return parentViolationDealDataDto;
	}

	public void setParentViolationDealDataDto(ViolationDealDataDto parentViolationDealDataDto) {
		this.parentViolationDealDataDto = parentViolationDealDataDto;
	}

	public Map<String, DAADealActorExposureDto> getDaaDealActorExposureMap() {
		return daaDealActorExposureMap;
	}

}
